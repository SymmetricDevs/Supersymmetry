# Developer docs

Short notes on how a system works and what to watch when changing it. Recipes stay the source of truth;
these explain the parts that are not obvious from reading one script.

| Doc | Covers |
|---|---|
| [cvd-deposition.md](cvd-deposition.md) | The CVD/LPCVD/ALD recipe model in `Deposition.groovy` |
| [dopant-precursors.md](dopant-precursors.md) | Diluted dopant gases and the III-V precursor chains |
| [multijunction-photovoltaic.md](multijunction-photovoltaic.md) | InGaP/GaAs/Ge cell chain and its mask set |
| [monosilicon-photovoltaic.md](monosilicon-photovoltaic.md) | Screen-printed mono-Si cell and fire-through paste |
| [power-diodes.md](power-diodes.md) | Epitaxial mesa power diode and Schottky diode |
| [wafer-metaitem-ids.md](wafer-metaitem-ids.md) | How wafer item IDs are assigned and how not to shift them |
| [glass.md](glass.md) | Glass overhaul: blends, furnaces, fibres, silica sources |
| [minerals.md](minerals.md) | Mineral separation, flotation reagents, quartz sand |
| [potash.md](potash.md) | Potassium carbonate and chloride routes |

Tools: [`tools/wafer_textures`](../../tools/wafer_textures/README.md) (recipe dump, wafer textures),
[`tools/semiconductor_costs`](../../tools/semiconductor_costs/README.md) (chain cost report).
