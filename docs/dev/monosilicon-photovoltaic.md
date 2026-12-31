# Monosilicon photovoltaic cell

`groovy/postInit/components/electronics/SolarPanels.groovy`

A screen-printed p-type Si cell, the way most commercial cells are made.

| Steps | Process |
|---|---|
| 1–3 | Arsine implant (n emitter) and BF₃ implant (back surface field) into a p-type wafer, drive-in |
| 4 | Silicon nitride anti-reflective coating (LPCVD, 80 nm) |
| 5 | Screen-print silver **fire-through** paste onto the nitride |
| 6 | Sinter: the glass frit etches through the nitride and the silver contacts the emitter |
| 7–8 | Al-1%Si back contact sputtered (the Si stops spiking into the wafer) and sintered |
| — | Dice into one cell per wafer |

## Screen-printing pattern

`stencil.monosilicon_photovoltaic` + stainless mesh + acrylate resist in the UV light box →
`screen_printing.pattern.monosilicon_photovoltaic` (not consumed by the printer).

## Fire-through dielectric paste

Mixer: silver powder, tellurite glass frit, ethyl cellulose binder, ethylene bis(stearamide) thixotrope,
terpineol solvent.

| Ingredient | Chain |
|---|---|
| Tellurite glass | TeO₂/PbO/Bi₂O₃/B₂O₃ blend melted in a crucible in the resistance furnace, quenched in ultrapure water (`Glasses.groovy`) |
| Ethyl cellulose | Cellulose + chloroethane + NaOH in hot water, suspension neutralised and dried; the solvent waste is recovered (`CelluloseDerivatives`) |
| Terpineol | α-pinene → terpin hydrate → steam distillation → vacuum distillation (`Terpenoids`) |
| EBS | Stearic acid + ethylenediamine (`Amides`) |
