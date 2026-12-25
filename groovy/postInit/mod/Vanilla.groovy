import static prePostInit.Recipemaps.*
import classes.*
import static gregtech.api.GTValues.*
import postInit.utils.RecyclingHelper

mods.jei.category.hideCategory('minecraft.brewing')
mods.jei.category.hideCategory('minecraft.anvil')

mods.jei.ingredient.yeet(
        item('minecraft:iron_sword'),
        item('minecraft:iron_shovel'),
        item('minecraft:iron_pickaxe'),
        item('minecraft:iron_axe'),
        item('minecraft:iron_hoe'),
        item('minecraft:wooden_sword'),
        item('minecraft:wooden_shovel'),
        item('minecraft:wooden_pickaxe'),
        item('minecraft:wooden_axe'),
        item('minecraft:wooden_hoe'),
        item('minecraft:stone_sword'),
        item('minecraft:stone_shovel'),
        item('minecraft:stone_pickaxe'),
        item('minecraft:stone_axe'),
        item('minecraft:stone_hoe'),
        item('minecraft:diamond_sword'),
        item('minecraft:diamond_shovel'),
        item('minecraft:diamond_pickaxe'),
        item('minecraft:diamond_axe'),
        item('minecraft:diamond_hoe'),
        item('minecraft:golden_sword'),
        item('minecraft:golden_shovel'),
        item('minecraft:golden_pickaxe'),
        item('minecraft:golden_axe'),
        item('minecraft:golden_hoe'),
)

def name_removals = [
    'minecraft:dispenser',
    'gregtech:piston_bronze',
    'gregtech:piston_steel',
    'gregtech:piston_aluminium',
    'gregtech:piston_titanium',
    'quark:hopper',
    'minecraft:fermented_spider_eye',
    'minecraft:speckled_melon',
    'minecraft:magma_cream',
    'minecraft:brewing_stand',
    'minecraft:golden_carrot',
    'minecraft:white_bed',
    'minecraft:orange_bed',
    'minecraft:magenta_bed',
    'minecraft:light_blue_bed',
    'minecraft:yellow_bed',
    'minecraft:lime_bed',
    'minecraft:pink_bed',
    'minecraft:gray_bed',
    'minecraft:light_gray_bed',
    'minecraft:cyan_bed',
    'minecraft:purple_bed',
    'minecraft:blue_bed',
    'minecraft:brown_bed',
    'minecraft:green_bed',
    'minecraft:red_bed',
    'minecraft:black_bed',
    'minecraft:enchanting_table',
    'minecraft:ender_chest',
    'minecraft:end_rod',
    'minecraft:end_crystal',
    'quark:glass',
    'quark:stained_glass',
    'quark:stained_glass_1',
    'quark:stained_glass_2',
    'quark:stained_glass_3',
    'quark:stained_glass_4',
    'quark:stained_glass_5',
    'quark:stained_glass_6',
    'quark:stained_glass_7',
    'quark:stained_glass_8',
    'quark:stained_glass_9',
    'quark:stained_glass_10',
    'quark:stained_glass_11',
    'quark:stained_glass_12',
    'quark:stained_glass_13',
    'quark:stained_glass_14',
    'quark:stained_glass_15',
    'rsgauges:misc/switchlinkperl_to_enderpearl',
    'minecraft:ender_eye',
    'minecraft:fire_charge',
    'minecraft:writable_book',
    'minecraft:bread',
    'agricraft:combine_nugget_diamond',
    'agricraft:combine_nugget_emerald',
    'agricraft:combine_nugget_quartz',
    'minecraft:purple_shulker_box',
    'quark:purple_shulker_box',
    'agricraft:combine_nugget_iron',
    'chisel:uncraft_blockiron',
    'chisel:diamond',
    'chisel:uncraft_blockgold',
    'appliedenergistics2:decorative/quartz_block_pure',
    'endercore:shapeless_paper',
    'gregtech:paper_dust',
    'gregtech:sugar',
    'minecraft:bone_meal_from_bone',
    'minecraft:diorite',
    'minecraft:granite',
    'minecraft:andesite',
    'minecraft:minecart',
    'quark:trapdoor',
    'minecraft:golden_apple',
    'chisel:redstone',
    'chisel:emerald',
    'chisel:coal',
    'chisel:charcoal',
    'quark:charcoal_block',
    'minecraft:bow',
    'minecraft:polished_granite',
    'minecraft:polished_diorite',
    'minecraft:polished_andesite'
]

for (name in name_removals) {
    crafting.remove(name)
}

def pressurePlateOreMap = [
        'minecraft:stone_pressure_plate':'stone',
        'minecraft:light_weighted_pressure_plate':'plateGold',
        'minecraft:heavy_weighted_pressure_plate':'plateIron',
        'quark:obsidian_pressure_plate':'obsidian'
    ]

def pressurePlateItemMap = [
    'minecraft:wooden_pressure_plate':'minecraft:planks:0',
    'quark:spruce_pressure_plate':'minecraft:planks:1',
    'quark:birch_pressure_plate':'minecraft:planks:2',
    'quark:jungle_pressure_plate':'minecraft:planks:3',
    'quark:acacia_pressure_plate':'minecraft:planks:4',
    'quark:dark_oak_pressure_plate':'minecraft:planks:5'
    ]

def buttonOreMap = [
        'minecraft:stone_button':'stone',
        'quark:iron_button':'plateIron',
        'quark:gold_button':'plateGold'
    ]

def buttonItemMap = [
    'minecraft:wooden_button':'minecraft:planks:0',
    'quark:spruce_button':'minecraft:planks:1',
    'quark:birch_button':'minecraft:planks:2',
    'quark:jungle_button':'minecraft:planks:3',
    'quark:acacia_button':'minecraft:planks:4',
    'quark:dark_oak_button':'minecraft:planks:5'
]

for (entry in pressurePlateItemMap) {
    crafting.replaceShaped(entry.key, item(entry.key), [
        [item(entry.value), item(entry.value), null],
        [ore('springSteel'), ore('springSteel'), null],
        [ore('dustRedstone'), ore('dustRedstone'), null]
    ])
}

for (entry in pressurePlateOreMap) {
    crafting.replaceShaped(entry.key, item(entry.key), [
        [ore(entry.value), ore(entry.value), null],
        [ore('springSteel'), ore('springSteel'), null],
        [ore('dustRedstone'), ore('dustRedstone'), null]
    ])
}

for (entry in buttonOreMap) {
    crafting.replaceShaped(entry.key, item(entry.key), [
        [ore(entry.value), null, null],
        [ore('springSmallSteel'), null, null],
        [ore('dustRedstone'), null, null]
    ])
}

for (entry in buttonItemMap) {
    crafting.replaceShaped(entry.key, item(entry.key), [
        [item(entry.value), null, null],
        [ore('springSmallSteel'), null, null],
        [ore('dustRedstone'), null, null]
    ])
}

crafting.replaceShaped('minecraft:dispenser', item('minecraft:dispenser'), [
    [ore('cobblestone'), ore('gearIron'), ore('cobblestone')],
    [ore('string'), ore('springSteel'), metaitem('electric.motor.lv')],
    [ore('cobblestone'), ore('wireFineTin'), ore('cobblestone')]
])

crafting.replaceShaped('minecraft:noteblock', item('minecraft:noteblock'), [
    [ore('plankWood'), ore('leather'), ore('plankWood')],
    [ore('wireFineTin'), ore('stickIronMagnetic'), ore('wireFineTin')],
    [ore('plankWood'), ore('leather'), ore('plankWood')]
])

crafting.replaceShaped('minecraft:piston', item('minecraft:piston'),  [
    [ore('plankWood'), ore('plankWood'), ore('plankWood')],
    [ore('cobblestone'), metaitem('electric.piston.lv'), ore('cobblestone')],
    [ore('cobblestone'), ore('wireFineTin'), ore('cobblestone')]
])

RecyclingHelper.replaceShaped('minecraft:tripwire_hook', item('minecraft:tripwire_hook'), [
    [null, ore('ringIron'), null],
    [ore('springSmallIron'), ore('stickWood'), null],
    [ore('dustRedstone'), ore('cobblestone'), null]
])

// Tripwire Hook * 1
mods.gregtech.assembler.removeByInput(4, [item('biomesoplenty:bamboo') * 2 * 2, metaitem('ringIron') * 2], null)
// Tripwire Hook * 1
mods.gregtech.assembler.removeByInput(4, [item('biomesoplenty:bamboo') * 2 * 2, metaitem('ringWroughtIron') * 2], null)

ASSEMBLER.recipeBuilder()
    .inputs(ore('ringIron'))
    .inputs(ore('springSmallIron'))
    .inputs(ore('stickWood'))
    .inputs(ore('dustRedstone'))
    .inputs(ore('cobblestone'))
    .outputs(item('minecraft:tripwire_hook'))
    .duration(100)
    .EUt(4)
    .buildAndRegister()

crafting.replaceShaped('minecraft:lever', item('minecraft:lever'), [
        [null, ore('stickWood'), ore('craftingToolHardHammer')],
        [ore('ringIron'), ore('cobblestone'), ore('screwIron')],
        [null, ore('dustRedstone'), ore('craftingToolScrewdriver')]
])

ASSEMBLER.recipeBuilder()
        .inputs(ore('stickWood'))
        .inputs(ore('ringIron'))
        .inputs(ore('cobblestone'))
        .inputs(ore('screwIron'))
        .inputs(ore('dustRedstone'))
        .outputs(item('minecraft:lever'))
        .duration(100)
        .EUt(4)
        .buildAndRegister()

RecyclingHelper.removeRecyclingRecipes(item('minecraft:trapped_chest'))
RecyclingHelper.handleRecycling(item('minecraft:trapped_chest'), [item('minecraft:chest'), ore('ringIron'), ore('springSmallIron'), ore('stickWood'), ore('dustRedstone'), ore('cobblestone')])

crafting.replaceShaped('quark:iron_rod', item('quark:iron_rod'), [
    [null, ore('stickIron'), null],
    [null, ore('stickIron'), null],
    [null, ore('stickIron'), null]
])

crafting.replaceShaped('minecraft:redstone_lamp', item('minecraft:redstone_lamp') * 4, [
    [null, ore('plateRedstone'), null],
    [ore('plateRedstone'), ore('gtLight'), ore('plateRedstone')],
    [null, ore('plateRedstone'), null]
])

crafting.replaceShaped('minecraft:dropper', item('minecraft:dropper'), [
    [ore('cobblestone'), ore('cobblestone'), ore('cobblestone')],
    [ore('cobblestone'), metaitem('electric.piston.lv'), null],
    [ore('cobblestone'), ore('wireFineTin'), ore('cobblestone')]
])

crafting.replaceShaped('minecraft:repeater', item('minecraft:repeater'), [
    [item('minecraft:redstone_torch'), ore('wireFineTin'), item('minecraft:redstone_torch')],
    [ore('plateStone'), ore('plateStone'), ore('plateStone')]
])

crafting.replaceShaped('minecraft:comparator', item('minecraft:comparator'), [
    [null, item('minecraft:redstone_torch'), null],
    [item('minecraft:redstone_torch'), ore('wireFineTin'), item('minecraft:redstone_torch')],
    [ore('plateStone'), ore('plateNetherQuartz'), ore('plateStone')]
])

crafting.replaceShaped('appliedenergistics2:misc/vanilla_comparator', item('minecraft:comparator'), [
    [null, item('minecraft:redstone_torch'), null],
    [item('minecraft:redstone_torch'), ore('wireFineTin'), item('minecraft:redstone_torch')],
    [ore('plateStone'), ore('plateCertusQuartz'), ore('plateStone')]
])

crafting.replaceShaped('gregtech:comparator_quartzite', item('minecraft:comparator'), [
    [null, item('minecraft:redstone_torch'), null],
    [item('minecraft:redstone_torch'), ore('wireFineTin'), item('minecraft:redstone_torch')],
    [ore('plateStone'), ore('plateQuartzite'), ore('plateStone')]
])

crafting.replaceShaped('minecraft:daylight_detector', item('minecraft:daylight_detector'), [
    [ore('plateNetherQuartz'), ore('plateNetherQuartz'), ore('plateNetherQuartz')],
    [ore('wireFineTin'), ore('wireFineTin'), ore('wireFineTin')],
    [ore('plankWood'), ore('plankWood'), ore('plankWood')]
])

crafting.replaceShaped('appliedenergistics2:misc/vanilla_daylight_detector', item('minecraft:daylight_detector'), [
    [ore('plateCertusQuartz'), ore('plateCertusQuartz'), ore('plateCertusQuartz')],
    [ore('wireFineTin'), ore('wireFineTin'), ore('wireFineTin')],
    [ore('plankWood'), ore('plankWood'), ore('plankWood')]
])

crafting.replaceShaped('gregtech:daylight_detector_quartzite', item('minecraft:daylight_detector'), [
    [ore('plateQuartzite'), ore('plateQuartzite'), ore('plateQuartzite')],
    [ore('wireFineTin'), ore('wireFineTin'), ore('wireFineTin')],
    [ore('plankWood'), ore('plankWood'), ore('plankWood')]
])

crafting.replaceShaped('minecraft:observer', item('minecraft:observer'), [
    [ore('cobblestone'), ore('cobblestone'), ore('cobblestone')],
    [ore('wireFineTin'), ore('wireFineTin'), ore('plateNetherQuartz')],
    [ore('cobblestone'), ore('cobblestone'), ore('cobblestone')]
])

crafting.replaceShaped('minecraft:golden_rail', item('minecraft:golden_rail') * 6, [
    [ore('stickBrass'), ore('stickSteelMagnetic'), ore('stickBrass')],
    [ore('stickBrass'), ore('stickWood'), ore('stickBrass')],
    [ore('stickBrass'), ore('wireFineTin'), ore('stickBrass')]
])

crafting.replaceShaped('minecraft:detector_rail', item('minecraft:detector_rail') * 6, [
    [ore('stickSteel'), null, ore('stickSteel')],
    [ore('stickSteel'), item('minecraft:stone_pressure_plate'), ore('stickSteel')],
    [ore('stickSteel'), null, ore('stickSteel')]
])

crafting.replaceShaped('minecraft:rail', item('minecraft:rail') * 16, [
    [ore('stickSteel'), null, ore('stickSteel')],
    [ore('stickSteel'), ore('stickWood'), ore('stickSteel')],
    [ore('stickSteel'), null, ore('stickSteel')]
])

crafting.replaceShaped('minecraft:activator_rail', item('minecraft:activator_rail') * 6, [
    [ore('stickSteel'), ore('stickWood'), ore('stickSteel')],
    [ore('stickSteel'), item('minecraft:redstone_torch'), ore('stickSteel')],
    [ore('stickSteel'), ore('stickWood'), ore('stickSteel')]
])

crafting.replaceShaped('minecraft:torchLig', item('minecraft:torch') * 2, [
    [metaitem('gemLignite')],
    [ore('stickWood')]
])

crafting.replaceShaped('minecraft:torchLigDust', item('minecraft:torch') * 2, [
    [metaitem('dustLignite')],
    [ore('stickWood')]
])

crafting.replaceShaped('minecraft:torchAnth', item('minecraft:torch') * 8, [
    [metaitem('gemAnthracite')],
    [ore('stickWood')]
])

crafting.replaceShaped('minecraft:torchAnthDust', item('minecraft:torch') * 8, [
    [metaitem('dustAnthracite')],
    [ore('stickWood')]
])

crafting.addShaped('minecraft:torchCarbonDust', item('minecraft:torch') * 8, [
    [metaitem('dustCarbon')],
    [ore('stickWood')]
])

crafting.addShaped('gregtech:chad_from_wood', metaitem('dustPaper') * 4, [
        [ore('dustWood'), ore('dustWood'), ore('dustWood')],
        [ore('dustWood'), ore('dustWood'), ore('dustWood')],
        [null, fluid('water') * 1000, null]
])

crafting.addShaped('gregtech:washing_rotten_flesh', metaitem('washed_rotten_flesh') * 8, [
        [item('minecraft:rotten_flesh'), item('minecraft:rotten_flesh'), item('minecraft:rotten_flesh')],
        [item('minecraft:rotten_flesh'), item('minecraft:rotten_flesh'), item('minecraft:rotten_flesh')],
        [item('minecraft:rotten_flesh'), fluid('water') * 1000, item('minecraft:rotten_flesh')]
])

crafting.addShaped('gregtech:curing_rotten_flesh', item('minecraft:leather') * 6, [
        [metaitem('washed_rotten_flesh'), metaitem('washed_rotten_flesh'), metaitem('washed_rotten_flesh')],
        [metaitem('washed_rotten_flesh'), metaitem('washed_rotten_flesh'), metaitem('washed_rotten_flesh')],
        [metaitem('washed_rotten_flesh'), fluid('creosote') * 1000, metaitem('washed_rotten_flesh')]
])

/*
crafting.replaceShaped('minecraft:compass', item('minecraft:compass'), [
    [null, ore('plateIron'), null],
    [ore('plateIron'), ore('stickIronMagnetic'), ore('plateIron')],
    [null, ore('plateIron'), null]
])
*/

crafting.addShapeless(item("minecraft:writable_book"), [
        item("minecraft:book"), item("minecraft:feather"), metaitem("ink_bottle"), metaitem("ink_bottle"), metaitem("ink_bottle")
])

//GT Machines recipes
//Assembler

// Bow * 1
mods.gregtech.assembler.removeByInput(4, [item('minecraft:string') * 3 * 3, item('minecraft:stick') * 3 * 3], null)

// Redstone Repeater * 1
mods.gregtech.assembler.removeByInput(10, [item('minecraft:redstone_torch') * 2, item('minecraft:redstone')], [fluid('concrete') * 144])
mods.gregtech.assembler.recipeBuilder()
    .inputs(ore('wireFineTin'))
    .inputs(ore('plateStone'))
    .inputs(item('minecraft:redstone_torch') * 2)
    .outputs(item('minecraft:repeater'))
    .duration(20)
    .EUt(16)
    .buildAndRegister()

// Redstone Repeater * 4
mods.gregtech.assembler.recipeBuilder()
    .circuitMeta(4)
    .inputs(ore('plateMica'))
    .inputs(ore('wireFineRedAlloy') * 4)
    .inputs(item('minecraft:redstone_torch') * 4)
    .outputs(item('minecraft:repeater') * 4)
    .duration(60)
    .EUt(16)
    .buildAndRegister()

// Redstone Lamp * 1
mods.gregtech.assembler.removeByInput(1, [item('minecraft:redstone') * 4 * 4, item('minecraft:glowstone_dust') * 4 * 4], null)

mods.gregtech.assembler.recipeBuilder()
    .circuitMeta(1)
    .inputs(ore('dustRedstone') * 4)
    .inputs(ore('gtLight') * 1)
    .outputs(item('minecraft:redstone_lamp') * 4)
    .duration(20)
    .EUt(16)
    .buildAndRegister()

// Redstone Lamp recycling
RecyclingHelper.removeRecyclingRecipes(item('minecraft:redstone_lamp'))

mods.gregtech.macerator.recipeBuilder()
    .inputs(item('minecraft:redstone_lamp'))
    .outputs(item('minecraft:redstone'))
    .outputs(ore('dustTinyAsh').first() * 2)
    .duration(100)
    .EUt(2)
    .buildAndRegister()

mods.gregtech.arc_furnace.recipeBuilder()
    .inputs(item('minecraft:redstone_lamp'))
    .outputs(item('minecraft:redstone'))
    .outputs(ore('dustTinyAsh').first() * 2)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

// Piston Removals
// Piston * 1
mods.gregtech.assembler.removeByInput(16, [metaitem('plateBronze'), item('minecraft:planks') * 3, item('minecraft:cobblestone') * 4, item('minecraft:redstone')], null)
// Piston * 1
mods.gregtech.assembler.removeByInput(16, [metaitem('plateIron'), item('minecraft:planks') * 3, item('minecraft:cobblestone') * 4, item('minecraft:redstone')], null)
// Piston * 2
mods.gregtech.assembler.removeByInput(16, [metaitem('plateSteel'), item('minecraft:planks') * 3, item('minecraft:cobblestone') * 4, item('minecraft:redstone')], null)
// Piston * 4
mods.gregtech.assembler.removeByInput(16, [metaitem('plateAluminium'), item('minecraft:planks') * 3, item('minecraft:cobblestone') * 4, item('minecraft:redstone')], null)
// Piston * 8
mods.gregtech.assembler.removeByInput(16, [metaitem('plateTitanium'), item('minecraft:planks') * 3, item('minecraft:cobblestone') * 4, item('minecraft:redstone')], null)
// Powered Rail * 12
mods.gregtech.assembler.removeByInput(30, [metaitem('stickGold') * 12, item('minecraft:stick'), item('minecraft:redstone'), metaitem('circuit.integrated').withNbt(["Configuration": 2])], null)
// Gold Nugget * 4
mods.gregtech.arc_furnace.removeByInput(30, [item('minecraft:golden_rail')], [fluid('oxygen') * 87])

mods.gregtech.assembler.recipeBuilder()
    .circuitMeta(2)
    .inputs(ore('stickBrass') * 12)
    .inputs(ore('stickWood'))
    .inputs(ore('wireFineTin'))
    .outputs(item('minecraft:golden_rail') * 12)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

mods.gregtech.arc_furnace.recipeBuilder()
    .inputs(item('minecraft:golden_rail') * 12)
    .fluidInputs(fluid('oxygen') * 87)
    .outputs(metaitem('ingotBrass') * 6)
    .outputs(metaitem('nuggetRedAlloy'))
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

mods.gregtech.assembler.recipeBuilder()
    .circuitMeta(10)
    .inputs(ore('cobblestone') * 4)
    .inputs(ore('plankWood') * 3)
    .inputs(ore('wireFineTin'))
    .inputs(metaitem('electric.piston.lv'))
    .outputs(item('minecraft:piston'))
    .duration(20)
    .EUt(16)
    .buildAndRegister()

// Dispenser * 1
mods.gregtech.assembler.removeByInput(30, [metaitem('circuit.integrated').withNbt(['Configuration': 1]), item('minecraft:cobblestone') * 7 * 7, item('minecraft:bow'), item('minecraft:redstone')], null)
mods.gregtech.assembler.recipeBuilder()
    .circuitMeta(11)
    .inputs(ore('cobblestone'))
    .inputs(ore('springSteel'))
    .inputs(ore('string'))
    .inputs(ore('wireFineTin'))
    .inputs(metaitem('electric.motor.lv'))
    .outputs(item('minecraft:dispenser'))
    .duration(20)
    .EUt(16)
    .buildAndRegister()

// Dropper * 1
mods.gregtech.assembler.removeByInput(30, [metaitem('circuit.integrated').withNbt(['Configuration': 2]), item('minecraft:cobblestone') * 7 * 7, item('minecraft:redstone')], null)
mods.gregtech.assembler.recipeBuilder()
    .circuitMeta(12)
    .inputs(ore('cobblestone'))
    .inputs(ore('wireFineTin'))
    .inputs(metaitem('electric.piston.lv'))
    .outputs(item('minecraft:dropper'))
    .duration(20)
    .EUt(16)
    .buildAndRegister()

// Enchantment Table * 1
mods.gregtech.assembler.removeByInput(7, [item('minecraft:obsidian') * 4, item('minecraft:diamond') * 2, item('minecraft:book')], null)
// Ender Chest * 1
mods.gregtech.assembler.removeByInput(4, [item('minecraft:obsidian') * 8, item('minecraft:ender_eye')], null)
// End Rod * 4
mods.gregtech.assembler.removeByInput(4, [item('minecraft:chorus_fruit_popped'), item('minecraft:blaze_rod')], null)
// End Crystal * 1
mods.gregtech.assembler.removeByInput(16, [item('minecraft:ghast_tear'), item('minecraft:ender_eye')], [fluid('glass') * 1008])
// Purple Shulker Box * 1
mods.gregtech.assembler.removeByInput(7, [item('minecraft:chest'), item('minecraft:shulker_shell') * 2], null)
// Powered Rail * 12
//mods.gregtech.assembler.removeByInput(30, [metaitem('stickGold') * 12, item('minecraft:stick'), item('minecraft:redstone'), circuit(2)], null)
// Powered Rail * 12
//mods.gregtech.assembler.removeByInput(30, [metaitem('stickGold') * 12, item('biomesoplenty:bamboo'), item('minecraft:redstone'), metaitem('circuit.integrated').withNbt(["Configuration": 2])], null)
// Detector Rail * 12
//mods.gregtech.assembler.removeByInput(30, [metaitem('stickIron') * 12, item('minecraft:stick'), item('minecraft:redstone'), circuit(4)], null)
// Rail * 32
//mods.gregtech.assembler.removeByInput(30, [metaitem('stickIron') * 12, item('minecraft:stick'), circuit(1)], null)
mods.gregtech.assembler.recipeBuilder()
    .inputs(ore('stickWood'))
    .fluidInputs(fluid('steel') * 144)
    .outputs(item('minecraft:rail') * 16)
    .duration(20)
    .EUt(10)
    .buildAndRegister()
// Activator Rail * 12
//mods.gregtech.assembler.removeByInput(30, [metaitem('stickIron') * 12, item('minecraft:stick') * 2, item('minecraft:redstone_torch'), circuit(4)], null)

// Book and Quill * 1
mods.gregtech.assembler.recipeBuilder()
    .inputs(item("minecraft:book"))
    .inputs(item("minecraft:feather"))
    .inputs(metaitem("ink_bottle") * 3)
    .outputs(item("minecraft:writable_book"))
    .duration(10)
    .EUt(VA[ULV])
    .buildAndRegister()

mods.gregtech.assembler.recipeBuilder()
    .inputs(item("minecraft:book"))
    .inputs(item("minecraft:feather"))
    .inputs(item("minecraft:glass_bottle") * 3)
    .fluidInputs(fluid("ink") * 150)
    .outputs(item("minecraft:writable_book"))
    .duration(20)
    .EUt(VA[ULV])
    .buildAndRegister()

mods.gregtech.assembler.recipeBuilder()
    .inputs(item("minecraft:book"))
    .inputs(item("minecraft:feather"))
    .inputs(item("minecraft:glass_bottle") * 3)
    .fluidInputs(fluid("dye_black") * 150)
    .outputs(item("minecraft:writable_book"))
    .duration(20)
    .EUt(VA[ULV])
    .buildAndRegister()

//Autoclave

mods.gregtech.autoclave.recipeBuilder()
        .inputs(ore('dustWood'))
        .fluidInputs(fluid('distilled_water') * 100)
        .outputs(metaitem('dustPaper'))
        .duration(200)
        .EUt(4)
        .buildAndRegister()

mods.gregtech.autoclave.recipeBuilder()
        .inputs(ore('dustWood'))
        .fluidInputs(fluid('water') * 100)
        .outputs(metaitem('dustPaper'))
        .duration(200)
        .EUt(4)
        .buildAndRegister()

//Centrifuge
// Blaze Powder * 1
mods.gregtech.centrifuge.removeByInput(5, [item('minecraft:magma_cream')], null)

mods.gregtech.centrifuge.recipeBuilder()
        .inputs(metaitem('sugar_cane_dust') * 1)
        .fluidInputs(fluid('water') * 250)
        .outputs(metaitem('dustWood') * 1)
        .fluidOutputs(fluid('sugary_water') * 250)
        .duration(100)
        .EUt(VA[ULV])
        .buildAndRegister()

//Chemical bath
// Eye of Ender * 1
mods.gregtech.chemical_bath.removeByInput(480, [item('minecraft:ender_pearl')], [fluid('blaze') * 144])

//Easy paper recipes (Paper can be made from sugar cane via Bagasse)
// Paper * 1
mods.gregtech.chemical_bath.removeByInput(7, [item('minecraft:reeds')], [fluid('water') * 100])
// Paper * 1
mods.gregtech.chemical_bath.removeByInput(7, [item('minecraft:reeds')], [fluid('distilled_water') * 100])
// Paper * 1
mods.gregtech.chemical_bath.removeByInput(4, [metaitem('dustWood')], [fluid('water') * 100])
// Paper * 1
mods.gregtech.chemical_bath.removeByInput(4, [metaitem('dustWood')], [fluid('distilled_water') * 100])

mods.gregtech.chemical_bath.recipeBuilder()
        .inputs(item('minecraft:rotten_flesh'))
        .fluidInputs(fluid('water') * 100)
        .outputs(metaitem('washed_rotten_flesh'))
        .duration(200)
        .EUt(4)
        .buildAndRegister()

mods.gregtech.chemical_bath.recipeBuilder()
        .inputs(item('minecraft:rotten_flesh'))
        .fluidInputs(fluid('distilled_water') * 100)
        .outputs(metaitem('washed_rotten_flesh'))
        .duration(200)
        .EUt(4)
        .buildAndRegister()

mods.gregtech.chemical_bath.recipeBuilder()
        .inputs(metaitem('washed_rotten_flesh'))
        .fluidInputs(fluid('creosote') * 50)
        .outputs(item('minecraft:leather'))
        .duration(200)
        .EUt(4)
        .buildAndRegister()

//Crystallizer

CRYSTALLIZER.recipeBuilder()
        .fluidInputs(fluid('clarified_sugary_water') * 1000)
        .outputs(item('minecraft:sugar') * 6)
        .fluidOutputs(fluid('water') * 1000)
        .duration(200)
        .EUt(VA[ULV])
        .buildAndRegister()

CRYSTALLIZER.recipeBuilder()
        .fluidInputs(fluid('sugary_water') * 1000)
        .outputs(item('minecraft:sugar') * 3)
        .fluidOutputs(fluid('water') * 1000)
        .duration(300)
        .EUt(VA[ULV])
        .buildAndRegister()

//Extractor
mods.gregtech.extractor.recipeBuilder()
    .inputs(item('quark:glass_shards:0'))
    .fluidOutputs(fluid('glass') * 36)
    .duration(20)
    .EUt(VA[ULV])
    .buildAndRegister()

//Macerator

// Sugar * 1
mods.gregtech.macerator.removeByInput(2, [item('minecraft:reeds')], null)

mods.gregtech.macerator.recipeBuilder()
        .inputs(item('minecraft:reeds'))
        .outputs(metaitem('sugar_cane_dust'))
        .duration(400)
        .EUt(2)
        .buildAndRegister()

//Mixer
// Fermented Spider Eye * 1
mods.gregtech.mixer.removeByInput(7, [item('minecraft:sugar'), item('minecraft:red_mushroom'), item('minecraft:spider_eye')], null)
mods.gregtech.blender.removeByInput(7, [item('minecraft:sugar'), item('minecraft:red_mushroom'), item('minecraft:spider_eye')], null)
// Fermented Spider Eye * 1
mods.gregtech.mixer.removeByInput(7, [item('minecraft:sugar'), item('minecraft:brown_mushroom'), item('minecraft:spider_eye')], null)
mods.gregtech.blender.removeByInput(7, [item('minecraft:sugar'), item('minecraft:brown_mushroom'), item('minecraft:spider_eye')], null)
// Fire Charge * 3
mods.gregtech.mixer.removeByInput(30, [metaitem('dustCoal'), item('minecraft:gunpowder'), item('minecraft:blaze_powder')], null)
mods.gregtech.blender.removeByInput(30, [metaitem('dustCoal'), item('minecraft:gunpowder'), item('minecraft:blaze_powder')], null)
mods.gregtech.mixer.recipeBuilder()
    .inputs(ore('dustCoal'))
    .inputs(ore('dustGunpowder'))
    .inputs(ore('dustMagnesium'))
    .outputs(item('minecraft:fire_charge') * 3)
    .duration(20)
    .EUt(VA[ULV])
    .buildAndRegister()

mods.gregtech.mixer.recipeBuilder()
        .inputs(ore('dustQuicklime'))
        .fluidInputs(fluid('sugary_water') * 10000)
        .fluidOutputs(fluid('clarified_sugary_water') * 10000)
        .duration(400)
        .EUt(VA[ULV])
        .buildAndRegister()

mods.gregtech.mixer.recipeBuilder()
        .inputs(ore('dustSmallQuicklime'))
        .fluidInputs(fluid('sugary_water') * 2500)
        .fluidOutputs(fluid('clarified_sugary_water') * 2500)
        .duration(100)
        .EUt(VA[ULV])
        .buildAndRegister()

crafting.replaceShaped('minecraft:cobblestone_slab', item('minecraft:stone_slab', 3) * 6, [
        [null, null, null],
        [ore('cobblestone'), ore('cobblestone'), ore('cobblestone')],
        [null, null, null]
])

crafting.replaceShaped('minecraft:trapdoor', item('minecraft:trapdoor') * 4, [
        [item('minecraft:planks'), item('minecraft:planks'), ore('craftingToolHardHammer')],
        [item('minecraft:planks'), item('minecraft:planks'), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('minecraft:iron_trapdoor', item('minecraft:iron_trapdoor'), [
        [metaitem('plateIron'), metaitem('plateIron'), ore('craftingToolHardHammer')],
        [metaitem('plateIron'), metaitem('plateIron'), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('quark:spruce_trapdoor', item('quark:spruce_trapdoor') * 4, [
        [item('minecraft:planks', 1), item('minecraft:planks', 1), ore('craftingToolHardHammer')],
        [item('minecraft:planks', 1), item('minecraft:planks', 1), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('quark:birch_trapdoor', item('quark:birch_trapdoor') * 4, [
        [item('minecraft:planks', 2), item('minecraft:planks', 2), ore('craftingToolHardHammer')],
        [item('minecraft:planks', 2), item('minecraft:planks', 2), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('quark:jungle_trapdoor', item('quark:jungle_trapdoor') * 4, [
        [item('minecraft:planks', 3), item('minecraft:planks', 3), ore('craftingToolHardHammer')],
        [item('minecraft:planks', 3), item('minecraft:planks', 3), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('quark:acacia_trapdoor', item('quark:acacia_trapdoor') * 4, [
        [item('minecraft:planks', 4), item('minecraft:planks', 4), ore('craftingToolHardHammer')],
        [item('minecraft:planks', 4), item('minecraft:planks', 4), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('quark:dark_oak_trapdoor', item('quark:dark_oak_trapdoor') * 4, [
        [item('minecraft:planks', 5), item('minecraft:planks', 5), ore('craftingToolHardHammer')],
        [item('minecraft:planks', 5), item('minecraft:planks', 5), null],
        [ore('craftingToolSaw'), null, null]
])

crafting.replaceShaped('minecraft:stone_slab', item('minecraft:stone_slab') * 6, [
        [null, null, null],
        [ore('stone'), ore('stone'), ore('stone')],
        [null, null, null]
])

ASSEMBLER.recipeBuilder()
        .inputs([
                metaitem('platePolytetrafluoroethylene') * 2,
                metaitem('plateStainlessSteel'),
                metaitem('ringStainlessSteel') * 2
        ])
        .fluidInputs(fluid('soldering_alloy') * 72)
        .outputs(item('minecraft:elytra'))
        .duration(200)
        .EUt(240)
        .buildAndRegister();

crafting.replaceShaped('minecraft:leather_helmet', item('minecraft:leather_helmet'), [
        [metaitem('bound_leather'), metaitem('bound_leather'), metaitem('bound_leather')],
        [metaitem('bound_leather'), null, metaitem('bound_leather')],
        [null, null, null]])
        
crafting.replaceShaped('minecraft:leather_chestplate', item('minecraft:leather_chestplate'), [
        [metaitem('bound_leather'), null, metaitem('bound_leather')],
        [metaitem('bound_leather'), metaitem('bound_leather'), metaitem('bound_leather')],
        [metaitem('bound_leather'), metaitem('bound_leather'), metaitem('bound_leather')]])

crafting.replaceShaped('minecraft:leather_leggings', item('minecraft:leather_leggings'), [
        [metaitem('bound_leather'), metaitem('bound_leather'), metaitem('bound_leather')],
        [metaitem('bound_leather'), null, metaitem('bound_leather')],
        [metaitem('bound_leather'), null, metaitem('bound_leather')]])

crafting.replaceShaped('minecraft:leather_boots', item('minecraft:leather_boots'), [
        [null, null, null],
        [metaitem('bound_leather'), null, metaitem('bound_leather')],
        [metaitem('bound_leather'), null, metaitem('bound_leather')]])

crafting.remove("quark:chainmail_helmet");
crafting.remove("quark:chainmail_chestplate");
crafting.remove("quark:chainmail_leggings");
crafting.remove("quark:chainmail_boots");

crafting.remove("gregtech:golden_helmet");
crafting.remove("gregtech:golden_chestplate");
crafting.remove("gregtech:golden_leggings");
crafting.remove("gregtech:golden_boots");

crafting.remove("gregtech:diamond_helmet");
crafting.remove("gregtech:diamond_chestplate");
crafting.remove("gregtech:diamond_leggings");
crafting.remove("gregtech:diamond_boots");

RecyclingHelper.replaceShaped('gregtech:iron_helmet', item('minecraft:iron_helmet'), [
        [ore('screwIron'), ore('plateIron'), ore('screwIron')],
        [ore('plateIron'), ore('leather'), ore('plateIron')],
        [null, null, null]])

RecyclingHelper.replaceShaped('gregtech:iron_chestplate', item('minecraft:iron_chestplate'), [
        [ore('screwIron'), null, ore('screwIron')],
        [ore('plateIron'), ore('leather'), ore('plateIron')],
        [ore('plateIron'), ore('plateIron'), ore('plateIron')]])

RecyclingHelper.replaceShaped('gregtech:iron_leggings', item('minecraft:iron_leggings'), [
        [ore('screwIron'), ore('plateIron'), ore('screwIron')],
        [ore('plateIron'), ore('leather'), ore('plateIron')],
        [ore('plateIron'), null, ore('plateIron')]])

for (int i = 0; i < 16; i++) {
    MIXER.recipeBuilder()
            .fluidInputs(fluid('water') * 100)
            .inputs(item('minecraft:concrete_powder', i))
            .outputs(item('minecraft:concrete', i))
            .duration(40)
            .EUt(16)
            .buildAndRegister()
}

crafting.addShaped('minecraft:arrow_from_paper', item('minecraft:arrow') * 8, [
        [null, item('minecraft:flint'), null],
        [null, ore('stickWood'), null],
        [null, item('minecraft:paper'), null]])
        
// Make gunpowder recipe shorter
mods.gregtech.mixer.removeByInput(7, [metaitem('dustSaltpeter') * 2, metaitem('dustSulfur'), metaitem('dustCarbon') * 3, metaitem('circuit.integrated').withNbt(["Configuration": 1])], null)
mods.gregtech.mixer.removeByInput(7, [metaitem('dustSaltpeter') * 2, metaitem('dustSulfur'), metaitem('dustCoal') * 3, metaitem('circuit.integrated').withNbt(["Configuration": 1])], null)
mods.gregtech.mixer.removeByInput(7, [metaitem('dustSaltpeter') * 2, metaitem('dustSulfur'), metaitem('dustCharcoal') * 3, metaitem('circuit.integrated').withNbt(["Configuration": 1])], null)
mods.gregtech.blender.removeByInput(7, [metaitem('dustSaltpeter') * 2, metaitem('dustSulfur'), metaitem('dustCarbon') * 3, metaitem('circuit.integrated').withNbt(["Configuration": 1])], null)
mods.gregtech.blender.removeByInput(7, [metaitem('dustSaltpeter') * 2, metaitem('dustSulfur'), metaitem('dustCoal') * 3, metaitem('circuit.integrated').withNbt(["Configuration": 1])], null)
mods.gregtech.blender.removeByInput(7, [metaitem('dustSaltpeter') * 2, metaitem('dustSulfur'), metaitem('dustCharcoal') * 3, metaitem('circuit.integrated').withNbt(["Configuration": 1])], null)

MIXER.recipeBuilder()
            .inputs(ore('dustSaltpeter') * 2)
            .inputs(ore('dustSulfur'))
            .inputs(ore('dustCoal') * 3)
            .outputs(item('minecraft:gunpowder') * 6)
            .duration(150)
            .EUt(16)
            .buildAndRegister()

MIXER.recipeBuilder()
            .inputs(ore('dustSaltpeter') * 2)
            .inputs(ore('dustSulfur'))
            .inputs(ore('dustLignite') * 3)
            .outputs(item('minecraft:gunpowder') * 6)
            .duration(150)
            .EUt(16)
            .buildAndRegister()

MIXER.recipeBuilder()
            .inputs(ore('dustSaltpeter') * 2)
            .inputs(ore('dustSulfur'))
            .inputs(ore('dustAnthracite') * 3)
            .outputs(item('minecraft:gunpowder') * 6)
            .duration(150)
            .EUt(16)
            .buildAndRegister()

MIXER.recipeBuilder()
            .inputs(ore('dustSaltpeter') * 2)
            .inputs(ore('dustSulfur'))
            .inputs(ore('dustCharcoal') * 3)
            .outputs(item('minecraft:gunpowder') * 6)
            .duration(150)
            .EUt(16)
            .buildAndRegister()

MIXER.recipeBuilder()
            .inputs(ore('dustSaltpeter') * 2)
            .inputs(ore('dustSulfur'))
            .inputs(ore('dustCarbon') * 3)
            .outputs(item('minecraft:gunpowder') * 6)
            .duration(150)
            .EUt(16)
            .buildAndRegister()

//Iron Armor
WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(1)
	.inputs(ore('plateIron') * 3)
    .inputs(ore('screwIron') * 2)
    .inputs(item('minecraft:leather'))
    .outputs(item('minecraft:iron_helmet'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(2)
	.inputs(ore('plateIron') * 5)
    .inputs(ore('screwIron') * 2)
    .inputs(item('minecraft:leather'))
    .outputs(item('minecraft:iron_chestplate'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(3)
	.inputs(ore('plateIron') * 5)
    .inputs(ore('screwIron') * 2)
    .inputs(item('minecraft:leather'))
    .outputs(item('minecraft:iron_leggings'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(4)
	.inputs(ore('plateIron') * 4)
    .outputs(item('minecraft:iron_boots'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

//Chainmail Armor
WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(1)
	.inputs(ore('ringIron') * 5)
    .outputs(item('minecraft:chainmail_helmet'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(2)
	.inputs(ore('ringIron') * 8)
    .outputs(item('minecraft:chainmail_chestplate'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(3)
	.inputs(ore('ringIron') * 7)
    .outputs(item('minecraft:chainmail_leggings'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(4)
	.inputs(ore('ringIron') * 4)
    .outputs(item('minecraft:chainmail_boots'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

//Horse Armor
WEAPONS_FACTORY.recipeBuilder()
    .circuitMeta(5)
    .inputs(item('minecraft:iron_helmet'))
    .inputs(item('minecraft:iron_chestplate'))
	.inputs(item('minecraft:iron_leggings') * 2)
    .inputs(ore('plateIron') * 2)
    .inputs(ore('screwIron'))
    .outputs(item('minecraft:iron_horse_armor'))
    .duration(60)
    .EUt(15)
    .buildAndRegister();

//Misc Vanilla
ASSEMBLER.recipeBuilder()
    .inputs(ore('stickLongWood') * 3)
    .inputs(item('minecraft:string'))
	.inputs(ore('ringIron'))
    .outputs(item('minecraft:fishing_rod'))
    .duration(40)
    .EUt(7)
    .buildAndRegister();

ASSEMBLER.recipeBuilder()
    .inputs(ore('plateIron') * 2)
    .inputs(ore('screwIron'))
	.inputs(ore('ringIron'))
    .inputs(item('minecraft:stick') * 2)
    .outputs(item('minecraft:shears'))
    .duration(40)
    .EUt(7)
    .buildAndRegister();

// Gold Dust * 8
mods.gregtech.macerator.removeByInput(2, [item('minecraft:golden_apple')], null)
// Gold Ingot * 8
mods.gregtech.arc_furnace.removeByInput(30, [item('minecraft:golden_apple')], [fluid('oxygen') * 1568])
// Tiny Pile of Iron Dust * 1
mods.gregtech.macerator.removeByInput(2, [item('minecraft:rail')], null)
// Wrought Iron Nugget * 1
mods.gregtech.arc_furnace.removeByInput(30, [item('minecraft:rail')], [fluid('oxygen') * 6])
// Small Pile of Gold Dust * 2

mods.gregtech.mixer.recipeBuilder()
    .inputs(ore('dustSodiumBicarbonate') * 6)
    .fluidInputs(fluid('polyvinyl_acetate') * 576)
    .fluidInputs(fluid('salt_water') * 1000)
    .outputs(item('minecraft:slime_ball') * 9)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

mods.gregtech.mixer.recipeBuilder()
    .inputs(ore('dustSodiumBicarbonate') * 6)
    .fluidInputs(fluid('glue') * 576)
    .fluidInputs(fluid('salt_water') * 1000)
    .outputs(item('minecraft:slime_ball') * 3)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

crafting.addShaped("tnt_block", item('minecraft:tnt'), [
        [null, ore('dustTnt'), null],
        [ore('dustSiliconDioxide'), ore('wireFineTin'), ore('dustSiliconDioxide')],
        [null, ore('dustTnt'), null]
]);

mods.gregtech.macerator.removeByInput(2, [item('minecraft:golden_rail')], null)

//Change Netherrack Breaking Time
net.minecraft.init.Blocks.NETHERRACK.blockHardness = 3.0

//Remove Enchantments
mods.jei.ingredient.hide(ore('bookEnchanted'));
mods.jei.ingredient.hide(item('minecraft:enchanting_table'));

//Remove Potions
mods.jei.ingredient.hide(item('minecraft:brewing_stand'));

//Remove Furnace recipe
crafting.remove("minecraft:furnace")
// Furnace * 1
mods.gregtech.assembler.removeByInput(7, [metaitem('circuit.integrated').withNbt(['Configuration': 8]), item('minecraft:mossy_cobblestone:*') * 8 * 8], null)
// Make stair recipes in assembler equivalent to crafting table

// Oak Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('minecraft:planks') * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Cobblestone Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:mossy_cobblestone:*') * 6 * 6], null)
// Brick Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:brick_block') * 6 * 6], null)
// Stone Brick Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:stonebrick') * 6 * 6], null)
// Nether Brick Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:nether_brick') * 6 * 6], null)
// Sandstone Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:sandstone') * 6 * 6], null)
// Spruce Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('minecraft:planks', 1) * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Birch Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('minecraft:planks', 2) * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Jungle Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('minecraft:planks', 3) * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Quartz Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:quartz_block') * 6 * 6], null)
// Acacia Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('minecraft:planks', 4) * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Dark Oak Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('minecraft:planks', 5) * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Purpur Stairs * 4
mods.gregtech.assembler.removeByInput(1, [metaitem('circuit.integrated').withNbt(['Configuration': 7]), item('minecraft:purpur_block') * 6 * 6], null)
// Rubber Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('gregtech:planks') * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Treated Wood Stairs * 4
mods.gregtech.assembler.removeByInput(1, [item('gregtech:planks', 1) * 6 * 6, metaitem('circuit.integrated').withNbt(['Configuration': 7])], null)
// Small Pile of Stone Dust * 6
mods.gregtech.macerator.removeByInput(2, [item('minecraft:sandstone_stairs')], null)
// Small Pile of Stone Dust * 6
mods.gregtech.macerator.removeByInput(2, [item('minecraft:red_sandstone_stairs')], null)

def stairVariants = [
        [block: item('minecraft:planks'), stair: item('minecraft:oak_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('minecraft:cobblestone'), stair: item('minecraft:stone_stairs'), dust: metaitem('dustSmallStone')],
        [block: item('minecraft:brick_block'), stair: item('minecraft:brick_stairs'), dust: metaitem('dustBrick')],
        //[block: item('minecraft:stonebrick'), stair: item('minecraft:stone_brick_stairs'), dust: metaitem('dustSmallStone')],
        [block: item('minecraft:nether_brick'), stair: item('minecraft:nether_brick_stairs'), dust: metaitem('dustNetherrack')],
        [block: item('minecraft:sandstone'), stair: item('minecraft:sandstone_stairs')],
        [block: item('minecraft:planks', 1), stair: item('minecraft:spruce_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('minecraft:planks', 2), stair: item('minecraft:birch_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('minecraft:planks', 3), stair: item('minecraft:jungle_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('minecraft:quartz_block'), stair: item('minecraft:quartz_stairs'), dust: metaitem('dustNetherQuartz')],
        [block: item('minecraft:planks', 4), stair: item('minecraft:acacia_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('minecraft:planks', 5), stair: item('minecraft:dark_oak_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('minecraft:red_sandstone'), stair: item('minecraft:red_sandstone_stairs')],
        [block: item('minecraft:purpur_block'), stair: item('minecraft:purpur_stairs')],
        [block: item('gregtech:planks'), stair: item('gregtech:rubber_wood_stairs'), dust: metaitem('dustSmallWood')],
        [block: item('gregtech:planks', 1), stair: item('gregtech:treated_wood_stairs'), dust: metaitem('dustSmallTreatedWood')],
]

stairVariants.each {material ->
    ASSEMBLER.recipeBuilder()
            .circuitMeta(7)
            .inputs(material.block * 6)
            .outputs(material.stair * 8)
            .duration(20)
            .EUt(VA[ULV])
            .buildAndRegister()

    if (material.dust != null) {
        RecyclingHelper.removeRecyclingRecipes(material.stair)
        RecyclingHelper.handleRecycling(material.stair, [material.dust * 3])
    }
}

// Fixing polished/brick recipe conflict

def stones = [
    [oreDict: 'stoneGranite', name: 'granite', number: 2],
    [oreDict: 'stoneDiorite', name: 'diorite', number: 4],
    [oreDict: 'stoneAndesite', name: 'andesite', number: 6]
]

stones.each { stone ->
    ore(stone.oreDict).remove(item('minecraft:stone', stone.number))

    crafting.addShaped('susy:polished' + stone.name, item('minecraft:stone', stone.number) * 4, [
        [ore(stone.oreDict), ore(stone.oreDict), null],
        [ore(stone.oreDict), ore(stone.oreDict), null],
        [null, null, null]
    ])

    ore(stone.oreDict).add(item('minecraft:stone', stone.number))
}
