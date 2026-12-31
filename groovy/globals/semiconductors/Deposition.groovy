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
        'gold_germanium': new SputteringTarget("gold_germanium", MV, 0.0375),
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
        new TargetName("gold_germanium", "GoldGermanium"),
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
        Map reactants // baseline consumption, scales with thickness. value: L
        Map carriers // consumption scales w/ duration/thickness, value: L/s
        Map offgases // consumption scales w/ duration/thickness, value: L/s
        int voltageTier
        int deposition_rate // measured in nm/s
        int parallels = 1 // # of wafers processed per recipe
        int minimum_duration = 5 // measured in s

        cvdRecipe(Map reactants, Map carriers, Map offgases, int vt, int deposition_rate) {
            this.reactants = reactants
            this.carriers = carriers
            this.offgases = offgases 
            this.voltageTier = vt
            this.deposition_rate = deposition_rate
        }

        // thickness in nm, duration in s
        def generateRecipe(String input, String output, double thickness, boolean small) {
            def duration = Math.max((thickness / deposition_rate), minimum_duration)
            def area_factor = small ? 0.5 : 1
            def reactant_scale = Math.max((area_factor * parallels * (thickness - 1000) / 1000), 1)
            
            def tmp = CVD.recipeBuilder()
                .inputs(metaitem(input) * this.parallels)
                .outputs(metaitem(output) * this.parallels)

            for (reactant in this.reactants) {
                tmp.fluidInputs(fluid(reactant.key) * (int) Math.round(reactant.value * reactant_scale))
            }

            for (carrier in this.carriers) {
                tmp.fluidInputs(fluid(carrier.key) * (int) Math.round(carrier.value * duration * area_factor))
            }

            for (offgas in this.offgases) {
                tmp.fluidOutputs(fluid(offgas.key) * (int) Math.round(offgas.value * duration * area_factor))
            }

            tmp.duration((int) Math.round(duration * 20))
                .EUt(VA[this.voltageTier])
                .cleanroom(CleanroomType.CLEANROOM)
                .buildAndRegister()
        }
    }

    // Low pressure chemical vapor deposition, high parallel capability, less carrier gas consumption, slower deposition.
    public static class lpcvdRecipe extends cvdRecipe {
        lpcvdRecipe(Map reactants, Map carriers, Map offgases, int vt, int deposition_rate) {
            super(reactants, carriers, offgases, vt, deposition_rate)
            this.parallels = 10 // LPCVD machines can process multiple wafers at once.
            this.minimum_duration = 20
        }
    }

    public static final cvdRecipes = [
        // ---- IV semiconductors ----
        // Dopant concentrations measured as molar ratio to moles of solid deposited.

        // Silicon
        "silicon": new lpcvdRecipe(['silane' : 100], ['hydrogen' : 100], ['flammable_gas' : 100], HV, 50), // LPCVD in H2 carrier gas
        "lightly_n_doped_silicon": new lpcvdRecipe(['silane' : 100, 'diluted_phosphine' : 0.2], ['hydrogen' : 100], ['flammable_gas' : 100], HV, 50), // LPCVD in H2 carrier gas with 0.2 ppm PH3 for n- drift doping (~10^16 sites/cm^3) | WARNING: DO NOT USE FOR THIN LAYERS < 3000 nm, PHOSPHINE ROUNDS TO ZERO.
        "n_doped_silicon": new lpcvdRecipe(['silane' : 100, 'diluted_phosphine' : 2], ['hydrogen' : 100], ['flammable_gas' : 100], HV, 50), // LPCVD in H2 carrier gas with 2 ppm PH3 for n-type doping (~10^17 sites/cm^3)
        "ultra_heavily_n_doped_silicon": new lpcvdRecipe(['silane' : 100, 'diluted_phosphine' : 200], ['hydrogen' : 100], ['flammable_gas' : 100], HV, 50), // LPCVD in H2 carrier gas with 200 ppm PH3 for n++ doping (~10^19 sites/cm^3)
        "p_doped_silicon": new lpcvdRecipe(['silane' : 100, 'diluted_diborane' : 1], ['hydrogen' : 100], ['flammable_gas' : 100], HV, 50), // LPCVD in H2 carrier gas with 1 ppm B2H6 for p-type doping (~10^17 sites/cm^3)
        
        // Germanium
        "silicon_germanium": new lpcvdRecipe(['germane' : 50, 'silane' : 50], ['hydrogen' : 100], ['flammable_gas' : 100], EV, 40), // SiGe LPCVD in H2 carrier gas
        "germanium": new lpcvdRecipe(['germane' : 100], ['hydrogen' : 100], ['flammable_gas' : 100], EV, 40), // Ge LPCVD in H2 carrier gas
        //"heavily_n_doped_germanium": new lpcvdRecipe(['germane' : 100, 'diluted_phosphine' : 200], ['hydrogen' : 100], ['flammable_gas' : 100], EV, 40), // LPCVD in H2 carrier gas with 200 ppm PH3 for n+ doping (~10^18 sites/cm^3)
        
        // ---- III-V semiconductors ----

        // Gallium arsenide
        "gallium_arsenide": new cvdRecipe(['trimethylgallium' : 100, 'arsine' : 100], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas
        "n_doped_gallium_arsenide": new cvdRecipe(['trimethylgallium' : 100, 'arsine' : 100, 'diluted_silane' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas with 50 ppm SiH4 for n-type doping (~10^17 sites/cm^3)
        "ultra_heavily_n_doped_gallium_arsenide": new cvdRecipe(['trimethylgallium' : 100, 'arsine' : 100, 'diluted_diethyltelluride' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas with 500 ppm DETe for n++ doping (~10^18 sites/cm^3)
        "p_doped_gallium_arsenide": new cvdRecipe(['trimethylgallium' : 100, 'arsine' : 100, 'diluted_diethylzinc' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas with 5 ppm DEZn for p-type doping (~10^17 sites/cm^3)
        "ultra_heavily_p_doped_gallium_arsenide": new cvdRecipe(['trimethylgallium' : 100, 'arsine' : 100, 'diluted_carbon_tetrabromide' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas with 5000 ppm CBr for p++ doping (~10^19 sites/cm^3)
        
        // Aluminium gallium arsenide
        "ultra_heavily_p_doped_aluminium_gallium_arsenide": new cvdRecipe(['trimethylaluminium' : 30, 'trimethylgallium' : 70, 'arsine' : 100, 'diluted_carbon_tetrabromide' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas with 5000 ppm CBr for p++ doping (~10^19 sites/cm^3)

        // Indium gallium phosphide
        "indium_gallium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylgallium' : 50, 'phosphine' : 100], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100),
        "n_doped_indium_gallium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylgallium' : 50, 'phosphine' : 100, 'diluted_silane' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 50 ppm SiH4 for n-type doping (~10^17 sites/cm^3)
        "heavily_n_doped_indium_gallium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylgallium' : 50, 'phosphine' : 100, 'diluted_silane' : 50], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 500 ppm SiH4 for n++ doping (~10^18 sites/cm^3)
        "ultra_heavily_n_doped_indium_gallium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylgallium' : 50, 'phosphine' : 100, 'diluted_diethyltelluride' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 500 ppm DETe for n++ doping (~10^19 sites/cm^3)
        "p_doped_indium_gallium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylgallium' : 50, 'phosphine' : 100, 'diluted_diethylzinc' : 5], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 5 ppm DEZn for p-type doping (~10^17 sites/cm^3)
        "heavily_p_doped_indium_gallium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylgallium' : 50, 'phosphine' : 100, 'diluted_diethylzinc' : 50], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 50 ppm DEZn for p+ doping (~10^18 sites/cm^3)

        // Indium aluminium phosphide
        "indium_aluminium_phosphide": new cvdRecipe(['trimethylindium' : 50, 'trimethylaluminium' : 50, 'phosphine' : 100], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100),
        "heavily_n_doped_aluminium_indium_phosphide": new cvdRecipe(['trimethylaluminium' : 50, 'trimethylindium' : 50, 'phosphine' : 100, 'diluted_silane' : 50], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 500 ppm for n+ doping (~10^18 sites/cm^3)
        "heavily_p_doped_aluminium_indium_phosphide": new cvdRecipe(['trimethylaluminium' : 50, 'trimethylindium' : 50, 'phosphine' : 100, 'diluted_diethylzinc' : 50], ['hydrogen' : 200], ['corrosive_gas' : 200], HV, 100), // MOCVD in H2 carrier gas in 50 ppm for p+ doping (~10^18 sites/cm^3)
    
        // ---- Transition metal elements and compounds ----

        "tungsten": new lpcvdRecipe(['tungsten_hexafluoride' : 50], ['hydrogen' : 100], ['corrosive_gas' : 100], EV, 25), //  LPCVD via WF6 reduction in H2 carrier gas
        "titanium_nitride": new cvdRecipe(['titanium_tetrachloride' : 30, 'ammonia' : 40], ['nitrogen' : 100], ['corrosive_gas' : 100], HV, 80), // CVD via TiCl4 and NH3 reaction, with N2 carrier
        
        // ---- Silicon compounds ----

        // Silicate glasses
        "silicon_dioxide.teos": new lpcvdRecipe([:], ['tetraethyl_orthosilicate' : 50], ['flammable_gas' : 100], EV, 100), // LPCVD via TEOS decomposition
        "silicon_dioxide.silane": new lpcvdRecipe(['silane' : 50], ['oxygen' : 100], ['flammable_gas' : 100], HV, 50),  // LPCVD in O2 carrier gas via silane oxidation
        "fluorosilicate_glass": new cvdRecipe(['silane' : 36, 'silicon_tetrafluoride' : 12], ['oxygen' : 100], ['corrosive_gas' : 100], HV, 200), // PECVD in O2 carrier gas, SiF4 as fluorine source
        "phosphosilicate_glass": new cvdRecipe(['silane' : 36, 'phosphine' : 4], ['oxygen' : 80], ['corrosive_gas' : 80], HV, 200), // PECVD in O2 carrier gas, PH3 as phosphorus source
        "borophosphosilicate_glass": new cvdRecipe(['tetraethyl_orthosilicate': 40, 'triethyl_borate': 4, 'triethyl_phosphate': 4], ['ozone': 60], ['corrosive_gas' : 60], HV, 200), // PECVD in O3 carrier gas TEB/TEP with for boron and phosphorus doping
        
        // Other silicon compounds
        "silicon_oxycarbide_hydride": new cvdRecipe(['diethoxymethylsilane' : 5, 'alpha_terpinene' : 5], ['helium' : 50], ['flammable_gas' : 50], EV, 200), // PECVD via DEMS decomposition in He carrier gas.
        "silicon_oxynitride": new cvdRecipe(['silane': 5, 'ammonia': 10 , 'nitrous_oxide': 5], ['nitrogen': 60], ['corrosive_gas' : 60], EV, 200), // PECVD via silane, ammonia, and nitrous oxide reaction.
        "silicon_nitride.silane": new lpcvdRecipe(['silane' : 15, 'ammonia' : 20], ['hydrogen' : 350], ['flammable_gas' : 350], HV, 50), // Silane LPCVD in H2 carrier gas with NH3
    ]

    static void generateChemicalVaporDepositionRecipe(String input, String product, double thickness, String recipe, boolean small = false) {
            def cvd_process = cvdRecipes[recipe]
            if (cvd_process == null) {
            log.infoMC("cvd recipe for " + recipe + " does not exist")
        } else {
            cvd_process.generateRecipe(input, product, thickness, small)
        }
    }

    public static class aldRecipe extends cvdRecipe {
        aldRecipe(Map reactants, Map carriers, Map offgases, int vt, int deposition_rate) {
            super(reactants, carriers, offgases, vt, deposition_rate)
            this.minimum_duration = 10 // measured in s
        }

        def generateRecipe(String input, String output, double thickness, boolean small) {
            def duration = Math.max((thickness / deposition_rate), minimum_duration)
            def area_factor = small ? 0.5 : 1
            
            def tmp = ALD.recipeBuilder()
                .inputs(metaitem(input) * this.parallels)
                .outputs(metaitem(output) * this.parallels)

            for (reactant in this.reactants) {
                tmp.fluidInputs(fluid(reactant.key) * (int) Math.round(reactant.value * duration * area_factor))
            }

            for (carrier in this.carriers) {
                tmp.fluidInputs(fluid(carrier.key) * (int) Math.round(carrier.value * duration * area_factor))
            }

            for (offgas in this.offgases) {
                tmp.fluidOutputs(fluid(offgas.key) * (int) Math.round(offgas.value * duration * area_factor))
            }

            tmp.duration((int) Math.round(duration * 20))
                .EUt(VA[this.voltageTier])
                .cleanroom(CleanroomType.CLEANROOM)
                .buildAndRegister()
        }
    }

    public static final aldRecipes = [
        "titanium_nitride": new aldRecipe(['titanium_tetrachloride' : 3, 'ammonia' : 4], ['nitrogen' : 60], ['corrosive_gas' : 60], EV, 10), // ALD via TiCl4 and NH3 reaction
        "titanium_aluminide": new aldRecipe(['titanium_tetrachloride' : 5, 'trimethylaluminium' : 5], ['nitrogen' : 50], ['corrosive_gas' : 50], EV, 10), // ALD via TiCl4 and TMA reaction
        "hafnium_dioxide" : new aldRecipe(['tetrakis_dimethylamido_hafnium' : 5, 'water' : 10], ['nitrogen' : 50], ['corrosive_gas' : 50], EV, 10) // ALD via Hf(NMe2)4 and H2O reaction
        "silicon_nitride": new aldRecipe(['bis_diethylamino_silane' : 3, 'ammonia' : 4], ['diethylamine' : 6, 'hydrogen' : 6], ['nitrogen' : 48], EV, 200, 12, 0.003), // ALD via H2Si(NEt2)2 and NH3 reaction
        "zirconia": new aldRecipe(['tetrakis_dimethylamido_zirconium' : 5, 'ozone' : 20], ['waste_gas' : 60], ['nitrogen' : 50], EV, 200, 12, 0.003), // ALD via Zr(NMe2)4 and O3 reaction
        "alumina": new aldRecipe(['trimethylaluminium' : 10, 'ozone' : 15], ['waste_gas' : 40], ['nitrogen' : 50], EV, 200, 12, 0.003) // ALD via TMA and O3 reaction
    ]

    // ALD
    static void generateAtomicLayerDepositionRecipe(String input, String product, double thickness, String recipe, boolean small = false) {
        def ald_process = aldRecipes[recipe]
        if (ald_process == null) {
            log.infoMC("ald recipe for " + recipe + " does not exist")
        } else {
            ald_process.generateRecipe(input, product, thickness, small)
        }
    }
}

