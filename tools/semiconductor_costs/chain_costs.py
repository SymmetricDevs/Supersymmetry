#!/usr/bin/env python3
"""Total inputs, by-products, time and energy for every semiconductor chain, at each recipe's base voltage.

Reads the recipe dump written by tools/wafer_textures/dump_recipes.sh (which runs the pack's semiconductor
scripts against stubs and records amounts, durations and EU/t). A chain is everything upstream of a dicing
recipe that turns a wafer into dies or cells: starting from the die, each wafer intermediate is expanded into
the recipe that makes it, down to the bare substrate wafer from Wafers.groovy, which is counted as an input.

Conventions
  * Amounts are per wafer that reaches the dicing saw; "per die" divides by the dicing yield.
  * Batch recipes (LPCVD runs 10 wafers at once) are divided by their batch size.
  * Sputtering targets count their expected wear: amount x (1 - reuse chance).
  * Times are at the recipe's own EU/t, with no overclocking. "Line time" is the time one wafer spends in
    machines end to end; "machine time" divides batch steps by the batch size, so it is the machine
    occupancy per wafer and what EU totals are based on.
  * Where an item has more than one recipe (wet vs plasma resist strip, diffusion vs implant doping), the
    first one the scripts register is used unless --prefer names another machine. The report lists them.

Usage
  tools/wafer_textures/dump_recipes.sh
  python3 tools/semiconductor_costs/chain_costs.py [--recipes PATH] [--chain SUBSTR] [--prefer MAP,...]
                                                   [--by-machine] [--json OUT] [--out REPORT.md]
"""
import argparse
import collections
import json
import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
REPO = os.path.abspath(os.path.join(HERE, '..', '..'))
DEFAULT_RECIPES = os.path.join(REPO, 'tools', 'wafer_textures', 'build', 'recipes.json')

TIERS = ['ULV', 'LV', 'MV', 'HV', 'EV', 'IV', 'LuV', 'ZPM', 'UV', 'UHV', 'UEV', 'UIV', 'UXV', 'OpV', 'MAX']
VA = [int(8 * 4 ** t * 30 / 32) for t in range(len(TIERS))]

# Bare substrates come from these scripts; everything they make is treated as a purchased input
SUBSTRATE_SCRIPTS = ('components/electronics/Wafers.groovy',)


def tier_of(eut):
    if eut is None:
        return None
    for t, va in enumerate(VA):
        if eut <= va:
            return t
    return len(VA) - 1


def is_intermediate(item_id):
    """Wafer-stage items that are expanded into their own recipe rather than counted as inputs."""
    if not item_id.startswith('metaitem:'):
        return False
    name = item_id.split(':', 1)[1]
    return name.startswith(('wafer.', 'die.')) or (name.startswith('component.') and '.wafer' in name)


def short(item_id):
    return item_id.split(':', 1)[1] if ':' in item_id else item_id


class Recipes:
    def __init__(self, recipes, prefer):
        self.recipes = recipes
        self.producers = collections.defaultdict(list)
        for i, r in enumerate(recipes):
            for st in r.get('outputStacks', []):
                self.producers[st['id']].append(i)
        self.prefer = prefer

    def producer(self, item_id):
        """Index of the recipe used for item_id, and the indices of the ones passed over."""
        cands = self.producers.get(item_id, [])
        if not cands:
            return None, []
        chosen = cands[0]
        for m in self.prefer:
            hit = [i for i in cands if self.recipes[i]['map'] == m]
            if hit:
                chosen = hit[0]
                break
        return chosen, [i for i in cands if i != chosen]

    def is_substrate(self, item_id):
        idx, _ = self.producer(item_id)
        return idx is None or self.recipes[idx]['script'] in SUBSTRATE_SCRIPTS or not is_intermediate(item_id)


class Chain:
    def __init__(self, end_item):
        self.end = end_item
        self.inputs = collections.Counter()       # id -> amount per wafer
        self.byproducts = collections.Counter()
        self.tools = set()                         # non-consumed inputs (masks, catalysts, ...)
        self.substrates = collections.Counter()
        self.steps = []                            # (recipe index, runs per wafer) in process order
        self.alternatives = []                     # (item, chosen map, other maps)
        self.missing_duration = 0


def expand(rs, chain, item_id, qty, stack):
    """Account for qty of item_id: recurse into wafer intermediates, count everything else as input."""
    root = not stack  # the chain's own end item (a cell is not a wafer-stage name, but is always expanded)
    if not root and (not is_intermediate(item_id) or rs.is_substrate(item_id)):
        if is_intermediate(item_id):
            chain.substrates[item_id] += qty
        else:
            chain.inputs[item_id] += qty
        return
    if item_id in stack:
        raise RuntimeError('recipe loop through ' + ' -> '.join(map(short, stack + [item_id])))
    idx, others = rs.producer(item_id)
    r = rs.recipes[idx]
    if others:
        chain.alternatives.append((short(item_id), r['map'], sorted({rs.recipes[i]['map'] for i in others})))
    made = sum(st['amount'] for st in r['outputStacks'] if st['id'] == item_id)
    runs = qty / made

    reuse = collections.Counter()
    for st in r.get('chancedOutputStacks', []):
        if st.get('chance') is not None:
            reuse[st['id']] += st['amount'] * st['chance'] / 10000.0
    for st in r['inputStacks']:
        amount = st['amount'] - reuse.get(st['id'], 0)
        if amount > 1e-9:
            expand(rs, chain, st['id'], amount * runs, stack + [item_id])
    for st in r['fluidInputStacks']:
        chain.inputs[st['id']] += st['amount'] * runs
    for nc in r['notConsumable']:
        chain.tools.add(nc)
    for st in r['outputStacks']:
        if st['id'] != item_id:
            chain.byproducts[st['id']] += st['amount'] * runs
    for st in r['fluidOutputStacks']:
        chain.byproducts[st['id']] += st['amount'] * runs
    if r.get('duration') is None:
        chain.missing_duration += 1
    chain.steps.append((idx, runs))


def build_chains(rs, match):
    chains = []
    for i, r in enumerate(rs.recipes):
        ctx = r.get('ctx') or []
        if not any(c[1] == 'generateDicingRecipe' for c in ctx):
            continue
        wafer_in = [st for st in r['inputStacks'] if is_intermediate(st['id'])]
        if not wafer_in:
            continue
        for out in r['outputStacks']:
            if not out['id'].startswith(('metaitem:die.', 'metaitem:cell.')):
                continue
            if match and match not in out['id']:
                continue
            ch = Chain(out['id'])
            ch.per_wafer = out['amount'] / wafer_in[0]['amount']
            # expand per wafer: one wafer into the saw
            expand(rs, ch, out['id'], ch.per_wafer, [])
            chains.append(ch)
    # A die can have several dicing recipes (different saws); keep one chain per end item
    seen, unique = set(), []
    for ch in chains:
        if ch.end not in seen:
            seen.add(ch.end)
            unique.append(ch)
    return unique


def summarise(rs, ch):
    line_t = mach_t = eu = 0.0
    max_tier = 0
    by_machine = collections.defaultdict(lambda: [0, 0.0, 0.0])  # steps, machine s, EU
    cleanroom = set()
    for idx, runs in ch.steps:
        r = rs.recipes[idx]
        d = (r.get('duration') or 0) / 20.0
        e = r.get('eut') or 0
        line_t += d * (1 if runs < 1 else runs)
        mach_t += d * runs
        eu += e * d * 20 * runs
        t = tier_of(e)
        if t is not None:
            max_tier = max(max_tier, t)
        bm = by_machine[r['map']]
        bm[0] += 1
        bm[1] += d * runs
        bm[2] += e * d * 20 * runs
        if r.get('cleanroom'):
            cleanroom.add(r['cleanroom'])
    return dict(line_s=line_t, machine_s=mach_t, eu=eu, max_tier=max_tier, by_machine=by_machine,
                cleanroom=sorted(cleanroom))


def fmt_amount(item_id, a):
    if item_id.startswith('fluid:'):
        return f'{a:,.1f} L' if a < 100 and abs(a - round(a)) > 1e-6 else f'{a:,.0f} L'
    return f'{a:,.3g}' if abs(a - round(a)) > 1e-6 else f'{int(round(a)):,}'


def fmt_time(s):
    if s >= 3600:
        return f'{s / 3600:.2f} h'
    if s >= 60:
        return f'{s / 60:.1f} min'
    return f'{s:.1f} s'


def fmt_eu(e):
    for unit, div in (('M', 1e6), ('k', 1e3)):
        if e >= div:
            return f'{e / div:,.2f} {unit}EU'
    return f'{e:,.0f} EU'


def report(rs, chains, by_machine):
    lines = ['# Semiconductor chain costs', '',
             'Generated by `tools/semiconductor_costs/chain_costs.py` from the recipe dump. Amounts are per wafer '
             'reaching the dicing saw at each recipe\'s base voltage (no overclocking); see the script header '
             'for conventions.', '']
    lines += ['| Chain end | Dies/wafer | Steps | Max tier | Line time | Machine time | EU / wafer | EU / die |',
              '|---|---:|---:|---|---:|---:|---:|---:|']
    sums = {}
    for ch in chains:
        s = summarise(rs, ch)
        sums[ch.end] = s
        lines.append(f'| `{short(ch.end)}` | {ch.per_wafer:g} | {len(ch.steps)} | {TIERS[s["max_tier"]]} | '
                     f'{fmt_time(s["line_s"])} | {fmt_time(s["machine_s"])} | {fmt_eu(s["eu"])} | '
                     f'{fmt_eu(s["eu"] / ch.per_wafer)} |')
    lines.append('')
    for ch in chains:
        s = sums[ch.end]
        lines += [f'## `{short(ch.end)}`', '']
        subs = ', '.join(f'{fmt_amount(k, v)} × `{short(k)}`' for k, v in sorted(ch.substrates.items()))
        lines += [f'- Substrate: {subs or "none"}',
                  f'- {len(ch.steps)} steps, up to {TIERS[s["max_tier"]]}; cleanroom: {", ".join(s["cleanroom"]) or "none"}',
                  f'- Line time {fmt_time(s["line_s"])}, machine time {fmt_time(s["machine_s"])}, '
                  f'{fmt_eu(s["eu"])} per wafer ({ch.per_wafer:g} per wafer → {fmt_eu(s["eu"] / ch.per_wafer)} per unit)']
        if ch.missing_duration:
            lines.append(f'- {ch.missing_duration} step(s) have no duration in the dump and count as 0 s')
        lines += ['', '| Input | Per wafer | Per unit |', '|---|---:|---:|']
        for k, v in sorted(ch.inputs.items(), key=lambda kv: (not kv[0].startswith('fluid:'), kv[0])):
            lines.append(f'| `{short(k)}` | {fmt_amount(k, v)} | {fmt_amount(k, v / ch.per_wafer)} |')
        if ch.byproducts:
            lines += ['', '| By-product | Per wafer |', '|---|---:|']
            for k, v in sorted(ch.byproducts.items()):
                lines.append(f'| `{short(k)}` | {fmt_amount(k, v)} |')
        if ch.tools:
            lines += ['', 'Not consumed: ' + ', '.join(f'`{short(t)}`' for t in sorted(ch.tools))]
        if ch.alternatives:
            alts = collections.Counter((c, tuple(o)) for _, c, o in ch.alternatives)
            lines += ['', 'Alternatives not counted: ' + '; '.join(
                f'{n}× {c} (also {", ".join(o)})' for (c, o), n in sorted(alts.items()))]
        if by_machine:
            lines += ['', '| Machine | Steps | Machine time | EU |', '|---|---:|---:|---:|']
            for m, (n, t, e) in sorted(s['by_machine'].items(), key=lambda kv: -kv[1][1]):
                lines.append(f'| {m} | {n} | {fmt_time(t)} | {fmt_eu(e)} |')
        lines.append('')
    return '\n'.join(lines)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument('--recipes', default=DEFAULT_RECIPES)
    ap.add_argument('--chain', help='only chains whose end item contains this text')
    ap.add_argument('--prefer', default='', help='comma-separated recipe maps to pick when an item has alternatives')
    ap.add_argument('--by-machine', action='store_true', help='add a per-machine time and energy breakdown')
    ap.add_argument('--json', help='also write the totals as JSON')
    ap.add_argument('--out', help='write the Markdown report here instead of stdout')
    a = ap.parse_args()

    with open(a.recipes) as f:
        recipes = json.load(f)
    if recipes and 'inputStacks' not in recipes[0]:
        sys.exit('recipe dump has no amounts; re-run tools/wafer_textures/dump_recipes.sh')
    rs = Recipes(recipes, [m for m in a.prefer.split(',') if m])
    chains = build_chains(rs, a.chain)
    text = report(rs, chains, a.by_machine)
    for path in (a.out, a.json):
        if path and os.path.dirname(path):
            os.makedirs(os.path.dirname(path), exist_ok=True)
    if a.out:
        with open(a.out, 'w') as f:
            f.write(text + '\n')
        print(f'wrote {len(chains)} chains to {a.out}', file=sys.stderr)
    else:
        print(text)
    if a.json:
        out = []
        for ch in chains:
            s = summarise(rs, ch)
            out.append(dict(end=short(ch.end), per_wafer=ch.per_wafer, steps=len(ch.steps),
                            max_tier=TIERS[s['max_tier']], line_seconds=s['line_s'], machine_seconds=s['machine_s'],
                            eu_per_wafer=s['eu'], substrates={short(k): v for k, v in ch.substrates.items()},
                            inputs={short(k): v for k, v in ch.inputs.items()},
                            byproducts={short(k): v for k, v in ch.byproducts.items()},
                            not_consumed=sorted(short(t) for t in ch.tools)))
        with open(a.json, 'w') as f:
            json.dump(out, f, indent=1)


if __name__ == '__main__':
    main()
