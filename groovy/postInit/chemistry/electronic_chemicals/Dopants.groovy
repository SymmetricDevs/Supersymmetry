import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

import gregtech.api.metatileentity.multiblock.CleanroomType

// ---- Diluted gaseous sources ----

// Phosphine (k~1)

MIXER.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 9999)
    .fluidInputs(fluid('phosphine') * 1)
    .fluidOutputs(fluid('diluted_phosphine') * 10000)
    .EUt(VA[MV])
    .duration(50)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

// Diborane (k~1)

MIXER.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 9999)
    .fluidInputs(fluid('diborane') * 1)
    .fluidOutputs(fluid('diluted_diborane') * 10000)
    .EUt(VA[MV])
    .duration(50)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

// Silane (k~10)

MIXER.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 999)
    .fluidInputs(fluid('silane') * 1)
    .fluidOutputs(fluid('diluted_silane') * 1000)
    .EUt(VA[MV])
    .duration(5)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

// ---- Liquid sources ----

// Diethylzinc (k~1)

BCR.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 9999)
    .fluidInputs(fluid('diethylzinc'))
    .fluidOutputs(fluid('diluted_diethylzinc') * 10000)
    .EUt(VA[MV])
    .duration(500)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

// Diethyltelluride (k~1)

BCR.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 99)
    .fluidInputs(fluid('diethyltelluride'))
    .fluidOutputs(fluid('diluted_diethyltelluride') * 100)
    .EUt(VA[MV])
    .duration(5)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

// Carbon tetrabromide (k~10)

BCR.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 90)
    .fluidInputs(fluid('carbon_tetrabromide') * 10)
    .fluidOutputs(fluid('diluted_carbon_tetrabromide') * 100)
    .EUt(VA[MV])
    .duration(5)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

// ---- Solid sources ----

// Bis(methylcyclopentadienyl) beryllium (k~1)

TUBE_FURNACE.recipeBuilder()
    .fluidInputs(fluid('hydrogen') * 999)
    .fluidInputs(fluid('bismethylcyclopentadienyl_beryllium'))
    .fluidOutputs(fluid('diluted_bismethylcyclopentadienyl_beryllium') * 1000)
    .EUt(VA[MV])
    .duration(50)
    .cleanroom(CleanroomType.CLEANROOM)
    .buildAndRegister()

