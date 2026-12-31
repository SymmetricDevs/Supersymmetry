# Glass

`groovy/postInit/materials/ceramics/Glasses.groovy`

Glass is melted from a mixed **blend** dust instead of being smelted from sand. Blends take any
`dustSilicaSource` (quartzite, quartz sand, nether and certus quartz; `prePostInit/OreDict.groovy`), and
each blend has a second mixer recipe that also takes cullet (glass dust).

| Glass | Blend | Melting | Product |
|---|---|---|---|
| Potash-lime | silica, K₂CO₃, limestone | primitive smelter, charcoal fuel | glass blocks (early game) |
| Soda-lime | silica, soda ash, limestone, dolomite, feldspar | primitive smelter, or ERF with O₂ + natural gas → `soda_lime_glass` | glass blocks (solidifier); tempered glass (quencher with HP air) |
| E-glass | silica, limestone, alumina, B₂O₃, MgO | ERF with O₂ + natural gas | glass fibres via Pt / Pt-Rh bushings in the extruder |
| S-glass | silica, alumina, MgO | ERF with O₂ + natural gas | S-glass fibres |
| Tellurite | TeO₂, PbO, Bi₂O₃, B₂O₃ | resistance furnace, crucible; quenched | frit for solar paste |
| Quartz glass (AE2) | — | reaction furnace: SiCl₄ flame hydrolysis | |
| Vibrant glass (AE2) | silica + ZnS:Cu, or SrO + alumina | ERF | |

Stainless bushings are also made but no recipe uses them yet. Slag glass and laminated glass
(PVB + polycarbonate) live here too. The vanilla sand → quartz sand macerator and crafting recipes are
removed. The soda-lime ERF recipe carries a fixme to move it to a combustion-fired furnace.

## Dust convention

The file header sets the rule for glass blends: one dust is about one mole of non-oxygen atoms
(Si, Al, B, K, Na, Ca, Mg, Pb, Bi, Te). Minerals elsewhere count 1 dust = 1 mol, while chemical compounds
follow the atom-count rule in `CONTRIBUTING.md`, so 1 quartzite gives 3 SiO₂ dust.
