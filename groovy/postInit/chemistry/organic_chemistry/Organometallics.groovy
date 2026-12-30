import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

// Grignard reagents

BR.recipeBuilder()
    .inputs(ore('dustAnyPurityMagnesium'))
    .fluidInputs(fluid('chloromethane') * 2000)
    .fluidInputs(fluid('tetrahydrofuran') * 3000)
    .fluidOutputs(fluid('methylmagnesium_chloride_solution') * 1000)
    .duration(200)
    .EUt(VA[MV])
    .buildAndRegister()

// Gilman reagents

BR.recipeBuilder()
    .fluidInputs(fluid('bromooctane') * 2000)
    .inputs(ore('dustLithium'))
    .inputs(ore('dustCopper'))
    .fluidOutputs(fluid('lithium_dioctylcopper') * 1000)
    .duration(160)
    .EUt(VA[MV])
    .buildAndRegister()

// Organolithium reagents

    // Lithium diisopropylamide (LDA), sterically hindered base

    BR.recipeBuilder()
        .inputs(ore('dustLithium'))
        .fluidInputs(fluid('diisopropylamine') * 1000)
        .fluidInputs(fluid('tetrahydrofuran') * 3000)
        .fluidOutputs(fluid('lithium_diisopropylamide_solution') * 1000)
        .duration(160)
        .EUt(VA[MV])
        .buildAndRegister()

    // Lithium dimethylamide (LDM), for organometallic complexes

    BR.recipeBuilder()
        .inputs(ore('dustLithium'))
        .fluidInputs(fluid('dimethylamine') * 1000)
        .fluidInputs(fluid('diethyl_ether') * 1000)
        .fluidOutputs(fluid('lithium_dimethylamide_solution') * 1000)
        .duration(160)
        .EUt(VA[MV])
        .buildAndRegister()

// Bis(diethylamino)silane, ALD precursor for silicon nitride. Excess diethylamine takes up the HCl as its hydrochloride (US11358974)

BR.recipeBuilder()
    .notConsumable(fluid('hexane') * 1000)
    .fluidInputs(fluid('dichlorosilane') * 1000)
    .fluidInputs(fluid('diethylamine') * 4000)
    .outputs(metaitem('dustDiethylammoniumChloride') * 36)
    .fluidOutputs(fluid('bis_diethylamino_silane') * 1000)
    .duration(200)
    .EUt(VA[MV])
    .buildAndRegister()
