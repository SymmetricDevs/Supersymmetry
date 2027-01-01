import static prePostInit.Recipemaps.*
import classes.*
import static gregtech.api.GTValues.*

import globals.semiconductors.Lithography
import globals.semiconductors.Etching
import globals.semiconductors.Deposition
import globals.semiconductors.Packaging
import globals.semiconductors.Doping
import globals.semiconductors.Mechanicals

import gregtech.api.metatileentity.multiblock.CleanroomType

// Fire-through dielectric paste & stencil

MIXER.recipeBuilder()
    .inputs(ore('dustSilver') * 52)
    .inputs(ore('dustSmallTelluriteGlass') * 6)
    .inputs(ore('dustSmallEthylCellulose'))
    .inputs(ore('dustTinyEthyleneBisStearamide'))
    .fluidInputs(fluid('terpineol') * 4300)
    .fluidOutputs(fluid('fire_through_dielectric_paste') * 4300)
    .duration(40)
    .EUt(VA[MV])
    .buildAndRegister()

UV_LIGHT_BOX.recipeBuilder()
    .inputs(metaitem('mesh.stainless_steel'))
    .notConsumable(metaitem('stencil.monosilicon_photovoltaic'))
    .fluidInputs(fluid('acrylate_resist_mixture') * 50)
    .outputs(metaitem('screen_printing.pattern.monosilicon_photovoltaic'))
    .duration(200)
    .EUt(VA[HV])
    .buildAndRegister()

// mono-Si
Doping.generateIonImplantationRecipes('wafer.silicon.p_doped', 'wafer.monosilicon_photovoltaic.step_one', 100, 'arsine')
Doping.generateIonImplantationRecipes('wafer.monosilicon_photovoltaic.step_one', 'wafer.monosilicon_photovoltaic.step_two', 100, 'boron_trifluoride')
Doping.generateDriveInRecipe('wafer.monosilicon_photovoltaic.step_two', 'wafer.monosilicon_photovoltaic.step_three', 200)
Deposition.generateChemicalVaporDepositionRecipe('wafer.monosilicon_photovoltaic.step_three', 'wafer.monosilicon_photovoltaic.step_four', 80, 'silicon_nitride.silane')

SCREEN_PRINTING.recipeBuilder()
    .notConsumable(metaitem('screen_printing.pattern.monosilicon_photovoltaic'))
    .inputs(metaitem('wafer.monosilicon_photovoltaic.step_four'))
    .fluidInputs(fluid('fire_through_dielectric_paste') * 10)
    .outputs(metaitem('wafer.monosilicon_photovoltaic.step_five'))
    .duration(100)
    .EUt(VA[HV])
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

Deposition.generateSinteringRecipe('wafer.monosilicon_photovoltaic.step_five', 'wafer.monosilicon_photovoltaic.step_six', 200, MV)
Deposition.generateSputteringRecipe('wafer.monosilicon_photovoltaic.step_six', 'wafer.monosilicon_photovoltaic.step_seven', [ 'aluminium' : 396, 'silicon' : 4 ])
Deposition.generateSinteringRecipe('wafer.monosilicon_photovoltaic.step_seven', 'wafer.monosilicon_photovoltaic.step_eight', 100, MV)
Packaging.generateDicingRecipe('wafer.monosilicon_photovoltaic.step_eight', 'cell.monosilicon_photovoltaic', 1, 80, MV)

// Multijunction Ge/GaAs/InGaP, n on p subcells.

Deposition.generateChemicalVaporDepositionRecipe('wafer.germanium.p_doped', 'wafer.multijunction_photovoltaic.step_one', 300, 'germanium', true) // p-doped Ge substrate, Ge emitter (n-doped by deposition of n+ window layer)
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_one', 'wafer.multijunction_photovoltaic.step_two', 100, 'heavily_n_doped_indium_gallium_phosphide', true) // n+ InGaP window layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_two', 'wafer.multijunction_photovoltaic.step_three', 20, 'ultra_heavily_n_doped_gallium_arsenide', true) // n++ GaAs tunnel junction layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_three', 'wafer.multijunction_photovoltaic.step_four', 20, 'ultra_heavily_p_doped_gallium_arsenide', true) // p++ GaAs tunnel junction layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_four', 'wafer.multijunction_photovoltaic.step_five', 100, 'heavily_p_doped_indium_gallium_phosphide', true) // p+ InGaP back surface field layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_five', 'wafer.multijunction_photovoltaic.step_six', 3000, 'p_doped_gallium_arsenide', true) // p-doped GaAs base layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_six', 'wafer.multijunction_photovoltaic.step_seven', 150, 'n_doped_gallium_arsenide', true) // n-doped GaAs emitter layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_seven', 'wafer.multijunction_photovoltaic.step_eight', 100, 'heavily_n_doped_indium_gallium_phosphide', true) // n+ InGaP window layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_eight', 'wafer.multijunction_photovoltaic.step_nine', 20, 'ultra_heavily_n_doped_indium_gallium_phosphide', true) // n++ InGaP tunnel junction layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_nine', 'wafer.multijunction_photovoltaic.step_ten', 20, 'ultra_heavily_p_doped_aluminium_gallium_arsenide', true) // p++ AlGaAs tunnel junction layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_ten', 'wafer.multijunction_photovoltaic.step_eleven', 100, 'heavily_p_doped_aluminium_indium_phosphide', true) // p+ AlInP back surface field layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_eleven', 'wafer.multijunction_photovoltaic.step_twelve', 700, 'p_doped_indium_gallium_phosphide', true) // p-doped InGaP base layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_twelve', 'wafer.multijunction_photovoltaic.step_thirteen', 150, 'n_doped_indium_gallium_phosphide', true) // n-doped InGaP emitter layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_thirteen', 'wafer.multijunction_photovoltaic.step_fourteen', 30, 'heavily_n_doped_aluminium_indium_phosphide', true) // n+ AlInP window layer
Deposition.generateChemicalVaporDepositionRecipe('wafer.multijunction_photovoltaic.step_fourteen', 'wafer.multijunction_photovoltaic.step_fifteen', 350, 'ultra_heavily_n_doped_gallium_arsenide', true) // n++ GaAs sacrificial cap layer
Lithography.generatePhotolithographyRecipes('wafer.multijunction_photovoltaic.step_fifteen', 'wafer.multijunction_photovoltaic.step_sixteen', 'novolac_liftoff_resist', 'mask_set.multijunction_photovoltaic', true) // Liftoff resist for metal contact patterning
Deposition.generateSputteringRecipe('wafer.multijunction_photovoltaic.step_fifteen.exposed', 'wafer.multijunction_photovoltaic.step_fifteen.deposited', ['gold_germanium' : 50, 'nickel' : 10, 'gold' : 100]) // Sputter metal contact layer
Lithography.generateResistStrippingRecipes('wafer.multijunction_photovoltaic.step_sixteen', 'wafer.multijunction_photovoltaic.step_seventeen', 1, false, true)
Etching.generateWetEtchingRecipe('wafer.multijunction_photovoltaic.step_seventeen', 'wafer.multijunction_photovoltaic.step_eighteen', 'gallium_arsenide', 350, false) // Re-expose InGaP subcell for ARC deposition
Lithography.generatePhotolithographyRecipes('wafer.multijunction_photovoltaic.step_eighteen', 'wafer.multijunction_photovoltaic.step_nineteen', 'novolac_liftoff_resist', 'mask_set.multijunction_photovoltaic', true) // Liftoff resist for metal contact patterning

EVAPORATION_DEPOSITION.recipeBuilder() // SiO2/TiO2 ARC
    .notConsumable(metaitem('electron_gun'))
    .inputs(metaitem('wafer.multijunction_photovoltaic.step_eighteen.exposed'))
    .inputs(metaitem('dustTitaniumDioxide'))
    .inputs(metaitem('dustSiliconDioxide'))
    .outputs(metaitem('wafer.multijunction_photovoltaic.step_eighteen.deposited'))
    .duration(1200)
    .EUt(VA[EV])
    .buildAndRegister();

Lithography.generateResistStrippingRecipes('wafer.multijunction_photovoltaic.step_nineteen', 'wafer.multijunction_photovoltaic.step_twenty', 1, false, true) // Remove ARC from front contact
Deposition.generateSputteringRecipe('wafer.multijunction_photovoltaic.step_twenty', 'wafer.multijunction_photovoltaic.step_twenty_one', ['titanium': 200, 'palladium' : 400, 'silver' : 200]) // Sputter backside contact layer
Deposition.generateSinteringRecipe('wafer.multijunction_photovoltaic.step_twenty_one', 'wafer.multijunction_photovoltaic.step_twenty_two', 200, MV)
Packaging.generateDicingRecipe('wafer.multijunction_photovoltaic.step_twenty_two', 'cell.multijunction_photovoltaic', 1, 40, MV)
