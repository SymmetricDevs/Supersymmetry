package material

import static material.SuSyMaterials.*

import gregtech.api.unification.material.Material
import gregtech.api.GregTechAPI
import gregtech.api.fluids.FluidBuilder
import gregtech.api.fluids.store.FluidStorageKeys
import gregtech.api.unification.material.properties.*
import gregtech.api.unification.material.properties.BlastProperty.GasTier
import supersymmetry.api.unification.material.properties.SuSyPropertyKey
import supersymmetry.api.unification.material.properties.SolidRocketFuelProperty

import supersymmetry.api.util.SuSyUtility

import static gregtech.api.unification.material.info.MaterialIconSet.*
import static gregtech.api.unification.material.info.MaterialFlags.*
import static gregtech.api.unification.material.Materials.*
import gregtech.api.unification.material.properties.BlastProperty.GasTier
import static gregtechfoodoption.GTFOMaterialHandler.*
import static supersymmetry.api.unification.material.info.SuSyMaterialFlags.*

class SecondDegreeMaterials {
    static void register() {

        log.infoMC('Registering Second Degree Materials!')

        NitrateSaltMix = new Material.Builder(13000, SuSyUtility.susyId('nitrate_salt_mix'))
                .dust()
                .components(AmmoniumChloride * 1, Saltpeter * 1)
                .colorAverage()
                .build()

        AmmoniumChlorideSolution = new Material.Builder(13001, SuSyUtility.susyId('ammonium_chloride_solution'))
                .liquid()
                .components(AmmoniumChloride * 1, Water * 1)
                .colorAverage()
                .build()

        PotassiumChlorideSolution = new Material.Builder(13002, SuSyUtility.susyId('potassium_chloride_solution'))
                .liquid()
                .color(0x3b5eeb)
                .components(RockSalt * 1, Water * 1)
                .colorAverage()
                .build()

        PotassiumBisulfateSolution = new Material.Builder(13003, SuSyUtility.susyId('potassium_bisulfate_solution'))
                .liquid()
                .components(PotassiumBisulfate * 1, Water * 1)
                .colorAverage()
                .build()

        SodiumBisulfateSolution = new Material.Builder(13004, SuSyUtility.susyId('sodium_bisulfate_solution'))
                .liquid()
                .components(SodiumBisulfate * 1, Water * 1)
                .colorAverage()
                .build()

        PoloniumIVNitrateSolution = new Material.Builder(13005, SuSyUtility.susyId('polonium_iv_nitrate_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Polonium * 1, Nitrogen * 4, Oxygen * 12, Water * 1)
                .colorAverage()
                .build()

        PoloniumIVNitrateSolution.setFormula('Po(NO3)4(H2O)', true)

        SodaAshSolution = new Material.Builder(13006, SuSyUtility.susyId('soda_ash_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodaAsh * 1, Water * 1)
                .colorAverage()
                .build()

        SodiumBicarbonateSolution = new Material.Builder(13007, SuSyUtility.susyId('sodium_bicarbonate_solution'))
                .liquid()
                .color(0x252747)
                .build()

        SodiumBicarbonateSolution.setFormula('(H2O)(NaHCO3)', true)

        AmmoniumNitrateSolution = new Material.Builder(13008, SuSyUtility.susyId('ammonium_nitrate_solution'))
                .liquid()
                .components(material('ammonium_nitrate'), Water * 1)
                .colorAverage()
                .build()

        NitrateSolution = new Material.Builder(13009, SuSyUtility.susyId('nitrate_solution'))
                .liquid()
                .components(AmmoniumChloride * 1, Saltpeter * 1, Water * 2)
                .colorAverage()
                .build()

        SodiumNitrateSolution = new Material.Builder(13010, SuSyUtility.susyId('sodium_nitrate_solution'))
                .liquid()
                .components(SodiumNitrate * 1, Water * 1)
                .colorAverage()
                .build()

        DilutedPotassiumCarbonateSolution = new Material.Builder(13011, SuSyUtility.susyId('diluted_potassium_carbonate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(PotassiumCarbonate * 1, Water * 3)
                .colorAverage()
                .build()

        PotassiumHydroxideSolution = new Material.Builder(13012, SuSyUtility.susyId('potassium_hydroxide_solution'))
                .liquid(new FluidBuilder().basic())
                .components(PotassiumHydroxide * 1, Water * 1)
                .colorAverage()
                .build()

        CalciumHydroxideSlurry = new Material.Builder(13013, SuSyUtility.susyId('calcium_hydroxide_slurry'))
                .liquid(new FluidBuilder().basic())
                .components(material('calcium_hydroxide'), Water * 1)
                .colorAverage()
                .build()

        SodiumSilicateSolution = new Material.Builder(13014, SuSyUtility.susyId('sodium_silicate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumSilicate * 1, Water * 1)
                .colorAverage()
                .build()

        SodiumAluminateSolution = new Material.Builder(13015, SuSyUtility.susyId('sodium_aluminate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumAluminate * 2, Water * 3)
                .color(0x3f71bf)
                .build()

        SodiumFluorideSolution = new Material.Builder(13016, SuSyUtility.susyId('sodium_fluoride_solution'))
                .liquid()
                .components(SodiumFluoride * 1, Water * 1)
                .colorAverage()
                .build()

        PotassiumFluorideSolution = new Material.Builder(13017, SuSyUtility.susyId('potassium_fluoride_solution'))
                .liquid()
                .components(PotassiumFluoride * 1, Water * 1)
                .colorAverage()
                .build()

        PotassiumTetrafluoroborateSolution = new Material.Builder(13018, SuSyUtility.susyId('potassium_tetrafluoroborate_solution'))
                .liquid()
                .components(PotassiumTetrafluoroborate * 2, Water * 7)
                .color(0x8fb5a3)
                .build()

        SodiumBromideSolution = new Material.Builder(13019, SuSyUtility.susyId('sodium_bromide_solution'))
                .liquid()
                .components(SodiumBromide * 1, Water * 1)
                .colorAverage()
                .build()

        WackerCatalystSolution = new Material.Builder(13020, SuSyUtility.susyId('wacker_catalyst_solution'))
                .liquid()
                .components(PalladiumChlorideDihydrate, CopperIIChloride, Water)
                .colorAverage()
                .build()

        PotassiumIodideSolution = new Material.Builder(13021, SuSyUtility.susyId('potassium_iodide_solution'))
                .liquid()
                .components(PotassiumIodide * 1, Water * 1)
                .colorAverage()
                .build()

        SodiumSulfateSolution = new Material.Builder(13022, SuSyUtility.susyId('sodium_sulfate_solution'))
                .liquid()
                .components(SodiumSulfate * 1, Water * 1)
                .color(0xb0b0bf)
                .build()

        CopperZincChromiumOxide = new Material.Builder(13023, SuSyUtility.susyId('copper_zinc_chromium_oxide'))
                .dust()
                .components(CupricOxide * 2, ZincOxide, ChromiumTrioxide)
                .flags(GENERATE_CATALYST_BED)
                .colorAverage()
                .build()

        PhilipsCatalyst = new Material.Builder(13024, SuSyUtility.susyId('philips_catalyst'))
                .dust()
                .components(SiliconDioxide * 1, ChromiumTrioxide * 1)
                .colorAverage()
                .build()

        // 13025 HELD BY THIRD DEGREE MATERIAL, IMPORTANT CATALYST

        HydrogenPeroxideSolution = new Material.Builder(13026, SuSyUtility.susyId('hydrogen_peroxide_solution'))
                .liquid()
                .components(HydrogenPeroxide * 1, Water * 1)
                .colorAverage()
                .build()

        AmmoniumAcetateSolution = new Material.Builder(13027, SuSyUtility.susyId('ammonium_acetate_solution'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 7, Nitrogen * 1, Oxygen * 2, Water * 1)
                .colorAverage()
                .build()

        TetramethylammoniumHydroxideSolution = new Material.Builder(13028, SuSyUtility.susyId('tetramethylammonium_hydroxide_solution'))
                .liquid(new FluidBuilder().basic())
                .components(Methanol * 1, TetramethylammoniumHydroxide * 1)
                .colorAverage()
                .build()

        SodiumSulfiteSolution = new Material.Builder(13029, SuSyUtility.susyId('sodium_sulfite_solution'))
                .liquid()
                .components(SodiumSulfite * 1, Water * 1)
                .colorAverage()
                .build()

        PhosphorusSolution = new Material.Builder(13030, SuSyUtility.susyId('phosphorus_solution'))
                .liquid()
                .components(PhosphorusTrichloride * 1, Phosphorus * 1)
                .colorAverage()
                .build()

        SodiumCyanideSolution = new Material.Builder(13031, SuSyUtility.susyId('sodium_cyanide_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumCyanide * 1, Water * 2)
                .colorAverage()
                .build()

        HoopesElectrolyte = new Material.Builder(13032, SuSyUtility.susyId('hoopes_electrolyte'))
                .dust().liquid(new FluidBuilder().temperature(1273))
                .components(BariumFluoride, AluminiumFluoride * 2, SodiumFluoride * 2)
                .colorAverage()
                .build()

        SodiumThiosulfateSolution = new Material.Builder(13033, SuSyUtility.susyId('sodium_thiosulfate_solution'))
                .liquid()
                .components(SodiumThiosulfate, Water)
                .colorAverage()
                .build()

        SodiumPerchlorateSolution = new Material.Builder(13035, SuSyUtility.susyId('sodium_perchlorate_solution'))
                .liquid()
                .color(0x5880c7)
                .build()

        SodiumPerchlorateSolution.setFormula('(NaClO4)(H2O)', true)

        SodiumChlorateSolution = new Material.Builder(13036, SuSyUtility.susyId('sodium_chlorate_solution'))
                .liquid()
                .color(0x315fe8)
                .build()

        SodiumChlorateSolution.setFormula('(NaClO3)(H2O)', true)

        DilutedAniline = new Material.Builder(13037, SuSyUtility.susyId('diluted_aniline'))
                .liquid(new FluidBuilder().basic())
                .color(0x5fb36e)
                .build()

        DilutedAniline.setFormula('(C6H5NH2)(H2O)2', true)

        DilutedIronIIIChlorideSolution = new Material.Builder(13038, SuSyUtility.susyId('diluted_iron_iii_chloride_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Iron3Chloride, Water * 3)
                .colorAverage()
                .build()

        ChloroauricAcidSolution = new Material.Builder(13039, SuSyUtility.susyId('chloroauric_acid_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(ChloroauricAcid * 3, NitricAcid, Water * 6)
                .color(0xd69129)
                .build()

        ZincChlorideSolution = new Material.Builder(13040, SuSyUtility.susyId('zinc_chloride_solution'))
                .liquid()
                .components(ZincChloride, Water)
                .colorAverage()
                .build()

        WohlwillElectrolyte = new Material.Builder(13041, SuSyUtility.susyId('wohlwill_electrolyte'))
                .liquid(new FluidBuilder().acidic())
                .components(ChloroauricAcid, Water, HydrogenChloride * 2)
                .color(0xe8b833)
                .build()

        SpentWohlwilElectrolyte = new Material.Builder(13042, SuSyUtility.susyId('spent_wohlwill_electrolyte'))
                .liquid(new FluidBuilder().acidic())
                .components(ChloroauricAcid, Water, HydrogenChloride * 2)
                .color(0xfacd50)
                .build()

        SpentWohlwilElectrolyte.setFormula('(?)(H[AuCl4])(H2O)(HCl)2', true)

        GoldOreSlurry = new Material.Builder(13043, SuSyUtility.susyId('gold_ore_slurry'))
                .liquid()
                .components(GoldConcentrate * 4, Water * 6)
                .colorAverage()
                .build()

        GoldEluent = new Material.Builder(13044, SuSyUtility.susyId('gold_eluent'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumCyanide, SodiumHydroxide, Water * 27)
                .colorAverage()
                .build()

        GoldEluteSolution = new Material.Builder(13045, SuSyUtility.susyId('gold_elute_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumCyanide * 1, SodiumHydroxide * 1, Sodium * 27, Gold * 27, Carbon * 54, Nitrogen * 54, Water * 27)
                .color(0xbbcc64)
                .build()

        GoldEluteSolution.setFormula('(NaCN)(NaOH)(Na[Au(CN)2])27(H2O)27', true)

        PotassiumCarbonateSolution = new Material.Builder(13046, SuSyUtility.susyId('potassium_carbonate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(PotassiumCarbonate * 1, Water * 1)
                .colorAverage()
                .build()

        PotassiumSulfateSolution = new Material.Builder(13047, SuSyUtility.susyId('potassium_sulfate_solution'))
                .liquid()
                .components(PotassiumSulfate * 1, Water * 1)
                .colorAverage()
                .build()

        PhosphoriteSlurry = new Material.Builder(13048, SuSyUtility.susyId('phosphorite_slurry'))
                .liquid()
                .components(Phosphorite * 2, Water * 1)
                .colorAverage()
                .build()

        DilutedHexafluorosilicicAcid = new Material.Builder(13049, SuSyUtility.susyId('diluted_hexafluorosilicic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(HexafluorosilicicAcid * 1, Water * 8)
                .colorAverage()
                .build()

        LithiumSulfateSolution = new Material.Builder(13050, SuSyUtility.susyId('lithium_sulfate_solution'))
                .liquid()
                .components(LithiumSulfate * 1, Water * 1)
                .colorAverage()
                .build()

        DilutedSodiumSulfateSolution = new Material.Builder(13051, SuSyUtility.susyId('diluted_sodium_sulfate_solution'))
                .liquid()
                .components(SodiumSulfate * 1, Water * 2)
                .color(0x9191b3)
                .build()

        DilutedHydrofluoricAcid = new Material.Builder(13052, SuSyUtility.susyId('diluted_hydrofluoric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(HydrogenFluoride * 1, Water * 2)
                .colorAverage()
                .build()

        FluorideFusedBeryl = new Material.Builder(13053, SuSyUtility.susyId('fluoride_fused_beryl'))
                .dust()
                .components(SodiumFluoroberyllate * 6, Alumina * 2, SiliconDioxide * 15)
                .color(0x424f3e)
                .build()

        SodiumFluoroberyllateSolution = new Material.Builder(13054, SuSyUtility.susyId('sodium_fluoroberyllate_solution'))
                .liquid()
                .components(SodiumFluoroberyllate * 1, Water * 1)
                .colorAverage()
                .build()

        AmmoniumFluoroberyllateSolution = new Material.Builder(13055, SuSyUtility.susyId('ammonium_fluoroberyllate_solution'))
                .liquid()
                .components(AmmoniumFluoroberyllate * 1, Water * 3)
                .colorAverage()
                .build()

        AmmoniumFluoroberyllateSolution.setFormula('(NH4)2(BeF4)(H2O)3', true)

        AmmoniumFluorideSolution = new Material.Builder(13056, SuSyUtility.susyId('ammonium_fluoride_solution'))
                .liquid()
                .components(AmmoniumFluoride * 1, Water * 1)
                .colorAverage()
                .build()

        AlkaliFusedBeryl = new Material.Builder(13057, SuSyUtility.susyId('alkali_fused_beryl'))
                .dust()
                .components(Emerald * 1, SodaAsh * 1)
                .colorAverage()
                .build()

        AluminiumSulfateSolution = new Material.Builder(13058, SuSyUtility.susyId('aluminium_sulfate_solution'))
                .liquid()
                .components(AluminiumSulfate * 1, Water * 6)
                .colorAverage()
                .build()

        OxidizedManganateSolution = new Material.Builder(13059, SuSyUtility.susyId('oxidized_manganate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(PotassiumPermanganate, PotassiumHydroxide, Water)
                .color(0x48065e)
                .build()

        CopperSulfateSolution = new Material.Builder(13060, SuSyUtility.susyId('copper_sulfate_solution'))
                .liquid()
                .components(CopperSulfate * 1, Water * 1)
                .color(0x2d3bcf)
                .build()

        BariumChlorideSolution = new Material.Builder(13061, SuSyUtility.susyId('barium_chloride_solution'))
                .liquid()
                .components(BariumChloride * 1, Water * 2)
                .colorAverage()
                .build()

        DilutedSodiumSilicateSolution = new Material.Builder(13062, SuSyUtility.susyId('diluted_sodium_silicate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumSilicate * 1, Water * 4)
                .colorAverage()
                .build()

        SodiumDichromateSolution = new Material.Builder(13063, SuSyUtility.susyId('sodium_dichromate_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(SodiumDichromate * 1, SodiumSulfate * 1, Water * 2)
                .color(0xe0912f)
                .build()

        ChromiumSodaMixture = new Material.Builder(13064, SuSyUtility.susyId('chromium_soda_mixture'))
                .dust()
                .components(ChromiumIIIOxide * 1, SodaAsh * 1)
                .build()

        LeadChlorideSolution = new Material.Builder(13066, SuSyUtility.susyId('lead_chloride_solution'))
                .liquid(new FluidBuilder().temperature(343))
                .components(LeadChloride * 1, Water * 1)
                .colorAverage()
                .build()

        AmmoniumSulfateSolution = new Material.Builder(13067, SuSyUtility.susyId('ammonium_sulfate_solution'))
                .liquid()
                .components(AmmoniumSulfate * 1, Water * 1)
                .colorAverage()
                .build()

        AmmoniumChromeAlumSolution = new Material.Builder(13068, SuSyUtility.susyId('ammonium_chrome_alum_solution'))
                .liquid()
                .components(AmmoniumChromeAlum * 1, Water * 1)
                .color(0x7643a3)
                .build()

        AgedAmmoniumChromeAlumSolution = new Material.Builder(13069, SuSyUtility.susyId('aged_ammonium_chrome_alum_solution'))
                .liquid()
                .components(AmmoniumChromeAlum * 1, Water * 1)
                .color(0x7643a3)
                .build()

        PurifiedAmmoniumChromeAlumSolution = new Material.Builder(13070, SuSyUtility.susyId('purified_ammonium_chrome_alum_solution'))
                .liquid()
                .components(AmmoniumChromeAlum * 1, Water * 1)
                .color(0x7643a3)
                .build()

        AmmoniumIronIISulfateSolution = new Material.Builder(13071, SuSyUtility.susyId('ammonium_iron_ii_sulfate_solution'))
                .liquid(new FluidBuilder().temperature(343))
                .components(AmmoniumIronIISulfate * 1, Water * 1)
                .color(0x70cc6e)
                .build()

        SupportedNickel = new Material.Builder(13072, SuSyUtility.susyId('supported_nickel'))
                .dust()
                .components(NickelIINitrate * 1, Alumina * 10)
                .colorAverage()
                .flags(GENERATE_CATALYST_BED)
                .build()

        WattsBathElectrolyte = new Material.Builder(13073, SuSyUtility.susyId('watts_bath_electrolyte'))
                .liquid()
                .components(NickelSulfate * 5, NickelChloride * 1, BoricAcid * 2, Water * 1)
                .colorAverage()
                .build()

        WattsBathElectrolyte.setFormula('(NiSO4)5(NiCl2)(H3BO3)2(H2O)', true)

        DilutedSodiumChlorateSolution = new Material.Builder(13074, SuSyUtility.susyId('diluted_sodium_chlorate_solution'))
                .liquid()
                .color(0x5f81e8)
                .build()

        DilutedSodiumChlorateSolution.setFormula('(NaClO3)(H2O)2', true)

        DilutedAmmoniumSulfateSolution = new Material.Builder(13075, SuSyUtility.susyId('diluted_ammonium_sulfate_solution'))
                .liquid()
                .components(AmmoniumSulfate, Water * 2)
                .colorAverage()
                .build()

        AlluvialPlatinumMotherLiquor = new Material.Builder(13076, SuSyUtility.susyId('alluvial_platinum_mother_liquor'))
                .liquid(new FluidBuilder().acidic())
                .components(Hydrogen * 2, Palladium, Chlorine * 4, ZincChloride, HydrogenChloride * 4, Water * 14)
                .colorAverage()
                .build()

        AlluvialPlatinumMotherLiquor.setFormula('(H2PdCl4)(ZnCl2)(HCl)4(H2O)14', true)

        AmmoniacalSodiumBicarbonateSolution = new Material.Builder(13077, SuSyUtility.susyId('ammoniacal_sodium_bicarbonate_solution'))
                .liquid()
                .components(AmmoniumChloride, SodiumBicarbonate, Water)
                .colorAverage()
                .build()

        VeryDilutedSodiumSulfateSolution = new Material.Builder(13078, SuSyUtility.susyId('very_diluted_sodium_sulfate_solution'))
                .liquid()
                .components(SodiumSulfate, Water * 9)
                .colorAverage()
                .build()

        MolybdicAcidSolution = new Material.Builder(13079, SuSyUtility.susyId('molybdic_acid_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Hydrogen * 2, Molybdenum, Oxygen * 4, HydrogenChloride, Water)
                .colorAverage()
                .build()

        MolybdicAcidSolution.setFormula('(H2MoO4)(HCl)(H2O)', true)

        NeutralizedAmmoniumMolybdateSolution = new Material.Builder(13080, SuSyUtility.susyId('neutralized_ammonium_molybdate_solution'))
                .liquid()
                .components(Nitrogen * 2, Hydrogen * 8, Molybdenum, Oxygen * 4, AmmoniumChloride, Water * 4)
                .colorAverage()
                .build()

        NeutralizedAmmoniumMolybdateSolution.setFormula('[(NH4)2MoO4](NH4Cl)(H2O)4', true)

        SublimatedMolybdenumTrioxide = new Material.Builder(13081, SuSyUtility.susyId('sublimated_molybdenum_trioxide'))
                .liquid()
                .components(PurifiedMolybdenumTrioxide, Air)
                .colorAverage()
                .build()

        AmmoniumThiocyanateSolution = new Material.Builder(13082, SuSyUtility.susyId('ammonium_thiocyanate_solution'))
                .liquid()
                .components(AmmoniumThiocyanate, Water * 2)
                .colorAverage()
                .build()

        TantalumFluorideSolution = new Material.Builder(13083, SuSyUtility.susyId('tantalum_fluoride_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(TantalumFluoride, Water * 2)
                .colorAverage()
                .build()

        AmmoniumPerrhenateSolution = new Material.Builder(13084, SuSyUtility.susyId('ammonium_perrhenate_solution'))
                .liquid()
                .components(AmmoniumPerrhenate, Water)
                .colorAverage()
                .build()

        AluminiumChlorideSolution = new Material.Builder(13085, SuSyUtility.susyId('aluminium_chloride_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(AluminiumChloride, Water * 3)
                .colorAverage()
                .build()

        DilutedSodiumSulfiteSolution = new Material.Builder(13086, SuSyUtility.susyId('diluted_sodium_sulfite_solution'))
                .liquid()
                .components(SodiumSulfite, Water * 14)
                .color(0x75745a)
                .build()

        EGlass = new Material.Builder(13088, SuSyUtility.susyId('e_glass'))
                .liquid(new FluidBuilder().temperature(2300))
                .components(SiliconDioxide * 6, Alumina, BoronTrioxide, Quicklime * 2)
                .color(0x778f8b)
                .build()

        AlluvialPalladiumMotherLiquor = new Material.Builder(13089, SuSyUtility.susyId('alluvial_palladium_mother_liquor'))
                .liquid(new FluidBuilder().acidic())
                .components(ZincChloride, HydrogenChloride * 6, Water * 16)
                .colorAverage()
                .build()

        AlluvialDivalentPalladiumSolution = new Material.Builder(13090, SuSyUtility.susyId('alluvial_divalent_palladium_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Hydrogen * 2, Palladium, Chlorine * 4, ZincChloride, HydrogenChloride * 4, Water * 14)
                .colorAverage()
                .build()

        AlluvialDivalentPalladiumSolution.setFormula('(H2PdCl4)(ZnCl2)(HCl)4(H2O)14', true)

        SupportedPlatinumChloride = new Material.Builder(13091, SuSyUtility.susyId('supported_platinum_chloride'))
                .dust()
                .components(Hydrogen * 2, Platinum, Chlorine * 6, Water * 6, Alumina * 10)
                .colorAverage()
                .flags(GENERATE_CATALYST_BED)
                .build()

        SupportedPlatinumChloride.setFormula('(H2PtCl6)(H2O)6(Al2O3)10', true)

        SupportedPlatinum = new Material.Builder(13092, SuSyUtility.susyId('supported_platinum'))
                .dust()
                .components(Alumina * 10, Platinum)
                .colorAverage()
                .flags(GENERATE_CATALYST_BED)
                .build()

        SupportedPlatinum.setFormula('(Al2O3)(PtCl4)', true)

        CrudeManganeseIISulfateSolution = new Material.Builder(13093, SuSyUtility.susyId('crude_manganese_ii_sulfate_solution'))
                .liquid()
                .components(ManganeseIISulfate, Water)
                .colorAverage()
                .build()

        CrudeManganeseIISulfateSolution.setFormula('(?)(MnSO4)(H2O)', true)

        ManganeseIISulfateSolution = new Material.Builder(13094, SuSyUtility.susyId('manganese_ii_sulfate_solution'))
                .liquid()
                .components(ManganeseIISulfate, Water)
                .colorAverage()
                .build()

        ManganeseIISulfateSolution.setFormula('(MnSO4)(H2O)', true)

        DilutedZincChlorideSolution = new Material.Builder(13095, SuSyUtility.susyId("diluted_zinc_chloride_solution"))
                .liquid()
                .components(ZincChloride, Water * 3)
                .colorAverage()
                .build()

        TrichlorosilaneSolution = new Material.Builder(13096, SuSyUtility.susyId("trichlorosilane_solution"))
                .liquid()
                .components(Trichlorosilane, Toluene * 6)
                .colorAverage()
                .build()

        ImpureBariumSulfideSolution = new Material.Builder(13097, SuSyUtility.susyId("impure_barium_sulfide_solution"))
                .liquid()
                .components(ImpureBariumSulfide, Water)
                .colorAverage()
                .build()

        ImpureStrontiumSulfideSlurry = new Material.Builder(13098, SuSyUtility.susyId("impure_strontium_sulfide_slurry"))
                .liquid()
                .components(ImpureStrontiumSulfide, Water, SiliconDioxide)
                .colorAverage()
                .build()

        DilutedSodiumCarbonateSolution = new Material.Builder(13099, SuSyUtility.susyId("diluted_sodium_carbonate_solution"))
                .liquid(new FluidBuilder().basic())
                .components(SodaAsh, Water * 3)
                .colorAverage()
                .build()

        PalladiumOnCarbon = new Material.Builder(13100, SuSyUtility.susyId("palladium_on_carbon"))
                .dust()
                .components(Palladium, ActivatedCarbon * 4)
                .colorAverage()
                .build()

        ManganeseIIChlorideSolution = new Material.Builder(13101, SuSyUtility.susyId("manganese_ii_chloride_solution"))
                .liquid()
                .components(ManganeseIIChloride, Water * 3)
                .colorAverage()
                .build()

        DilutedManganeseIIChlorideSolution = new Material.Builder(13102, SuSyUtility.susyId("diluted_manganese_ii_chloride_solution"))
                .liquid()
                .components(ManganeseIIChloride, Water * 6)
                .colorAverage()
                .build()

        SupportedPalladiumChloride = new Material.Builder(13103, SuSyUtility.susyId("supported_palladium_chloride"))
                .dust()
                .components(Hydrogen * 2, Palladium, Chlorine * 4, Water * 8, Alumina * 10)
                .flags(GENERATE_CATALYST_BED)
                .colorAverage()
                .build()

        SupportedPalladiumChloride.setFormula('(H2PdCl4)(H2O)8(Al2O3)10', true)

        SupportedPalladium = new Material.Builder(13104, SuSyUtility.susyId("supported_palladium"))
                .dust()
                .components(Palladium, Alumina * 10)
                .flags(GENERATE_CATALYST_BED)
                .colorAverage()
                .build()

        MixedCyanideSolution = new Material.Builder(13105, SuSyUtility.susyId("mixed_cyanide_solution"))
                .liquid()
                .components(SodiumCyanide * 2, Hydrogen * 2, Carbon * 2, Nitrogen * 2, Water)
                .colorAverage()
                .build()

        MixedCyanideSolution.setFormula("(NaCN)2(HCN)2(H2O)", true)

        ChlorinatedBeryl = new Material.Builder(13106, SuSyUtility.susyId('chlorinated_beryl'))
                .gas(new FluidBuilder().temperature(1100))
                .components(BerylliumChloride * 3, AluminiumChloride * 2, SiliconTetrachloride * 6, CarbonMonoxide * 18)
                .colorAverage()
                .build()

        SupportedMolybdenumVanadiumOxide = new Material.Builder(13107, SuSyUtility.susyId("supported_molybdenum_vanadium_oxide"))
                .dust()
                .flags(GENERATE_CATALYST_BED)
                .components(MolybdenumTrioxide, VanadiumPentoxide, Alumina * 10)
                .colorAverage()
                .build()

        IndiumChlorideSolution = new Material.Builder(13108, SuSyUtility.susyId("indium_chloride_solution"))
                .liquid()
                .components(IndiumChloride * 1, Water * 1)
                .colorAverage()
                .build()

        TelluriumLiquor = new Material.Builder(13109, SuSyUtility.susyId("tellurium_liquor"))
                .liquid()
                .components(Hydrogen * 2, Tellurium * 1, Oxygen * 4, SodiumSulfate * 1, Water * 1)
                .color(0x97bfb5)
                .build()

        CaesiumAluminaMixture = new Material.Builder(13110, SuSyUtility.susyId("caesium_alumina_mixture"))
                .dust()
                .components(Caesium * 2, Oxygen * 1, Alumina * 1)
                .color(0x776ed4)
                .build()

        CaesiumChlorideSolution = new Material.Builder(13111, SuSyUtility.susyId("caesium_chloride_solution"))
                .liquid()
                .components(CaesiumChloride * 2, Water * 3)
                .colorAverage()
                .build()

        RubidiumHydroxideSolution = new Material.Builder(13112, SuSyUtility.susyId("rubidium_hydroxide_solution"))
                .liquid(new FluidBuilder().basic())
                .components(RubidiumHydroxide * 1, Water * 4)
                .colorAverage()
                .build()

        SodiumAlumSolution = new Material.Builder(13113, SuSyUtility.susyId("sodium_alum_solution"))
                .liquid()
                .components(SodiumAlum * 1, Water * 4)
                .colorAverage()
                .build()

        GalvanizedSteel = new Material.Builder(13114, SuSyUtility.susyId("galvanized_steel"))
                .dust().flags(GENERATE_FINE_WIRE)
                .components(Iron * 8, Zinc * 1)
                .colorAverage()
                .build()

        ImpureLithiumCarbonateSolution = new Material.Builder(13115, SuSyUtility.susyId("impure_lithium_carbonate_solution"))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 2, Lithium * 2, Oxygen * 3, Water)
                .colorAverage()
                .build()

        ImpureLithiumCarbonateSolution.setFormula("(C)(Li2CO3)(H2O)", true)

        LithiumCarbonateSolution = new Material.Builder(13116, SuSyUtility.susyId("lithium_carbonate_solution"))
                .liquid(new FluidBuilder().basic())
                .components(Lithium * 2, Carbon * 1, Oxygen * 3, Water)
                .colorAverage()
                .build()

        LithiumCarbonateSolution.setFormula("(Li2CO3)(H2O)", true)

        AcidicArgonHydrogenMixture = new Material.Builder(13117, SuSyUtility.susyId("acidic_argon_hydrogen_mixture"))
                .gas(new FluidBuilder().acidic())
                .components(Argon, Hydrogen * 4, HydrogenChloride)
                .colorAverage()
                .build()

        AcidicArgonHydrogenMixture.setFormula("(Ar)(HCl)(H)", true)

        AmmoniacalArgonHydrogenMixture = new Material.Builder(13118, SuSyUtility.susyId("ammoniacal_argon_hydrogen_mixture"))
                .gas(new FluidBuilder().basic())
                .components(Argon, Hydrogen * 4, Ammonia)
                .colorAverage()
                .build()

        AmmoniacalArgonHydrogenMixture.setFormula("(Ar)(NH3)(H)", true)

        AcidicHydrogenVapor = new Material.Builder(13119, SuSyUtility.susyId("acidic_hydrogen_vapor"))
                .gas()
                .components(Hydrogen * 6, CarbonDioxide * 1)
                .color(0x003c74)
                .build()

        AcidicHydrogenVapor.setFormula("(H)8(CO2)", true)

        SodiumHydroxideMethanolSolution = new Material.Builder(13120, SuSyUtility.susyId("sodium_hydroxide_methanol_solution"))
                .liquid(new FluidBuilder().basic())
                .components(SodiumHydroxide, Methanol)
                .colorAverage()
                .build()

        TetraamminepalladiumDichlorideSolution = new Material.Builder(13121, SuSyUtility.susyId("tetraamminepalladium_dichloride_solution"))
                .fluid()
                .components(Chlorine * 2, Hydrogen * 12, Nitrogen * 4, Palladium, Water * 4)
                .colorAverage()
                .build()

        TetraamminepalladiumDichlorideSolution.setFormula("([Pd(NH3)4]Cl2)(H2O)4", true)

        AmmoniumBisulfateSolution = new Material.Builder(13122, SuSyUtility.susyId("ammonium_bisulfate_solution"))
                .liquid()
                .components(AmmoniumBisulfate, Water)
                .colorAverage()
                .build()

        StabilizedSodiumSilicateSolution = new Material.Builder(13123, SuSyUtility.susyId('stabilized_sodium_silicate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(SodiumSilicate, Ammonia, Water * 5)
                .colorAverage()
                .build()

        SodiumDithioniteSolution = new Material.Builder(13124, SuSyUtility.susyId('sodium_dithionite_solution'))
                .liquid()
                .components(SodiumDithionite, Water)
                .colorAverage()
                .build()
        
        SupportedSilver = new Material.Builder(13125, SuSyUtility.susyId('supported_silver'))
                .dust()
                .flags(GENERATE_CATALYST_BED)
                .components(Silver, Alumina)
                .colorAverage()
                .build()

        SupportedAluminiumChloride = new Material.Builder(13126, SuSyUtility.susyId('supported_aluminium_chloride'))
                .dust()
                .flags(GENERATE_CATALYST_BED)
                .components(AluminiumChloride, SiliconDioxide * 9)
                .colorAverage()
                .build()

        CopperImpregnatedSilica = new Material.Builder(13127, SuSyUtility.susyId('copper_impregnated_silica'))
                .dust()
                .components(CopperIINitrate, Water, SiliconDioxide * 4)
                .colorAverage()
                .build()

        SupportedCopper = new Material.Builder(13128, SuSyUtility.susyId('supported_copper'))
                .dust()
                .flags(GENERATE_CATALYST_BED)
                .components(Copper, SiliconDioxide * 4)
                .colorAverage()
                .build()

        GoldAntimony = new Material.Builder(13129, SuSyUtility.susyId('gold_antimony'))
                .ingot().liquid(new FluidBuilder().temperature(1273))
                .components(Gold * 19, Antimony)
                .colorAverage()
                .build()

        SupportedChromiumIIIOxide = new Material.Builder(13130, SuSyUtility.susyId('supported_chromium_iii_oxide'))
                .dust()
                .flags(GENERATE_CATALYST_BED)
                .components(ChromiumIIIOxide, Alumina * 20)
                .colorAverage()
                .build()

        HexachlororhodicAcidSolution = new Material.Builder(13131, SuSyUtility.susyId('hexachlororhodic_acid_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Hydrogen * 3, Rhodium * 1, Chlorine * 6, Water * 18)
                .colorAverage()
                .build()

        HexachlororhodicAcidSolution.setFormula("(H3RhCl6)(H2O)18", true) //it's actually (H3RhCl6)10(H2O)179

        HexachlororuthenicAcidSolution = new Material.Builder(13132, SuSyUtility.susyId('hexachlororuthenic_acid_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Hydrogen * 2, Ruthenium * 1, Chlorine * 6, Water * 1)
                .colorAverage()
                .build()

        HexachlororuthenicAcidSolution.setFormula('(H2RuCl6)2(H2O)35', true)

        IronIIChlorideSolution = new Material.Builder(13133, SuSyUtility.susyId('iron_ii_chloride_solution'))
                .liquid()
                .components(IronIIChloride, Water * 2)
                .colorAverage()
                .build()

        BoricAcidSolution = new Material.Builder(13134, SuSyUtility.susyId('boric_acid_solution'))
                .liquid()
                .components(BoricAcid, Water)
                .colorAverage()
                .build()

        DilutedMagnesiumChlorideSolution = new Material.Builder(13135, SuSyUtility.susyId('diluted_magnesium_chloride_solution'))
                .liquid()
                .components(MagnesiumChlorideSolution, Water)
                .colorAverage()
                .build()

        SodiumHydrosulfideSolution = new Material.Builder(13136, SuSyUtility.susyId('sodium_hydrosulfide_solution'))
                .fluid()
                .components(SodiumHydrosulfide * 1, Water * 2)
                .colorAverage()
                .build()

        CobaltSulfateSolution = new Material.Builder(13137, SuSyUtility.susyId("cobalt_sulfate_solution"))
                .fluid()
                .components(CobaltSulfate, Water * 1)
                .colorAverage()
                .build()

        CobaltSulfateSolution.setFormula("(CoSO4)(H2O)", true)

        DilutedAmmoniumChlorideSolution = new Material.Builder(13138, SuSyUtility.susyId('diluted_ammonium_chloride_solution'))
                .liquid()
                .components(AmmoniumChloride * 1, Water * 2)
                .colorAverage()
                .build()

        SodiumSulfateAcetoneSolution = new Material.Builder(13139, SuSyUtility.susyId('sodium_sulfate_acetone_solution'))
                .liquid()
                .components(SodiumSulfate * 6, Acetone, Water * 9)
                .color(0x2c733a)
                .build()

        ChromiumSulfateSolution = new Material.Builder(13140, SuSyUtility.susyId('chromium_sulfate_solution'))
                .liquid()
                .components(Chrome * 4, Sulfur * 6, Oxygen * 24, Acetone, Water * 9)
                .color(0x2c733a)
                .build()

        ChromiumSulfateSolution.setFormula("(Cr2(SO4)3)2(C3H6O)(H2O)9", true)

        PlatinumRhodium = new Material.Builder(13141, SuSyUtility.susyId('platinum_rhodium'))
                .dust().liquid(new FluidBuilder().temperature(2113))
                .components(Platinum * 9, Rhodium)
                .color(0xffe1c8)
                .flags(GENERATE_FINE_WIRE)
                .blastTemp(1400, GasTier.MID)
                .build()

        CopperIIChlorideSolution = new Material.Builder(13142, SuSyUtility.susyId('copper_ii_chloride_solution'))
                .liquid()
                .components(CopperIIChloride, Water)
                .colorAverage()
                .build()

        CopperIIChlorideSolution.setFormula("(CuCl2)2(H2O)7", true)

        AmmoniumCarbonateSolution = new Material.Builder(13143, SuSyUtility.susyId('ammonium_carbonate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(AmmoniumCarbonate, Water)
                .colorAverage()
                .build()

        PotassiumPersulfateSolution = new Material.Builder(13144, SuSyUtility.susyId('potassium_persulfate_solution'))
                .liquid()
                .components(PotassiumPersulfate, Water * 2)
                .colorAverage()
                .build()

        AmmoniumPersulfateSolution = new Material.Builder(13145, SuSyUtility.susyId('ammonium_persulfate_solution'))
                .liquid()
                .components(AmmoniumPersulfate, Water * 2)
                .colorAverage()
                .build()

        YttriumChlorideSolution = new Material.Builder(13146, SuSyUtility.susyId('yttrium_chloride_solution'))
                .liquid()
                .components(YttriumChloride, Water * 6)
                .colorAverage()
                .build()

        LanthanumNitrateSolution = new Material.Builder(13147, SuSyUtility.susyId('lanthanum_nitrate_solution'))
                .liquid()
                .components(LanthanumNitrate, Water)
                .colorAverage()
                .build()

        CeriumIIIChlorideSolution = new Material.Builder(13148, SuSyUtility.susyId('cerium_iii_chloride_solution'))
                .liquid()
                .components(CeriumIIIChloride, Water * 8)
                .colorAverage()
                .build()

        PraseodymiumIIINitrateSolution = new Material.Builder(13149, SuSyUtility.susyId('praseodymium_iii_nitrate_solution'))
                .liquid()
                .components(PraseodymiumIIINitrate, Water)
                .colorAverage()
                .build()

        PraseodymiumIIINitrateSolution.setFormula("Pr(NO3)3(H2O)", true)

        GadoliniumChlorideSolution = new Material.Builder(13150, SuSyUtility.susyId('gadolinium_chloride_solution'))
                .liquid()
                .components(GadoliniumChloride * 8, Water * 29)
                .colorAverage()
                .build()

        DysprosiumChlorideSolution = new Material.Builder(13151, SuSyUtility.susyId('dysprosium_chloride_solution'))
                .liquid()
                .components(DysprosiumChloride, Water * 6)
                .colorAverage()
                .build()

        HolmiumChlorideSolution = new Material.Builder(13152, SuSyUtility.susyId('holmium_chloride_solution'))
                .liquid()
                .components(HolmiumChloride, Water * 6)
                .colorAverage()
                .build()

        ErbiumSulfateSolution = new Material.Builder(13153, SuSyUtility.susyId('erbium_sulfate_solution'))
                .liquid()
                .components(ErbiumSulfate, Water * 3)
                .colorAverage()
                .build()

        SodiumPhosphateSolution = new Material.Builder(13154, SuSyUtility.susyId('sodium_phosphate_solution'))
                .liquid()
                .components(SodiumPhosphate, Water)
                .colorAverage()
                .build()

        ThoriumChlorideSolution = new Material.Builder(13155, SuSyUtility.susyId('thorium_chloride_solution'))
                .liquid()
                .components(ThoriumChloride, Water * 6)
                .colorAverage()
                .build()

        HydroiodicAcid = new Material.Builder(13156, SuSyUtility.susyId('hydroiodic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(HydrogenIodide, Water)
                .colorAverage()
                .build()

        PotassiumChlorateSolution = new Material.Builder(13157, SuSyUtility.susyId('potassium_chlorate_solution'))
                .liquid()
                .components(PotassiumChlorate, Water)
                .colorAverage()
                .build()

        FerrousSulfamateSolution = new Material.Builder(13158, SuSyUtility.susyId('ferrous_sulfamate_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(FerrousSulfamate, SulfuricAcid * 2, Water * 9)
                .colorAverage()
                .build()

        SodiumNitriteSolution = new Material.Builder(13159, SuSyUtility.susyId('sodium_nitrite_solution'))
                .liquid()
                .components(SodiumNitrite, Water)
                .colorAverage()
                .build()

        PlutoniumReductionSolution = new Material.Builder(13160, SuSyUtility.susyId('plutonium_reduction_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(FerrousSulfamate, DilutedNitricAcid)
                .colorAverage()
                .build()

        BariumNitrateSolution = new Material.Builder(13161, SuSyUtility.susyId('barium_nitrate_solution'))
                .liquid()
                .components(BariumNitrate, Water)
                .colorAverage()
                .build()

        LithiumHydroxideSolution = new Material.Builder(13162, SuSyUtility.susyId('lithium_hydroxide_solution'))
                .liquid(new FluidBuilder().basic())
                .components(LithiumHydroxide, Water)
                .colorAverage()
                .build()

        DilutedSodiumFluorideSolution = new Material.Builder(13163, SuSyUtility.susyId('diluted_sodium_fluoride_solution'))
                .liquid()
                .components(SodiumFluoride, Water * 2)
                .colorAverage()
                .build()

        AcidicEthanolSolution = new Material.Builder(13164, SuSyUtility.susyId('acidic_ethanol_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Ethanol, HydrogenChloride, Water)
                .colorAverage()
                .build()

        LithiumHydroxideMotherLiquor = new Material.Builder(13165, SuSyUtility.susyId('lithium_hydroxide_mother_liquor'))
                .liquid(new FluidBuilder().basic())
                .components(LithiumHydroxide, Water * 8)
                .colorAverage()
                .build()

        LithiumHydroxideMonohydrate = new Material.Builder(13166, SuSyUtility.susyId('lithium_hydroxide_monohydrate'))
                .dust()
                .components(LithiumHydroxide, Water)
                .colorAverage()
                .build()

        LithiumHydroxideMonohydrate.setFormula("LiOH*H2O", true)

        AmmoniumDihydrogenPhosphateSolution = new Material.Builder(13167, SuSyUtility.susyId('ammonium_dihydrogen_phosphate_solution'))
                .liquid()
                .components(AmmoniumDihydrogenPhosphate * 2, Water)
                .colorAverage()
                .build()

        DiammoniumHydrogenPhosphateSolution = new Material.Builder(13168, SuSyUtility.susyId('diammonium_hydrogen_phosphate_solution'))
                .liquid()
                .components(DiammoniumHydrogenPhosphate, Water * 2)
                .colorAverage()
                .build()

        MagnesiumNitrateSolution = new Material.Builder(13169, SuSyUtility.susyId('magnesium_nitrate_solution'))
                .liquid()
                .components(MagnesiumNitrate, Water * 2)
                .colorAverage()
                .build()
        
        PlatinumOnCarbon = new Material.Builder(13170, SuSyUtility.susyId('platinum_on_carbon'))
                .dust()
                .components(Platinum, ActivatedCarbon * 10)
                .colorAverage()
                .build()

        DilutedLanthanumNitrateSolution = new Material.Builder(13171, SuSyUtility.susyId('diluted_lanthanum_nitrate_solution'))
                .liquid()
                .components(LanthanumNitrate * 2, Water * 3)
                .colorAverage()
                .build()

        HalophosphatePhosphor = new Material.Builder(13172, SuSyUtility.susyId('halophosphate_phosphor'))
                .dust()
                //.components(LanthanumNitrate * 2, Water * 3)
                .color(0xd6d1a9)
                .build()

        HalophosphatePhosphorSolution = new Material.Builder(13173, SuSyUtility.susyId('halophosphate_phosphor_solution'))
                .liquid()
                .color(0xd6d1a9)
                .build()
        
        AmorphousSilicaAlumina = new Material.Builder(13174 , SuSyUtility.susyId('amorphous_silica_alumina'))
                .dust()
                .flags(GENERATE_CATALYST_BED)
                .components(Silicon, Oxygen * 2, Alumina)
                .colorAverage()
                .build()

        BoronMixture = new Material.Builder(13175, SuSyUtility.susyId('boron_mixture'))
                .dust()
                .components(BoronTrioxide * 5, Magnesium * 3)
                .colorAverage()
                .build()

        AmmoniaCarbonDioxideMixture = new Material.Builder(13176, SuSyUtility.susyId('ammonia_carbon_dioxide_mixture'))
                .gas()
                .components(Ammonia, CarbonDioxide)
                .colorAverage()
                .build()

        PhosphoricChromicAcidSolution = new Material.Builder(13177, SuSyUtility.susyId('phosphoric_chromic_acid_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(ChromiumTrioxide, PhosphoricAcid * 4, Water * 35)
                .colorAverage()
                .build()

        YttriumAluminiumGarnetCerium = new Material.Builder(13178, SuSyUtility.susyId('yttrium_aluminium_garnet_cerium'))
                .dust()
                .color(0xfff1a8)
                .build()

        TabularAlumina = new Material.Builder(13179, SuSyUtility.susyId('tabular_alumina'))
                .dust()
                .components(Alumina)
                .color(0xe7e8f7)
                .build()

        ReactiveAlumina = new Material.Builder(13180, SuSyUtility.susyId('reactive_alumina'))
                .dust()
                .components(Alumina)
                .color(0xf1f2fa)
                .build()

        CopperIINitrateSolution = new Material.Builder(13181, SuSyUtility.susyId('copper_ii_nitrate_solution'))
                .liquid()
                .components(CopperIINitrate, Water)
                .colorAverage()
                .build()

        CopperIIAcetateSolution = new Material.Builder(13182, SuSyUtility.susyId('copper_ii_acetate_solution'))
                .liquid()
                .components(CopperIIAcetateMonohydrate * 1, Water * 2)
                .colorAverage()
                .build()

        CopperIIAcetateSolution.setFormula("Cu(C2H3O2)2(H2O)3", true)

        LeadChamberReactionMixture = new Material.Builder(13183, SuSyUtility.susyId('lead_chamber_reaction_mixture'))
                .liquid()
                .components(SulfurDioxide, NitrogenDioxide, Water)
                .colorAverage()
                .build()

        SupportedVanadiumPentoxide = new Material.Builder(13184, SuSyUtility.susyId('supported_vanadium_pentoxide'))
                .dust().liquid()
                .components(VanadiumPentoxide, PotassiumSulfate * 2, SiliconDioxide * 63)
                .colorAverage()
                .flags(GENERATE_CATALYST_BED)
                .build()
      
        // FREE ID: 13185-13186

        MetalHydrideMixAnode = new Material.Builder(13187, SuSyUtility.susyId('metal_hydride_mix_anode'))
                .dust()
                .components(AnnealedAB2MetalAlloy * 6, AnnealedAB5MetalAlloy * 3, Copper)
                .colorAverage()
                .iconSet(METALLIC)
                .flags(DISABLE_DECOMPOSITION)
                .build()

        VanadiumIIISulfateSolution = new Material.Builder(13188, SuSyUtility.susyId('vanadium_iii_sulfate_solution'))
                .liquid()
                .components(Vanadium * 2, Sulfur * 3, Oxygen * 12, Water)
                .color(0x114d21)
                .build()

        VanadiumIIISulfateSolution.setFormula("(V2(SO4)3)(H2O)", true)
        
        DilutedVanadiumIIISulfateSolution = new Material.Builder(13189, SuSyUtility.susyId('diluted_vanadium_iii_sulfate_solution'))
                .liquid()
                .components(Vanadium * 2, Sulfur * 3, Oxygen * 12, Water * 2)
                .color(0x356642)
                .build()

        DilutedVanadiumIIISulfateSolution.setFormula("(V2(SO4)3)(H2O)2", true)

        VanadylSulfateSolution = new Material.Builder(13190, SuSyUtility.susyId('vanadyl_sulfate_solution'))
                .liquid()
                .components(Vanadium, Sulfur, Oxygen * 5, Water)
                .color(0x150da8)
                .build()

        VanadylSulfateSolution.setFormula("(VOSO4)(H2O)", true)
      
        RawInvestmentCastingMixture = new Material.Builder(13191, SuSyUtility.susyId('raw_investment_casting_mixture'))
                .dust()
                .color(0x58A0A0)
                .components(SiliconDioxide * 3, Zircon * 2, SiliconCarbide * 2)
                .iconSet(SHINY)
                .build();

        SilicaCoatedInvestmentCastingMixture = new Material.Builder(13192, SuSyUtility.susyId('silica_coated_investment_casting_mixture'))
                .dust()
                .color(0x58A0A0)
                .components(SiliconDioxide * 3, Zircon * 2, SiliconCarbide * 2)
                .iconSet(LAPIS)
                .build();

        DriedSilicaCoatedInvestmentCastingMixture = new Material.Builder(13193, SuSyUtility.susyId('dried_silica_coated_investment_casting_mixture'))
                .dust()
                .color(0x64B7B7)
                .components(SiliconDioxide * 3, Zircon * 2, SiliconCarbide * 2)
                .iconSet(LAPIS)
                .build();

        SGlass = new Material.Builder(13194, SuSyUtility.susyId('s_glass'))
                .liquid(new FluidBuilder().temperature(1800))
                .color(0xC49FAD)
                .components(SiliconDioxide * 3, Alumina * 1, Magnesia * 1)
                .iconSet(BRIGHT)
                .build();
      
        YttriumNitrateSolution = new Material.Builder(13195, SuSyUtility.susyId('yttrium_nitrate_solution'))
                .liquid()
                .components(YttriumNitrate * 2, Water * 3)
                .color(0xF4F8D4)
                .build()
        
        YttriumNitrateSolution.setFormula('(Y(NO3)3)2(H2O)3', true)

        RegolithGases = new Material.Builder(13196, SuSyUtility.susyId('regolith_gases'))
                .gas()
                .components(Hydrogen * 14, CarbonMonoxide * 8, Ethylene * 5, CarbonDioxide * 1, Methanol * 1, Methane * 1, Ammonia * 1, Helium * 1)
                .color(0x4F594F)
                .build()

        DecarburizedRegolithGases = new Material.Builder(13197, SuSyUtility.susyId('decarburized_regolith_gases'))
                .gas()
                .components(Hydrogen * 14, CarbonMonoxide * 8, Ethylene * 5, Methanol * 1, Methane * 1, Ammonia * 1, Helium * 1)
                .color(0x516651)
                .build()

        HighPressureDecarburizedRegolithGases = new Material.Builder(13198, SuSyUtility.susyId('high_pressure_decarburized_regolith_gases'))
                .gas(new FluidBuilder().temperature(323))
                .components(Hydrogen * 14, CarbonMonoxide * 8, Ethylene * 5, Methanol * 1, Methane * 1, Ammonia * 1, Helium * 1)
                .color(0x516651)
                .build()

        HighPressureRegolithGases = new Material.Builder(13199, SuSyUtility.susyId('high_pressure_regolith_gases'))
                .gas(new FluidBuilder().temperature(323))
                .components(Hydrogen * 14, CarbonMonoxide * 8, Ethylene * 5, Methane * 1, Ammonia * 1, Helium * 1)
                .color(0x486651)
                .build()

        HighPressureRegolithLightGases = new Material.Builder(13200, SuSyUtility.susyId('high_pressure_regolith_light_gases'))
                .gas(new FluidBuilder().temperature(323))
                .components(Hydrogen * 14, CarbonMonoxide * 8, Ethylene * 5, Methane * 1, Helium * 1)
                .color(0x79AA88)
                .build()

        HalogenMix = new Material.Builder(13201, SuSyUtility.susyId('halogen_mix'))
                .gas()
                .components(HydrogenFluoride * 3, HydrogenChloride * 1)
                .color(0x85B200)
                .build()

        SupersaturatedCalciumChlorideSolution = new Material.Builder(13202, SuSyUtility.susyId('supersaturated_calcium_chloride_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(CalciumChloride * 1, HydrochloricAcid * 1)
                .color(0xBCFFE6)
                .build()

        SupersaturatedCalciumChlorideSolution.setFormula('(CaCl2)(H2O)(HCl)', true)

        AluminiumChlorideHexahydrate = new Material.Builder(13203, SuSyUtility.susyId('aluminium_chloride_hexahydrate'))
                .dust()
                .colorAverage()
                .components(AluminiumChloride * 1, Water * 6)
                .iconSet(METALLIC)
                .flags(DISABLE_DECOMPOSITION)
                .build();

        AluminiumChlorideHexahydrate.setFormula("AlCl3*(H2O)6", true)

        LunarRGlass = new Material.Builder(13204, SuSyUtility.susyId('lunar_r_glass'))
            .dust().liquid(new FluidBuilder().temperature(2300))
            .components(SiliconDioxide * 4, Alumina * 1, Quicklime * 1)
            .flags(DISABLE_DECOMPOSITION, GENERATE_PLATE)
            .color(0xFFE3CC)
            .iconSet(SHINY)
            .build()

        ManganeseCobaltNickelOxide = new Material.Builder(13205, SuSyUtility.susyId('manganese_cobalt_nickel_oxide'))
                .dust()
                .color(0x64B7B7)
                .components(ManganeseDioxide * 10, ManganeseIIOxide * 5, CobaltOxide * 12, NickelIIOxide * 3)
                .iconSet(DULL)
                .flags(GENERATE_PLATE, NO_UNIFICATION)
                .build();

        ManganeseCobaltNickelOxide.setFormula("Mn15Co12Ni3O40", true)

        ALICE = new Material.Builder(13206, SuSyUtility.susyId('alice'))
                .dust()
                .components(Aluminium * 2, Water * 3)
                .colorAverage()
                .iconSet(DULL)
                .flags(DISABLE_DECOMPOSITION)
                .build()
        
        ALICE.setProperty(SuSyPropertyKey.SOLID_ROCKET_FUEL, new SolidRocketFuelProperty(0.108, 100, 180))


        UltrapureHydrofluoricAcid = new Material.Builder(13207, SuSyUtility.susyId('ultrapure_hydrofluoric_acid'))
                .liquid()
                .components(HydrogenFluoride, Water)
                .color(0x0fc3d4)
                .build()

        UltrapureHydrofluoricAcid.setFormula("(HF)(H2O)", true)

        UltrapureIronIIIChlorideSolution = new Material.Builder(13208, SuSyUtility.susyId('ultrapure_iron_iii_chloride_solution'))
                .liquid()
                .components(Iron, Chlorine * 3, Water)
                .color(0x472500)
                .build()

        HighTemperatureSolder = new Material.Builder(13209, SuSyUtility.susyId('high_temperature_solder'))
                .dust().liquid(new FluidBuilder().temperature(309))
                .components(Lead * 97, Silver * 2, Tin)
                .build()

        HydrogenChlorideSulfurDioxideMixture = new Material.Builder(13210, SuSyUtility.susyId('hydrogen_chloride_sulfur_dioxide_mixture'))
                .gas(new FluidBuilder().acidic())
                .components(HydrogenChloride, SulfurDioxide)
                .colorAverage()
                .build()

        EnameledCopper = new Material.Builder(13211, SuSyUtility.susyId('enameled_copper'))
                .flags(GENERATE_FINE_WIRE)
                .components(Copper)
                .color(0xe8ab5a)
                .ingotSmeltInto(Copper)
                .arcSmeltInto(Copper)
                .macerateInto(Copper)
                .build()

        EnameledGold = new Material.Builder(13212, SuSyUtility.susyId('enameled_gold'))
                .flags(GENERATE_FINE_WIRE)
                .components(Gold)
                .color(0xe8d574)
                .ingotSmeltInto(Gold)
                .arcSmeltInto(Gold)
                .macerateInto(Gold)
                .build()

        EnameledGrapheneCoatedGold = new Material.Builder(13213, SuSyUtility.susyId('enameled_graphene_coated_gold'))
                .flags(GENERATE_FINE_WIRE)
                .components(Gold, Carbon)
                .color(0xad9c4c)
                .ingotSmeltInto(Gold)
                .arcSmeltInto(Gold)
                .macerateInto(Gold)
                .build()

        GrapheneCoatedGold = new Material.Builder(13214, SuSyUtility.susyId('graphene_coated_gold'))
                .flags(GENERATE_FINE_WIRE)
                .components(Gold, Carbon)
                .color(0xa38c21)
                .ingotSmeltInto(Gold)
                .arcSmeltInto(Gold)
                .macerateInto(Gold)
                .build()
        
        UltrapureHydrochloricAcid = new Material.Builder(13215, SuSyUtility.susyId('ultrapure_hydrochloric_acid'))
                .liquid()
                .components(HydrogenChloride, Water)
                .color(0x0fd47b)
                .build()

        UltrapureHydrogenPeroxideSolution = new Material.Builder(13216, SuSyUtility.susyId('ultrapure_hydrogen_peroxide_solution'))
                .liquid()
                .components(HydrogenPeroxide * 1, Water * 1)
                .color(0x89cff0)
                .build()

        SilicaSulfurMix = new Material.Builder(13217, SuSyUtility.susyId('silica_sulfur_mix'))
            .dust().liquid(new FluidBuilder().temperature(388))
            .components(SiliconDioxide * 7, Sulfur * 16)
            .color(0xC1C462)
            .iconSet(DULL)
            .flags(DISABLE_DECOMPOSITION)
            .build()

        LunarConcrete = new Material.Builder(13218, SuSyUtility.susyId('lunar_concrete'))
            .dust().liquid(new FluidBuilder().temperature(388))
            .color(0x68684C)
            .iconSet(ROUGH)
            .flags(DISABLE_DECOMPOSITION)
            .build()

        // FREE ID: 13219

        WetSupportedCalciumAluminateNickel = new Material.Builder(13220, SuSyUtility.susyId('wet_supported_calcium_aluminate_nickel'))
                .dust()
                .components(Alumina * 5, Quicklime * 1, NickelIINitrate * 9, Water * 1)
                .colorAverage()
                .iconSet(DULL)
                .build()

        SupportedCalciumAluminateNickel = new Material.Builder(13221, SuSyUtility.susyId('supported_calcium_aluminate_nickel'))
                .dust()
                .components(Alumina * 5, Quicklime * 1, NickelIINitrate * 9)
                .colorAverage()
                .iconSet(DULL)
                .build()

        SodaLimeGlass = new Material.Builder(13222, SuSyUtility.susyId('soda_lime_glass'))
                .liquid(new FluidBuilder().temperature(1800))
                .components(SiliconDioxide * 75, SodiumOxide * 8, Quicklime * 11, Magnesia * 5, Alumina)
                .color(0xc8dcd8)
                .build()

        TelluriteGlass = new Material.Builder(13223, SuSyUtility.susyId('tellurite_glass'))
                .dust().liquid(new FluidBuilder().temperature(1000))
                .components(TelluriumDioxide * 50, LeadIIOxide * 45, BismuthIIIOxide * 2, BoronTrioxide * 3)
                .color(0xb8a878)
                .iconSet(SHINY)
                .build()

        PotashLimeGlassBlend = new Material.Builder(13224, SuSyUtility.susyId('potash_lime_glass_blend'))
                .dust()
                .components(SiliconDioxide * 79, Potash * 10, Quicklime * 11)
                .color(0xd6d0c4)
                .iconSet(SHINY)
                .build()

        SodaLimeGlassBlend = new Material.Builder(13225, SuSyUtility.susyId('soda_lime_glass_blend'))
                .dust()
                .components(SiliconDioxide * 75, SodiumOxide * 8, Quicklime * 11, Magnesia * 5, Alumina)
                .color(0xe0ddd2)
                .iconSet(SHINY)
                .build()

        EGlassBlend = new Material.Builder(13226, SuSyUtility.susyId('e_glass_blend'))
                .dust()
                .components(SiliconDioxide * 6, Alumina, BoronTrioxide, Quicklime * 2)
                .color(0x9fb0ac)
                .iconSet(SHINY)
                .build()

        SGlassBlend = new Material.Builder(13227, SuSyUtility.susyId('s_glass_blend'))
                .dust()
                .components(SiliconDioxide * 3, Alumina * 1, Magnesia * 1)
                .color(0xd4b8c2)
                .iconSet(SHINY)
                .build()

        TelluriteGlassBlend = new Material.Builder(13228, SuSyUtility.susyId('tellurite_glass_blend'))
                .dust().liquid(new FluidBuilder().temperature(1000))
                .components(TelluriumDioxide * 50, LeadIIOxide * 45, BismuthIIIOxide * 2, BoronTrioxide * 3)
                .color(0xb8a878)
                .iconSet(DULL)
                .build()

        DilutedSilane = New Material.Builder(132, SuSyUtility.susyId('diluted_'))
                .gas()
                .components(Silane, Hydrogen * 999)
                .color(0x7b8f83)
                .build()

        DilutedPhosphine = New Material.Builder(132, SuSyUtility.susyId('diluted_'))
                .gas()
                .components(Phosphine, Hydrogen * 9999)
                .color(0x728ba8)
                .build()

        DilutedDiborane = New Material.Builder(132, SuSyUtility.susyId('diluted_'))
                .gas()
                .components(Diborane, Hydrogen * 9999)
                .color(0x83a699)
                .build()

        DilutedCarbonTetrabromide = New Material.Builder(132, SuSyUtility.susyId('diluted_'))
                .gas(new FluidBuilder().temperature(368))
                .components(CarbonTetrabromide, Hydrogen * 9)
                .colorAverage()
                .build()
    }
}
