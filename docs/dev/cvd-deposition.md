# CVD deposition model

`groovy/globals/semiconductors/Deposition.groovy`

Every chemical vapour deposition step goes through one helper:

```groovy
Deposition.generateChemicalVaporDepositionRecipe(input, output, thicknessNm, 'cvd_key', small = false)
```

`cvd_key` picks an entry in `cvdRecipes`, which holds a `cvdRecipe`, `lpcvdRecipe` or `aldRecipe`.
An unknown key is logged and **no recipe is made**, so check the log after adding a call.

## How a recipe is sized

Each entry is `(reactants, carriers, offgases, voltageTier, depositionRate nm/s)`.

| Quantity | Formula |
|---|---|
| duration (s) | `max(thickness / rate, minimum_duration)` |
| reactants (L) | `value × max(area × parallels × (thickness − 1000) / 1000, 1)` (ALD: `value × duration × area`) |
| carriers, offgases (L) | `value × duration × area` (per run, not per wafer) |

* `area` is 0.5 for small wafers (`small = true`: float-zone Si, small Czochralski Ge), 1 otherwise.
* Thin layers (below about 1 µm) all cost the minimum reactant charge; thick layers scale linearly. Time
  scales with thickness above the minimum duration.
* Amounts are rounded to whole litres. Very small reactant values (the 0.2 L of diluted phosphine in
  `lightly_n_doped_silicon`) round to zero on thin layers; that entry warns against layers under 3 µm.
* Every CVD recipe needs a cleanroom and runs at `VA[voltageTier]`.

| Class | Batch (`parallels`) | Minimum duration | Machine |
|---|---|---|---|
| `cvdRecipe` (MOCVD, PECVD) | 1 | 5 s | CVD |
| `lpcvdRecipe` | 10 wafers | 20 s | CVD |
| `aldRecipe` | 1 | 10 s | ALD |

LPCVD recipes take and return 10 wafers; reactants scale with the batch, carrier gas and off-gas do not, which
is what makes LPCVD cheaper per wafer.

## Doping

Doped keys mix a diluted dopant gas into the reactants. The comment on each key gives the dopant-to-film
ratio and the resulting concentration. Because the diluted gases are 100 ppm, X L per 100 L of silane is
X ppm; with incorporation k ≈ 1 and N(Si) = 5×10²² cm⁻³
([Ioffe](https://www.ioffe.ru/SVA/NSM/Semicond/Si/basic.html)) that gives
0.2 ppm → 10¹⁶, 2 ppm → 10¹⁷, 200 ppm → 10¹⁹ cm⁻³. 1 L diluted B₂H₆ is 2 ppm B (two B per molecule).
See [dopant-precursors.md](dopant-precursors.md).

## Adding a material

1. Add a key with reactants, carrier, off-gas (`flammable_gas` for hydride/H₂ processes,
   `corrosive_gas` for halide or MOCVD exhaust), tier and a realistic deposition rate.
2. Keep the doping comment in the same form as its neighbours.
3. Pass `true` as the last argument for small substrates.
4. Run `tools/semiconductor_costs/chain_costs.py` to see what the change does to chain totals.
