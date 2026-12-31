# Multijunction photovoltaic cell

`groovy/postInit/components/electronics/SolarPanels.groovy`

A lattice-matched InGaP / GaAs / Ge triple-junction cell, n-on-p subcells, grown by MOCVD on a small
p-type Ge wafer (`wafer.germanium.p_doped`, Ga-doped Czochralski boule in `Wafers.groovy`).

## Stack (bottom to top)

| Steps | Layer | nm |
|---|---|---|
| 1 | Ge emitter seed (bottom cell junction forms against the window) | 300 |
| 2 | n+ InGaP window | 100 |
| 3–4 | GaAs tunnel junction, n++ / p++ | 20 / 20 |
| 5–7 | Middle cell: p+ InGaP BSF, p-GaAs base, n-GaAs emitter | 100 / 3000 / 150 |
| 8 | n+ InGaP window | 100 |
| 9–10 | Tunnel junction, n++ InGaP / p++ AlGaAs | 20 / 20 |
| 11–13 | Top cell: p+ AlInP BSF, p-InGaP base, n-InGaP emitter | 100 / 700 / 150 |
| 14 | n+ AlInP window | 30 |
| 15 | n++ GaAs cap (contact layer) | 350 |

## Front side, back side, dicing

* **Step 15:** liftoff lithography (mask set, pattern 1), AuGe/Ni/Au sputtered front grid, resist strip.
* **Step 17:** the GaAs cap is wet-etched away outside the grid.
* **Step 18:** liftoff lithography (mask set, pattern 2), e-beam evaporated TiO₂/SiO₂ anti-reflective
  coating, then a resist strip lifts the coating off the contacts.
* **Steps 20–22:** Ti/Pd/Ag back contact, sinter, dice into one cell per wafer.

The two lithography steps use different patterns, so the mask is `mask_set.multijunction_photovoltaic`:
two masks made in the e-beam mask-set loop in `chemistry/electronic_chemicals/Photomasks.groovy`
(entry `['multijunction_photovoltaic', 2, 11]`).

## Registration

The 22 steps are registered by hand in `RegisterMetaItems.groovy` so they fit the slots of the older
older chain (22 steps and 5 resist variants in the old 27 slots), with `step_eighteen.deposited`
appended at the end of the wafer list. See
[wafer-metaitem-ids.md](wafer-metaitem-ids.md) before changing the step count.
