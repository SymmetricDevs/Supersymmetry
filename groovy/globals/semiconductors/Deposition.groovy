package globals.semiconductors

import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

import gregtech.api.metatileentity.multiblock.CleanroomType

class Deposition {

    // Thermal oxidation of silicon dioxide

    static void generateSiliconDioxideGrowthRecipe(String input, String output, int duration, boolean wet, int metacircuit = 1) {
        def growthRecipe = TUBE_FURNACE.recipeBuilder()
            .circuitMeta(metacircuit)
            .inputs(metaitem(input))
            .fluidInputs(fluid('oxygen') * 100)
            .outputs(metaitem(output))
            .cleanroom(CleanroomType.CLEANROOM)
            .duration(duration)
            .EUt(VA[HV])

        if (wet) {
            growthRecipe.fluidInputs(fluid('ultrapure_steam') * 200)
            growthRecipe.fluidOutputs(fluid('hydrogen') * 200)
        }
        
        growthRecipe.buildAndRegister();
    }

    // Evaporation

    public static class EvaporationSource {
        String material
        int voltageTier

        EvaporationSource(String material, int voltageTier) {
            this.material = material
            this.voltageTier = voltageTier
        }

        def generateRecipe(String input, String product, int duration, boolean cleanroom) {
            def evaporationRecipe = EVAPORATION_DEPOSITION.recipeBuilder()
                .inputs(metaitem(input))
                .inputs(ore('nugget' + this.material.split('_').collect { it.capitalize() }.join('')))
                .outputs(metaitem(product))
                .duration(duration)
                .EUt(VA[this.voltageTier])
                
            if (cleanroom) {evaporationRecipe.cleanroom(CleanroomType.CLEANROOM)}
            evaporationRecipe.buildAndRegister();
        }
    }

    public static final evaporationSources = [
        new EvaporationSource("aluminium", MV),
        new EvaporationSource("gold_antimony", MV),
        new EvaporationSource("silver", HV),
    ]

    static void generateEvaporationRecipe(String input, String product, int duration, String targetMaterial, boolean cleanroom) {
        for (evaporationSource in evaporationSources) {
            if (evaporationSource.material == targetMaterial)
                evaporationSource.generateRecipe(input, product, duration, cleanroom)
        }
    }

    /* Sputtering
     Data for important applications
    // Ti-Ni/Pd-Ag metallization for n-doped substrates.
    Ti: 1-3 min
    Ni: 3-6 min
    Pd: 1-3 min
    Ag: 4-8 min
    // Contacts/interconnects
    Al: 10-25 min
    Cu: 
    Au:
    W:
    // Target lifetimes
    Ti/W: 2000+ hours
    Ni: 500-1000 hours
    Pd/Au/Ag: 100-300 hours
    Si: 100-200 hours
    Al/Cu: 100-500 hours*/

    public static class SputteringTarget {
        String targetMaterial
        int voltageTier
        float consumptionRate

        SputteringTarget(String targetMaterial, int voltageTier, float consumptionRate) {
            this.targetMaterial = targetMaterial
            this.voltageTier = voltageTier
            this.consumptionRate = consumptionRate // per tick of duration
        }

        def calculateReuseChance(int duration) {
            return Math.max(1, (10000 - ((int) (consumptionRate * duration))))
        }

        def generateRecipe(String input, String product, int duration) { // For standalone sputtering (no co-sputtering or sequential sputtering)
            def reuseChance = Math.max(1, (10000 - ((int) (consumptionRate * duration))))

            SPUTTERING.recipeBuilder()
                .inputs(metaitem(input))
                .inputs(metaitem('target.' + this.targetMaterial))
                .outputs(metaitem(product))
                .chancedOutput(metaitem('target.' + this.targetMaterial), reuseChance, 0)
                .cleanroom(CleanroomType.CLEANROOM)
                .duration(duration)
                .EUt(VA[this.voltageTier])
                .buildAndRegister();
        }
    }

    public static final sputteringTargets = [
        'aluminium': new SputteringTarget("aluminium", MV, 0.025), // corresponds to ~300 hours irl
        'copper': new SputteringTarget("copper", HV, 0.025),
        'titanium': new SputteringTarget("titanium", HV, 0.00375),
        'nickel': new SputteringTarget("nickel", HV, 0.008),
        'silver': new SputteringTarget("silver", HV, 0.0375),
        'gold': new SputteringTarget("gold", MV, 0.0375),
        'palladium': new SputteringTarget("palladium", EV, 0.0375),
        'tungsten': new SputteringTarget("tungsten", EV, 0.00375),
        'antimony': new SputteringTarget("antimony", MV, 0.025),
        'silicon': new SputteringTarget("silicon", MV, 0.05),
        'platinum': new SputteringTarget("platinum", EV, 0.025),
        'tantalum': new SputteringTarget("tantalum", EV, 0.00375),
        'chromium': new SputteringTarget("chromium", MV, 0.01),
        'tantalum_nitride': new SputteringTarget("tantalum_nitride", EV, 0.0075),
        'cobalt': new SputteringTarget("cobalt", HV, 0.008)
    ]

    static void generateSputteringRecipe(String input, String product, int duration, String targetMaterial) {
        def sputteringTarget = sputteringTargets[targetMaterial]
        if (sputteringTarget == null) {
            log.warn("Material " + targetMaterial + " not defined as a sputtering target. No recipe is generated")
            return
        }
        sputteringTarget.generateRecipe(input, product, duration)
    }

    record TargetName(String name, String ore_name) {}
    public static final targetNames = [
        new TargetName("aluminium", "Aluminium"),
        new TargetName("copper", "Copper"),
        new TargetName("titanium", "Titanium"),
        new TargetName("nickel", "Nickel"),
        new TargetName("silver", "Silver"),
        new TargetName("gold", "Gold"),
        new TargetName("palladium", "Palladium"),
        new TargetName("tungsten", "Tungsten"),
        new TargetName("antimony", "Antimony"),
        new TargetName("silicon", "HighPuritySilicon"),
        new TargetName("platinum", "Platinum"),
        new TargetName("tantalum", "Tantalum"),
        new TargetName("chromium", "Chrome"),
        new TargetName("tantalum_nitride", "TantalumNitride"),
        new TargetName("cobalt", "Cobalt")
    ]
    
    record InertGasHIP(String name, int amount_required, int duration) {}
    public static final inertGasesHIP = [
        new InertGasHIP('nitrogen', 200, 2),
        new InertGasHIP('argon', 100, 1)
    ]

    static void generateSputteringTargetRecipes() {
        for (target in targetNames) {
            for (gasses in inertGasesHIP) {
                HOT_ISOSTATIC_PRESS.recipeBuilder()
                    .notConsumable(metaitem('shape.mold.target'))
                    .inputs(ore("dust" + target.ore_name))
                    .fluidInputs(fluid(gasses.name) * gasses.amount_required)
                    .outputs(metaitem("target." + target.name))
                    .duration(20 * gasses.duration)
                    .EUt(VA[MV])
                    .buildAndRegister()
            }

            FORMING_PRESS.recipeBuilder()
                .notConsumable(metaitem('shape.mold.target'))
                .inputs(ore("dust" + target.ore_name) * 2)
                .notConsumable(ore('springEarly'))
                .outputs(metaitem("target." + target.name))
                .duration(800)
                .EUt(VA[HV])
                .buildAndRegister()
        }
    }


    // feed keys as material paired with duration, for co-sputtering and sequential sputtering
    static void generateSputteringRecipe(String input, String product, Map targetDurationMap) {
        int totalDuration = 0
        int power = 0

        def sputteringRecipe = SPUTTERING.recipeBuilder()
            .inputs(metaitem(input))
            .outputs(metaitem(product))
            .cleanroom(CleanroomType.CLEANROOM)
        
        for (pair in targetDurationMap) {
            String material = pair.key
            int duration = pair.value
            totalDuration += duration
            
            def sputteringTarget = sputteringTargets[material]
            if (sputteringTarget == null) {
                log.warn("Material " + material + " not defined as a sputtering target. No recipe is generated")
                return
            }
            power = Math.max(power, VA[sputteringTarget.voltageTier])
            sputteringRecipe.inputs(metaitem('target.' + material))
            sputteringRecipe.chancedOutput(metaitem('target.' + material), sputteringTarget.calculateReuseChance(duration), 0)
        }

        sputteringRecipe.duration(totalDuration).EUt(power).buildAndRegister();
    }

    static void generateSinteringRecipe(String input, String product, int duration, int voltageTier) {
        RESISTANCE_FURNACE.recipeBuilder()
            .notConsumable(ore('springCupronickel'))
            .inputs(metaitem(input))
            .fluidInputs(fluid('forming_gas') * 100)
            .outputs(metaitem(product))
            .cleanroom(CleanroomType.CLEANROOM)
            .duration(duration)
            .EUt(VA[voltageTier])
            .buildAndRegister();
    }

    public static class cvdRecipe {
        Map inputs
        Map offgases
        int voltageTier
        int duration
        int molar_volume
        double moles

        cvdRecipe(Map in_, Map out, int vt, int duration, int mv, double moles) {
            this.inputs = in_
            this.offgases = out
            this.voltageTier = vt
            this.duration = duration
            this.molar_volume = mv
            this.moles = moles
        }

        def generateRecipe(String input, String product, double thickness) {
            def tmp = CVD.recipeBuilder()
                .inputs(metaitem(input));
            for (gas in this.inputs) {
                tmp.fluidInputs(fluid(gas.key) * (int) (Math.max(gas.value * thickness / this.molar_volume, 1)))
            }
            for (offgas in this.offgases) {
                tmp.fluidOutputs(fluid(offgas.key) * (int) (Math.max(offgas.value * thickness / this.molar_volume, 1)))
            }

            tmp.outputs(metaitem(product))
                .duration((int) Math.min(Math.max((duration * thickness * 0.5 * (this.molar_volume * this.moles)), 1), 500))
                .EUt(VA[this.voltageTier])
                .buildAndRegister()
        }
    }

    public static final cvdRecipes = [
        "silicon": new cvdRecipe(['silane' : 5, 'hydrogen' : 50], ['hydrogen' : 70], HV, 10, 12, 0.005), // LPCVD in H2 carrier gas
        "n_doped_silicon": new cvdRecipe(['silane' : 49, 'phosphine' : 1, 'hydrogen' : 501], ['hydrogen' : 700], HV, 100, 12, 0.05), // LPCVD in H2 carrier gas with 2% PH3 for n-type doping
        "p_doped_silicon": new cvdRecipe(['silane' : 99, 'diborane' : 1, 'hydrogen' : 998], ['hydrogen' : 1400], HV, 100, 12, 0.1), // LPCVD in H2 carrier gas with 2% B2H6 for p-type doping
        "silicon_germanium": new cvdRecipe(['germane' : 5, 'silane' : 5, 'hydrogen' : 100], ['hydrogen' : 140], EV, 20, 13, 0.01), // SiGe LPCVD in H2 carrier gas
        "silicon_nitride.silane": new cvdRecipe(['silane' : 15, 'ammonia' : 20, 'hydrogen' : 350], ['hydrogen' : 470], HV, 50, 44, 0.005), // Silane LPCVD in H2 carrier gas with NH3
        "silicon_dioxide.teos": new cvdRecipe(['tetraethyl_orthosilicate' : 5], ['diethyl_ether' : 10], EV, 5, 23, 0.005), // LPCVD via TEOS decomposition
        "silicon_dioxide.silane": new cvdRecipe(['silane' : 5, 'oxygen' : 20], ['steam' : 10], HV, 15, 23, 0.005),  // LPCVD in O2 carrier gas via silane oxidation
        "fluorosilicate_glass": new cvdRecipe(['silane' : 15, 'silicon_tetrafluoride' : 5, 'oxygen' : 90], ['corrosive_gas' : 100], HV, 20, 23, 0.01), // PECVD in O2 carrier gas, SiF4 as fluorine source
        "phosphosilicate_glass": new cvdRecipe(['silane' : 18, 'phosphine' : 2, 'oxygen' : 80], ['steam' : 39], HV, 40, 23, 0.02), // PECVD in O2 carrier gas, PH3 as phosphorus source
        "borophosphosilicate_glass": new cvdRecipe(['tetraethyl_orthosilicate': 20, 'triethyl_borate': 2, 'triethyl_phosphate': 2, 'ozone': 60], ['waste_gas' : 80], HV, 40, 23, 0.024), // PECVD in O3 carrier gas TEB/TEP with for boron and phosphorus doping
        "tungsten": new cvdRecipe(['tungsten_hexafluoride' : 5, 'hydrogen' : 50], ['corrosive_gas' : 50], EV, 100, 10, 0.005), //  LPCVD via WF6 reduction in H2 carrier gas
        "titanium_nitride": new cvdRecipe(['titanium_tetrachloride' : 3, 'ammonia' : 4, 'nitrogen' : 48], ['corrosive_gas' : 60], HV, 80, 12, 0.003), // CVD via TiCl4 and NH3 reaction, with N2 carrier
        "silicon_oxycarbide_hydride": new cvdRecipe(['diethoxymethylsilane' : 5, 'alpha_terpinene' : 5, 'helium' : 50], ['corrosive_gas' : 50], EV, 30, 23, 0.005), // PECVD via DEMS decomposition in He carrier gas.
        "silicon_oxynitride": new cvdRecipe(['silane': 5, 'ammonia': 10 , 'nitrous_oxide': 5, 'nitrogen': 60], ['waste_gas' : 300], EV, 30, 36, 0.0025), // PECVD via silane, ammonia, and nitrous oxide reaction.
        "germanium": new cvdRecipe(['germane' : 10, 'hydrogen' : 100], ['hydrogen' : 140], EV, 20, 14, 0.01),
        "indium_gallium_phosphide": new cvdRecipe(['trimethyl_indium' : 10, 'trimethyl_gallium' : 10, 'phosphine' : 20, 'hydrogen' : 100], ['hydrogen' : 100, 'methane' : 60], HV, 40, 13, 0.04),
        "indium_gallium_phosphide.be_doped": new cvdRecipe(['trimethyl_indium' : 50, 'trimethyl_gallium' : 50, 'phosphine' : 100, 'hydrogen' : 500, 'bismethylcyclopentadienyl_beryllium' : 1], ['hydrogen' : 500, 'methane' : 300], HV, 40, 13, 0.2),
        "indium_aluminium_phosphide": new cvdRecipe(['trimethyl_indium' : 10, 'trimethylaluminium' : 10, 'phosphine' : 20, 'hydrogen' : 100], ['hydrogen' : 100, 'methane' : 60], HV, 40, 13, 0.04),
        "gallium_arsenide": new cvdRecipe(['trimethyl_gallium' : 10, 'arsine' : 10, 'hydrogen' : 100], ['hydrogen' : 100, 'methane' : 30], HV, 25, 13, 0.02),
        "gallium_arsenide.be_doped": new cvdRecipe(['trimethyl_gallium' : 50, 'arsine' : 50, 'hydrogen' : 500, 'bismethylcyclopentadienyl_beryllium' : 1], ['hydrogen' : 500, 'methane' : 150], HV, 25, 13, 0.1),
    ]

    static void generateChemicalVaporDepositionRecipe(String input, String product, double thickness, String recipe) {
            def cvd_process = cvdRecipes[recipe]
            if (cvd_process == null) {
            log.infoMC("cvd recipe for " + recipe + " does not exist")
        } else {
            cvd_process.generateRecipe(input, product, thickness)
        }
    }

    public static class aldRecipe extends cvdRecipe {
        Map purgeGas

        aldRecipe(Map in_, Map out, Map purgeGas, int vt, int dur, int mv, double moles) {
            super(in_, out, vt, dur, mv, moles)
            this.purgeGas = purgeGas
        }

        def generateRecipe(String input, String product, double thickness) {
            def tmp = ALD.recipeBuilder()
                .inputs(metaitem(input));
            for (gas in this.inputs) {
                tmp.fluidInputs(fluid(gas.key) * (int) (Math.max(gas.value * thickness / this.molar_volume, 1)))
            }
            for (purge in this.purgeGas) {
                    tmp.fluidInputs(fluid(purge.key) * (int) (Math.max(purge.value * thickness / this.molar_volume, 1)))
            }
            for (offgas in this.offgases) {
                tmp.fluidOutputs(fluid(offgas.key) * (int) (Math.max(offgas.value * thickness / this.molar_volume, 1)))
            }

            tmp.outputs(metaitem(product))
                .duration((int) Math.min(Math.max((duration * thickness * 0.4 * (this.molar_volume * this.moles)), 1), 500))
                .EUt(VA[this.voltageTier])
                .buildAndRegister()
        }
    }

    public static final aldRecipes = [
        "titanium_nitride": new aldRecipe(['titanium_tetrachloride' : 3, 'ammonia' : 4], ['corrosive_gas' : 60], ['nitrogen' : 48], EV, 200, 12, 0.003), // ALD via TiCl4 and NH3 reaction
        "titanium_aluminide": new aldRecipe(['titanium_tetrachloride' : 5, 'trimethylaluminium' : 5], ['corrosive_gas' : 65], ['nitrogen' : 50], EV, 200, 12, 0.003), // ALD via TiCl4 and TMA reaction
        "hafnium_dioxide" : new aldRecipe(['tetrakis_dimethylamido_hafnium' : 5, 'water' : 10], ['dimethylamine' : 20, 'nitrogen' : 50], ['nitrogen' : 50], EV, 200, 12, 0.003), // ALD via Hf(NMe2)4 and H2O reaction
        "silicon_nitride": new aldRecipe(['bis_diethylamino_silane' : 3, 'ammonia' : 4], ['diethylamine' : 6, 'hydrogen' : 6], ['nitrogen' : 48], EV, 200, 12, 0.003), // ALD via H2Si(NEt2)2 and NH3 reaction
        "zirconia": new aldRecipe(['tetrakis_dimethylamido_zirconium' : 5, 'ozone' : 20], ['waste_gas' : 60], ['nitrogen' : 50], EV, 200, 12, 0.003), // ALD via Zr(NMe2)4 and O3 reaction
        "alumina": new aldRecipe(['trimethylaluminium' : 10, 'ozone' : 15], ['waste_gas' : 40], ['nitrogen' : 50], EV, 200, 12, 0.003) // ALD via TMA and O3 reaction
    ]

    // ALD
    static void generateAtomicLayerDepositionRecipe(String input, String product, double thickness, String recipe) {
        def ald_process = aldRecipes[recipe]
        if (ald_process == null) {
            log.infoMC("ald recipe for " + recipe + " does not exist")
        } else {
            ald_process.generateRecipe(input, product, thickness)
        }
    }
}
