# Semiconductor chain costs

`chain_costs.py` totals what every wafer chain consumes, from the bare substrate wafer to the dicing saw:
inputs, by-products, non-consumed tooling, line time, machine time and EU, per wafer and per die, at each
recipe's own voltage with no overclocking.

```bash
tools/wafer_textures/dump_recipes.sh
```
```bash
python3 tools/semiconductor_costs/chain_costs.py --by-machine --out tools/semiconductor_costs/build/chain_costs.md
```

| Option | Effect |
|---|---|
| `--chain TEXT` | only chains whose end item contains TEXT |
| `--prefer MAP,...` | where a step has several recipes, use one from these maps (e.g. `plasma_ashing`) |
| `--by-machine` | add a time/EU breakdown per machine |
| `--json FILE` | also write the totals as JSON |
| `--recipes FILE` | read another dump |

## How it counts

* A chain is found from each dicing recipe (`generateDicingRecipe`) whose output is a `die.*` or `cell.*`.
* Each wafer-stage input (`wafer.*`, `die.*`) is expanded into the recipe that makes it, down to a wafer
  made in `Wafers.groovy`, which is listed as the substrate. Everything else is an input.
* **Batches** (LPCVD, 10 wafers) are divided by the batch size.
* **Sputtering targets** count only their wear: amount × (1 − chance of getting the target back).
* **Line time** sums each step's full duration. **Machine time** and **EU** divide batch steps by the batch
  size, so they are per-wafer machine occupancy.
* **Alternatives:** where an item has more than one recipe, the first registered is used unless `--prefer`
  says otherwise. The report lists the ones not counted.

## Not counted

* making the substrate wafer (boule growth, slicing, polishing)
* masks, patterns and other non-consumed items, which are listed but not amortised
* anything after dicing, such as packaging
* overclocking, parallel hatches and cleanroom upkeep
