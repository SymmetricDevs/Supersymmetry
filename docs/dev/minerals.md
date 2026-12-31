# Minerals

`groovy/postInit/materials/ceramics/Minerals.groovy`

| Route | Process |
|---|---|
| Heavy mineral sands | 10 soul sand centrifuged with water → quartzite, feldspar and heavy-mineral tailings; magnetic and electrostatic separation of the tailings into magnetite, ilmenite, rutile, zircon and a zircon-monazite concentrate ([source](https://www.sciencedirect.com/science/article/pii/S0375674225000378)) |
| Quartz sand | Biomes O' Plenty white sandstone → white sand → quartz sand (macerator) |
| Sifting | Tailings sifted at about 50 % yield, with small chances of rarer minerals and gems |
| Flotation | Granite (or granite tailings) and pegmatite tailings slurried in distilled water, floated twice: mica first, then quartz from feldspar. Clarifiers dewater each slurry to dust |
| Dolomite | Quarry in the Beneath (`gameplay/QuarryMachine.groovy`) |

## Flotation reagents — `organic_chemistry/Extractants.groovy`

Fatty amine acetates are cationic collectors. Both are made through the nitrile:

* lauric acid + NH₃ over silica-alumina → lauronitrile → H₂ over supported nickel → dodecylamine
  (also from n-dodecanol + NH₃ over nickel) → + acetic acid → dodecylamine acetate dust
* coconut fatty acids the same way → coconitrile → cocoamine → cocoamine acetate dust

Collectors, MIBC frother, sodium silicate and soda ash depressants and the HF activator are not consumed.
