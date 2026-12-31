import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

mods.jei.ingredient.yeet(
    metaitem('dustPotash'),
)

// From wood

// Pyrotech: leach wood ash in a barrel, boil the leach down in a bowl over a campfire, scrape out the crude
// potash and calcine it in a kiln (pearl ash). 4 ash -> 2 K2CO3, below the 0.6/ash of the electric route.
mods.pyrotech.barrel.recipeBuilder()
    .name('susy:wood_ash_leach')
    .input(ore('dustWoodAsh'), ore('dustWoodAsh'), ore('dustWoodAsh'), ore('dustWoodAsh'))
    .fluidInput(fluid('water') * 1000)
    .fluidOutput(fluid('wood_ash_leach') * 1000)
    .duration(300)
    .register()

mods.pyrotech.soaking_pot.recipeBuilder()
    .name('susy:potash_bowl')
    .input(item('minecraft:bowl'))
    .fluidInput(fluid('wood_ash_leach') * 500)
    .output(metaitem('bowl.potash'))
    .time(300)
    .campfireRequired(true)
    .register()

crafting.shapelessBuilder()
    .name('susy:crude_potash_from_bowl')
    .output(metaitem('dustCrudePotash'))
    .input(metaitem('bowl.potash').transform({ _ -> item('minecraft:bowl') }))
    .register()

mods.pyrotech.pit_kiln.recipeBuilder()
    .name('susy:potassium_carbonate_from_crude_potash')
    .input(metaitem('dustCrudePotash'))
    .output(metaitem('dustPotassiumCarbonate'))
    .burnTime(1200)
    .failureChance(0f)
    .inherit(true)
    .register()

MIXER.recipeBuilder()
    .inputs(ore('dustWoodAsh') * 10)
    .fluidInputs(fluid('water') * 1000)
    .outputs(metaitem('dustDarkAsh') * 9)
    .fluidOutputs(fluid('potassium_carbonate_solution') * 1000)
    .EUt(VA[LV])
    .duration(120)
    .buildAndRegister()

DISTILLERY.recipeBuilder()
    .fluidInputs(fluid('potassium_carbonate_solution') * 1000)
    .outputs(metaitem('dustPotassiumCarbonate') * 6)
    .fluidOutputs(fluid('water') * 1000)
    .EUt(VA[LV])
    .duration(120)
    .buildAndRegister()

ROASTER.recipeBuilder()
    .inputs(ore('dustPotassiumCarbonate') * 6)
    .fluidInputs(fluid('hydrochloric_acid') * 2000)
    .fluidOutputs(fluid('potassium_chloride_solution') * 2000)
    .fluidOutputs(fluid('carbon_dioxide') * 1000)
    .EUt(VA[LV])
    .duration(120)
    .buildAndRegister()

// From rock deposits

MIXER.recipeBuilder()
    .inputs(ore('dustPotashConcentrate') * 8)
    .fluidInputs(fluid('brine') * 2000)
    .fluidOutputs(fluid('impure_potash_slurry') * 2000)
    .EUt(VA[LV])
    .duration(40)
    .buildAndRegister()

FROTH_FLOTATION.recipeBuilder()
    .fluidInputs(fluid('impure_potash_slurry') * 2000)
    .notConsumable(fluid('methyl_isobutyl_carbinol') * 100)
    .notConsumable(metaitem('dustNHexadecylammoniumAcetate'))
    .fluidOutputs(fluid('supersaturated_brine') * 1000)
    .fluidOutputs(fluid('potash_slurry') * 1000)
    .EUt(VA[HV])
    .duration(40)
    .buildAndRegister()

CLARIFIER.recipeBuilder()
    .fluidInputs(fluid('potash_slurry') * 1000)
    .outputs(metaitem('dustRockSalt') * 16)
    .fluidOutputs(fluid('brine') * 1000)
    .EUt(VA[LV])
    .duration(20)
    .buildAndRegister()

CENTRIFUGE.recipeBuilder()
    .fluidInputs(fluid('supersaturated_brine') * 1000)
    .outputs(metaitem('dustSalt') * 2)
    .fluidOutputs(fluid('brine') * 1000)
    .EUt(VA[LV])
    .duration(20)
    .buildAndRegister()

SIFTER.recipeBuilder()
    .inputs(ore('dustPotashConcentrate') * 8)
    .outputs(metaitem('dustRockSalt') * 2)
    .EUt(VA[LV])
    .duration(200)
    .buildAndRegister()

// From evaporites

MIXER.recipeBuilder()
    .inputs(ore('dustKainite') * 11)
    .fluidInputs(fluid('water') * 1000)
    .fluidOutputs(fluid('kainite_leach') * 1000)
    .EUt(VA[LV])
    .duration(160)
    .buildAndRegister()

CRYSTALLIZER.recipeBuilder()
    .fluidInputs(fluid('kainite_leach') * 1000)
    .outputs(metaitem('dustMagnesiumSulfate') * 6)
    .fluidOutputs(fluid('potassium_chloride_solution') * 1000)
    .EUt(VA[LV])
    .duration(160)
    .buildAndRegister()

MIXER.recipeBuilder()
    .inputs(ore('dustCarnallite') * 11)
    .fluidInputs(fluid('water') * 1000)
    .fluidOutputs(fluid('carnallite_leach') * 1000)
    .EUt(VA[LV])
    .duration(160)
    .buildAndRegister()

CRYSTALLIZER.recipeBuilder()
    .fluidInputs(fluid('carnallite_leach') * 1000)
    .outputs(metaitem('dustMagnesiumChloride') * 3)
    .fluidOutputs(fluid('potassium_chloride_solution') * 1000)
    .EUt(VA[LV])
    .duration(160)
    .buildAndRegister()

// Metallic potassium production

    // Sodiothermic reduction

    REACTION_FURNACE.recipeBuilder()
        .inputs(ore('dustAnyPuritySodium'))
        .fluidInputs(fluid('rock_salt') * 288)
        .fluidOutputs(fluid('potassium_salt_mixture') * 1000)
        .EUt(VA[LV])
        .duration(160)
        .buildAndRegister()

    DISTILLERY.recipeBuilder()
        .fluidInputs(fluid('potassium_salt_mixture') * 1000)
        .outputs(metaitem('dustSalt') * 2)
        .fluidOutputs(fluid('potassium') * 144)
        .EUt(VA[LV])
        .duration(160)
        .buildAndRegister()

    // Castner process

    ELECTROLYTIC_CELL.recipeBuilder()
        .notConsumable(metaitem('stickNickel'))
        .notConsumable(metaitem('stickIron'))
        .notConsumable(fluid('rock_salt') * 144)
        .notConsumable(fluid('potassium_carbonate') * 144)
        .inputs(ore('dustPotassiumHydroxide') * 6)
        .outputs(metaitem('dustPotassium') * 2)
        .fluidOutputs(fluid('oxygen') * 1000)
        .fluidOutputs(fluid('dense_steam') * 1000)
        .EUt(VA[LV])
        .duration(600)
        .buildAndRegister()

    ELECTROLYTIC_CELL.recipeBuilder()
        .notConsumable(metaitem('stickNickel'))
        .notConsumable(metaitem('stickIron'))
        .fluidInputs(fluid('rock_salt') * 288)
        .notConsumable(fluid('potassium_fluoride') * 144)
        .fluidOutputs(fluid('chlorine') * 1000)
        .outputs(metaitem('dustPotassium'))
        .EUt(VA[LV])
        .duration(300)
        .buildAndRegister()
            
    // Casting

    SOLIDIFIER.recipeBuilder()
        .notConsumable(metaitem('shape.mold.ingot'))
        .fluidInputs(fluid('potassium') * 144)
        .outputs(metaitem('ingotPotassium'))
        .EUt(VA[LV])
        .duration(30)
        .buildAndRegister()