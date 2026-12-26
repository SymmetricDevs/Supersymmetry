import static prePostInit.Recipemaps.*
import static gregtech.api.GTValues.*

// Alumina supports

ROASTER.recipeBuilder()
    .inputs(ore('dustBoehmite') * 8)
    .outputs(metaitem('dustGammaAlumina') * 5)
    .fluidOutputs(fluid('dense_steam') * 1000)
    .duration(400)
    .EUt(VA[MV])
    .buildAndRegister()

BALL_MILL.recipeBuilder()
    .inputs(ore('dustGammaAlumina'))
    .outputs(metaitem('dustFineGammaAlumina'))
    .duration(40)
    .EUt(VA[LV])
    .buildAndRegister()

    // Pt/Al2O3

    MIXER.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 45)
        .fluidInputs(fluid('chloroplatinic_acid_solution') * 4000)
        .fluidInputs(fluid('distilled_water') * 2000)
        .outputs(metaitem('dustSupportedPlatinumChloride') * 45)
        .duration(100)
        .EUt(VA[MV])
        .buildAndRegister()

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustSupportedPlatinumChloride') * 45)
        .fluidInputs(fluid('hydrogen') * 4000)
        .outputs(metaitem('dustSupportedPlatinum') * 9)
        .fluidOutputs(fluid('hydrochloric_acid') * 6000)
        .duration(100)
        .EUt(VA[HV])
        .buildAndRegister()

    // Pd/Al2O3

    MIXER.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 45)
        .fluidInputs(fluid('tetrachloropalladic_ii_acid_solution') * 8000)
        .outputs(metaitem('dustSupportedPalladiumChloride') * 45)
        .duration(100)
        .EUt(VA[MV])
        .buildAndRegister()

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustSupportedPalladiumChloride') * 45)
        .fluidInputs(fluid('hydrogen') * 2000)
        .outputs(metaitem('dustSupportedPalladium') * 9)
        .fluidOutputs(fluid('diluted_hydrochloric_acid') * 8000)
        .duration(100)
        .EUt(VA[MV])
        .buildAndRegister()

    // Ni/Al2O3

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 5)
        .fluidInputs(fluid('nickel_nitrate_solution') * 100)
        .fluidInputs(fluid('hydrogen') * 100)
        .outputs(metaitem('dustSupportedNickel'))
        .fluidOutputs(fluid('diluted_nitric_acid') * 200)
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

    ROASTER.recipeBuilder()
        .inputs(ore('dustSupportedNickel'))
        .fluidInputs(fluid('hydrogen_sulfide') * 100)
        .outputs(metaitem('dustHydrotreatingCatalyst'))
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

    // Ag/Al2O3

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 5)
        .fluidInputs(fluid('silver_nitrate_solution') * 100)
        .fluidInputs(fluid('ammonia_solution') * 200)
        .outputs(metaitem('dustSupportedSilver'))
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

    // Cr2O3/Al2O3

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 5)
        .fluidInputs(fluid('chromium_iii_nitrate_solution') * 300)
        .fluidInputs(fluid('hydrogen_fluoride') * 100)
        .outputs(metaitem('dustSupportedChromiumIiiOxide'))
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

    // Mo-V oxide/Al2O3

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 5)
        .fluidInputs(fluid('ammonium_molybdate_solution') * 100)
        .inputs(ore('dustAmmoniumMetavanadate'))
        .outputs(metaitem('dustSupportedMolybdenumVanadiumOxide'))
        .duration(200)
        .EUt(VA[MV])
        .buildAndRegister()

    // Co-Mo oxide/Al2O3

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustFineGammaAlumina') * 5)
        .fluidInputs(fluid('ammonium_molybdate_solution') * 100)
        .fluidInputs(fluid('cobalt_ii_nitrate_solution') * 25)
        .outputs(metaitem('dustSupportedCobaltMolybdenumOxide'))
        .duration(200)
        .EUt(VA[MV])
        .buildAndRegister()

// Silica supports

    // AlCl3

    DISTILLERY.recipeBuilder()
        .fluidInputs(fluid('aluminium_chloride_solution') * 3000)
        .outputs(metaitem('dustAluminiumHydroxide') * 7)
        .fluidOutputs(fluid('hydrochloric_acid') * 3000)
        .EUt(VA[LV])
        .duration(20)
        .buildAndRegister()

    BR.recipeBuilder()
        .inputs(ore('dustTinyAluminiumChloride'))
        .fluidInputs(fluid('toluene') * 100)
        .inputs(ore('dustSilicaGel'))
        .outputs(metaitem('dustSupportedAluminiumChloride'))
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

    // Copper

    CHEMICAL_BATH.recipeBuilder()
        .fluidInputs(fluid('copper_ii_nitrate_solution') * 250)
        .inputs(ore('dustSilicaGel'))
        .outputs(metaitem('dustCopperImpregnatedSilica'))
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

    REACTION_FURNACE.recipeBuilder()
        .inputs(ore('dustCopperImpregnatedSilica'))
        .fluidInputs(fluid('hydrogen') * 500)
        .outputs(metaitem('dustSupportedCopper'))
        .fluidOutputs(fluid('dense_steam') * 500)
        .duration(100)
        .EUt(VA[LV])
        .buildAndRegister()

// Activated carbon supports

    // Pd/C

    BR.recipeBuilder()
        .inputs(ore('dustPalladiumChlorideDihydrate'))
        .inputs(ore('dustActivatedCarbon') * 4)
        .fluidInputs(fluid('deionized_water') * 250)
        .fluidInputs(fluid('formaldehyde') * 50)
        .outputs(metaitem('dustPalladiumOnCarbon') * 4)
        .fluidOutputs(fluid('acidic_wastewater') * 1100)
        .duration(120)
        .EUt(VA[LV])
        .buildAndRegister()

    // Pt/C

    BR.recipeBuilder()
        .inputs(ore('dustActivatedCarbon') * 10)
        .inputs(ore('dustSodaAsh') * 5)
        .fluidInputs(fluid('chloroplatinic_acid_solution') * 4000)
        .fluidInputs(fluid('hydrazine') * 1000)
        .outputs(metaitem('dustPlatinumOnCarbon') * 11)
        .fluidOutputs(fluid('carbon_dioxide') * 1000)
        .fluidOutputs(fluid('acidic_wastewater') * 4000)
        .duration(120)
        .EUt(VA[LV])
        .buildAndRegister()

// Contact Process Catalyst

MIXER.recipeBuilder()
    .inputs(ore('dustTinyVanadiumPentoxide') * 3)
    .inputs(ore('dustTinyPotassiumSulfate') * 6)
    .inputs(ore('dustDiatomite') * 3)
    .outputs(metaitem('dustSupportedVanadiumPentoxide') * 4)
    .duration(29)
    .EUt(VA[LV])
    .buildAndRegister()

// Isomerization catalysts

BR.recipeBuilder()
    .inputs(ore('dustFineGammaAlumina') * 5)
    .fluidInputs(fluid('hydrogen_chloride') * 100)
    .outputs(metaitem('dustChloridedAlumina') * 5)
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

BR.recipeBuilder()
    .inputs(ore('dustZirconiumDioxide') * 3)
    .inputs(ore('dustAmmoniumHexachloroplatinate'))
    .fluidInputs(fluid('aluminium_sulfate_solution') * 6000)
    .outputs(metaitem('dustSulfatedMetalOxide'))
    .duration(100)
    .EUt(VA[LV])
    .buildAndRegister()

// Olefin condensation catalysts

    // SHOP process catalyst

    BR.recipeBuilder()
        .inputs(ore('dustNickelIiOxide') * 2)
        .fluidInputs(fluid('nitric_acid') * 2000)
        .fluidOutputs(fluid('nickel_nitrate_solution') * 1000)
        .duration(20)
        .EUt(VA[LV])
        .buildAndRegister()

    DISTILLERY.recipeBuilder()
        .fluidInputs(fluid('nickel_nitrate_solution') * 1000)
        .outputs(metaitem('dustNickelIiNitrate') * 9)
        .fluidOutputs(fluid('water') * 1000)
        .duration(20)
        .EUt(VA[LV])
        .buildAndRegister()

    BR.recipeBuilder()
        .inputs(ore('dustNickelIiNitrate') * 9)
        .fluidInputs(fluid('acetylacetone') * 2000)
        .fluidInputs(fluid('sodium_hydroxide_solution') * 2000)
        .fluidOutputs(fluid('nickel_ii_bisacetylacetonate_solution') * 2000)
        .duration(120)
        .EUt(VA[LV])
        .buildAndRegister()

    ROASTER.recipeBuilder()
        .fluidInputs(fluid('nickel_ii_bisacetylacetonate_solution') * 2000)
        .outputs(metaitem('dustNickelIiBisacetylacetonate'))
        .outputs(metaitem('dustSodiumNitrate') * 10)
        .fluidOutputs(fluid('dense_steam') * 2000)
        .duration(120)
        .EUt(VA[HV])
        .buildAndRegister()

    BR.recipeBuilder()
        .inputs(ore('dustNickelIiBisacetylacetonate'))
        .fluidInputs(fluid('cyclooctadiene') * 2000)
        .fluidInputs(fluid('triethylaluminium') * 2000)
        .outputs(metaitem('dustBiscyclooctadienenickelZero'))
        .fluidOutputs(fluid('ethane') * 1000)
        .fluidOutputs(fluid('ethylene') * 1000)
        .fluidOutputs(fluid('diethylaluminium_acetylacetonate') * 2000)
        .duration(120)
        .EUt(VA[LV])
        .buildAndRegister()

    BR.recipeBuilder()
        .fluidInputs(fluid('diethylaluminium_acetylacetonate') * 1000)
        .fluidInputs(fluid('hydrochloric_acid') * 3000)
        .fluidOutputs(fluid('aluminium_chloride_solution') * 3000)
        .fluidOutputs(fluid('acetylacetone') * 1000)
        .fluidOutputs(fluid('ethylene') * 2000)
        .duration(160)
        .EUt(VA[LV])
        .buildAndRegister()

    BR.recipeBuilder()
        .inputs(ore('dustTriphenylphosphine'))
        .fluidInputs(fluid('phosphorus_trichloride') * 500)
        .fluidOutputs(fluid('chlorodiphenylphosphine') * 1500)
        .duration(200)
        .EUt(VA[LV])
        .buildAndRegister()

    CSTR.recipeBuilder()
        .fluidInputs(fluid('chlorodiphenylphosphine') * 50)
        .fluidInputs(fluid('acetic_acid') * 50)
        .notConsumable(fluid('sodium_hydroxide_solution') * 50)
        .fluidOutputs(fluid('diphenylphosphinoacetic_acid') * 50)
        .duration(10)
        .EUt(VA[LV])
        .buildAndRegister()

    BR.recipeBuilder()
        .inputs(ore('dustBiscyclooctadienenickelZero'))
        .fluidInputs(fluid('diphenylphosphinoacetic_acid') * 1000)
        .fluidInputs(fluid('ethylene_glycol') * 1000)
        .fluidOutputs(fluid('shell_higher_olefin_catalyst_solution') * 1000)
        .duration(200)
        .EUt(VA[HV])
        .buildAndRegister()

    // SPA catalysts for gasoline polymerate

    MIXER.recipeBuilder()
        .inputs(ore('dustDiatomite'))
        .fluidInputs(fluid('phosphoric_acid') * 1700)
        .outputs(metaitem('dustWetSolidPhosphoricAcid'))
        .duration(200)
        .EUt(VA[LV])
        .buildAndRegister()
        
    DRYER.recipeBuilder()
        .inputs(ore('dustWetSolidPhosphoricAcid'))
        .outputs(metaitem('dustSolidPhosphoricAcid'))
        .duration(200)
        .EUt(VA[LV])
        .buildAndRegister()

    // Hydrocracking catalyst

    AUTOCLAVE.recipeBuilder()
        .fluidInputs(fluid('sodium_silicate_solution') * 1000)
        .fluidInputs(fluid('aluminium_sulfate_solution') * 100)
        .outputs(metaitem('dustAmorphousSilicaAlumina'))
        .fluidOutputs(fluid('wastewater') * 1100)
        .duration(200)
        .EUt(VA[LV])
        .buildAndRegister()

    BR.recipeBuilder()
        .inputs(ore('dustHighPurityCobaltOxide') * 2)
        .fluidInputs(fluid('nitric_acid') * 2000)
        .fluidOutputs(fluid('cobalt_ii_nitrate_solution') * 1000)
        .duration(60)
        .EUt(VA[LV])
        .buildAndRegister()

    ROASTER.recipeBuilder()
        .inputs(ore('dustAmorphousSilicaAlumina') * 10)
        .inputs(ore('dustAmmoniumMetatungstate'))
        .fluidInputs(fluid('cobalt_ii_nitrate_solution') * 2000)
        .outputs(metaitem('hydrocracking_catalyst') * 10)
        .duration(200)
        .EUt(VA[HV])
        .buildAndRegister()

// Syngas WGSR catalysts

ROASTER.recipeBuilder()
    .inputs(ore('dustChromiumTrioxide'))
    .inputs(ore('dustIronIiiOxide') * 12)
    .fluidInputs(fluid('sodium_hydroxide_solution') * 2000)
    .outputs(metaitem('dustHtsCatalyst'))
    .duration(200)
    .EUt(VA[LV])
    .buildAndRegister()

ROASTER.recipeBuilder()
    .inputs(ore('dustZincOxide'))
    .inputs(ore('dustCupricOxide'))
    .inputs(ore('dustAlumina'))
    .fluidInputs(fluid('sodium_hydroxide_solution') * 2000)
    .outputs(metaitem('dustLtsCatalyst'))
    .duration(200)
    .EUt(VA[LV])
    .buildAndRegister()

// Fischer-Tropsch catalysts

    // Low-temperature Fischer-Tropsch catalyst

    BR.recipeBuilder()
        .inputs(ore('dustSiliconDioxide') * 3)
        .inputs(ore('dustPotassiumCarbonate') * 2)
        .inputs(ore('dustAlumina'))
        .fluidInputs(fluid('iron_iii_nitrate_solution') * 1000)
        .fluidOutputs(fluid('ltft_catalyst_solution') * 1000)
        .duration(100)
        .EUt(VA[MV])
        .buildAndRegister();

    ROASTER.recipeBuilder()
        .fluidInputs(fluid('ltft_catalyst_solution') * 1000)
        .outputs(metaitem('dustLtftCatalyst'))
        .fluidOutputs(fluid('dense_steam') * 1000)
        .duration(100)
        .EUt(VA[MV])
        .buildAndRegister();

    // High-temperature Fischer-Tropsch catalyst

    SINTERING_OVEN.recipeBuilder()
        .inputs(ore('dustIronIiiOxide') * 5)
        .inputs(ore('dustPotassiumCarbonate') * 2)
        .inputs(ore('dustAlumina'))
        .outputs(metaitem('dustHtftCatalyst'))
        .duration(400)
        .EUt(VA[MV])
        .buildAndRegister();

// Methanol catalyst

BR.recipeBuilder()
    .inputs(ore('dustZincChloride') * 3)
    .fluidInputs(fluid('soda_ash_solution') * 1000)
    .outputs(metaitem('dustZincCarbonate') * 5)
    .fluidOutputs(fluid('concentrated_salt_water') * 1000)
    .duration(100)
    .EUt(VA[MV])
    .buildAndRegister();

BR.recipeBuilder()
    .inputs(ore('dustCopperSulfate') * 12)
    .fluidInputs(fluid('soda_ash_solution') * 2000)
    .fluidInputs(fluid('water') * 1000)
    .outputs(metaitem('dustBasicCopperCarbonate') * 10)
    .fluidOutputs(fluid('sodium_sulfate_solution') * 2000)
    .fluidOutputs(fluid('carbon_dioxide') * 1000)
    .duration(100)
    .EUt(VA[MV])
    .buildAndRegister();

ROASTER.recipeBuilder() // Cu2(OH)2CO3 + ZnCO3 + CrO3 -> (CuO)2(ZnO)(CrO3) + 2CO2 + H2O
    .inputs(ore('dustBasicCopperCarbonate') * 10)
    .inputs(ore('dustZincCarbonate') * 5)
    .inputs(ore('dustChromiumTrioxide') * 4)
    .outputs(metaitem('dustCopperZincChromiumOxide'))
    .fluidOutputs(fluid('carbon_dioxide') * 2000)
    .fluidOutputs(fluid('dense_steam') * 1000)
    .duration(40)
    .EUt(40)
    .buildAndRegister()

// RuO2

ROASTER.recipeBuilder()
    .inputs(ore('dustRuthenium'))
    .fluidInputs(fluid('chlorine') * 3000)
    .outputs(metaitem('dustRutheniumIiiChloride') * 4)
    .duration(200)
    .EUt(VA[HV])
    .buildAndRegister()

ROASTER.recipeBuilder()
    .inputs(ore('dustRutheniumIiiChloride') * 4)
    .fluidInputs(fluid('oxygen') * 2000)
    .outputs(metaitem('dustRutheniumIvOxide') * 3)
    .fluidOutputs(fluid('chlorine') * 3000)
    .duration(200)
    .EUt(VA[HV])
    .buildAndRegister()

// Wustite Catalyst for Haber Process
ROASTER.recipeBuilder()
    .fluidInputs(fluid('monoxide_rich_syngas') * 1000)
    .inputs(ore('dustMagnetite'))
    .outputs(metaitem('dustWustiteCatalyst') * 5)
    .duration(400)
    .EUt(VA[MV])
    .buildAndRegister()

ROASTER.recipeBuilder()
    .fluidInputs(fluid('hydrogen_rich_syngas') * 1000)
    .inputs(ore('dustMagnetite'))
    .outputs(metaitem('dustWustiteCatalyst') * 5)
    .duration(400)
    .EUt(VA[MV])
    .buildAndRegister()

// Pd-Rh Catalyst for Haber Process
MIXER.recipeBuilder()
    .inputs(ore('dustPlatinum') * 9)
    .inputs(ore('dustRhodium'))
    .outputs(metaitem('dustPlatinumRhodium') * 10)
    .duration(800)
    .EUt(VA[HV])
    .buildAndRegister()

ASSEMBLER.recipeBuilder()
    .inputs(ore('wireFinePlatinumRhodium') * 16)
    .outputs(metaitem('mesh.platinum_rhodium'))
    .EUt(VA[MV])
    .duration(160)
    .buildAndRegister()

ASSEMBLER.recipeBuilder()
    .inputs(ore('wireFinePlatinum') * 16)
    .outputs(metaitem('mesh.platinum'))
    .circuitMeta(3)
    .EUt(VA[MV])
    .duration(160)
    .buildAndRegister()

// Dicobalt Octacarbonyl

ROASTER.recipeBuilder()
    .inputs(ore('dustAnyPurityCobalt') * 2)
    .fluidInputs(fluid('carbon_monoxide') * 8000)
    .outputs(metaitem('dustDicobaltOctacarbonyl') * 18)
    .duration(200)
    .EUt(VA[LV])
    .buildAndRegister()

// Bismuth phosphomolybdate catalyst

LCR.recipeBuilder()
    .fluidInputs(fluid('phosphoric_acid') * 1000)
    .fluidInputs(fluid('ammonium_molybdate_solution') * 12000)
    .fluidInputs(fluid('bismuth_iii_nitrate_solution') * 1500)
    .fluidInputs(fluid('colloidal_silica') * 5000)
    .outputs(metaitem('dustAmmoxidationCatalyst'))
    .fluidOutputs(fluid('wastewater') * 18500)
    .duration(200)
    .EUt(VA[EV])
    .buildAndRegister()

// Pourous metal catalysts

MIXER.recipeBuilder()
    .fluidInputs(fluid('aluminium') * 144)
    .inputs(ore('dustAnyPurityNickel'))
    .inputs(ore('dustTinyZinc'))
    .outputs(metaitem('dustRaneyNickel') * 2)
    .duration(200)
    .EUt(VA[LV])
    .buildAndRegister()

BR.recipeBuilder()
    .inputs(ore('dustRaneyNickel') * 4)
    .inputs(ore('dustSodiumHydroxide') * 6)
    .fluidInputs(fluid('distilled_water') * 5000)
    .outputs(metaitem('dustActivatedRaneyNickel') * 2)
    .fluidOutputs(fluid('sodium_aluminate_solution') * 3000)
    .fluidOutputs(fluid('hydrogen') * 6000)
    .duration(240)
    .EUt(VA[LV])
    .buildAndRegister()

MIXER.recipeBuilder()
    .fluidInputs(fluid('aluminium') * 144)
    .inputs(ore('dustAnyPurityCobalt'))
    .outputs(metaitem('dustRaneyCobalt') * 2)
    .duration(200)
    .EUt(VA[LV])
    .buildAndRegister()

BR.recipeBuilder()
    .inputs(ore('dustRaneyCobalt') * 4)
    .inputs(ore('dustSodiumHydroxide') * 6)
    .fluidInputs(fluid('distilled_water') * 5000)
    .outputs(metaitem('dustActivatedRaneyCobalt') * 2)
    .fluidOutputs(fluid('sodium_aluminate_solution') * 3000)
    .fluidOutputs(fluid('hydrogen') * 6000)
    .duration(240)
    .EUt(VA[LV])
    .buildAndRegister()

MIXER.recipeBuilder()
    .fluidInputs(fluid('aluminium') * 144)
    .inputs(ore('dustAnyPurityCopper'))
    .outputs(metaitem('dustRaneyCopper') * 2)
    .duration(200)
    .EUt(VA[LV])
    .buildAndRegister()

BR.recipeBuilder()
    .inputs(ore('dustRaneyCopper') * 4)
    .inputs(ore('dustSodiumHydroxide') * 6)
    .fluidInputs(fluid('distilled_water') * 5000)
    .outputs(metaitem('dustActivatedRaneyCopper') * 2)
    .fluidOutputs(fluid('sodium_aluminate_solution') * 3000)
    .fluidOutputs(fluid('hydrogen') * 6000)
    .duration(240)
    .EUt(VA[LV])
    .buildAndRegister()

ROASTER.recipeBuilder()
        .inputs(metaitem('dustPalladium'))
        .fluidInputs(fluid('chlorine') * 2000)
        .outputs(metaitem('dustPalladiumChloride') * 3)
        .EUt(VA[LV])
        .duration(90)
        .buildAndRegister()

FIXED_BR.recipeBuilder()
        .notConsumable(metaitem('catalystBedAmmoxidationCatalyst'))
        .fluidInputs(fluid('toluene') * 1000)
        .fluidInputs(fluid('ammonia') * 1000)
        .fluidInputs(fluid('oxygen') * 3000)
        .fluidOutputs(fluid('benzonitrile') * 1000)
        .fluidOutputs(fluid('dense_steam') * 3000)
        .EUt(VA[HV])
        .duration(28)
        .buildAndRegister()

MIXER.recipeBuilder()
        .inputs(metaitem('dustPalladiumChloride') * 3)
        .fluidInputs(fluid('benzonitrile') * 2000)
        .outputs(metaitem('dustBisBenzonitrilePalladiumIiChloride') * 29)
        .EUt(VA[LV])
        .duration(72)
        .buildAndRegister()

// HDG R-70 RWGS catalyst

MIXER.recipeBuilder()
    .inputs(ore('dustFineGammaAlumina') * 5)
    .fluidInputs(fluid('nickel_nitrate_solution') * 1000)
    .inputs(ore('dustTinyQuicklime') * 1)
    .outputs(metaitem('dustWetSupportedCalciumAluminateNickel'))
    .fluidOutputs(fluid('water') * 500)
    .duration(100)
    .EUt(VA[MV])
    .buildAndRegister()

DRYER.recipeBuilder()
    .inputs(ore('dustWetSupportedCalciumAluminateNickel'))
    .outputs(metaitem('dustSupportedCalciumAluminateNickel'))
    .fluidOutputs(fluid('dense_steam') * 500)
    .duration(120)
    .EUt(VA[MV])
    .buildAndRegister()

ROASTER.recipeBuilder()
    .inputs(metaitem('dustSupportedCalciumAluminateNickel'))
    .fluidInputs(fluid('oxygen') * 2000)
    .outputs(metaitem('dustRwgsCatalyst'))
    .fluidOutputs(fluid('nitric_oxide') * 2000)
    .EUt(VA[LV])
    .duration(90)
    .buildAndRegister()

