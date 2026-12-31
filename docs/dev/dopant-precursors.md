# Dopant and III-V precursors

## Diluted dopant gases — `electronic_chemicals/Dopants.groovy`

Dopants are used at ppm levels, so each is pre-diluted in hydrogen in a cleanroom mixer and CVD recipes
use the diluted fluid. Dilutions:

| Fluid | Ratio | Made in |
|---|---|---|
| `diluted_phosphine` | PH₃ : H₂ = 1 : 9 999 | Mixer |
| `diluted_diborane` | B₂H₆ : H₂ = 1 : 9 999 | Mixer |
| `diluted_silane` | SiH₄ : H₂ = 1 : 999 | Mixer (Si donor for III-V) |
| `diluted_diethylzinc` | DEZn : H₂ = 1 : 9 999 | BCR (p-type for III-V) |
| `diluted_diethyltelluride` | DETe : H₂ = 1 : 99 | BCR (n++ for III-V) |
| `diluted_carbon_tetrabromide` | CBr₄ : H₂ = 1 : 9 | BCR (p++ carbon for III-V) |
| `diluted_bismethylcyclopentadienyl_beryllium` | Be(MeCp)₂ : H₂ = 1 : 999 | Tube furnace (vaporised) |

The materials are in `ThirdDegreeMaterials.groovy` (IDs 24271–24277, with the two Be(MeCp)₂ intermediates).

## Precursor chains

| Precursor | Route | File |
|---|---|---|
| Trimethylgallium, trimethylindium | Trimethylaluminium + GaCl₃ / InCl₃ in toluene under argon, then vacuum distillation | `GalliumChain`, `IndiumChain` |
| Diethylzinc | ZnCl₂ + triethylaluminium under argon, vacuum distillation | `ZincChain` |
| Diethyltelluride | High-purity Te + NaBH₄ + bromoethane | `TelluriumChain` |
| Bromoethane | Ethanol + HBr in a CSTR | `Halocarbons` |
| Be(MeCp)₂ | Na + methylcyclopentadiene in ether, + purified BeCl₂, vacuum distillation | `BerylliumChain` |
| Gold-germanium | Gold + germanium in the induction furnace (Au₁₁Ge₄, near eutectic) | `MiscAlloys` |

Au-Ge is also a sputtering target (`target.gold_germanium`) for n-contacts on GaAs.
