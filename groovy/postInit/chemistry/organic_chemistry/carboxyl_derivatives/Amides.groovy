import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

// Ethylene bis(stearamide) (EBS)

BR.recipeBuilder()
    .notConsumable(ore('springEarly'))
    .fluidInputs(fluid('stearic_acid') * 2000)
    .fluidInputs(fluid('ethylenediamine') * 1000)
    .outputs(metaitem('dustEthyleneBisStearamide'))
    .fluidOutputs(fluid('dense_steam') * 2000)
    .duration(200)
    .EUt(240)
    .buildAndRegister()