# Wafer textures and recipe dump

Two tools that share one recipe dump.

## `dump_recipes.sh [out.json]`

Runs the pack's semiconductor scripts outside the game, against stub GregTech/GroovyScript APIs, and writes
every recipe they register to `build/recipes.json` (ignored by git).

* **Needs** Java and Groovy 4 (`groovy-4.*.jar`, `groovy-json-4.*.jar`). They are found in the Gradle cache,
  or set `GROOVY_JAR` and `GROOVY_JSON_JAR`.
* **Scripts run** are listed in `SCRIPTS` in the shell script. The `globals/semiconductors` helpers,
  `prePostInit/Recipemaps` and `TieredItems` are copied in as they are, so helper changes are picked up.
  Add a new semiconductor script to `SCRIPTS`.
* **Stubs** live in `harness/src/Stubs.groovy`. A recipe builder records:
  * names: `inputs`, `outputs`, `fluidInputs`, `fluidOutputs`, `notConsumable`, `chancedOutputs`
    (what `generate.py` reads)
  * amounts: `inputStacks`, `outputStacks`, `fluidInputStacks`, `fluidOutputStacks`,
    `chancedOutputStacks` (with `chance`, in 1/10000)
  * settings: `duration` (ticks), `eut`, `circuit`, `cleanroom`
  * where it came from: `map`, `script`, and `ctx`, the helper calls on the stack (such as
    `generateDicingRecipe`)
* **Fixups:** `harness/Run.groovy` rewrites three old recipe typos before running a script, so that texture
  generation could proceed while they existed. They no longer match anything in the scripts.

A recipe method the stubs don't know is accepted and ignored, so a dump can succeed on a script that
would fail in game. It is not a load test.

## `generate.py`

Renders 16×16 wafer textures by replaying each item's recipe chain on a stack of material layers
(the docstring has the full model).

```bash
tools/wafer_textures/dump_recipes.sh
```
```bash
python3 tools/wafer_textures/generate.py            # items in resources/susy/texturestodo.txt
```
```bash
python3 tools/wafer_textures/generate.py --all --preview build/sheet.png
```

`--dry-run` writes nothing; `--trace <item>` prints the replayed chain for one item. Deposited materials
map to a layer token through `DEPOSIT`; compound semiconductors are matched by suffix in `COMPOUND_SEMI`
(more specific names first), with the n/p doping read from the name. Add a new deposited material to one
of them so it gets its own layer colour.
