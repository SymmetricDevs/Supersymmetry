import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

mods.jei.ingredient.yeet(
    metaitem('circuit.basic_integrated'),
    metaitem('circuit.good_integrated'),
    metaitem('circuit.advanced_integrated')
)

// Miniaturized Electronic Circuit * 2
mods.gregtech.circuit_assembler.removeByInput(16, [metaitem('circuit_board.basic'), metaitem('plate.integrated_logic_circuit'), metaitem('component.resistor') * 2, metaitem('component.diode') * 2, metaitem('wireFineCopper') * 2, metaitem('boltTin') * 2], [fluid('soldering_alloy') * 72])
mods.gregtech.circuit_assembler.removeByInput(16, [metaitem('circuit_board.basic'), metaitem('plate.integrated_logic_circuit'), metaitem('component.resistor') * 2, metaitem('component.diode') * 2, metaitem('wireFineCopper') * 2, metaitem('boltTin') * 2], [fluid('tin') * 144])

// Advanced Electronic Circuit * 2
mods.gregtech.circuit_assembler.removeByInput(24, [metaitem('circuit_board.good'), metaitem('circuit.basic_integrated') * 2, metaitem('component.resistor') * 2, metaitem('component.diode') * 2, metaitem('wireFineGold') * 4, metaitem('boltSilver') * 4], [fluid('soldering_alloy') * 72])
mods.gregtech.circuit_assembler.removeByInput(24, [metaitem('circuit_board.good'), metaitem('circuit.basic_integrated') * 2, metaitem('component.resistor') * 2, metaitem('component.diode') * 2, metaitem('wireFineGold') * 4, metaitem('boltSilver') * 4], [fluid('tin') * 144])

// High-Voltage Electronic Circuit * 1
mods.gregtech.circuit_assembler.removeByInput(30, [metaitem('circuit.good_integrated') * 2, metaitem('plate.integrated_logic_circuit') * 2, metaitem('plate.random_access_memory') * 2, metaitem('component.transistor') * 4, metaitem('wireFineElectrum') * 8, metaitem('boltAnnealedCopper') * 8], [fluid('soldering_alloy') * 72])
mods.gregtech.circuit_assembler.removeByInput(30, [metaitem('circuit.good_integrated') * 2, metaitem('plate.integrated_logic_circuit') * 2, metaitem('plate.random_access_memory') * 2, metaitem('component.transistor') * 4, metaitem('wireFineElectrum') * 8, metaitem('boltAnnealedCopper') * 8], [fluid('tin') * 144])

// Op amps

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('wireFineGold') * 10)
    .inputs(ore('componentCapacitorMedium'))
    .inputs(ore('componentResistorMedium') * 8)
    .inputs(ore('componentTransistor') * 8)
    .inputs(ore('componentDiodeSignal') * 2)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .fluidInputs(fluid('phenolic_novolacs_resin') * 200)
    .outputs(metaitem('component.op_amp'))
    .duration(600)
    .EUt(VA[LV])
    .buildAndRegister()

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('wireFineGold') * 10)
    .inputs(ore('componentCapacitorMedium'))
    .inputs(ore('componentResistorMedium') * 8)
    .inputs(ore('componentTransistor') * 8)
    .inputs(ore('componentDiodeSignal') * 2)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .fluidInputs(fluid('epoxy_molding_compound') * 36)
    .fluidInputs(fluid('silicone_rubber') * 72)
    .outputs(metaitem('component.op_amp'))
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

// Heat sink

BENDER.recipeBuilder()
    .circuitMeta(5)
    .inputs(ore('plateAluminium'))
    .outputs(metaitem('component.heat_sink') * 2)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

// High voltage fuse

ASSEMBLER.recipeBuilder()
    .inputs(ore('dustAcidWashedSiliconDioxide'))
    .inputs(ore('wireFineSilver'))
    .inputs(ore('wireFineAnnealedCopper') * 2)
    .fluidInputs(fluid('plastic') * 36)
    .outputs(metaitem('component.fuse.hv') * 4)
    .duration(100)
    .EUt(VA[MV])
    .buildAndRegister()

// Protector circuit

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('componentResistor') * 2)
    .inputs(ore('componentCapacitorMedium') * 2)
    .inputs(ore('componentTransistor') * 2)
    .inputs(metaitem('component.fuse.hv'))
    .inputs(metaitem('component.diode.zener'))
    .inputs(ore('wireFineAluminium') * 2)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .fluidInputs(fluid('phenolic_novolacs_resin') * 200)
    .outputs(metaitem('component.protector_circuit'))
    .duration(600)
    .EUt(VA[LV])
    .buildAndRegister()

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('componentResistor') * 2)
    .inputs(ore('componentCapacitorMedium') * 2)
    .inputs(ore('componentTransistor') * 2)
    .inputs(metaitem('component.fuse.hv'))
    .inputs(metaitem('component.diode.zener'))
    .inputs(ore('wireFineAluminium') * 2)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .fluidInputs(fluid('epoxy_molding_compound') * 36)
    .fluidInputs(fluid('silicone_rubber') * 72)
    .outputs(metaitem('component.protector_circuit'))
    .duration(600)
    .EUt(VA[LV])
    .buildAndRegister()

// LV Power Circuit

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('componentResistorMedium') * 2)
    .inputs(ore('componentTransistor') * 4)
    .inputs(ore('componentCapacitorMedium'))
    .inputs(metaitem('component.diode.zener'))
    .inputs(ore('wireFineCopper') * 2)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .outputs(metaitem('circuit.power.lv') * 4)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()


// MV Power Circuit

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('componentResistor') * 4)
    .inputs(ore('componentTransistor') * 6)
    .inputs(ore('componentCapacitorMedium') * 2)
    .inputs(metaitem("component.op_amp"))
    .inputs(metaitem('component.diode.zener'))
    .inputs(ore('wireFineGold') * 2)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .outputs(metaitem('circuit.power.mv') * 2)
    .circuitMeta(1)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()


// HV Power Circuit

CIRCUIT_ASSEMBLER.recipeBuilder()
    .inputs(ore('componentResistor') * 6)
    .inputs(ore('componentCapacitorMedium') * 2)
    .inputs(ore('componentTransistor') * 8)
    .inputs(metaitem('component.protector_circuit'))
    .inputs(metaitem('component.op_amp'))
    .inputs(metaitem('component.diode.zener'))
    .inputs(metaitem('component.heat_sink'))
    .inputs(metaitem('component.inductor'))
    .inputs(ore('wireFineGold') * 6)
    .inputs(metaitem('circuit_board.good'))
    .fluidInputs(fluid('soldering_alloy') * 72)
    .outputs(metaitem('circuit.power.hv') * 2)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

