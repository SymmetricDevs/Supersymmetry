# Developer docs

Short notes on how a system works and what to watch when changing it. Recipes stay the source of truth;
these explain the parts that are not obvious from reading one script.

## Semiconductors

| Doc | Covers |
|---|---|
| [cvd-deposition.md](semiconductors/cvd-deposition.md) | The CVD/LPCVD/ALD recipe model in `Deposition.groovy` |
| [dopant-precursors.md](semiconductors/dopant-precursors.md) | Diluted dopant gases and the III-V precursor chains |
| [wafer-metaitem-ids.md](semiconductors/wafer-metaitem-ids.md) | How wafer item IDs are assigned and how not to shift them |
| [multijunction-photovoltaic.md](semiconductors/multijunction-photovoltaic.md) | InGaP/GaAs/Ge cell chain and its mask set |
| [monosilicon-photovoltaic.md](semiconductors/monosilicon-photovoltaic.md) | Screen-printed mono-Si cell and fire-through paste |
| [power-diodes.md](semiconductors/power-diodes.md) | Epitaxial mesa power diode and Schottky diode |

## Materials

| Doc | Covers |
|---|---|
| [glass.md](materials/glass.md) | Glass overhaul: blends, furnaces, fibres, silica sources |
| [minerals.md](materials/minerals.md) | Mineral separation, flotation reagents, quartz sand |
| [potassium.md](materials/potassium.md) | Potassium carbonate and chloride routes |

## Tools

| Tool | Covers |
|---|---|
| [`tools/wafer_textures`](../../tools/wafer_textures/README.md) | Recipe dump harness and procedural wafer textures |
| [`tools/semiconductor_costs`](../../tools/semiconductor_costs/README.md) | Per-chain input, time and EU report |

New docs go in the folder for their area; add a row here when you add one.
