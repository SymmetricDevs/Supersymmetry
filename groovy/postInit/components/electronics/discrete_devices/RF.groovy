import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

// RF Cable

ASSEMBLER.recipeBuilder()
    .inputs(ore('cableGtSingleCopper') * 4)
    .inputs(metaitem('sheet.aluminized_mylar'))
    .inputs(ore('pipeTinyFluidPolytetrafluoroethylene'))
    .inputs(ore('foilPolyethylene'))
    .outputs(metaitem('component.rf_cable'))
    .duration(100)
    .EUt(VA[MV])
    .buildAndRegister()

// PECVD Electrode & Assembly

MILLING.recipeBuilder()
    .inputs(ore('plateDoubleAluminiumAlloy6061'))
    .outputs(metaitem('component.pecvd_electrode'))
    .duration(100)
    .EUt(VA[HV])
    .buildAndRegister()

ASSEMBLER.recipeBuilder()
    .inputs(metaitem('component.pecvd_electrode'))
    .inputs(metaitem('component.rf_cable') * 2)
    .inputs(metaitem('circuit.power.hv'))
    .inputs(ore('frameGtStainlessSteel'))
    .outputs(metaitem('pecvd_conversion_kit'))
    .duration(100)
    .EUt(VA[HV])
    .buildAndRegister()