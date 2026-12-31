# Power and Schottky diodes

`groovy/postInit/components/electronics/discrete_devices/Diodes.groovy`

Both start from a shared drift wafer, `wafer.diode.drift.step_one`: a small heavily n-doped float-zone
substrate with 5 µm of LPCVD `lightly_n_doped_silicon` (~10¹⁶ cm⁻³). The thick, lightly doped layer
sets the breakdown voltage; the heavy substrate keeps series resistance low. Both use a mask set, because
each chain has more than one lithography step with different patterns.

## Epitaxial mesa power diode (4 dies per wafer)

| Steps | Process |
|---|---|
| 2 | BF₃ implant over the whole wafer: p+ anode |
| 3–6 | 100 nm Si₃N₄ hard mask, lithography, nitride wet etch, resist strip |
| 7 | 5.5 µm silicon etch through the epi layer: isolated mesas |
| 8 | 400 nm wet oxide grown on the mesa walls (the nitride protects the tops); also anneals the implant |
| 9 | Nitride stripped from the contact areas |
| 9–11 | Liftoff lithography, Ti/Ni/Ag anode, strip |
| 12–14 | Backgrind, Ti/Ni/Ag cathode, sinter, dice |

## Schottky diode (32 dies per wafer)

No p-n junction under the contact: the barrier is titanium on the n- epi layer.

| Steps | Process |
|---|---|
| 2–4 | Lithography, shallow BF₃ implant: p+ guard ring at the contact edge, strip |
| 5 | 400 nm passivation oxide, **grown** rather than deposited for a cleaner Si/SiO₂ interface |
| 6–8 | Lithography, 550 nm oxide etch (over-etch) to open the contact window, strip |
| 8–10 | Liftoff lithography, Ti/Ni/Ag anode (Ti forms the barrier), strip |
| 11–13 | Backgrind, Ti/Ni/Ag cathode, sinter, dice |
