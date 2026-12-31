// Clears Pyrotech's default recipes before any postInit script runs. removeAll() empties the whole registry,
// including recipes that scripts have already added, so it must run before scripts that add to these
// registries (mod/Pyrotech.groovy, PotassiumChain.groovy, ...), which postInit's alphabetical order can't guarantee.

mods.pyrotech.pit_kiln.removeAll()
mods.pyrotech.stone_kiln.removeAll()
mods.pyrotech.brick_kiln.removeAll()
mods.pyrotech.anvil.removeAll()
mods.pyrotech.barrel.removeAll()
mods.pyrotech.stone_oven.removeAll()
mods.pyrotech.brick_oven.removeAll()
