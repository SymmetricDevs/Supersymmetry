package material

import static material.SuSyMaterials.*

import gregtech.api.unification.material.Material
import gregtech.api.GregTechAPI
import gregtech.api.fluids.FluidBuilder
import gregtech.api.fluids.store.FluidStorageKeys
import gregtech.api.unification.material.properties.*

import supersymmetry.api.util.SuSyUtility
import supersymmetry.api.unification.material.properties.SuSyPropertyKey
import supersymmetry.api.unification.material.properties.FiberProperty

import static gregtechfoodoption.GTFOMaterialHandler.*
import static gregtech.api.unification.material.info.MaterialIconSet.*
import static gregtech.api.unification.material.info.MaterialFlags.*
import static gregtech.api.unification.material.Materials.*

class OrganicChemistryMaterials {

    static void register() {
        log.infoMC('Registering Organic Chemistry Materials!')
        register1()
        register2()
    }

    static void register1() {

        CarbonTetrafluoride = new Material.Builder(8380, SuSyUtility.susyId('carbon_tetrafluoride'))
                .gas()
                .components(Carbon, Fluorine * 4)
                .colorAverage()
                .build()

        ExpandedPolytetrafluoroethylene = new Material.Builder(8789, SuSyUtility.susyId('expanded_polytetrafluoroethylene'))
                .polymer(1)
                .color(0x634F4F)
                .flags(GENERATE_PLATE, GENERATE_FOIL, NO_UNIFICATION)
                .components(Carbon * 2, Fluorine * 4)
                .macerateInto(Polytetrafluoroethylene)
                .build();

        FourChloronitrobenzene = new Material.Builder(15000, SuSyUtility.susyId('four_chloronitrobenzene'))
                .dust()
                .components(Carbon * 6, Hydrogen * 4, Chlorine * 1, Nitrogen * 1, Oxygen * 2)
                .colorAverage()
                .build()

        FourNitroaniline = new Material.Builder(15001, SuSyUtility.susyId('four_nitroaniline'))
                .dust()
                .components(Carbon * 6, Hydrogen * 6, Nitrogen * 2, Oxygen * 2)
                .colorAverage()
                .build()

        ParaPhenylenediamine = new Material.Builder(15002, SuSyUtility.susyId('para_phenylenediamine'))
                .dust()
                .components(Carbon * 6, Hydrogen * 8, Nitrogen * 2)
                .colorAverage()
                .build()

        TwoTwoDichlorohydrazobenzene = new Material.Builder(15003, SuSyUtility.susyId('two_two_dichlorohydrazobenzene'))
                .dust()
                .components(Carbon * 12, Hydrogen * 10, Chlorine * 2, Nitrogen * 2)
                .colorAverage()
                .build()

        SodiumPhenoxide = new Material.Builder(15004, SuSyUtility.susyId('sodium_phenoxide'))
                .dust()
                .components(Carbon * 6, Hydrogen * 5, Sodium * 1, Oxygen * 1)
                .colorAverage()
                .build()

        IsophthaloylChloride = new Material.Builder(15005, SuSyUtility.susyId('isophthaloyl_chloride'))
                .dust()
                .components(Carbon * 8, Hydrogen * 4, Chlorine * 2, Oxygen * 2)
                .colorAverage()
                .build()

        CaprolactamOxime = new Material.Builder(15006, SuSyUtility.susyId('caprolactam_oxime'))
                .dust()
                .components(Carbon * 6, Hydrogen * 11, Nitrogen * 1, Oxygen * 1)
                .colorAverage()
                .build()

        TNT = new Material.Builder(15007, SuSyUtility.susyId('tnt'))
                .dust()
                .components(Carbon * 7, Hydrogen * 5, Nitrogen * 3, Oxygen * 6)
                .color(0xacb38d)
                .build()

        Polystyrene = new Material.Builder(15008, SuSyUtility.susyId('polystyrene'))
                .polymer(1)
                .liquid(new FluidBuilder().temperature(513))
                .components(Carbon * 8, Hydrogen * 8)
                .color(0xa2a389)
                .build()

        Polystyrene.setFormula('[C8H8]n', true)

        OneTwoDichlorobenzene = new Material.Builder(15009, SuSyUtility.susyId('one_two_dichlorobenzene'))
                .dust()
                .components(Carbon * 6, Hydrogen * 4, Chlorine * 2)
                .colorAverage()
                .build()

        PolyvinylideneFluoride = new Material.Builder(15010, SuSyUtility.susyId('polyvinylidene_fluoride'))
                .polymer(1)
                .liquid(new FluidBuilder().temperature(468))
                .color(0xfde3ff)
                .flags(GENERATE_FOIL)
                .components(Carbon * 2, Hydrogen * 2, Fluorine * 2)
                .build()

        PolyvinylideneFluoride.setFormula('[C2H2F2]n', true)

        Methylenedianiline = new Material.Builder(15011, SuSyUtility.susyId('methylenedianiline'))
                .dust()
                .components(Carbon * 13, Hydrogen * 14, Nitrogen * 2)
                .colorAverage()
                .build()

        MethyleneDiphenylDiisocyanate = new Material.Builder(15012, SuSyUtility.susyId('methylene_diphenyl_diisocyanate'))
                .dust()
                .components(Carbon * 15, Hydrogen * 10, Nitrogen * 2, Oxygen * 2)
                .colorAverage()
                .build()

        EthyleneCarbonate = new Material.Builder(15013, SuSyUtility.susyId('ethylene_carbonate'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 4, Oxygen * 3)
                .color(0x348060)
                .build()

        Rayon = new Material.Builder(15014, SuSyUtility.susyId('rayon'))
                .components(Carbon * 6, Hydrogen * 10, Oxygen * 5)
                .color(0xaee8d9)
                .build()

        Rayon.setFormula('C6H5(OH)4OH', true)
        Rayon.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(true, false, true))

        AlkaliCellulose = new Material.Builder(15015, SuSyUtility.susyId('alkali_cellulose'))
                .dust()
                .components(Carbon * 6, Hydrogen * 9, Oxygen * 5, Sodium * 1)
                .color(0x7d6547)
                .build()

        AlkaliCellulose.setFormula('[C6H7O2(OH)2ONa]n', true)

        SodiumCelluloseXanthate = new Material.Builder(15016, SuSyUtility.susyId('sodium_cellulose_xanthate'))
                .dust()
                .components(Carbon * 6, Hydrogen * 9, Oxygen * 5, Carbon * 1, Sulfur * 2, Sodium * 1)
                .color(0x7d6057)
                .build()

        PolymethylMethacrylate = new Material.Builder(15017, SuSyUtility.susyId('polymethyl_methacrylate'))
                .polymer(1)
                .liquid(new FluidBuilder().temperature(438))
                .color(0x72e0c9)
                .flags(GENERATE_FOIL)
                .components(Carbon * 5, Oxygen * 2, Hydrogen * 8)
                .build()

        PolymethylMethacrylate.setFormula('[C5H8O2]n', true)

        PhthalicAnhydride = new Material.Builder(15018, SuSyUtility.susyId('phthalic_anhydride'))
                .dust().liquid(new FluidBuilder().temperature(405))
                .components(Carbon * 8, Hydrogen * 4, Oxygen * 3)
                .colorAverage()
                .build()

        TributylPhosphate = new Material.Builder(15019, SuSyUtility.susyId('tributyl_phosphate'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 27, Oxygen * 4, Phosphorus * 1)
                .color(0xf5e3b3)
                .build()

        CrudeStyrene = new Material.Builder(15020, SuSyUtility.susyId('crude_styrene'))
                .liquid()
                .color(0x4d4d3e)
                .build()

        ChlorinatedMethaneMixture = new Material.Builder(15021, SuSyUtility.susyId('chlorinated_methane_mixture'))
                .liquid()
                .color(0x8327d9)
                .build()

        ChlorinatedChloromethaneMixture = new Material.Builder(15022, SuSyUtility.susyId('chlorinated_chloromethane_mixture'))
                .liquid()
                .color(0x6124bd)
                .build()

        ChlorinatedDichloromethaneMixture = new Material.Builder(15023, SuSyUtility.susyId('chlorinated_dichloromethane_mixture'))
                .liquid()
                .color(0x4922a3)
                .build()

        ChloromethaneSolution = new Material.Builder(15024, SuSyUtility.susyId('chloromethane_solution'))
                .liquid()
                .components(Chloromethane * 1, Water * 2)
                .colorAverage()
                .build()

        OneTwoDichloroethylene = new Material.Builder(15025, SuSyUtility.susyId('one_two_dichloroethylene'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 2, Chlorine * 2)
                .colorAverage()
                .build()

        AcidicTetrafluoroethylene = new Material.Builder(15026, SuSyUtility.susyId('acidic_tetrafluoroethylene'))
                .gas(new FluidBuilder().acidic())
                .components(Tetrafluoroethylene * 1, HydrogenChloride * 6)
                .color(0x726678)
                .build()

        TrinitromethaneSolution = new Material.Builder(15027, SuSyUtility.susyId('trinitromethane_solution'))
                .liquid(new FluidBuilder().acidic())
                .color(0x333c52)
                .build()

        TetranitronmethaneSolution = new Material.Builder(15028, SuSyUtility.susyId('tetranitromethane_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Tetranitromethane * 1, SulfuricAcid * 1, Water * 3)
                .color(0x373352)
                .build()

        ImpureDimethyldichlorosilane = new Material.Builder(15029, SuSyUtility.susyId('impure_dimethyldichlorosilane'))
                .liquid()
                .color(0x291e38)
                .build()

        ChlorinatedGlycerol = new Material.Builder(15030, SuSyUtility.susyId('chlorinated_glycerol'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 1, Chlorine * 2)
                .colorAverage()
                .build()

        EpichlorohydrinSolution = new Material.Builder(15031, SuSyUtility.susyId('epichlorohydrin_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(Epichlorohydrin * 1, Salt * 1, Water * 3)
                .color(0x9c6241)
                .build()

        AllylAlcoholMix = new Material.Builder(15032, SuSyUtility.susyId('allyl_alcohol_mix'))
                .liquid(new FluidBuilder().acidic())
                .color(0xbede9b)
                .build()

        DilutedEpichlorohydrin = new Material.Builder(15033, SuSyUtility.susyId('diluted_epichlorohydrin'))
                .liquid(new FluidBuilder().acidic())
                .components(Epichlorohydrin * 1, Salt * 1, Water * 1)
                .color(0x91664d)
                .build()

        Isobutane = new Material.Builder(15034, SuSyUtility.susyId('isobutane'))
                .gas()
                .components(Carbon * 4, Hydrogen * 10)
                .color(0x8a7566)
                .build()

        Isobutylene = new Material.Builder(15035, SuSyUtility.susyId('isobutylene'))
                .gas()
                .components(Carbon * 4, Hydrogen * 8)
                .color(0x917d61)
                .build()

        TriarylsulfoniumHexafluoroantimonate = new Material.Builder(15036, SuSyUtility.susyId('triarylsulfonium_hexafluoroantimonate'))
                .dust()
                .components(Carbon * 24, Hydrogen * 19, Fluorine * 6, Sulfur * 2, Antimony * 1)
                .color(0x31a374)
                .build()

        NMethylTwoPyrrolidone = new Material.Builder(15037, SuSyUtility.susyId('n_methyl_two_pyrrolidone'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 9, Nitrogen * 1, Oxygen * 1)
                .colorAverage()
                .build()

        TrimethylBorate = new Material.Builder(15038, SuSyUtility.susyId('trimethyl_borate'))
                .liquid()
                .components(Boron, Carbon * 3, Oxygen * 3, Hydrogen * 9)
                .colorAverage()
                .build()

        TrimethylBorate.setFormula("B(OCH3)3", true)

        AcidicMethylAcetateWaterMixture = new Material.Builder(15039, SuSyUtility.susyId('acidic_methyl_acetate_water_mixture'))
                .liquid(new FluidBuilder().acidic())
                .components(MethylAcetate * 1, SulfuricAcid * 1, Water * 2)
                .colorAverage()
                .build()

        AcidicMethylAcetateWaterMixture.setFormula("(C3H6O2)(H2SO4)(H2O)", true)

        TwoChloronitrobenzene = new Material.Builder(15040, SuSyUtility.susyId('two_chloronitrobenzene'))
                .dust().liquid(new FluidBuilder().temperature(306))
                .components(Carbon * 6, Hydrogen * 4, Chlorine * 1, Nitrogen * 1, Oxygen * 2)
                .color(0xc7c944)
                .build()

        ChloronitrobenzeneMixture = new Material.Builder(15041, SuSyUtility.susyId('chloronitrobenzene_mixture'))
                .dust().liquid(new FluidBuilder().temperature(330))
                .color(0xa4a644)
                .build()

        FourNitroanilineSolution = new Material.Builder(15042, SuSyUtility.susyId('four_nitroaniline_solution'))
                .liquid()
                .components(Toluene * 1, FourNitroaniline * 1)
                .colorAverage()
                .build()

        ParaPhenylenediamineSolution = new Material.Builder(15043, SuSyUtility.susyId('para_phenylenediamine_solution'))
                .liquid()
                .components(Toluene * 1, ParaPhenylenediamine * 1)
                .colorAverage()
                .build()

        TrimethylBorateSolution = new Material.Builder(15044, SuSyUtility.susyId('trimethyl_borate_solution'))
                .liquid(new FluidBuilder().acidic())
                .components(TrimethylBorate, SulfuricAcid, Water)
                .colorAverage()
                .build()

        DichlorobenzidineSolution = new Material.Builder(15045, SuSyUtility.susyId('dichlorobenzidine_solution'))
                .liquid()
                .components(Toluene * 1, Dichlorobenzidine * 1)
                .colorAverage()
                .build()

        Xylene = new Material.Builder(15046, SuSyUtility.susyId('xylene'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10)
                .color(0x2e281f)
                .build()

        Phosgene = new Material.Builder(15047, SuSyUtility.susyId('phosgene'))
                .liquid()
                .components(Carbon * 1, Oxygen * 1, Chlorine * 2)
                .colorAverage()
                .build()

        OneTwoDichloroethane = new Material.Builder(15048, SuSyUtility.susyId('one_two_dichloroethane'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 4, Chlorine * 2)
                .colorAverage()
                .build()

        Propionaldehyde = new Material.Builder(15049, SuSyUtility.susyId('propionaldehyde'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 1)
                .color(0x917b0f)
                .build()

        Cyclohexylamine = new Material.Builder(15050, SuSyUtility.susyId('cyclohexylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 13, Nitrogen * 1)
                .color(0xbfba8c)
                .build()

        DiphenylIsophthalateSolution = new Material.Builder(15051, SuSyUtility.susyId('diphenyl_isophthalate_solution'))
                .liquid()
                .components(DiphenylIsophtalate * 1, OneTwoDichloroethane * 1)
                .colorAverage()
                .build()

        DiaminobenzidineSolution = new Material.Builder(15052, SuSyUtility.susyId('diaminobenzidine_solution'))
                .liquid()
                .components(Diaminobenzidine * 1, Toluene * 1)
                .colorAverage()
                .build()

        OneOneTwoTwoTetrachloroethane = new Material.Builder(15053, SuSyUtility.susyId('one_one_two_two_tetrachloroethane'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 2, Chlorine * 4)
                .colorAverage()
                .build()

        PBIFoam = new Material.Builder(15054, SuSyUtility.susyId('pbi_foam'))
                .dust()
                .color(0x332d28)
                .build()

        PBIPrepolymer = new Material.Builder(15055, SuSyUtility.susyId('pbi_prepolymer'))
                .dust()
                .color(0x292623)
                .build()

        Dimethylacetamide = new Material.Builder(15056, SuSyUtility.susyId('dimethylacetamide'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 9, Nitrogen * 1, Oxygen * 1)
                .colorAverage()
                .build()

        PBISolution = new Material.Builder(15057, SuSyUtility.susyId('pbi_solution'))
                .liquid()
                .components(Dimethylacetamide * 1, Polybenzimidazole * 1, LithiumChloride * 1)
                .color(0x171410)
                .build()

        PBIWaste = new Material.Builder(15058, SuSyUtility.susyId('pbi_waste'))
                .liquid()
                .color(0x202226)
                .build()

        DibutylButylphosphonate = new Material.Builder(15059, SuSyUtility.susyId('dibutyl_butylphosphonate'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 27, Oxygen * 3, Phosphorus * 1)
                .color(0xf5e3b3)
                .build()

        Cyclohexanone = new Material.Builder(15060, SuSyUtility.susyId('cyclohexanone'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 10, Oxygen * 1)
                .color(0x2b1e11)
                .build()

        NHexadecylammoniumAcetate = new Material.Builder(15061, SuSyUtility.susyId('n_hexadecylammonium_acetate'))
                .dust()
                .components(Carbon * 16, Hydrogen * 39, Nitrogen * 1, Oxygen * 2)
                .color(0xffd4d4)
                .build()

        CaprolactamSolution = new Material.Builder(15062, SuSyUtility.susyId('caprolactam_solution'))
                .liquid()
                .components(AmmoniumSulfate * 1, Caprolactam * 1, Water * 2)
                .colorAverage()
                .build()

        Trimethylsilane = new Material.Builder(15063, SuSyUtility.susyId('trimethylsilane'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 9, Silicon * 1)
                .color(0xd9dddc)
                .build()

        Trimethylsilane.setFormula("(CH3)3SiH", true)

        Methyldichlorosilane = new Material.Builder(15064, SuSyUtility.susyId("methyldichlorosilane"))
                .gas()
                .components(Carbon * 1, Hydrogen * 4, Chlorine * 2, Silicon * 1)
                .color(0xd9dddc)
                .build()

        Methyldichlorosilane.setFormula("CH3Cl2SiH", true)

        Methyltrichlorosilane = new Material.Builder(15065, SuSyUtility.susyId("methyltrichlorosilane"))
                .liquid()
                .components(Carbon * 1, Hydrogen * 3, Silicon * 1, Chlorine * 3)
                .color(0xd9dddc)
                .build()

        Methyltrichlorosilane.setFormula("CH3SiCl3", true)

        CrackedOneTwoDichloroethaneMix = new Material.Builder(15066, SuSyUtility.susyId('cracked_one_two_dichloroethane_mix'))
                .liquid()
                .color(0x72afad)
                .build()

        VinylChlorideSuspension = new Material.Builder(15067, SuSyUtility.susyId('vinyl_chloride_suspension'))
                .liquid()
                .components(VinylChloride * 1, Water * 1)
                .colorAverage()
                .build()

        PolyvinylChlorideSuspension = new Material.Builder(15068, SuSyUtility.susyId('polyvinyl_chloride_suspension'))
                .liquid()
                .components(PolyvinylChloride * 1, Water * 1)
                .colorAverage()
                .build()

        StyreneSuspension = new Material.Builder(15069, SuSyUtility.susyId('styrene_suspension'))
                .liquid()
                .components(Styrene * 1, Water * 1)
                .colorAverage()
                .build()

        PolystyreneSuspension = new Material.Builder(15070, SuSyUtility.susyId('polystyrene_suspension'))
                .liquid()
                .components(Polystyrene * 1, Water * 1)
                .colorAverage()
                .build()

        VinylAcetateSuspension = new Material.Builder(15071, SuSyUtility.susyId('vinyl_acetate_suspension'))
                .liquid()
                .components(Methanol * 1, VinylAcetate * 1)
                .colorAverage()
                .build()

        PolyvinylAcetateSuspension = new Material.Builder(15072, SuSyUtility.susyId('polyvinyl_acetate_suspension'))
                .liquid()
                .components(Methanol * 1, PolyvinylAcetate * 1)
                .colorAverage()
                .build()

        Bleach = new Material.Builder(15073, SuSyUtility.susyId('bleach'))
                .liquid(new FluidBuilder().basic())
                .components(Sodium * 1, Chlorine * 1, Oxygen * 1, Water * 1)
                .colorAverage()
                .build()

        ImpureBleach = new Material.Builder(15074, SuSyUtility.susyId('impure_bleach'))
                .liquid(new FluidBuilder().basic())
                .components(Bleach * 1, Salt * 1, Water * 3)
                .colorAverage()
                .build()

        OneFourDichlorobenzeneSolution = new Material.Builder(15075, SuSyUtility.susyId('one_four_dichlorobenzene_solution'))
                .liquid()
                .components(Toluene * 1, Dichlorobenzene * 1)
                .colorAverage()
                .build()

        OneTwoDichlorobenzeneSolution = new Material.Builder(15076, SuSyUtility.susyId('one_two_dichlorobenzene_solution'))
                .liquid()
                .components(Toluene * 1, OneTwoDichlorobenzene * 1)
                .colorAverage()
                .build()

        StyreneButadieneSolution = new Material.Builder(15078, SuSyUtility.susyId('styrene_butadiene_solution'))
                .liquid()
                .components(Styrene * 1, Butadiene * 3, Ethanol * 1)
                .colorAverage()
                .build()

        OneBromobutane = new Material.Builder(15079, SuSyUtility.susyId('one_bromobutane'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 9, Bromine * 1)
                .colorAverage()
                .build()

        TwoFourFiveXylenolMixture = new Material.Builder(15080, SuSyUtility.susyId('two_four_five_xylenol_mixture'))
                .liquid(new FluidBuilder().temperature(400))
                .components(Carbon * 8, Hydrogen * 10, Oxygen * 1)
                .color(0x6e3632)
                .build()

        Butyllithium = new Material.Builder(15081, SuSyUtility.susyId('butyllithium'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 4, Hydrogen * 9, Lithium * 1)
                .colorAverage()
                .build()

        PolymerizedStyreneButadieneSolution = new Material.Builder(15083, SuSyUtility.susyId('polymerized_styrene_butadiene_solution'))
                .liquid()
                .color(0x332e2c)
                .build()

        TwoFourFiveXylenolMixture = new Material.Builder(15084, SuSyUtility.susyId('two_four_five_xylenol_mixture'))
                .liquid(new FluidBuilder().temperature(400))
                .components(Carbon * 8, Hydrogen * 10, Oxygen * 1)
                .color(0x6e3632)
                .build()

        TwoSixXylenol = new Material.Builder(15085, SuSyUtility.susyId('two_six_xylenol'))
                .liquid(new FluidBuilder().temperature(400))
                .components(Carbon * 8, Hydrogen * 10, Oxygen * 1)
                .color(0x572d2a)
                .build()

        Acetylene = new Material.Builder(15086, SuSyUtility.susyId('acetylene'))
                .gas()
                .components(Carbon * 2, Hydrogen * 2)
                .colorAverage()
                .build()

        TetrapropylammoniumBromide = new Material.Builder(15087, SuSyUtility.susyId('tetrapropylammonium_bromide'))
                .dust()
                .components(Carbon * 12, Hydrogen * 28, Bromine * 1, Nitrogen * 1)
                .color(0x916c0f)
                .build()

        Formaldehyde = new Material.Builder(15088, SuSyUtility.susyId('formaldehyde'))
                .gas()
                .components(Carbon * 1, Hydrogen * 2, Oxygen * 1)
                .colorAverage()
                .build()

        MethylamineMix = new Material.Builder(15089, SuSyUtility.susyId('methylamine_mix'))
                .liquid(new FluidBuilder().basic())
                .color(0x6b4ea6)
                .build()

        Methylamine = new Material.Builder(15090, SuSyUtility.susyId('methylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 1, Hydrogen * 5, Nitrogen * 1)
                .color(0x794c91)
                .build()

        Methylamine.setFormula('CH3NH2', true)

        Trimethylamine = new Material.Builder(15091, SuSyUtility.susyId('trimethylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 3, Hydrogen * 9, Nitrogen * 1)
                .color(0x4c2461)
                .build()

        Butynediol = new Material.Builder(15092, SuSyUtility.susyId('butynediol'))
                .liquid(new FluidBuilder().temperature(331))
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 2)
                .colorAverage()
                .build()

        Butanediol = new Material.Builder(15093, SuSyUtility.susyId('butanediol'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 2)
                .colorAverage()
                .build()

        GammaButyrolactone = new Material.Builder(15094, SuSyUtility.susyId('gamma_butyrolactone'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 2)
                .color(0x4242f5)
                .build()

        OneOneDichloroethane = new Material.Builder(15095, SuSyUtility.susyId('one_one_dichloroethane'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 4, Chlorine * 2)
                .colorAverage()
                .build()

        DimethyldichlorosilaneEmulsion = new Material.Builder(15096, SuSyUtility.susyId('dimethyldichlorosilane_emulsion'))
                .liquid()
                .color(0x542a4c)
                .build()

        TetrafluoroethyleneEmulsion = new Material.Builder(15097, SuSyUtility.susyId('tetrafluoroethylene_emulsion'))
                .liquid()
                .color(0x3b2e38)
                .build()

        Dichloromethane = new Material.Builder(15098, SuSyUtility.susyId('dichloromethane'))
                .liquid()
                .components(Carbon * 1, Hydrogen * 2, Chlorine * 2)
                .colorAverage()
                .build()

        CarbonTetrachloride = new Material.Builder(15099, SuSyUtility.susyId('carbon_tetrachloride'))
                .liquid()
                .components(Carbon * 1, Chlorine * 4)
                .colorAverage()
                .build()

        IsophthalicAcid = new Material.Builder(15100, SuSyUtility.susyId('isophthalic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 6, Oxygen * 4)
                .color(0x8ac294)
                .build()

        NPropanol = new Material.Builder(15101, SuSyUtility.susyId('n_propanol'))
                .liquid()
                .components()
                .color(0xad9113)
                .build()

        NPropanol.setFormula('CH3CH2CH2OH', true)

        PolytetrafluoroethyleneSolution = new Material.Builder(15102, SuSyUtility.susyId('polytetrafluoroethylene_solution'))
                .liquid()
                .components(Polytetrafluoroethylene * 1, Water * 1)
                .colorAverage()
                .build()

        AcidicChloronitrobenzeneMixture = new Material.Builder(15103, SuSyUtility.susyId('acidic_chloronitrobenzene_mixture'))
                .liquid(new FluidBuilder().acidic())
                .color(0xc18c18)
                .build()

        MixedDichlorobenzeneSolution = new Material.Builder(15104, SuSyUtility.susyId('mixed_dichlorobenzene_solution'))
                .liquid()
                .color(0xFF7F7F)
                .build()

        PhenolicNovolacsOligomer = new Material.Builder(15105, SuSyUtility.susyId('phenolic_novolacs_oligomer'))
                .liquid()
                .color(0xbfa26f)
                .build()

        Ethanolamine = new Material.Builder(15108, SuSyUtility.susyId('ethanolamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 2, Hydrogen * 7, Nitrogen * 1, Oxygen * 1)
                .color(0x56a6e3)
                .build()

        Diethanolamine = new Material.Builder(15109, SuSyUtility.susyId('diethanolamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 4, Hydrogen * 11, Nitrogen * 1, Oxygen * 2)
                .color(0x4296d6)
                .build()

        Triethanolamine = new Material.Builder(15110, SuSyUtility.susyId('triethanolamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 15, Nitrogen * 1, Oxygen * 3)
                .color(0x2e86c9)
                .build()

        EthyleneGlycol = new Material.Builder(15111, SuSyUtility.susyId('ethylene_glycol'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 6, Oxygen * 2)
                .color(0x2e86c9)
                .build()

        EthyleneOxide = new Material.Builder(15112, SuSyUtility.susyId('ethylene_oxide'))
                .gas()
                .components(Carbon * 2, Hydrogen * 4, Oxygen * 1)
                .colorAverage()
                .build()

        EthanolamineMix = new Material.Builder(15113, SuSyUtility.susyId('ethanolamine_mix'))
                .liquid(new FluidBuilder().basic())
                .color(0x3e86bd)
                .build()

        RichAmine = new Material.Builder(15114, SuSyUtility.susyId('rich_amine'))
                .liquid()
                .color(0x3ea8bd)
                .build()

        Pentane = new Material.Builder(15115, SuSyUtility.susyId('pentane'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 12)
                .color(0xe8e7be)
                .build()

        Hexane = new Material.Builder(15116, SuSyUtility.susyId('hexane'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 14)
                .color(0xcfceb6)
                .build()

        Furfural = new Material.Builder(15117, SuSyUtility.susyId('furfural'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 4, Oxygen * 2)
                .colorAverage()
                .build()

        Cresol = new Material.Builder(15118, SuSyUtility.susyId('cresol'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 8, Oxygen * 1)
                .color(0x827863)
                .build()

        Xylenol = new Material.Builder(15120, SuSyUtility.susyId('xylenol'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10, Oxygen * 1)
                .color(0x693834)
                .build()

        Creosol = new Material.Builder(15121, SuSyUtility.susyId('creosol'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10, Oxygen * 2)
                .color(0x473339)
                .build()

        Anthracene = new Material.Builder(15122, SuSyUtility.susyId('anthracene'))
                .dust()
                .components(Carbon * 14, Hydrogen * 10)
                .color(0x000000)
                .build()

        Triethylenediamine = new Material.Builder(15123, SuSyUtility.susyId('triethylenediamine'))
                .dust()
                .components(Carbon * 6, Hydrogen * 12, Nitrogen * 2)
                .colorAverage()
                .build()

        Polyurethane = new Material.Builder(15124, SuSyUtility.susyId('polyurethane'))
                .dust().liquid(new FluidBuilder().temperature(400))
                .flags(GENERATE_PLATE, FORCE_GENERATE_BLOCK, NO_UNIFICATION)
                .components(Carbon * 17, Hydrogen * 16, Nitrogen * 2, Oxygen * 4)
                .color(0xd1d1d1)
                .build()

        Polyurethane.setFormula('(C15H10N2O2)(C2H6O2)', true)

        DiethylEther = new Material.Builder(15125, SuSyUtility.susyId('diethyl_ether'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 1)
                .color(0x2177ff)
                .build()

        DiethylEther.setFormula("(C2H5)2O", true)

        Polypropylene = new Material.Builder(15126, SuSyUtility.susyId('polypropylene'))
                .polymer(1)
                .liquid(new FluidBuilder().temperature(444))
                .components(Carbon * 3, Hydrogen * 6)
                .color(0xdfe39a)
                .flags(GENERATE_FOIL)
                .build()

        Polypropylene.setFormula('[C3H6]n', true)

        Dimethylformamide = new Material.Builder(15127, SuSyUtility.susyId('dimethylformamide'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 7, Nitrogen * 1)
                .colorAverage()
                .build()

        Dimethylformamide.setFormula('(CH3)2NCH', true)

        Adamantanone = new Material.Builder(15128, SuSyUtility.susyId('adamantanone'))
                .dust()
                .components(Carbon * 10, Hydrogen * 14, Oxygen * 1)
                .colorAverage()
                .build()

        TwoEthylanthraquinone = new Material.Builder(15129, SuSyUtility.susyId('two_ethylanthraquinone'))
                .dust()
                .components(Carbon * 16, Hydrogen * 12, Oxygen * 2)
                .colorAverage()
                .build()

        TwoEthylanthrahydroquinone = new Material.Builder(15130, SuSyUtility.susyId('two_ethylanthrahydroquinone'))
                .liquid()
                .components(Carbon * 16, Hydrogen * 14, Oxygen * 2)
                .colorAverage()
                .build()

        Butanone = new Material.Builder(15131, SuSyUtility.susyId('butanone'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 8, Oxygen * 1)
                .colorAverage()
                .build()

        Durene = new Material.Builder(15132, SuSyUtility.susyId('durene'))
                .dust()
                .components(Carbon * 10, Hydrogen * 14)
                .colorAverage()
                .build()

        PyromelliticDianhydride = new Material.Builder(15133, SuSyUtility.susyId('pyromellitic_dianhydride'))
                .dust()
                .components(Carbon * 10, Hydrogen * 2, Oxygen * 6)
                .colorAverage()
                .build()

        FourFourOxydianiline = new Material.Builder(15134, SuSyUtility.susyId('four_four_oxydianiline'))
                .dust()
                .components(Carbon * 12, Hydrogen * 12, Nitrogen * 2, Oxygen * 1)
                .colorAverage()
                .build()

        KaptonK = new Material.Builder(15135, SuSyUtility.susyId('kapton_k'))
                .polymer(1)
                .flags(GENERATE_FOIL)
                .components(Carbon * 22, Hydrogen * 10, Nitrogen * 2, Oxygen * 5)
                .color(0xfabe19)
                .build()

        KaptonK.setFormula('[C22H10N2O5]n', true)

        KaptonE = new Material.Builder(15136, SuSyUtility.susyId('kapton_e'))
                .polymer(1)
                .components(Carbon * 22, Hydrogen * 10, Nitrogen * 2, Oxygen * 5)
                .color(0xdcfa19)
                .build()

        KaptonE.setFormula('[C22H10N2O5]n', true)

        TwoButanol = new Material.Builder(15137, SuSyUtility.susyId('two_butanol'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 1)
                .colorAverage()
                .build()

        Acetamide = new Material.Builder(15138, SuSyUtility.susyId('acetamide'))
                .dust()
                .components(Carbon * 2, Hydrogen * 5, Nitrogen * 1, Oxygen * 1)
                .colorAverage()
                .build()

        Hydrazine = new Material.Builder(15139, SuSyUtility.susyId('hydrazine'))
                .liquid(new FluidBuilder().basic())
                .components(Nitrogen * 2, Hydrogen * 4)
                .colorAverage()
                .build()

        Ethylenediamine = new Material.Builder(15140, SuSyUtility.susyId('ethylenediamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 2, Hydrogen * 8, Nitrogen * 2)
                .colorAverage()
                .build()

        Pyrocatechol = new Material.Builder(15141, SuSyUtility.susyId('pyrocatechol'))
                .dust().liquid(new FluidBuilder().temperature(380))
                .components(Carbon * 6, Hydrogen * 6, Oxygen * 2)
                .colorAverage()
                .build()

        AcetoneCyanohydrin = new Material.Builder(15142, SuSyUtility.susyId('acetone_cyanohydrin'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 7, Nitrogen * 1, Oxygen * 1)
                .colorAverage()
                .build()

        MethylMethacrylate = new Material.Builder(15143, SuSyUtility.susyId('methyl_methacrylate'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 8, Oxygen * 2)
                .colorAverage()
                .build()

        MethylMethacrylateEmulsion = new Material.Builder(15144, SuSyUtility.susyId('methyl_methacrylate_emulsion'))
                .liquid()
                .color(0x789c94)
                .build()

        PolymethylMethacrylateSolution = new Material.Builder(15145, SuSyUtility.susyId('polymethyl_methacrylate_solution'))
                .liquid()
                .color(0x79baad)
                .build()

        PolystyreneSulfonate = new Material.Builder(15146, SuSyUtility.susyId('polystyrene_sulfonate'))
                .polymer(1)
                .liquid(new FluidBuilder().temperature(300))
                .color(0x8f795e)
                .build()

        PolystyreneSulfonate.setFormula('[C8H7SO3]n', true)

        EthylenediaminetetraaceticAcid = new Material.Builder(15147, SuSyUtility.susyId('ethylenediaminetetraacetic_acid'))
                .dust()
                .components(Carbon * 10, Hydrogen * 16, Nitrogen * 2, Oxygen * 8)
                .colorAverage()
                .build()

        EthylenediaminetetraaceticAcid.setFormula('(H4EDTA)', true)

        TetrasodiumEthylenediaminetetraacetate = new Material.Builder(15148, SuSyUtility.susyId('tetrasodium_ethylenediaminetetraacetate'))
                .dust()
                .components(Carbon * 10, Hydrogen * 12, Nitrogen * 2, Sodium * 4, Oxygen * 8)
                .colorAverage()
                .build()

        TetrasodiumEthylenediaminetetraacetate.setFormula('(Na4EDTA)', true)

        Urea = new Material.Builder(15149, SuSyUtility.susyId('urea'))
                .dust().liquid(new FluidBuilder().temperature(406))
                .components(Carbon * 1, Oxygen * 1, Nitrogen * 2, Hydrogen * 4)
                .colorAverage()
                .build()

        Urea.setFormula('CO(NH2)2', true)

        Diiodobenzene = new Material.Builder(15150, SuSyUtility.susyId('diiodobenzene'))
                .dust()
                .components(Carbon * 6, Hydrogen * 4, Iodine * 2)
                .colorAverage()
                .build()

        TerephthalicAcid = new Material.Builder(15151, SuSyUtility.susyId('terephthalic_acid'))
                .dust().liquid(new FluidBuilder().temperature(473))
                .components(Carbon * 8, Hydrogen * 6, Oxygen * 4)
                .color(0xadf0ce)
                .build()

        Bistrichloromethylbenzene = new Material.Builder(15152, SuSyUtility.susyId('bistrichloromethylbenzene'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 4, Carbon * 2, Chlorine * 6)
                .colorAverage()
                .build()

        Bistrichloromethylbenzene.setFormula('C6H4(CCl3)2', true)

        TerephthaloylChloride = new Material.Builder(15153, SuSyUtility.susyId('terephthaloyl_chloride'))
                .dust()
                .components(Carbon * 8, Hydrogen * 4, Chlorine * 2, Oxygen * 2)
                .colorAverage()
                .build()

        Kevlar = new Material.Builder(15154, SuSyUtility.susyId('kevlar'))
                .color(0x4d443e)
                .components(Carbon * 14, Hydrogen * 10, Nitrogen * 2, Oxygen * 2)
                .flags(GENERATE_PLATE)
                .build()

        Kevlar.setFormula('[COC6H4CONHC6H4NH]n', true)
        Kevlar.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(true, false, true))

        BiphenylTetracarboxylicAcidDianhydride = new Material.Builder(15155, SuSyUtility.susyId('biphenyl_tetracarboxylic_acid_dianhydride'))
                .dust()
                .components(Carbon * 16, Hydrogen * 16, Oxygen * 6)
                .colorAverage()
                .build()

        CelluloseAcetate = new Material.Builder(15157, SuSyUtility.susyId('cellulose_acetate'))
                .dust()
                .components(Carbon * 76, Hydrogen * 114, Oxygen * 49)
                .color(0xd4c9ab)
                .build()

        CelluloseAcetate.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(false, false, false))

        Pyridine = new Material.Builder(15158, SuSyUtility.susyId('pyridine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 5, Hydrogen * 5, Nitrogen * 1)
                .color(0x202836)
                .build()

        Quinoline = new Material.Builder(15159, SuSyUtility.susyId('quinoline'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 9, Hydrogen * 7, Nitrogen * 1)
                .color(0x2e3620)
                .build()

        DimethylCarbonate = new Material.Builder(15160, SuSyUtility.susyId('dimethyl_carbonate'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 3)
                .colorAverage()
                .build()

        DiethyleneGlycol = new Material.Builder(15161, SuSyUtility.susyId('diethylene_glycol'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 3)
                .color(0x2ec9c1)
                .build()

        DiglycolicAcid = new Material.Builder(15162, SuSyUtility.susyId('diglycolic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 5)
                .colorAverage()
                .build()

        NOctanol = new Material.Builder(15163, SuSyUtility.susyId('n_octanol'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 18, Oxygen * 1)
                .color(0xbf8454)
                .build()

        NOctanol.setFormula('C8H17OH', true)

        NOctylamine = new Material.Builder(15164, SuSyUtility.susyId('n_octylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 8, Hydrogen * 19, Nitrogen * 1)
                .color(0xeb8634)
                .build()

        Dioctylamine = new Material.Builder(15165, SuSyUtility.susyId('dioctylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 16, Hydrogen * 35, Nitrogen * 1)
                .colorAverage()
                .build()

        TetraoctylDiglycolamide = new Material.Builder(15166, SuSyUtility.susyId('tetraoctyl_diglycolamide'))
                .liquid()
                .components(Carbon * 36, Hydrogen * 72, Nitrogen * 2, Oxygen * 3)
                .colorAverage()
                .build()

        TwoEthylTwoHexenal = new Material.Builder(15167, SuSyUtility.susyId('two_ethyl_two_hexenal'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 14, Oxygen * 1)
                .colorAverage()
                .build()

        TwoEthylhexanol = new Material.Builder(15168, SuSyUtility.susyId('two_ethylhexanol'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 18, Oxygen * 1)
                .colorAverage()
                .build()

        DiTwoEthylhexylPhosphoricAcid = new Material.Builder(15169, SuSyUtility.susyId('di_two_ethylhexyl_phosphoric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 16, Hydrogen * 35, Oxygen * 4, Phosphorus * 1)
                .color(0xb5a677)
                .build()

        DiTwoEthylhexylPhosphoricAcid.setFormula('(C8H17O)2PO(OH)2', true)

        LauricAcid = new Material.Builder(15170, SuSyUtility.susyId('lauric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 12, Hydrogen * 24, Oxygen * 2)
                .color(0xe39c32)
                .build()

        CapricAcid = new Material.Builder(15171, SuSyUtility.susyId('capric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 10, Hydrogen * 20, Oxygen * 2)
                .color(0xe3ba32)
                .build()

        PrimaryAmineN = new Material.Builder(15172, SuSyUtility.susyId('primary_amine_n'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 20, Hydrogen * 43, Nitrogen * 1)
                .color(0x8533e8)
                .build()

        NineOctadecene = new Material.Builder(15173, SuSyUtility.susyId('nine_octadecanone'))
                .liquid()
                .components(Carbon * 18, Hydrogen * 36, Oxygen * 1)
                .colorAverage()
                .build()

        TriOctylDecylAmine = new Material.Builder(15174, SuSyUtility.susyId('tri_octyl_decyl_amine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 54, Hydrogen * 111, Nitrogen * 1)
                .color(0x6776c9)
                .build()

        Diethylbenzene = new Material.Builder(15175, SuSyUtility.susyId('diethylbenzene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 14)
                .color(0xad9797)
                .build()

        Divinylbenzene = new Material.Builder(15176, SuSyUtility.susyId('divinylbenzene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 10)
                .color(0xad9797)
                .build()

        NButanol = new Material.Builder(15177, SuSyUtility.susyId('n_butanol'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 1)
                .colorAverage()
                .build()

        DibutylCarbitol = new Material.Builder(15178, SuSyUtility.susyId('dibutyl_carbitol'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 26, Oxygen * 3)
                .color(0x89db6b)
                .build()

        DibutylCarbitol.setFormula('(C4H9OC2H4)2O', true)

        MonoTwoEthylhexylPhosphoricAcid = new Material.Builder(15179, SuSyUtility.susyId('mono_two_ethylhexyl_phosphoric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 16, Hydrogen * 34, Oxygen * 3, Phosphorus * 1)
                .color(0xb5a677)
                .build()

        MonoTwoEthylhexylPhosphoricAcid.setFormula('(C8H17O)2PO(OH)', true)

        MethylIsobutylKetone = new Material.Builder(15180, SuSyUtility.susyId('methyl_isobutyl_ketone'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 12, Oxygen * 1)
                .color(0x86dbb1)
                .build()

        MethylIsobutylCarbinol = new Material.Builder(15181, SuSyUtility.susyId('methyl_isobutyl_carbinol'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 14, Oxygen * 1)
                .color(0x79c4c7)
                .build()

        NHexanol = new Material.Builder(15182, SuSyUtility.susyId('n_hexanol'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 14, Oxygen * 1)
                .color(0xff9640)
                .build()

        NHexanol.setFormula('C6H13OH', true)

        NDecanol = new Material.Builder(15183, SuSyUtility.susyId('n_decanol'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 22, Oxygen * 1)
                .color(0xdb8035)
                .build()

        NDecanol.setFormula('C10H21OH', true)

        NDodecanol = new Material.Builder(15184, SuSyUtility.susyId('n_dodecanol'))
                .liquid(new FluidBuilder().temperature(293))
                .components(Carbon * 12, Hydrogen * 26, Oxygen * 1)
                .color(0xbd6e2d)
                .build()

        NDodecanol.setFormula('C12H25OH', true)

        NTetradecanol = new Material.Builder(15185, SuSyUtility.susyId('n_tetradecanol'))
                .liquid(new FluidBuilder().temperature(311))
                .components(Carbon * 14, Hydrogen * 30, Oxygen * 1)
                .color(0x2177ff)
                .build()

        NTetradecanol.setFormula('C14H29OH', true)

        NHexadecanol = new Material.Builder(15186, SuSyUtility.susyId('n_hexadecanol'))
                .liquid(new FluidBuilder().temperature(323))
                .components(Carbon * 16, Hydrogen * 34, Oxygen * 1)
                .color(0x824b1e)
                .build()

        NHexadecanol.setFormula('C16H33OH', true)

        OleicAcid = new Material.Builder(15187, SuSyUtility.susyId('oleic_acid'))
                .dust().liquid(new FluidBuilder().temperature(293))
                .components(Carbon * 18, Hydrogen * 34, Oxygen * 2)
                .color(0xb1d1ae)
                .build()

        LinoleicAcid = new Material.Builder(15188, SuSyUtility.susyId('linoleic_acid'))
                .dust().liquid(new FluidBuilder().temperature(293))
                .components(Carbon * 18, Hydrogen * 32, Oxygen * 2)
                .color(0xbfd1a3)
                .build()

        PalmiticAcid = new Material.Builder(15189, SuSyUtility.susyId('palmitic_acid'))
                .dust().liquid(new FluidBuilder().temperature(335))
                .components(Carbon * 16, Hydrogen * 32, Oxygen * 2)
                .color(0xd4d392)
                .build()

        Capsaicin = new Material.Builder(15190, SuSyUtility.susyId('capsaicin'))
                .dust()
                .components(Carbon * 18, Hydrogen * 27, Nitrogen * 1, Oxygen * 3)
                .color(0xff1900)
                .build()

        Diisopropylamine = new Material.Builder(15191, SuSyUtility.susyId('diisopropylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 15, Nitrogen * 1)
                .colorAverage()
                .build()

        Diisopropylaminoethanol = new Material.Builder(15192, SuSyUtility.susyId('diisopropylaminoethanol'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 8, Hydrogen * 19, Nitrogen * 1, Oxygen * 1)
                .colorAverage()
                .build()

        IsopropylAlcohol = new Material.Builder(15193, SuSyUtility.susyId('isopropyl_alcohol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 8, Oxygen * 1)
                .colorAverage()
                .build()

        IsopropylAlcohol.setFormula('(CH3)2CHOH', true)

        Triethylamine = new Material.Builder(15194, SuSyUtility.susyId('triethylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 15, Nitrogen * 1)
                .color(0xe07d26)
                .build()

        Diethylamine = new Material.Builder(15195, SuSyUtility.susyId('diethylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 4, Hydrogen * 11, Nitrogen * 1)
                .color(0xf59542)
                .build()

        Ethylamine = new Material.Builder(15196, SuSyUtility.susyId('ethylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 2, Hydrogen * 7, Nitrogen * 1)
                .color(0xf5a55f)
                .build()

        Diethylacetamide = new Material.Builder(15197, SuSyUtility.susyId('diethylacetamide'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 13, Oxygen * 1, Nitrogen * 1)
                .colorAverage()
                .build()

        Diethylacetimidamine = new Material.Builder(15198, SuSyUtility.susyId('diethylacetimidamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 14, Nitrogen * 2)
                .colorAverage()
                .build()

        Novichok = new Material.Builder(15199, SuSyUtility.susyId('novichok'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 16, Fluorine * 1, Nitrogen * 2, Oxygen * 1, Phosphorus * 1)
                .colorAverage()
                .build()

        IsoamylAlcohol = new Material.Builder(15200, SuSyUtility.susyId('isoamyl_alcohol'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 12, Oxygen * 1)
                .color(0x23ad13)
                .build()

        IsoamylAlcohol.setFormula('(CH3)2CHCH2CH2OH', true)

        IsobutylAlcohol = new Material.Builder(15201, SuSyUtility.susyId('isobutyl_alcohol'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 1)
                .color(0xa0ad13)
                .build()

        IsobutylAlcohol.setFormula('(CH3)2CHCH2OH', true)

        CaprylicAcid = new Material.Builder(15202, SuSyUtility.susyId('caprylic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 8, Hydrogen * 16, Oxygen * 2)
                .color(0x748545)
                .build()

        OctanoylChloride = new Material.Builder(15203, SuSyUtility.susyId('octanoyl_chloride'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 15, Chlorine * 1, Oxygen * 1)
                .color(0x458548)
                .build()

        PerfluorooctanoylFluoride = new Material.Builder(15204, SuSyUtility.susyId('perfluorooctanoyl_fluoride'))
                .liquid()
                .components(Carbon * 8, Fluorine * 16, Oxygen * 1)
                .color(0x288a7b)
                .build()

        PerfluorooctanoicAcid = new Material.Builder(15205, SuSyUtility.susyId('perfluorooctanoic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 1, Fluorine * 15, Oxygen * 2)
                .color(0x24bfa8)
                .build()

        OneButene = new Material.Builder(15206, SuSyUtility.susyId('one_butene'))
                .gas()
                .components(Carbon * 4, Hydrogen * 8)
                .color(0xed9595)
                .build()

        TwoButene = new Material.Builder(15207, SuSyUtility.susyId('two_butene'))
                .gas()
                .components(Carbon * 4, Hydrogen * 8)
                .color(0xab6009)
                .build()

        NPentanol = new Material.Builder(15208, SuSyUtility.susyId('n_pentanol'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 12, Oxygen * 1)
                .color(0xb37834)
                .build()

        CumeneHydroperoxide = new Material.Builder(15209, SuSyUtility.susyId('cumene_hydroperoxide'))
                .liquid()
                .components(Carbon * 9, Hydrogen * 12, Oxygen * 2)
                .color(0x552228)
                .build()

        SodiumEthylXanthate = new Material.Builder(15210, SuSyUtility.susyId('sodium_ethyl_xanthate'))
                .dust()
                .components(Carbon * 3, Hydrogen * 5, Oxygen * 1, Sulfur * 2, Sodium * 1)
                .color(0xfdffbf)
                .build()

        SodiumEthylXanthate.setFormula('CH3CH2OCS2Na', true)

        PotassiumAmylXanthate = new Material.Builder(15211, SuSyUtility.susyId('potassium_amyl_xanthate'))
                .dust()
                .components(Carbon * 6, Hydrogen * 11, Oxygen * 1, Sulfur * 2, Potassium * 1)
                .color(0xe0d582)
                .build()

        PotassiumAmylXanthate.setFormula('C5H11OCS2K', true)

        Isobutyraldehyde = new Material.Builder(15212, SuSyUtility.susyId('isobutyraldehyde'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 8, Oxygen * 1)
                .color(0x9ccf69)
                .build()

        SodiumIsobutylXanthate = new Material.Builder(15213, SuSyUtility.susyId('sodium_isobutyl_xanthate'))
                .dust()
                .components(Carbon * 5, Hydrogen * 9, Oxygen * 1, Sulfur * 2, Sodium * 1)
                .color(0xb1bf60)
                .build()

        SodiumIsobutylXanthate.setFormula('(CH3)2CHCH2OCS2Na', true)

        PotassiumIsopropylXanthate = new Material.Builder(15214, SuSyUtility.susyId('potassium_isopropyl_xanthate'))
                .dust()
                .components(Carbon * 4, Hydrogen * 7, Oxygen * 1, Sulfur * 2, Potassium * 1)
                .color(0xcbdb6b)
                .build()

        PotassiumIsopropylXanthate.setFormula('(CH3)2CHOCS2K', true)

        PotassiumEthylXanthate = new Material.Builder(15215, SuSyUtility.susyId('potassium_ethyl_xanthate'))
                .dust()
                .components(Carbon * 3, Hydrogen * 5, Oxygen * 1, Sulfur * 2, Potassium * 1)
                .color(0xfdffc8)
                .build()

        PotassiumEthylXanthate.setFormula('CH3CH2OCS2K', true)

        Valeraldehyde = new Material.Builder(15216, SuSyUtility.susyId('valeraldehyde'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 10, Oxygen * 1)
                .color(0xb3af34)
                .build()

        NHexadecylamine = new Material.Builder(15217, SuSyUtility.susyId('n_hexadecylamine'))
                .dust()
                .components(Carbon * 16, Hydrogen * 35, Nitrogen * 1)
                .color(0xcff5ff)
                .build()

        TertButanol = new Material.Builder(15218, SuSyUtility.susyId('tert_butanol'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 1)
                .colorAverage()
                .build()

        TertButanol.setFormula('(CH3)3COH', true)

        ButylatedHydroxytoluene = new Material.Builder(15219, SuSyUtility.susyId('butylated_hydroxytoluene'))
                .liquid()
                .components(Carbon * 15, Hydrogen * 25, Oxygen * 1)
                .colorAverage()
                .build()

        ButylatedHydroxytoluene.setFormula('((CH3)3C)2CH3C6H2OH', true)

        DimethylTertButylphenol = new Material.Builder(15220, SuSyUtility.susyId('dimethyl_tert_butylphenol'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 18, Oxygen * 1)
                .colorAverage()
                .build()

        DimethylTertButylphenol.setFormula('(CH3)2(CH3)3C7H2OH', true)

        AluminiumPhenolate = new Material.Builder(15221, SuSyUtility.susyId('aluminium_phenolate'))
                .dust()
                .components(Carbon * 18, Hydrogen * 15, Aluminium * 1, Oxygen * 3)
                .colorAverage()
                .build()

        AluminiumPhenolate.setFormula('Al(OC6H5)3', true)

        DiTertButylphenol = new Material.Builder(15222, SuSyUtility.susyId('di_tert_butylphenol'))
                .liquid()
                .components(Carbon * 14, Hydrogen * 22, Oxygen * 1)
                .colorAverage()
                .build()

        DiTertButylphenol.setFormula('((CH3)3C)2C6H3OH', true)

        IsoOctane = new Material.Builder(15223, SuSyUtility.susyId('isooctane'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 18)
                .colorAverage()
                .build()

        IsoOctane.setFormula('(CH3)3CCH2CH(CH3)2', true)

        PurifiedIsoprene = new Material.Builder(15224, SuSyUtility.susyId('purified_isoprene'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 8)
                .color(0x000000)
                .build()

        Cyclopentadiene = new Material.Builder(15225, SuSyUtility.susyId('cyclopentadiene'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 6)
                .color(0x403c32)
                .build()

        Hexamethylenetetramine = new Material.Builder(15226, SuSyUtility.susyId('hexamethylenetetramine'))
                .dust()
                .components(Carbon * 6, Hydrogen * 12, Nitrogen * 4)
                .colorAverage()
                .build()

        Ferrocene = new Material.Builder(15227, SuSyUtility.susyId('ferrocene'))
                .dust()
                .components(Carbon * 10, Hydrogen * 10, Iron * 1)
                .color(0x403c32)
                .build()

        Ferrocene.setFormula('Fe(C5H5)2', true)

        Polyisoprene = new Material.Builder(15228, SuSyUtility.susyId('polyisoprene'))
                .dust()
                .iconSet(SHINY)
                .components(Carbon * 5, Hydrogen * 8)
                .color(0x1f1f1f)
                .build()

        Polyisoprene.setFormula('[C5H8]n', true)

        Chloroethane = new Material.Builder(15229, SuSyUtility.susyId('chloroethane'))
                .gas()
                .components(Carbon * 2, Hydrogen * 5, Chlorine * 1)
                .colorAverage()
                .build()

        ExtractedCaprolactamSolution = new Material.Builder(15230, SuSyUtility.susyId('extracted_caprolactam_solution'))
                .liquid()
                .components(Caprolactam * 1, Toluene * 1)
                .colorAverage()
                .build()

        Trimethylaluminium = new Material.Builder(15231, SuSyUtility.susyId('trimethylaluminium'))
                .liquid()
                .components(Aluminium * 1, Carbon * 3, Hydrogen * 9)
                .color(0x7abfb4)
                .build()

        Trimethylaluminium.setFormula('Al(CH3)3', true)

        Methylaluminoxane = new Material.Builder(15232, SuSyUtility.susyId('methylaluminoxane'))
                .dust()
                .components(Aluminium * 1, Carbon * 1, Hydrogen * 3, Oxygen * 1)
                .color(0x33a391)
                .build()

        ZirconoceneDichloride = new Material.Builder(15233, SuSyUtility.susyId('zirconocene_dichloride'))
                .dust()
                .components(Zirconium * 1, Carbon * 10, Hydrogen * 10, Chlorine * 2)
                .color(0x3ea0a3)
                .build()

        ZirconoceneDichloride.setFormula('Zr(C5H5)2Cl2', true)

        Tetrahydrofuran = new Material.Builder(15234, SuSyUtility.susyId('tetrahydrofuran'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 8, Oxygen * 1)
                .color(0xd13485)
                .build()

        AcidicRichAmine = new Material.Builder(15235, SuSyUtility.susyId('acidic_rich_amine'))
                .liquid()
                .color(0x6ca0ab)
                .build()

        OctylHydroxamicAcid = new Material.Builder(15236, SuSyUtility.susyId('octyl_hydroxamic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 17, Oxygen * 2, Nitrogen * 1)
                .color(0xd47f31)
                .build()

        PotassiumOctylHydroxamate = new Material.Builder(15237, SuSyUtility.susyId('potassium_octyl_hydroxamate'))
                .dust()
                .components(Carbon * 8, Hydrogen * 16, Oxygen * 2, Nitrogen * 1, Potassium * 1)
                .color(0xd47f50)
                .build()

        PotassiumButylXanthate = new Material.Builder(15238, SuSyUtility.susyId('potassium_butyl_xanthate'))
                .dust()
                .components(Carbon * 5, Hydrogen * 9, Oxygen * 1, Sulfur * 2, Potassium * 1)
                .color(0xd1c675)
                .build()

        PotassiumButylXanthate.setFormula('C4H9OCS2K', true)

        PicricAcid = new Material.Builder(15239, SuSyUtility.susyId('picric_acid'))
                .dust()
                .components(Carbon * 6, Hydrogen * 3, Nitrogen * 3, Oxygen * 7)
                .color(0xc2ba1f)
                .build()

        Monomethylhydrazine = new Material.Builder(15240, SuSyUtility.susyId('monomethylhydrazine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 1, Hydrogen * 6, Nitrogen * 2)
                .color(0x558ca6)
                .build()

        OrthoXylene = new Material.Builder(15241, SuSyUtility.susyId('ortho_xylene'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10)
                .color(0x3d3427)
                .build()

        MetaXylene = new Material.Builder(15242, SuSyUtility.susyId('meta_xylene'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10)
                .color(0x40392f)
                .build()

        ParaXylene = new Material.Builder(15243, SuSyUtility.susyId('para_xylene'))
                .dust().liquid(new FluidBuilder().temperature(293))
                .flags(NO_UNIFICATION)
                .components(Carbon * 8, Hydrogen * 10)
                .color(0x1a1611)
                .build()

        MetaParaXyleneMixture = new Material.Builder(15244, SuSyUtility.susyId('meta_para_xylene_mixture'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10)
                .color(0x2b2319)
                .build()

        Tripropylamine = new Material.Builder(15245, SuSyUtility.susyId('tripropylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 9, Hydrogen * 21, Nitrogen * 1)
                .color(0x90b846)
                .build()

        OneBromopropane = new Material.Builder(15246, SuSyUtility.susyId('one_bromopropane'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 7, Bromine * 1)
                .color(0x9e833f)
                .build()

        Triethylenetetramine = new Material.Builder(15247, SuSyUtility.susyId('triethylenetetramine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 18, Nitrogen * 4)
                .color(0x3d98ab)
                .build()

        Aminoethylpiperazine = new Material.Builder(15248, SuSyUtility.susyId('aminoethylpiperazine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 6, Hydrogen * 15, Nitrogen * 3)
                .color(0xcce862)
                .build()

        Diethylenetriamine = new Material.Builder(15249, SuSyUtility.susyId('diethylenetriamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 4, Hydrogen * 13, Nitrogen * 3)
                .color(0x0234a8)
                .build()

        Ethylenediamine = new Material.Builder(15250, SuSyUtility.susyId('ethylenediamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 2, Hydrogen * 8, Nitrogen * 2)
                .color(0x2e7a25)
                .build()

        Piperazine = new Material.Builder(15251, SuSyUtility.susyId('piperazine'))
                .liquid(new FluidBuilder().temperature(379).basic())
                .components(Carbon * 4, Hydrogen * 10, Nitrogen * 2)
                .color(0x8a8f9f)
                .build()

        Cyclooctadiene = new Material.Builder(15253, SuSyUtility.susyId('cyclooctadiene'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 12)
                .color(0x4639ee)
                .build()

        TriethylPhosphate = new Material.Builder(15254, SuSyUtility.susyId('triethyl_phosphate'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 15, Oxygen * 4, Phosphorus * 1)
                .color(0x4639ee)
                .build()

        IsopropenylAcetate = new Material.Builder(15255, SuSyUtility.susyId('isopropenyl_acetate'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 8, Oxygen * 2)
                .color(0x4639ee)
                .build()

        Acetylacetone = new Material.Builder(15256, SuSyUtility.susyId('acetylacetone'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 8, Oxygen * 2)
                .color(0x092b30)
                .build()

        NickelIIBisacetylacetonate = new Material.Builder(15257, SuSyUtility.susyId('nickel_ii_bisacetylacetonate'))
                .dust()
                .components(Carbon * 10, Hydrogen * 14, Nickel * 1, Oxygen * 4)
                .color(0x3e5051)
                .build()

        NickelIIBisacetylacetonate.setFormula('Ni(acac)2', true)

        BiscyclooctadienenickelZero = new Material.Builder(15258, SuSyUtility.susyId('biscyclooctadienenickel_zero'))
                .dust()
                .components(Carbon * 16, Hydrogen * 24, Nickel * 1)
                .color(0xe0e00d)
                .build()

        BiscyclooctadienenickelZero.setFormula('Ni(cod)2', true)

        DiethylaluminiumAcetylacetonate = new Material.Builder(15259, SuSyUtility.susyId('diethylaluminium_acetylacetonate'))
                .liquid()
                .components(Aluminium * 1, Carbon * 9, Hydrogen * 17, Oxygen * 2)
                .color(0x10a37e)
                .build()

        DiethylaluminiumAcetylacetonate.setFormula('(acac)AlEt2', true)

        OxalicAcid = new Material.Builder(15260, SuSyUtility.susyId('oxalic_acid'))
                .dust()
                .components(Hydrogen * 2, Carbon * 2, Oxygen * 4)
                .color(0xb5a7aa)
                .build()

        OneAmidoethylTwoAlkylTwoImidazoline = new Material.Builder(15261, SuSyUtility.susyId('one_amidoethyl_two_alkyl_two_imidazoline'))
                .liquid()
                .color(0x9c3398)
                .build()

        Chlorodiphenylphosphine = new Material.Builder(15262, SuSyUtility.susyId('chlorodiphenylphosphine'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 10, Chlorine * 1, Phosphorus * 1)
                .color(0xd2e080)
                .build()

        DiphenylphosphinoaceticAcid = new Material.Builder(15263, SuSyUtility.susyId('diphenylphosphinoacetic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 14, Hydrogen * 13, Oxygen * 2, Phosphorus * 1)
                .color(0xdeba6d)
                .build()

        OneHexene = new Material.Builder(15264, SuSyUtility.susyId('one_hexene'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 12)
                .color(0xd96c6c)
                .build()

        Tripropylene = new Material.Builder(15265, SuSyUtility.susyId('tripropylene'))
                .liquid()
                .components(Carbon * 9, Hydrogen * 18)
                .color(0xcf5f1f)
                .build()

        Isodecanal = new Material.Builder(15266, SuSyUtility.susyId('isodecanal'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 20, Oxygen * 1)
                .color(0xde8431)
                .build()

        Isodecanol = new Material.Builder(15267, SuSyUtility.susyId('isodecanol'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 22, Oxygen * 1)
                .color(0xeb9546)
                .build()

        Trioctylamine = new Material.Builder(15268, SuSyUtility.susyId('trioctylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 24, Hydrogen * 51, Nitrogen * 1)
                .color(0x2274a3)
                .build()

        /*NButylamine = new Material.Builder(15269, SuSyUtility.susyId('n_butylamine'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 11, Nitrogen * 1)
                .color(0x43576e)
                .build()*/

        Ethyltoluene = new Material.Builder(15270, SuSyUtility.susyId('ethyltoluene'))
                .liquid()
                .components(Carbon * 9, Hydrogen * 12)
                .color(0x806706)
                .build()

        VinylbenzylChloride = new Material.Builder(15271, SuSyUtility.susyId('vinylbenzyl_chloride'))
                .liquid()
                .components(Carbon * 9, Hydrogen * 9, Chlorine * 1)
                .color(0x8fa32a)
                .build()

        TetrabromobisphenolA = new Material.Builder(15272, SuSyUtility.susyId('tetrabromobisphenol_a'))
                .dust()
                .components(Carbon * 15, Hydrogen * 12, Bromine * 4, Oxygen * 2)
                .color(0x6b3220)
                .build()

        Cyanamide = new Material.Builder(15273, SuSyUtility.susyId('cyanamide'))
                .dust()
                .components(Carbon * 1, Hydrogen * 2, Nitrogen * 2)
                .colorAverage()
                .build()

        Dicyandiamide = new Material.Builder(15274, SuSyUtility.susyId('dicyandiamide'))
                .dust()
                .components(Carbon * 2, Hydrogen * 4, Nitrogen * 4)
                .colorAverage()
                .iconSet(QUARTZ)
                .build()

        TwoMethylimidazole = new Material.Builder(15275, SuSyUtility.susyId('two_methylimidazole'))
                .dust()
                .components(Carbon * 4, Hydrogen * 6, Nitrogen * 2)
                .colorAverage()
                .build()

        FlameRetardantEpoxy = new Material.Builder(15276, SuSyUtility.susyId('flame_retardant_epoxy'))
                .dust().liquid(new FluidBuilder().temperature(452))
                .components(Carbon * 21, Hydrogen * 21, Bromine * 4, Chlorine * 1, Oxygen * 5)
                .color(0xc86b14)
                .build()

        PropyleneChlorohydrin = new Material.Builder(15277, SuSyUtility.susyId('propylene_chlorohydrin'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 7, Chlorine * 1, Oxygen * 1)
                .colorAverage()
                .build()

        PropyleneOxide = new Material.Builder(15278, SuSyUtility.susyId('propylene_oxide'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 1)
                .color(0x9ab522)
                .build()

        PropyleneCarbonate = new Material.Builder(15279, SuSyUtility.susyId('propylene_carbonate'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 3)
                .color(0x5db522)
                .build()

        DiphenylSulfide = new Material.Builder(15280, SuSyUtility.susyId('diphenyl_sulfide'))
                .dust()
                .components(Carbon * 12, Hydrogen * 10, Sulfur * 1)
                .color(0x5e5c0a)
                .build()

        DiphenylSulfoxide = new Material.Builder(15281, SuSyUtility.susyId('diphenyl_sulfoxide'))
                .dust()
                .components(Carbon * 12, Hydrogen * 10, Oxygen * 1, Sulfur * 1)
                .color(0x435e0a)
                .build()

        MethanesulfonicAcid = new Material.Builder(15282, SuSyUtility.susyId('methanesulfonic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 1, Hydrogen * 4, Oxygen * 3, Sulfur * 1)
                .color(0xff6e6e)
                .build()

        TriphenylphosphineOxide = new Material.Builder(15283, SuSyUtility.susyId('triphenylphosphine_oxide'))
                .dust()
                .components(Carbon * 18, Hydrogen * 15, Oxygen * 1, Phosphorus * 1)
                .colorAverage()
                .build()

        TosylicAcidSolution = new Material.Builder(15284, SuSyUtility.susyId("tosylic_acid_solution"))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 7, Hydrogen * 8, Oxygen * 3, Sulfur * 1, Water * 1)
                .colorAverage()
                .build()

        TosylicAcidSolution.setFormula("(TsOH)(H2O)", true)

        Triphenylphosphine = new Material.Builder(15285, SuSyUtility.susyId('triphenylphosphine'))
                .dust()
                .components(Carbon * 18, Hydrogen * 15, Phosphorus * 1)
                .colorAverage()
                .build()

        TriphenylphosphineDichloride = new Material.Builder(15286, SuSyUtility.susyId('triphenylphosphine_dichloride'))
                .dust()
                .components(Carbon * 18, Hydrogen * 15, Chlorine * 2, Phosphorus * 1)
                .colorAverage()
                .build()

        AceticAcidEthanolMixture = new Material.Builder(15287, SuSyUtility.susyId("acetic_acid_ethanol_mixture"))
                .liquid(new FluidBuilder().acidic())
                .components(Ethanol * 1, AceticAcid * 1, SulfuricAcid * 1, Water * 4)
                .colorAverage()
                .build()

        AceticAcidEthanolMixture.setFormula("(C2H4O2)(C2H6O)(H2SO4)", true)

        DimethylTerephthalate = new Material.Builder(15288, SuSyUtility.susyId('dimethyl_terephthalate'))
                .dust().liquid(new FluidBuilder().temperature(533))
                .components(Carbon * 10, Hydrogen * 10, Oxygen * 4)
                .color(0x56c48c)
                .build()

        PolyethyleneTerephthalate = new Material.Builder(15289, SuSyUtility.susyId('polyethylene_terephthalate'))
                .polymer().liquid(new FluidBuilder().temperature(533))
                .flags(GENERATE_FOIL)
                .components(Carbon * 10, Hydrogen * 8, Oxygen * 4)
                .color(0x7e9e8e)
                .build()

        PolyethyleneTerephthalate.setFormula('[C10H8O4]n', true)
        PolyethyleneTerephthalate.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(false, true, false))

        AmocoTerephthalicAcid = new Material.Builder(15290, SuSyUtility.susyId('amoco_terephthalic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 6, Oxygen * 4)
                .color(0x66916c)
                .build()

        AmocoIsophthalicAcid = new Material.Builder(15291, SuSyUtility.susyId('amoco_isophthalic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 6, Oxygen * 4)
                .color(0x6b9166)
                .build()

        ParaToluicAcid = new Material.Builder(15292, SuSyUtility.susyId('para_toluic_acid'))
                .dust().liquid(new FluidBuilder().acidic().temperature(454))
                .flags(NO_UNIFICATION)
                .components(Carbon * 8, Hydrogen * 8, Oxygen * 2)
                .color(0x83943a)
                .build()

        MethylParaToluate = new Material.Builder(15293, SuSyUtility.susyId('methyl_para_toluate'))
                .liquid(new FluidBuilder().temperature(323))
                .components(Carbon * 9, Hydrogen * 10, Oxygen * 2)
                .color(0x4e8538)
                .build()

        CrudeDimethylTerephthalate = new Material.Builder(15294, SuSyUtility.susyId('crude_dimethyl_terephthalate'))
                .dust()
                .components(Carbon * 10, Hydrogen * 10, Oxygen * 4)
                .color(0x388568)
                .build()

        WetTerephthalicAcid = new Material.Builder(15295, SuSyUtility.susyId('wet_terephthalic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 6, Oxygen * 4)
                .color(0x669181)
                .iconSet(DULL)
                .build()

        WetIsophthalicAcid = new Material.Builder(15296, SuSyUtility.susyId('wet_isophthalic_acid'))
                .dust()
                .components(Carbon * 8, Hydrogen * 6, Oxygen * 4)
                .color(0x609169)
                .iconSet(DULL)
                .build()

        HydrogenDodecylSulfate = new Material.Builder(15297, SuSyUtility.susyId('hydrogen_dodecyl_sulfate'))
                .dust()
                .components(Carbon * 12, Hydrogen * 26, Sulfur * 1, Oxygen * 4)
                .iconSet(SAND)
                .color(0xd8dbb8)
                .build()

        SodiumDodecylSulfate = new Material.Builder(15298, SuSyUtility.susyId('sodium_dodecyl_sulfate'))
                .dust()
                .components(Carbon * 12, Hydrogen * 25, Sulfur * 1, Oxygen * 4, Sodium * 1)
                .iconSet(SAND)
                .color(0xe6e4cf)
                .build()

        Dinonylnaphthalene = new Material.Builder(15299, SuSyUtility.susyId('dinonylnaphthalene'))
                .dust()
                .components(Carbon * 28, Hydrogen * 44)
                .iconSet(SAND)
                .color(0xbfa263)
                .build()

        DinonylnaphthaleneSulfonicAcid = new Material.Builder(15300, SuSyUtility.susyId('dinonylnaphthalene_sulfonic_acid'))
                .dust()
                .components(Carbon * 28, Hydrogen * 44, Sulfur * 1, Oxygen * 3)
                .iconSet(SAND)
                .color(0xbfb463)
                .build()

        Pseudocumene = new Material.Builder(15301, SuSyUtility.susyId('pseudocumene'))
                .liquid()
                .components(Carbon * 9, Hydrogen * 12)
                .color(0x553300)
                .build()

        Methylcyclopentadiene = new Material.Builder(15302, SuSyUtility.susyId('methylcyclopentadiene'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 8)
                .color(0x57ab82)
                .build()

        Methylcyclopentadiene.setFormula('C5H4CH3', true)

        Diglyme = new Material.Builder(15303, SuSyUtility.susyId('diglyme'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 14, Oxygen * 3)
                .color(0x2f9982)
                .build()

        Bismethylcyclopentadienylmanganese = new Material.Builder(15304, SuSyUtility.susyId('bismethylcyclopentadienylmanganese'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 10, Manganese * 1)
                .color(0x75250d)
                .build()

        Bismethylcyclopentadienylmanganese.setFormula('Mn(C5H4CH3)2', true)

        MethylcyclopentadienylmanganeseTricarbonyl = new Material.Builder(15305, SuSyUtility.susyId('methylcyclopentadienylmanganese_tricarbonyl'))
                .liquid()
                .components(Carbon * 9, Hydrogen * 7, Oxygen * 3, Manganese * 1)
                .color(0xa16c0b)
                .build()

        MethylcyclopentadienylmanganeseTricarbonyl.setFormula('(C5H4CH3)Mn(CO)3', true)

        MethylCarbitol = new Material.Builder(15306, SuSyUtility.susyId('methyl_carbitol'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 12, Oxygen * 3)
                .color(0x3fd1b1)
                .build()

        DiisopropylParaPhenylenediamine = new Material.Builder(15307, SuSyUtility.susyId('diisopropyl_para_phenylenediamine'))
                .dust()
                .components(Carbon * 12, Hydrogen * 22, Nitrogen * 2)
                .color(0x1d666e)
                .build()

        OneTwoDiaminopropaneSolution = new Material.Builder(15308, SuSyUtility.susyId('one_two_diaminopropane_solution'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 3, Hydrogen * 10, Nitrogen * 2, Water * 1)
                .color(0x22b55d)
                .build()

        Salicylaldehyde = new Material.Builder(15309, SuSyUtility.susyId('salicylaldehyde'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 6, Oxygen * 2)
                .color(0x3f44a6)
                .build()

        SalicylideneOneTwoPropanediamine = new Material.Builder(15310, SuSyUtility.susyId('salicylidene_one_two_propanediamine'))
                .dust()
                .components(Carbon * 17, Hydrogen * 18, Nitrogen * 2, Oxygen * 2)
                .color(0x571f80)
                .build()

        EthyleneVinylAcetate = new Material.Builder(15311, SuSyUtility.susyId('ethylene_vinyl_acetate'))
                .polymer()
                .components(Ethylene * 1, VinylAcetate * 1)
                .color(0x686ad4)
                .fluidPipeProperties(363, 100, true)
                .iconSet(DULL)
                .build()

        EthyleneVinylAcetate.setBaseProof(true)
        
        EthyleneVinylAcetate.setFormula('[C2H4]n[C4H6O2]n', true)

        EthyleneIsobutyleneVinylAcetate = new Material.Builder(15312, SuSyUtility.susyId('ethylene_isobutylene_vinyl_acetate'))
                .dust()
                .components(Ethylene * 1, Isobutylene * 1, VinylAcetate * 1)
                .color(0x8768d4)
                .iconSet(DULL)
                .build()

        Dihexadecylamine = new Material.Builder(15313, SuSyUtility.susyId('dihexadecylamine'))
                .liquid(new FluidBuilder().temperature(340).basic())
                .components(Carbon * 32, Hydrogen * 67, Nitrogen * 1)
                .color(0x5f6e0e)
                .build()

        DihexadecylaminePhthalateAmide = new Material.Builder(15314, SuSyUtility.susyId('dihexadecylamine_phthalate_amide'))
                .dust()
                .components(Carbon * 72, Hydrogen * 138, Nitrogen * 2, Oxygen * 3)
                .color(0x3e6e0e)
                .build()

        MethylTertButylEther = new Material.Builder(15315, SuSyUtility.susyId('methyl_tert_butyl_ether'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 12, Oxygen * 1)
                .color(0xae21b0)
                .build()

        TetraethylOrthosilicate = new Material.Builder(15316, SuSyUtility.susyId('tetraethyl_orthosilicate'))
                .liquid()
                .components(Silicon * 1, Carbon * 8, Hydrogen * 20, Oxygen * 4)
                .color(0x96a894)
                .build()

        TetraethylOrthosilicate.setFormula("Si(C2H5)4", true)

        Methylphenyldichlorosilane = new Material.Builder(15317, SuSyUtility.susyId('methylphenyldichlorosilane'))
                .liquid()
                .components(Silicon * 1, Carbon * 7, Hydrogen * 8, Chlorine * 2)
                .color(0x9ba178)
                .build()

        Methylphenyldichlorosilane.setFormula("C6H5Si(CH3)Cl2", true)

        OneOctene = new Material.Builder(15318, SuSyUtility.susyId('one_octene'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 16)
                .color(0xd68b9d)
                .build()

        OneDecene = new Material.Builder(15319, SuSyUtility.susyId('one_decene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 20)
                .color(0xbf7184)
                .build()

        OneDodecene = new Material.Builder(15320, SuSyUtility.susyId('one_dodecene'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 24)
                .color(0xb0566c)
                .build()

        OneTetradecene = new Material.Builder(15321, SuSyUtility.susyId('one_tetradecene'))
                .liquid()
                .components(Carbon * 14, Hydrogen * 28)
                .color(0xb54a64)
                .build()

        OneHexadecene = new Material.Builder(15322, SuSyUtility.susyId('one_hexadecene'))
                .liquid()
                .components(Carbon * 16, Hydrogen * 32)
                .color(0xcc4969)
                .build()

        OneOctadecene = new Material.Builder(15323, SuSyUtility.susyId('one_octadecene'))
                .liquid()
                .components(Carbon * 18, Hydrogen * 36)
                .color(0xd94368)
                .build()

        OneIcosene = new Material.Builder(15324, SuSyUtility.susyId('one_icosene'))
                .liquid(new FluidBuilder().temperature(308))
                .components(Carbon * 20, Hydrogen * 40)
                .color(0xe63560)
                .build()

        OneDocosene = new Material.Builder(15325, SuSyUtility.susyId('one_docosene'))
                .liquid(new FluidBuilder().temperature(310))
                .components(Carbon * 22, Hydrogen * 44)
                .color(0xcf2750)
                .build()

        OneTetracosene = new Material.Builder(15326, SuSyUtility.susyId('one_tetracosene'))
                .liquid(new FluidBuilder().temperature(318))
                .components(Carbon * 24, Hydrogen * 48)
                .color(0xb51b41)
                .build()

        Polybutene = new Material.Builder(15327, SuSyUtility.susyId('polybutene'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 8)
                .color(0xb5471b)
                .build()

        Polybutene.setFormula('[C4H8]n', true)

        TrimelliticAcid = new Material.Builder(15328, SuSyUtility.susyId('trimellitic_acid'))
                .dust()
                .components(Carbon * 9, Hydrogen * 6, Oxygen * 6)
                .color(0xcb6fde)
                .build()

        TrimelliticAnhydride = new Material.Builder(15329, SuSyUtility.susyId('trimellitic_anhydride'))
                .dust()
                .components(Carbon * 9, Hydrogen * 4, Oxygen * 5)
                .color(0xac59bd)
                .build()

        Oleylamide = new Material.Builder(15330, SuSyUtility.susyId('oleylamide'))
                .liquid()
                .components(Carbon * 18, Hydrogen * 35, Nitrogen * 1, Oxygen * 1)
                .color(0x59bbbd)
                .build()

        StearicAcid = new Material.Builder(15331, SuSyUtility.susyId('stearic_acid'))
                .liquid(new FluidBuilder().temperature(342))
                .components(Carbon * 18, Hydrogen * 36, Oxygen * 2)
                .color(0xd3d4ae)
                .build()

        TriethyleneGlycol = new Material.Builder(15332, SuSyUtility.susyId('triethylene_glycol'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 14, Oxygen * 4)
                .color(0x27a8a2)
                .build()

        OneNitronaphthalene = new Material.Builder(15333, SuSyUtility.susyId('one_nitronaphthalene'))
                .dust()
                .components(Carbon * 10, Hydrogen * 7, Nitrogen * 1, Oxygen * 2)
                .color(0x82bd8a)
                .build()

        OneNaphthylamine = new Material.Builder(15334, SuSyUtility.susyId('one_naphthylamine'))
                .dust().liquid(new FluidBuilder().temperature(322).basic())
                .components(Carbon * 10, Hydrogen * 9, Nitrogen * 1)
                .color(0x82bd9c)
                .build()

        NPhenylOneNaphthylamine = new Material.Builder(15335, SuSyUtility.susyId('n_phenyl_one_naphthylamine'))
                .dust()
                .components(Carbon * 16, Hydrogen * 13, Nitrogen * 1)
                .color(0x62a37f)
                .build()

        Polyisobutene = new Material.Builder(15336, SuSyUtility.susyId('polyisobutene'))
                .dust()
                .components(Carbon * 4, Hydrogen * 8)
                .color(0x944234)
                .build()

        Polyisobutene.setFormula('[C4H8]n', true)

        EthylenePropyleneCopolymer = new Material.Builder(15337, SuSyUtility.susyId('ethylene_propylene_copolymer'))
                .dust()
                .components(Carbon * 5, Hydrogen * 10)
                .color(0xbab18a)
                .build()

        EthylenePropyleneCopolymer.setFormula('[(C2H4)(C3H6)]n', true)

        MethacrylicAcid = new Material.Builder(15338, SuSyUtility.susyId('methacrylic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 2)
                .color(0x5590ad)
                .build()

        StyreneIsopreneSolution = new Material.Builder(15339, SuSyUtility.susyId('styrene_isoprene_solution'))
                .liquid()
                .components(Isoprene * 3, Styrene * 1, Ethanol * 1)
                .color(0x520734)
                .build()

        RawStyreneIsopreneRubber = new Material.Builder(15340, SuSyUtility.susyId('raw_styrene_isoprene_rubber'))
                .dust()
                .components(Isoprene * 3, Styrene * 1)
                .color(0x3d0727)
                .build()

        StyreneIsopreneRubber = new Material.Builder(15341, SuSyUtility.susyId('styrene_isoprene_rubber'))
                .polymer()
                .iconSet(SHINY)
                .flags(GENERATE_FOIL, GENERATE_RING)
                .components(Isoprene * 3, Styrene * 1)
                .color(0x57103a)
                .build()

        StyreneIsopreneRubber.setFormula('[(C5H8)3(C8H8)]n', true)

        HydrogenatedStyreneIsopreneRubber = new Material.Builder(15342, SuSyUtility.susyId('hydrogenated_styrene_isoprene_rubber'))
                .dust()
                .components(Carbon * 23, Hydrogen * 38)
                .color(0x70186c)
                .build()

        HydrogenatedStyreneIsopreneRubber.setFormula('(C5H10)3(C8H8)', true)

        HydrogenatedStyreneButadieneRubber = new Material.Builder(15343, SuSyUtility.susyId('hydrogenated_styrene_butadiene_rubber'))
                .dust()
                .components(Carbon * 20, Hydrogen * 32)
                .color(0x701818)
                .build()

        HydrogenatedStyreneButadieneRubber.setFormula('(C4H8)3C8H8', true)

        Dodecylphenol = new Material.Builder(15344, SuSyUtility.susyId('dodecylphenol'))
                .dust()
                .components(Carbon * 18, Hydrogen * 30, Oxygen * 1)
                .color(0x4c3c63)
                .build()

        CalciumPhenate = new Material.Builder(15345, SuSyUtility.susyId('calcium_phenate'))
                .liquid()
                .components(Calcite * 1, Carbon * 18, Hydrogen * 29, Oxygen * 1, Sulfur * 1)
                .color(0x4a3f0a)
                .build()

        CalciumPhenate.setFormula("[C18H29SOCa(CO2)(CaOH)]n", true)

        Dodecylbenzene = new Material.Builder(15347, SuSyUtility.susyId('dodecylbenzene'))
                .dust()
                .components(Carbon * 18, Hydrogen * 30)
                .color(0x604882)
                .build()

        DodecylbenzenesulfonicAcid = new Material.Builder(15348, SuSyUtility.susyId('dodecylbenzenesulfonic_acid'))
                .dust()
                .components(Carbon * 18, Hydrogen * 30, Sulfur * 1, Oxygen * 3)
                .color(0x7c4882)
                .build()

        CalciumDodecylbenzeneSulfonate = new Material.Builder(15349, SuSyUtility.susyId('calcium_dodecylbenzene_sulfonate'))
                .dust()
                .components(Calcium * 1, Carbon * 36, Hydrogen * 60, Sulfur * 2, Oxygen * 6)
                .color(0x944a7c)
                .build()

        CalciumDodecylbenzeneSulfonate.setFormula("Ca(C18H30SO3)2", true)

        CalciumSalicylate = new Material.Builder(15350, SuSyUtility.susyId('calcium_salicylate'))
                .dust()
                .components(Calcium * 1, Carbon * 14, Hydrogen * 10, Oxygen * 6)
                .color(0x64bd90)
                .build()

        CalciumSalicylate.setFormula("Ca(C7H5O3)2", true)

        MaleicAnhydride = new Material.Builder(15351, SuSyUtility.susyId('maleic_anhydride'))
                .dust()
                .components(Carbon * 4, Hydrogen * 2, Oxygen * 3)
                .color(0xdb42ba)
                .build()

        CalciumDinonylnaphthaleneSulfonate = new Material.Builder(15352, SuSyUtility.susyId('calcium_dinonylnaphthalene_sulfonate'))
                .dust()
                .components(Calcium * 1, Carbon * 56, Hydrogen * 86, Sulfur * 2, Oxygen * 6)
                .color(0x42a3db)
                .build()

        CalciumDinonylnaphthaleneSulfonate.setFormula("Ca(C28H43SO3)", true)

        MetaParaCresolMixture = new Material.Builder(15353, SuSyUtility.susyId('meta_para_cresol_mixture'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 8, Oxygen * 1)
                .color(0x73674e)
                .build()

        OrthoCresol = new Material.Builder(15354, SuSyUtility.susyId('ortho_cresol'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 8, Oxygen * 1)
                .color(0xb5a991)
                .build()

        TricresylPhosphate = new Material.Builder(15355, SuSyUtility.susyId('tricresyl_phosphate'))
                .liquid()
                .components(Carbon * 21, Hydrogen * 21, Oxygen * 4, Phosphorus * 1)
                .color(0x9c924b)
                .build()

        DiisopropyldithiophosphoricAcid = new Material.Builder(15356, SuSyUtility.susyId('diisopropyldithiophosphoric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 6, Hydrogen * 15, Oxygen * 2, Phosphorus * 1, Sulfur * 2)
                .color(0x857714)
                .build()

        DiisopropyldithiophosphoricAcid.setFormula("(C3H7O)2PS2H", true)

        DibutyldithiophosphoricAcid = new Material.Builder(15357, SuSyUtility.susyId('dibutyldithiophosphoric_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 8, Hydrogen * 19, Oxygen * 2, Phosphorus * 1, Sulfur * 2)
                .color(0x856914)
                .build()

        DibutyldithiophosphoricAcid.setFormula("(C4H9O)2PS2H", true)

        TwoButoxyethanol = new Material.Builder(15358, SuSyUtility.susyId('two_butoxyethanol'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 14, Oxygen * 2)
                .color(0xa0c9db)
                .build()

        Tetralin = new Material.Builder(15359, SuSyUtility.susyId('tetralin'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 12)
                .color(0xbfb163)
                .flags(FLAMMABLE)
                .build()

        Diamylamine = new Material.Builder(15360, SuSyUtility.susyId('diamylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 10, Hydrogen * 23, Nitrogen * 1)
                .color(0x2b7842)
                .build()

        SodiumDiamylthiocarbamateSolution = new Material.Builder(15361, SuSyUtility.susyId('sodium_diamyldithiocarbamate_solution'))
                .liquid()
                .components(Carbon * 11, Hydrogen * 22, Nitrogen * 1, Sulfur * 2, Sodium * 1, Water * 1)
                .color(0x2b7865)
                .build()

        SodiumDiamylthiocarbamateSolution.setFormula("(C11H22NS2Na)(H2O)", true)

        ZincBisdiamyldithiocarbamate = new Material.Builder(15362, SuSyUtility.susyId('zinc_bisdiamyldithiocarbamate'))
                .dust()
                .components(Zinc * 1, Carbon * 22, Hydrogen * 44, Nitrogen * 2, Sulfur * 4)
                .color(0x69782b)
                .build()

        ZincBisdiamyldithiocarbamate.setFormula("Zn(C11H22NS2)2", true)

        Didodecylbenzene = new Material.Builder(15363, SuSyUtility.susyId('didodecylbenzene'))
                .dust()
                .components(Carbon * 30, Hydrogen * 54)
                .color(0x327894)
                .build()

        DidodecylbenzenesulfonicAcid = new Material.Builder(15364, SuSyUtility.susyId('didodecylbenzenesulfonic_acid'))
                .dust()
                .components(Carbon * 30, Hydrogen * 54, Sulfur * 1, Oxygen * 3)
                .color(0x32947c)
                .build()

        CalciumDidodecylbenzeneSulfonate = new Material.Builder(15365, SuSyUtility.susyId('calcium_didodecylbenzene_sulfonate'))
                .dust()
                .components(Calcium * 1, Carbon * 60, Hydrogen * 106, Sulfur * 2, Oxygen * 6)
                .color(0x325994)
                .build()

        CalciumDidodecylbenzeneSulfonate.setFormula("Ca(C30H53SO3)2", true)

        Nonylphenol = new Material.Builder(15366, SuSyUtility.susyId('nonylphenol'))
                .dust()
                .components(Carbon * 15, Hydrogen * 24, Oxygen * 1)
                .color(0x4070b8)
                .build()

        Trichloroethylene = new Material.Builder(15367, SuSyUtility.susyId('trichloroethylene'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 1, Chlorine * 3)
                .color(0x55a663)
                .build()

        ChloroaceticAcid = new Material.Builder(15368, SuSyUtility.susyId('chloroacetic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 2, Hydrogen * 3, Chlorine * 1, Oxygen * 2)
                .color(0x58a33b)
                .build()

        FourNonylphenoxyaceticAcid = new Material.Builder(15369, SuSyUtility.susyId('four_nonylphenoxyacetic_acid'))
                .dust()
                .components(Carbon * 17, Hydrogen * 26, Oxygen * 3)
                .color(0x953ba3)
                .build()

        TwoNitroanilineSolution = new Material.Builder(15370, SuSyUtility.susyId('two_nitroaniline_solution'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 6, Nitrogen * 2, Oxygen * 2)
                .color(0x7653bd)
                .build()

        OrthoPhenylenediamine = new Material.Builder(15371, SuSyUtility.susyId('ortho_phenylenediamine'))
                .dust()
                .components(Carbon * 6, Hydrogen * 8, Nitrogen * 2)
                .color(0x252a80)
                .build()

        Benzotriazole = new Material.Builder(15372, SuSyUtility.susyId('benzotriazole'))
                .dust()
                .components(Carbon * 6, Hydrogen * 5, Nitrogen * 3)
                .color(0x4971ad)
                .build()

        Mercaptobenzothiazole = new Material.Builder(15373, SuSyUtility.susyId('mercaptobenzothiazole'))
                .dust()
                .components(Carbon * 7, Hydrogen * 5, Nitrogen * 1, Sulfur * 2)
                .color(0x878000)
                .build()

        SalicylideneEthylenediamine = new Material.Builder(15374, SuSyUtility.susyId('salicylidene_ethylenediamine'))
                .dust()
                .components(Carbon * 16, Hydrogen * 16, Nitrogen * 2, Oxygen * 2)
                .color(0x5c84c4)
                .build()

        PolyethyleneGlycol = new Material.Builder(15375, SuSyUtility.susyId('polyethylene_glycol'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 4, Oxygen * 1)
                .color(0x599c8e)
                .build()

        OneThreeDinitrobenzene = new Material.Builder(15377, SuSyUtility.susyId('one_three_dinitrobenzene'))
                .dust()
                .components(Carbon * 6, Hydrogen * 4, Nitrogen * 2, Oxygen * 4)
                .color(0x1c718a)
                .build()

        OneThreeDinitrobenzene.setFormula("C6H4(NO2)2", true)

        MetaPhenylenediamine = new Material.Builder(15378, SuSyUtility.susyId('meta_phenylenediamine'))
                .dust().liquid(new FluidBuilder().temperature(339))
                .components(Carbon * 6, Hydrogen * 8, Nitrogen * 2)
                .color(0x1e89a8)
                .build()

        MetaPhenylenediamine.setFormula("C6H4(NH2)2", true)

        Nomex = new Material.Builder(15379, SuSyUtility.susyId('nomex'))
                .components(Carbon * 14, Hydrogen * 10, Nitrogen * 2, Oxygen * 2)
                .color(0x5d95a3)
                .build()

        Nomex.setFormula('[COC6H4CONHC6H4NH]n', true)
        Nomex.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(true, false, true))

        UltraHighMolecularWeightPolyethylene = new Material.Builder(15380, SuSyUtility.susyId('ultra_high_molecular_weight_polyethylene'))
                .dust().liquid(new FluidBuilder().temperature(425))
                .flags(GENERATE_PLATE)
                .components(Carbon * 2, Hydrogen * 4)
                .color(0xc5e3de)
                .iconSet(SHINY)
                .build()

        UltraHighMolecularWeightPolyethylene.setFormula('[C2H4]n', true)
        UltraHighMolecularWeightPolyethylene.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(false, true, true))

        AdipicAcid = new Material.Builder(15381, SuSyUtility.susyId('adipic_acid'))
                .dust()
                .components(Carbon * 6, Hydrogen * 10, Oxygen * 4)
                .color(0xe3ddb6)
                .build()

        Trimethylolpropane = new Material.Builder(15382, SuSyUtility.susyId('trimethylolpropane'))
                .dust()
                .components(Carbon * 6, Hydrogen * 14, Oxygen * 3)
                .color(0x5d8230)
                .build()

        AcrylicAcid = new Material.Builder(15383, SuSyUtility.susyId('acrylic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 3, Hydrogen * 4, Oxygen * 2)
                .color(0x308264)
                .build()

        TrimethylolpropaneTriacrylate = new Material.Builder(15384, SuSyUtility.susyId('trimethylolpropane_triacrylate'))
                .liquid()
                .components(Carbon * 15, Hydrogen * 20, Oxygen * 6)
                .color(0x279630)
                .build()

        Adamantane = new Material.Builder(15385, SuSyUtility.susyId('adamantane'))
                .dust()
                .components(Carbon * 10, Hydrogen * 16)
                .color(0x78d5de)
                .build()

        Crotonaldehyde = new Material.Builder(15386, SuSyUtility.susyId('crotonaldehyde'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 1)
                .color(0xa31a5c)
                .build()

        CalciumAcetate = new Material.Builder(15387, SuSyUtility.susyId('calcium_acetate'))
                .dust()
                .components(Calcium * 1, Carbon * 4, Hydrogen * 6, Oxygen * 4)
                .color(0xe3dcc8)
                .iconSet(QUARTZ)
                .build()

        CalciumAcetate.setFormula("Ca(CH3CO2)2", true)

        GaseousMethacroleinMixture = new Material.Builder(15388, SuSyUtility.susyId('gaseous_methacrolein_mixture'))
                .gas(new FluidBuilder().temperature(434))
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 1, Steam * 1)
                .colorAverage()
                .build()

        GaseousMethacroleinMixture.setFormula("(C4H6O)(H2O)", true)

        GaseousMethacroleinResidue = new Material.Builder(15389, SuSyUtility.susyId('gaseous_methacrolein_residue'))
                .gas(new FluidBuilder().temperature(434))
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 1, Steam * 4)
                .colorAverage()
                .build()

        GaseousMethacroleinResidue.setFormula("(C4H6O)(H2O)4", true)

        AbsorbedMethacrolein = new Material.Builder(15390, SuSyUtility.susyId('absorbed_methacrolein'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 1, AceticAcid * 4, Water * 5)
                .colorAverage()
                .build()

        AbsorbedMethacrolein.setFormula("(C4H6O)(CH3COOH)4(H2O)5", true)

        Tetraethyllead = new Material.Builder(15391, SuSyUtility.susyId('tetraethyllead'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 20, Lead * 1)
                .colorAverage()
                .build()

        Tetraethyllead.setFormula("Pb(CH3CH2)4", true)

        TertButylHydroperoxide = new Material.Builder(15392, SuSyUtility.susyId('tert_butyl_hydroperoxide'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 2)
                .colorAverage()
                .build()

        TertButylHydroperoxide.setFormula("(CH3)3COOH", true)

        DiTertButylPeroxide = new Material.Builder(15393, SuSyUtility.susyId('di_tert_butyl_peroxide'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 18, Oxygen * 2)
                .colorAverage()
                .build()

        DiTertButylPeroxide.setFormula("(CH3)3COOC(CH3)3", true)

        TwoEthylhexylNitrate = new Material.Builder(15394, SuSyUtility.susyId('two_ethylhexyl_nitrate'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 17, Nitrogen * 1, Oxygen * 3)
                .colorAverage()
                .build()

        Nitromethane = new Material.Builder(15395, SuSyUtility.susyId('nitromethane'))
                .liquid()
                .components(Carbon * 1, Hydrogen * 3, Nitrogen * 1, Oxygen * 2)
                .colorAverage()
                .build()

        MethylIodideSolution = new Material.Builder(15396, SuSyUtility.susyId("methyl_iodide_solution"))
                .liquid()
                .components(Carbon, Hydrogen * 3, Iodine, Water * 2)
                .colorAverage()
                .build()

        MethylIodideSolution.setFormula("(CH3I)(H2O)2", true)

        Polycarbonate = new Material.Builder(15397, SuSyUtility.susyId('polycarbonate'))
                .polymer()
                .flags(GENERATE_PLATE)
                .components(Carbon * 16, Hydrogen * 14, Oxygen * 3)
                .color(0xa1cacf)
                .iconSet(SHINY)
                .build()

        Polycarbonate.setFormula("[C16H14O3]n", true)

        Trichlorofluoromethane = new Material.Builder(15398, SuSyUtility.susyId('trichlorofluoromethane'))
                .gas()
                .components(Carbon * 1, Chlorine * 3, Fluorine * 1)
                .color(0xeb6a6a)
                .build()

        Dichlorodifluoromethane = new Material.Builder(15399, SuSyUtility.susyId('dichlorodifluoromethane'))
                .gas(new FluidBuilder().temperature(244))
                .components(Carbon * 1, Chlorine * 2, Fluorine * 2)
                .color(0xd14d4d)
                .build()

        Chlorotrifluoromethane = new Material.Builder(15400, SuSyUtility.susyId('chlorotrifluoromethane'))
                .gas(new FluidBuilder().temperature(232))
                .components(Carbon * 1, Chlorine * 1, Fluorine * 3)
                .color(0xbf3232)
                .build()

        Chlorodifluoromethane = new Material.Builder(15401, SuSyUtility.susyId('chlorodifluoromethane'))
                .gas()
                .components(Carbon * 1, Hydrogen * 1, Chlorine * 1, Fluorine * 2)
                .color(0x8c5a99)
                .build()

        Acrolein = new Material.Builder(15402, SuSyUtility.susyId('acrolein'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 4, Oxygen * 1)
                .color(0x389c7a)
                .build()

        Dicyclopentadiene = new Material.Builder(15403, SuSyUtility.susyId('dicyclopentadiene'))
                .liquid(new FluidBuilder().temperature(306))
                .components(Carbon * 10, Hydrogen * 12)
                .color(0x9c388b)
                .build()

        SodiumMethoxide = new Material.Builder(15404, SuSyUtility.susyId('sodium_methoxide'))
                .dust()
                .components(Carbon * 1, Hydrogen * 3, Oxygen * 1, Sodium * 1)
                .color(0xd19c21)
                .build()

        NeutralizedMethylFormateSolution = new Material.Builder(15405, SuSyUtility.susyId('neutralized_methyl_formate_solution'))
                .liquid()
                .color(0x6b3f58)
                .build()

        HydrolyzedMethylFormateSolution = new Material.Builder(15406, SuSyUtility.susyId('hydrolyzed_methyl_formate_solution'))
                .liquid(new FluidBuilder().acidic())
                .color(0x91436e)
                .build()

        EthylAcetate = new Material.Builder(15407, SuSyUtility.susyId('ethyl_acetate'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 8, Oxygen * 2)
                .color(0xa5c773)
                .build()

        FormicAcid = new Material.Builder(15408, SuSyUtility.susyId('formic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 1, Hydrogen * 2, Oxygen * 2)
                .color(0xbf395b)
                .build()

        MethylFormateSolution = new Material.Builder(15409, SuSyUtility.susyId('methyl_formate_solution'))
                .liquid()
                .color(0x915161)
                .build()

        PolyvinylAlcohol = new Material.Builder(15410, SuSyUtility.susyId('polyvinyl_alcohol'))
                .dust()
                .components(Carbon * 2, Hydrogen * 4, Oxygen * 1)
                .color(0xd4984e)
                .build()

        PolyvinylAlcohol.setFormula("[C2H4O]n", true)

        CompoundedPolyisoprene = new Material.Builder(15411, SuSyUtility.susyId('compounded_polyisoprene'))
                .dust()
                .components(Isoprene)
                .color(0x121212)
                .build()

        CompoundedPolyisoprene.setFormula('[C5H8]n', true)

        CompoundedStyreneIsopreneRubber = new Material.Builder(15412, SuSyUtility.susyId('compounded_styrene_isoprene_rubber'))
                .dust()
                .components(Isoprene * 3, Styrene * 1)
                .color(0x260418)
                .build()

        CompoundedStyreneButadieneRubber = new Material.Builder(15413, SuSyUtility.susyId('compounded_styrene_butadiene_rubber'))
                .dust()
                .components(Butadiene * 3, Styrene * 1)
                .color(0x3b2d2b)
                .build()

        Isopropylamine = new Material.Builder(15414, SuSyUtility.susyId('isopropylamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 3, Hydrogen * 9, Nitrogen * 1)
                .colorAverage()
                .build()

        Pyrazine = new Material.Builder(15415, SuSyUtility.susyId('pyrazine'))
                .dust()
                .components(Carbon * 4, Hydrogen * 4, Nitrogen * 2)
                .color(0xfaf9f6)
                .build()

        ImpureSodiumBorohydride = new Material.Builder(15416, SuSyUtility.susyId('impure_sodium_borohydride'))
                .dust()
                .components(SodiumBorohydride, SodiumMethoxide * 3)
                .colorAverage()
                .build()

        SodiumBorohydrideSolution = new Material.Builder(15417, SuSyUtility.susyId('sodium_borohydride_solution'))
                .fluid(FluidStorageKeys.LIQUID, new FluidBuilder().basic())
                .components(SodiumBorohydride, Isopropylamine)
                .colorAverage()
                .build()

        TrimethylpentylphosphinicAcid = new Material.Builder(15418, SuSyUtility.susyId('trimethylpentylphosphinic_acid'))
                .fluid()
                .components(Carbon * 16, Hydrogen * 35, Oxygen * 2, Phosphorus * 1)
                .colorAverage()
                .build()

        Diisobutylene = new Material.Builder(15419, SuSyUtility.susyId('diisobutylene'))
                .fluid()
                .components(Carbon * 8, Hydrogen * 16)
                .color(0xa79781)
                .build()

        SodiumHypophosphiteSolution = new Material.Builder(15420, SuSyUtility.susyId('sodium_hypophosphite_solution'))
                .fluid()
                .components(SodiumHypophosphite * 1, AceticAcid * 1)
                .colorAverage()
                .build()

        OneHexanethiol = new Material.Builder(15421, SuSyUtility.susyId('one_hexanethiol'))
                .fluid()
                .components(Carbon * 6, Hydrogen * 14, Sulfur * 1)
                .colorAverage()
                .build()

        OneBromohexane = new Material.Builder(15422, SuSyUtility.susyId('one_bromohexane'))
                .fluid()
                .components(Carbon * 6, Hydrogen * 13, Bromine * 1)
                .colorAverage()
                .build()

        DiNHexylsulfide = new Material.Builder(15423, SuSyUtility.susyId('di_n_hexyl_sulfide'))
                .fluid()
                .components(Carbon * 12, Hydrogen * 26, Sulfur * 1)
                .colorAverage()
                .build()

        /*Triisobutylene = new Material.Builder(15424, SuSyUtility.susyId('triisobutylene'))
                .fluid()
                .components(Carbon * 12, Hydrogen * 24)
                .color(0xb9ac9a)
                .build()*/

        CobaltExtractionMixture = new Material.Builder(15425, SuSyUtility.susyId("cobalt_extraction_mixture"))
                .fluid()
                .components(TrimethylpentylphosphinicAcid * 1, OrthoXylene * 1)
                .colorAverage()
                .build()

        CobaltExtractionMixture.setFormula("(C8H10)(C16H35O2P)", true)

        TrimethylPhosphite = new Material.Builder(15426, SuSyUtility.susyId('trimethyl_phosphite'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 9, Oxygen * 3, Phosphorus)
                .colorAverage()
                .build()

        TwoEthylhexylIodide = new Material.Builder(15427, SuSyUtility.susyId('two_ethylhexyl_iodide'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 17, Iodine)
                .colorAverage()
                .build()

        TriTwoEthylhexylPhosphite = new Material.Builder(15428, SuSyUtility.susyId('tri_two_ethylhexyl_phosphite'))
                .liquid()
                .components(Carbon * 24, Hydrogen * 51, Oxygen * 3, Phosphorus)
                .colorAverage()
                .build()

        TwoEthylhexylPhosphonicAcidDiTwoEthylhexylEster = new Material.Builder(15429, SuSyUtility.susyId('two_ethylhexyl_phosphonic_acid_di_two_ethylhexyl_ester'))
                .liquid()
                .components(Carbon * 24, Hydrogen * 51, Oxygen * 3, Phosphorus)
                .colorAverage()
                .build()

        TwoEthylhexylPhosphonicAcidMonoTwoEthylHexylEster = new Material.Builder(15430, SuSyUtility.susyId('two_ethylhexyl_phosphonic_acid_mono_two_ethylhexyl_ester'))
                .liquid()
                .components(Carbon * 16, Hydrogen * 35, Oxygen * 3, Phosphorus)
                .colorAverage()
                .build()

        TwoEthylOneHexene = new Material.Builder(15431, SuSyUtility.susyId('two_ethyl_one_hexene'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 16)
                .color(0xa1b2c3)
                .build()

        Azobisisobutyronitrile = new Material.Builder(15432, SuSyUtility.susyId('azobisisobutyronitrile'))
                .dust()
                .components(Carbon * 8, Hydrogen * 12, Nitrogen * 4)
                .color(0xffa500)
                .build()

        DiTwoEthylhexylphosphine = new Material.Builder(15433, SuSyUtility.susyId('di_two_ethylhexylphosphine'))
                .liquid()
                .components(Carbon * 16, Hydrogen * 35, Phosphorus * 1)
                .color(0x8b4513)
                .build()

        DiTwoEthylhexylphosphinicAcid = new Material.Builder(15434, SuSyUtility.susyId('di_two_ethylhexylphosphinic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 16, Hydrogen * 35, Oxygen * 2, Phosphorus * 1)
                .color(0x556b2f)
                .build()

        MethyltrioctylammoniumChloride = new Material.Builder(15435, SuSyUtility.susyId('methyltrioctylammonium_chloride'))
                .dust()
                .components(Carbon * 25, Hydrogen * 54, Nitrogen, Chlorine)
                .color(0x51f23f)
                .build()

        PenteticAcid = new Material.Builder(15436, SuSyUtility.susyId('pentetic_acid'))
                .dust()
                .components(Carbon * 14, Hydrogen * 23, Nitrogen * 3, Oxygen * 10)
                .color(0x6b8e23)
                .build()

        NHydroxyethylEthylenediamine = new Material.Builder(15437, SuSyUtility.susyId('n_hydroxyethyl_ethylenediamine'))
                .liquid(new FluidBuilder().basic())
                .components(Carbon * 4, Hydrogen * 12, Nitrogen * 2, Oxygen)
                .color(0x808dd1)
                .build()

        NHydroxyethylEthylenediaminetriaceticAcid = new Material.Builder(15438, SuSyUtility.susyId('n_hydroxyethyl_ethylenediaminetriacetic_acid'))
                .dust()
                .components(Carbon * 10, Hydrogen * 18, Nitrogen * 2, Oxygen * 7)
                .color(0x7ebdba)
                .build()

        Pentaerythritol = new Material.Builder(15439, SuSyUtility.susyId('pentaerythritol'))
                .dust()
                .components(Carbon * 5, Hydrogen * 12, Oxygen * 4)
                .color(0x6b0b0b)
                .build()

        PentaerythritolTetranitrate = new Material.Builder(15440, SuSyUtility.susyId('pentaerythritol_tetranitrate'))
                .dust()
                .components(Carbon * 5, Hydrogen * 8, Nitrogen * 4, Oxygen * 12)
                .color(0xc90a4d)
                .build()

        RDX = new Material.Builder(15441, SuSyUtility.susyId('rdx'))
                .dust()
                .components(Carbon * 3, Hydrogen * 6, Nitrogen * 6, Oxygen * 6)
                .color(0xb019ad)
                .build()

        Phthalimide = new Material.Builder(15442, SuSyUtility.susyId('phthalimide'))
                .dust().liquid(new FluidBuilder().temperature(511))
                .components(Carbon * 8, Hydrogen * 5, Oxygen * 2, Nitrogen)
                .colorAverage()
                .build()

        NMethylPhthalimide = new Material.Builder(15443, SuSyUtility.susyId('n_methyl_phthalimide'))
                .dust()
                .components(Carbon * 9, Hydrogen * 7, Oxygen * 2, Nitrogen)
                .colorAverage()
                .build()

        FourNitroNMethylPhthalimide = new Material.Builder(15444, SuSyUtility.susyId('four_nitro_n_methyl_phthalimide'))
                .dust()
                .components(Carbon * 9, Hydrogen * 6, Oxygen * 4, Nitrogen * 2)
                .colorAverage()
                .build()

        SodiumBisphenolate = new Material.Builder(15445, SuSyUtility.susyId('sodium_bisphenolate'))
                .dust()
                .components(Carbon * 15, Hydrogen * 14, Oxygen * 2, Sodium * 2)
                .colorAverage()
                .build()

        BisphenolADianhydride = new Material.Builder(15446, SuSyUtility.susyId('bisphenol_a_dianhydride'))
                .dust().liquid(new FluidBuilder().temperature(460))
                .components(Carbon * 31, Hydrogen * 20, Oxygen * 8)
                .colorAverage()
                .build()

        Ultem = new Material.Builder(15447, SuSyUtility.susyId('ultem'))
                .polymer()
                .components(Carbon * 37, Hydrogen * 24, Oxygen * 6, Nitrogen * 2)
                .colorAverage()
                .build()

        Ultem.setFormula('[C37H24O6N2]n', true)

        PotassiumPhthalimide = new Material.Builder(15448, SuSyUtility.susyId('potassium_phthalimide'))
                .dust()
                .components(Carbon * 8, Hydrogen * 4, Nitrogen, Oxygen * 2, Potassium)
                .colorAverage()
                .build()

        ParaFluorobenzoicAcid = new Material.Builder(15449, SuSyUtility.susyId('para_fluorobenzoic_acid'))
                .dust()
                .components(Carbon * 7, Hydrogen * 5, Fluorine, Oxygen * 2)
                .color(0x9dc9b2)
                .build()

        ParaDiisopropylbenzeneDihydroperoxide = new Material.Builder(15450, SuSyUtility.susyId('para_diisopropylbenzene_dihydroperoxide'))
                .dust()
                .components(Carbon * 12, Hydrogen * 18, Oxygen * 4)
                .color(0x206152)
                .build()

        ParaDiazoniobenzylEthylEsterFluoride = new Material.Builder(15451, SuSyUtility.susyId('para_diazoniobenzyl_ethyl_ester_fluoride'))
                .dust()
                .components(Carbon * 9, Hydrogen * 9, Nitrogen * 2, Oxygen * 2, Fluorine)
                .color(0x9db1c9)
                .build()

        ParaFluorobenzoicAcidEthylEster = new Material.Builder(15452, SuSyUtility.susyId('para_fluorobenzoic_acid_ethyl_ester'))
                .dust()
                .components(Carbon * 9, Hydrogen * 9, Fluorine, Oxygen * 2)
                .color(0x9dc9c7)
                .build()

        OneOneOneTrichloroethane = new Material.Builder(15453, SuSyUtility.susyId('one_one_one_trichloroethane'))
                .gas()
                .components(Carbon * 2, Hydrogen * 3, Chlorine * 3)
                .colorAverage()
                .build()

        OneChloroTwoTwoDifluoroethane = new Material.Builder(15454, SuSyUtility.susyId('one_chloro_two_two_difluoroethane'))
                .gas()
                .components(Carbon * 2, Hydrogen * 3, Chlorine, Fluorine * 2)
                .colorAverage()
                .build()

        VinylideneFluoride = new Material.Builder(15455, SuSyUtility.susyId('vinylidene_fluoride'))
                .gas()
                .components(Carbon * 2, Hydrogen * 2, Fluorine * 2)
                .colorAverage()
                .build()

        ParaAminobenzoicAcid = new Material.Builder(15456, SuSyUtility.susyId('para_aminobenzoic_acid'))
                .dust()
                .components(Carbon * 7, Hydrogen * 7, Nitrogen, Oxygen * 2)
                .color(0xe0e0da)
                .build()

        ParaAminobenzylEthylEster = new Material.Builder(15457, SuSyUtility.susyId('para_aminobenzyl_ethyl_ester'))
                .dust()
                .components(Carbon * 9, Hydrogen * 11, Nitrogen, Oxygen * 2)
                .color(0xd9bfb8)
                .build()

        BenzenediazoniumFluoride = new Material.Builder(15458, SuSyUtility.susyId('benzenediazonium_fluoride'))
                .dust()
                .components(Carbon * 5, Hydrogen * 5, Nitrogen * 2, Fluorine)
                .color(0x705b3f)
                .build()

        Fluorobenzene = new Material.Builder(15459, SuSyUtility.susyId('fluorobenzene'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 5, Fluorine)
                .colorAverage()
                .build()

        ParaNitrotoluene = new Material.Builder(15460, SuSyUtility.susyId('para_nitrotoluene'))
                .dust().liquid(new FluidBuilder().temperature(325))
                .components(Carbon * 7, Hydrogen * 7, Nitrogen, Oxygen * 2)
                .color(0xdbca7b)
                .build()

        MetaDiisopropylbenzene = new Material.Builder(15461, SuSyUtility.susyId('meta_diisopropylbenzene'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 18)
                .color(0x22553a)
                .build()

        OrthoNitrotoluene = new Material.Builder(15462, SuSyUtility.susyId('ortho_nitrotoluene'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 7, Nitrogen, Oxygen * 2)
                .color(0xc2af59)
                .build()

        ParaNitrobenzoicAcid = new Material.Builder(15463, SuSyUtility.susyId('para_nitrobenzoic_acid'))
                .dust()
                .components(Carbon * 7, Hydrogen * 5, Nitrogen, Oxygen * 4)
                .color(0xedebb7)
                .build()

        ParaFluorobenzoylChloride = new Material.Builder(15464, SuSyUtility.susyId('para_fluorobenzoyl_chloride'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 4, Chlorine, Fluorine, Oxygen)
                .color(0x67c6cf)
                .build()

        FourFourDifluorobenzophenone = new Material.Builder(15465, SuSyUtility.susyId('four_four_difluorobenzophenone'))
                .dust()
                .components(Carbon * 13, Hydrogen * 8, Oxygen, Fluorine * 2)
                .colorAverage()
                .build()

        FourFourDifluorobenzophenone.setFormula('(FC6H4)2CO', true)

        Hexafluoropropylene = new Material.Builder(15466, SuSyUtility.susyId('hexafluoropropylene'))
                .liquid()
                .components(Carbon * 3, Fluorine * 6)
                .colorAverage()
                .build()

        ParaDiisopropylbenzene = new Material.Builder(15467, SuSyUtility.susyId('para_diisopropylbenzene'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 18)
                .color(0x20613f)
                .build()

        ParaDiisopropylbenzene.setFormula('C6H4(C3H7)2', true)

        SodiumEthoxide = new Material.Builder(15468, SuSyUtility.susyId('sodium_ethoxide'))
                .dust()
                .components(Carbon * 2, Hydrogen * 5, Oxygen, Sodium)
                .color(0xbd4333)
                .build()

        Hydroquinone = new Material.Builder(15469, SuSyUtility.susyId('hydroquinone'))
                .dust()
                .components(Carbon * 6, Hydrogen * 6, Oxygen * 2)
                .colorAverage()
                .build()

        AcidicEthylAcetateWaterMixture = new Material.Builder(15470, SuSyUtility.susyId('acidic_ethyl_acetate_water_mixture'))
                .liquid(new FluidBuilder().acidic())
                .components(EthylAcetate * 1, SulfuricAcid * 1, Water * 2)
                .colorAverage()
                .build()

        AcidicEthylAcetateWaterMixture.setFormula("(C4H8O2)(H2SO4)(H2O)", true)

        BenzenesulfonicAcid = new Material.Builder(15471, SuSyUtility.susyId('benzenesulfonic_acid'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 6, Oxygen * 3, Sulfur)
                .colorAverage()
                .build()

        DiphenylSulfone = new Material.Builder(15472, SuSyUtility.susyId('diphenyl_sulfone'))
                .dust().liquid(new FluidBuilder().temperature(600))
                .components(Carbon * 12, Hydrogen * 10, Sulfur, Oxygen * 2)
                .color(0xa54a02)
                .build()

        DiphenylSulfone.setFormula('(C6H5)2SO2', true)

        Viton = new Material.Builder(15473, SuSyUtility.susyId('viton'))
                .polymer()
                .components(Hexafluoropropylene, VinylideneFluoride)
                .flags(GENERATE_RING)
                .color(0xbc716d)
                .build()

        Viton.setFormula('[C3F6]n[C2H2F2]n', true)

        PolyetherEtherKetone = new Material.Builder(15474, SuSyUtility.susyId('polyether_ether_ketone'))
                .polymer()
                .components(Carbon * 19, Hydrogen * 12, Oxygen * 3)
                .color(0x316d3e)
                .build()

        PolyetherEtherKetone.setFormula('[C19H12O3]n', true)

        PolyphenyleneOxide = new Material.Builder(15475, SuSyUtility.susyId('polyphenylene_oxide'))
                .polymer()
                .components(Carbon * 8, Hydrogen * 8, Oxygen, Polystyrene)
                .color(0x4a567d)
                .build()

        PolyphenyleneOxide.setFormula('[C8H8O]n[C8H8]n', true)

        NButylIodide = new Material.Builder(15476, SuSyUtility.susyId('n_butyl_iodide'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 9, Iodine * 1)
                .color(0x8b0000)
                .build()

        TributylPhosphite = new Material.Builder(15477, SuSyUtility.susyId('tributyl_phosphite'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 27, Oxygen * 3, Phosphorus * 1)
                .color(0xc3bec4)
                .build()

        AluminiumIsopropoxide = new Material.Builder(15478, SuSyUtility.susyId('aluminium_isopropoxide'))
                .dust()
                .components(Aluminium, Carbon * 9, Hydrogen * 21, Oxygen * 3)
                .color(0x5a799e)
                .build()

        AluminiumIsopropoxide.setFormula('Al(C3H7O)3', true)

        HexafluoropropyleneOxide = new Material.Builder(15479, SuSyUtility.susyId('hexafluoropropylene_oxide'))
                .gas()
                .components(Carbon * 3, Fluorine * 6, Oxygen)
                .color(0x5c8fb5)
                .build()

        FluorosulfonylDifluoroacetylFluoride = new Material.Builder(15480, SuSyUtility.susyId('fluorosulfonyl_difluoroacetyl_fluoride'))
                .liquid()
                .components(Carbon * 2, Fluorine * 4, Oxygen * 3, Sulfur)
                .color(0x37877f)
                .build()

        PerfluorovinylSulfonylEther = new Material.Builder(15481, SuSyUtility.susyId('perfluorovinyl_sulfonyl_ether'))
                .liquid()
                .components(Carbon * 7, Fluorine * 14, Oxygen * 4, Sulfur)
                .color(0x2c7d5f)
                .build()

        RawNafion = new Material.Builder(15482, SuSyUtility.susyId('raw_nafion'))
                .dust()
                .components(Carbon * 9, Fluorine * 18, Oxygen * 4, Sulfur)
                .color(0x8bb5b1)
                .build()

        RawNafion.setFormula('[(C2F4)(C7F14O4S)]n', true)

        Nafion = new Material.Builder(15483, SuSyUtility.susyId('nafion'))
                .dust()
                .components(Carbon * 9, Hydrogen, Fluorine * 17, Oxygen * 5, Sulfur)
                .flags(GENERATE_PLATE)
                .color(0xcfccb0)
                .build()

        Nafion.setFormula('[(C2F4)(C7HF13O5S)]n', true)

        FourNitrophenol = new Material.Builder(15484, SuSyUtility.susyId('four_nitrophenol'))
                .dust()
                .components(Carbon * 6, Hydrogen * 5, Nitrogen, Oxygen * 3)
                .color(0xe0e314)
                .build()

        FourAminophenol = new Material.Builder(15485, SuSyUtility.susyId('four_aminophenol'))
                .dust()
                .components(Carbon * 6, Hydrogen * 7, Nitrogen, Oxygen)
                .color(0xd9560b)
                .build()

        SodiumVanillylmandelateSolution = new Material.Builder(15486, SuSyUtility.susyId('sodium_vanillylmandelate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(Sodium, Carbon * 9, Hydrogen * 9, Oxygen * 5, SodiumHydroxide, Water * 3)
                .color(0xc2c099)
                .build()

        SodiumVanillylmandelateSolution.setFormula('(NaC9H9O5)(NaOH)(H2O)3', true)

        SodiumVanilglycolateSolution = new Material.Builder(15487, SuSyUtility.susyId('sodium_vanilglycolate_solution'))
                .liquid(new FluidBuilder().basic())
                .components(Sodium, Carbon * 9, Hydrogen * 7, Oxygen * 5, SodiumHydroxide, Water * 4)
                .color(0x82805b)
                .build()

        SodiumVanillylmandelateSolution.setFormula('(NaC9H7O5)(NaOH)(H2O)4', true)

        Acrylonitrile = new Material.Builder(15488, SuSyUtility.susyId('acrylonitrile'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 3, Nitrogen)
                .color(0x42ba32)
                .build()

        Polyacrylonitrile = new Material.Builder(15489, SuSyUtility.susyId('polyacrylonitrile'))
                .dust()
                .polymer(1)
                .flags(GENERATE_PLATE, GENERATE_FOIL)
                .components(Carbon * 3, Hydrogen * 3, Nitrogen)
                .color(0x44703e)
                .build()

        Polyacrylonitrile.setFormula('[C3H3N]n', true)
        Polyacrylonitrile.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(true, false, false))

        DimethylSulfide = new Material.Builder(15490, SuSyUtility.susyId('dimethyl_sulfide'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 6, Sulfur)
                .color(0xc9af59)
                .build()

        DimethylSulfoxide = new Material.Builder(15491, SuSyUtility.susyId('dimethyl_sulfoxide'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 6, Sulfur, Oxygen)
                .color(0xb3a434)
                .build()

        DiethylSulfate = new Material.Builder(15492, SuSyUtility.susyId('diethyl_sulfate'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Sulfur, Oxygen * 4)
                .color(0xc78f50)
                .build()

        DichlorodiphenylSulfone = new Material.Builder(15493, SuSyUtility.susyId('dichlorodiphenyl_sulfone'))
                .dust()
                .components(Carbon * 12, Hydrogen * 8, Chlorine * 2, Sulfur, Oxygen * 2)
                .color(0x99c750)
                .build()

        Polysulfone = new Material.Builder(15494, SuSyUtility.susyId('polysulfone'))
                .polymer()
                .components(Carbon * 27, Hydrogen * 22, Sulfur, Oxygen * 2)
                .flags(GENERATE_FOIL, GENERATE_ROD, GENERATE_FRAME)
                .color(0xd7d9bd)
                .build()

        Acetonitrile = new Material.Builder(15495, SuSyUtility.susyId('acetonitrile'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 3, Nitrogen)
                .color(0x275e75)
                .build()

        MyristicAcid = new Material.Builder(15496, SuSyUtility.susyId('myristic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 14, Hydrogen * 28, Oxygen * 2)
                .color(0xd99441)
                .build()

        SodiumCarboxymethylCellulose = new Material.Builder(15497, SuSyUtility.susyId('sodium_carboxymethyl_cellulose'))
                .dust()
                .components(Carbon * 8, Hydrogen * 11, Oxygen * 6, Sodium)
                .color(0xf5eedc)
                .build()

        SodiumCarboxymethylCellulose.setFormula('[C6H7O2(OH)2OCH2COONa]n', true)

        Acetanilide = new Material.Builder(15498, SuSyUtility.susyId('acetanilide'))
                .dust()
                .components(Carbon * 8, Hydrogen * 9, Nitrogen, Oxygen)
                .color(0x76ded7)
                .build()

        NAcetylsulfanilylChloride = new Material.Builder(15499, SuSyUtility.susyId('n_acetylsulfanilyl_chloride'))
                .dust()
                .components(Carbon * 8, Hydrogen * 8, Chlorine, Nitrogen, Oxygen * 3, Sulfur)
                .color(0xe1e8c3)
                .build()

        SodiumSulfadiazine = new Material.Builder(15500, SuSyUtility.susyId('sodium_sulfadiazine'))
                .dust()
                .components(Sodium, Carbon * 10, Hydrogen * 9, Nitrogen * 4, Oxygen * 2, Sulfur)
                .color(0xf5f3d0)
                .build()

        GuanidiniumNitrate = new Material.Builder(15501, SuSyUtility.susyId('guanidinium_nitrate'))
                .dust()
                .components(Carbon, Hydrogen * 6, Nitrogen * 4, Oxygen * 3)
                .color(0x6b86b3)
                .build()

        Tetramethoxypropane = new Material.Builder(15502, SuSyUtility.susyId('tetramethoxypropane'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 16, Oxygen * 4)
                .color(0xa69a60)
                .build()

        TrimethylOrthoformate = new Material.Builder(15503, SuSyUtility.susyId('trimethyl_orthoformate'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 3)
                .color(0x615196)
                .build()

        MethylVinylEther = new Material.Builder(15504, SuSyUtility.susyId('methyl_vinyl_ether'))
                .gas()
                .components(Carbon * 3, Hydrogen * 6, Oxygen)
                .color(0x7cbd6f)
                .build()

        TwoAminopyrimidine = new Material.Builder(15505, SuSyUtility.susyId('two_aminopyrimidine'))
                .dust()
                .components(Carbon * 4, Hydrogen * 5, Nitrogen * 3)
                .color(0x4d94bd)
                .build()

        SilverSulfadiazine = new Material.Builder(15506, SuSyUtility.susyId('silver_sulfadiazine'))
                .dust()
                .components(Silver, Carbon * 10, Hydrogen * 9, Nitrogen * 4, Oxygen * 2, Sulfur)
                .color(0xfff8e6)
                .build()

        Dicyanamide = new Material.Builder(15507, SuSyUtility.susyId('dicyanamide'))
                .dust()
                .components(Carbon * 2, Hydrogen * 4, Nitrogen * 4)
                .color(0x1272cc)
                .build()

        PotassiumMethoxide = new Material.Builder(15508, SuSyUtility.susyId('potassium_methoxide'))
                .dust()
                .components(Carbon, Hydrogen * 3, Oxygen, Potassium)
                .color(0xb59426)
                .build()

        Tetrahydrobenzaldehyde = new Material.Builder(15509, SuSyUtility.susyId('tetrahydrobenzaldehyde'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 10, Oxygen)
                .color(0xe08043)
                .build()

        PeraceticAcidSolution = new Material.Builder(15510, SuSyUtility.susyId('peracetic_acid_solution'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 4, Oxygen * 3, Water)
                .color(0x97bd28)
                .build()

        PeraceticAcidSolution.setFormula('(CH3CO3H)(H2O)', true)

        EpoxycyclohexaneCarboxylate = new Material.Builder(15511, SuSyUtility.susyId('epoxycyclohexane_carboxylate'))
                .liquid()
                .components(Carbon * 14, Hydrogen * 20, Oxygen * 4)
                .color(0x2dad80)
                .build()

        // FREE IDs: 15512-15513

        Trimethylgallium = new Material.Builder(15514, SuSyUtility.susyId('trimethylgallium'))
                .liquid()
                .components(Gallium * 1, Carbon * 3, Hydrogen * 9)
                .color(0xb3bab7)
                .build()

        Trimethylgallium.setFormula('Ga(CH3)3', true)

        Trimethylindium = new Material.Builder(15515, SuSyUtility.susyId('trimethylindium'))
                .liquid()
                .components(Indium * 1, Carbon * 3, Hydrogen * 9)
                .color(0x7c60d6)
                .build()

        Trimethylindium.setFormula('In(CH3)3', true)

        OneTetralone = new Material.Builder(15516, SuSyUtility.susyId('one_tetralone'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 10, Oxygen)
                .colorAverage()
                .build()

        OneNaphthol = new Material.Builder(15517, SuSyUtility.susyId('one_naphthol'))
                .dust()
                .components(Carbon * 10, Hydrogen * 8, Oxygen)
                .color(0xcf9f93)
                .build()

        TwoNitroOneNaphthol = new Material.Builder(15518, SuSyUtility.susyId('two_nitro_one_naphthol'))
                .dust()
                .components(Carbon * 10, Hydrogen * 7, Oxygen * 3, Nitrogen)
                .colorAverage()
                .build()

        TwoAminoOneNaphthol = new Material.Builder(15519, SuSyUtility.susyId('two_amino_one_naphthol'))
                .dust()
                .components(Carbon * 10, Hydrogen * 9, Oxygen, Nitrogen)
                .colorAverage()
                .build()

        OneNaphtholTwoDiazoniumChloride = new Material.Builder(15520, SuSyUtility.susyId('one_naphthol_two_diazonium_chloride'))
                .dust()
                .components(Carbon * 10, Hydrogen * 7, Oxygen, Nitrogen * 2, Chlorine)
                .colorAverage()
                .build()

        Diazonaphthoquinone = new Material.Builder(15521, SuSyUtility.susyId('diazonaphthoquinone'))
                .dust()
                .components(Carbon * 10, Hydrogen * 6, Oxygen, Nitrogen * 2)
                .colorAverage()
                .build()

        RawNitrileRubber = new Material.Builder(15522, SuSyUtility.susyId('raw_nitrile_rubber'))
                .dust()
                .components(Acrylonitrile * 3, Butadiene * 7)
                .color(0x0a0e1f)
                .build()

        NitrileRubber = new Material.Builder(15523, SuSyUtility.susyId('nitrile_rubber'))
                .polymer()
                .components(Acrylonitrile * 3, Butadiene * 7)
                .flags(GENERATE_FOIL, GENERATE_RING)
                .color(0x040714)
                .build()

        AceticAcidMethanolMixture = new Material.Builder(15524, SuSyUtility.susyId('acetic_acid_methanol_mixture'))
                .liquid(new FluidBuilder().acidic())
                .components(AceticAcid * 1, Methanol * 1, SulfuricAcid * 1, Water * 4)
                .colorAverage()
                .build()

        AceticAcidMethanolMixture.setFormula("(CH3COOH)(CH3OH)(H2SO4)", true)

        Cyclohexanol = new Material.Builder(15525, SuSyUtility.susyId('cyclohexanol'))
                .liquid(new FluidBuilder().temperature(434))
                .components(Carbon * 6, Hydrogen * 12, Oxygen * 1)
                .flags(FLAMMABLE)
                .color(0xd4c97a)
                .build()

        DiallyldimethylammoniumChloride = new Material.Builder(15526, SuSyUtility.susyId('diallyldimethylammonium_chloride'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 16, Nitrogen, Chlorine)
                .color(0x30FF7F)
                .build()

        Norbornene = new Material.Builder(15527, SuSyUtility.susyId('norbornene'))
                .dust()
                .iconSet(ROUGH)
                .components(Carbon * 7, Hydrogen * 10)
                .color(0xfffff0)
                .build()

        PetroleumResin = new Material.Builder(15528, SuSyUtility.susyId('petroleum_resin'))
                .polymer(1)
                .iconSet(DULL)
                .color(0xA8B277)
                .build()

        PetroleumResin.setFormula("[(C10H12)9(C7H10)]n", true)

        HydrogenatedPetroleumResin = new Material.Builder(15529, SuSyUtility.susyId('hydrogenated_petroleum_resin'))
                .polymer(1)
                .iconSet(SHINY)
                .color(0xA8B277)
                .build()

        HydrogenatedPetroleumResin.setFormula("[(C10H12)9(C7H10)]n", true)

        DichlorobuteneMixture = new Material.Builder(15530, SuSyUtility.susyId('dichlorobutene_mixture'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 12, Chlorine * 4)
                .color(0x609B7D)
                .flags(DISABLE_DECOMPOSITION)
                .build()

        DichlorobuteneMixture.setFormula('(C4H6Cl2)(C4H6Cl2)', true)

        ThreeFourDichloroOneButene = new Material.Builder(15531, SuSyUtility.susyId('three_four_dichloro_one_butene'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 6, Chlorine * 2)
                .color(0x469968)
                .flags(DISABLE_DECOMPOSITION)
                .build()

        Benzonitrile = new Material.Builder(15532, SuSyUtility.susyId('benzonitrile'))
                .fluid()
                .components(Carbon * 7, Hydrogen * 5, Nitrogen * 1)
                .color(0x9081DB)
                .build()

        Benzonitrile.setFormula('C6H5CN', true)

        BisBenzonitrilePalladiumIiChloride = new Material.Builder(15533, SuSyUtility.susyId('bis_benzonitrile_palladium_ii_chloride'))
                .dust()
                .components(Benzonitrile * 2, Palladium * 1, Chlorine * 2)
                .iconSet(ROUGH)
                .color(0x9081DB)
                .build()

        BisBenzonitrilePalladiumIiChloride.setFormula("(C6H5CN)2PdCl2", true)

        CrudeChloroprene = new Material.Builder(15534, SuSyUtility.susyId('crude_chloroprene'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 5, Chlorine * 1)
                .color(0x237702)
                .build()

        DriedChloroprene = new Material.Builder(15535, SuSyUtility.susyId('dried_chloroprene'))
                .liquid(new FluidBuilder().temperature(263))
                .components(Carbon * 4, Hydrogen * 5, Chlorine * 1)
                .color(0x2FA003)
                .build()

        Chloroprene = new Material.Builder(15536, SuSyUtility.susyId('chloroprene'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 5, Chlorine * 1)
                .color(0x3FD304)
                .build()

        Neoprene = new Material.Builder(15537, SuSyUtility.susyId('neoprene'))
                .polymer()
                .components(Carbon * 4, Hydrogen * 5, Chlorine)
                .flags(GENERATE_FOIL, GENERATE_RING, GENERATE_PLATE)
                .iconSet(METALLIC)
                .color(0x469968)
                .build()

        Neoprene.setFormula('[C4H5Cl]n', true)

        PolyacrylicAcid = new Material.Builder(15538, SuSyUtility.susyId('polyacrylic_acid'))
                .fluid()
                .components(Carbon * 3, Hydrogen * 4, Oxygen * 2)
                .color(0x5DD890)
                .build()

        PolyacrylicAcid.setFormula('[C3H4O2]n', true)

        WetSodiumPolyacrylate = new Material.Builder(15539, SuSyUtility.susyId('wet_sodium_polyacrylate'))
                .dust()
                .components(Sodium * 1, Carbon * 3, Hydrogen * 3, Oxygen * 2)
                .iconSet(DULL)
                .color(0xB98AA0)
                .build()

        WetSodiumPolyacrylate.setFormula('[C3H3NaO2]n.H2O', true)

        SodiumPolyacrylate = new Material.Builder(15540, SuSyUtility.susyId('sodium_polyacrylate'))
                .dust()
                .components(Sodium * 1, Carbon * 3, Hydrogen * 3, Oxygen * 2)
                .iconSet(SHINY)
                .color(0xB98AA0)
                .build()

        SodiumPolyacrylate.setFormula('[C3H3NaO2]n', true)

        DiisopropylDixanthogenDisulfide = new Material.Builder(15541, SuSyUtility.susyId('diisopropyl_dixanthogen_disulfide'))
                .dust()
                .components(Sulfur * 4, Carbon * 8, Hydrogen * 14, Oxygen * 2)
                .iconSet(SHINY)
                .color(0xBCA93E)
                .build()

        DiisopropylDixanthogenDisulfide.setFormula('((CH3)2CHOCS2)2', true)

        FiberReinforcedNylon = new Material.Builder(15542, SuSyUtility.susyId('fiber_reinforced_nylon'))
                .polymer(2)
                .color(0x4C3E44)
                .flags(GENERATE_PLATE, GENERATE_ROTOR, NO_UNIFICATION)
                .build()

        IridiumAcetylacetonate = new Material.Builder(15543, SuSyUtility.susyId('iridium_acetylacetonate'))
            .dust()
            .components(Iridium * 1, Carbon * 15, Hydrogen * 21, Oxygen * 6)
            .iconSet(LAPIS)
            .color(0xFFEBA3)
            .build()

        IridiumAcetylacetonate.setFormula('Ir(acac)3', true)

        Aerozine50 = new Material.Builder(15544, SuSyUtility.susyId('aerozine_50'))
            .liquid(new FluidBuilder().basic())
            .components(Dimethylhydrazine * 1, Hydrazine * 1)
            .color(0x005FA8)
            .build()

        SodiumFormate = new Material.Builder(15545, SuSyUtility.susyId('sodium_formate'))
                .dust()
                .components(Sodium * 1, Carbon * 1, Oxygen * 2, Hydrogen * 1)
                .iconSet(SHINY)
                .color(0xDCDCDC)
                .build()

        SodiumFormate.setFormula('HCOONa', true)

        SodiumOxalate = new Material.Builder(15546, SuSyUtility.susyId('sodium_oxalate'))
                .dust()
                .components(Sodium * 2, Carbon * 2, Oxygen * 4)
                .iconSet(SHINY)
                .color(0xDCDC21)
                .build()

        EthylLactate = new Material.Builder(15547, SuSyUtility.susyId('ethyl_lactate'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 10, Oxygen * 3)
                .color(0x7a5670)
                .build()

        // FREE IDs: 15548

        BisAzideCrosslinker = new Material.Builder(15549, SuSyUtility.susyId('bis_azide_crosslinker'))
                .dust()
                .components(Carbon * 21, Hydrogen * 18, Nitrogen * 6, Oxygen)
                .color(0xdbb84f)
                .build()

        // FREE ID: 15550

        FourMethylcyclohexanone = new Material.Builder(15551, SuSyUtility.susyId('four_methylcyclohexanone'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 12, Oxygen)
                .color(0x2b270a)
                .build()


        ParaAzidobenzaldehyde = new Material.Builder(15552, SuSyUtility.susyId('para_azidobenzaldehyde'))
                .dust()
                .components(Carbon * 7, Hydrogen * 5, Nitrogen * 3, Oxygen)
                .color(0xad8058)
                .build()

        // FREE IDs: 15553-15554

        ParaAminobenzaldehyde = new Material.Builder(15555, SuSyUtility.susyId('para_aminobenzaldehyde'))
                .dust()
                .components(Carbon * 7, Hydrogen * 7, Oxygen, Nitrogen)
                .color(0xa1c773)
                .build()

        // FREE IDs: 15556-15557

        OneFiveNaphthalenedisulfonicAcid = new Material.Builder(15558, SuSyUtility.susyId('one_five_naphthalenedisulfonic_acid'))
                .dust()
                .components(Carbon * 10, Hydrogen * 8, Oxygen * 6, Sulfur * 2)
                .colorAverage()
                .build()

        OneFiveNaphthalenedisulfonicAcid.setFormula("C10H6(SO2OH)2", true)

        SodiumOneNaphtholFiveSulfonate = new Material.Builder(15559, SuSyUtility.susyId('sodium_one_naphthol_five_sulfonate'))
                .dust()
                .components(Carbon * 10, Hydrogen * 7, Oxygen * 4, Sulfur * 1, Sodium)
                .color(0x3e7278)
                .build()

        SodiumOneNaphtholFiveSulfonate.setFormula("C10H6OHSO3Na", true)

        // FREE IDs: 15560-15562

        DiazonaphthoquinoneFiveSulfonicAcid = new Material.Builder(15563, SuSyUtility.susyId('diazonaphthoquinone_five_sulfonic_acid'))
                .dust()
                .components(Carbon * 10, Hydrogen * 6, Nitrogen * 2, Oxygen * 4, Sulfur)
                .colorAverage()
                .build()

        DiazonaphthoquinoneFiveSulfonicAcid.setFormula("C10H6N2SO4", true)

        DiazonaphthoquinoneFiveSulfonylChloride = new Material.Builder(15564, SuSyUtility.susyId('diazonaphthoquinone_five_sulfonyl_chloride'))
                .dust()
                .components(Carbon * 10, Hydrogen * 5, Nitrogen * 2, Oxygen * 4, Sulfur, Chlorine)
                .colorAverage()
                .build()

        DiazonaphthoquinoneFiveSulfonylChloride.setFormula("C10H5N2SO4Cl", true)

        GallicAcid = new Material.Builder(15565, SuSyUtility.susyId('gallic_acid'))
                .dust()
                .components(Carbon * 7, Hydrogen * 6, Oxygen * 5)
                .colorAverage()
                .build()

        GallicAcid.setFormula("C6H2(OH)3CO2H", true)

        // FREE ID: 15566

        Pyrogallol = new Material.Builder(15567, SuSyUtility.susyId('pyrogallol'))
                .dust()
                .components(Carbon * 6, Hydrogen * 6, Oxygen)
                .colorAverage()
                .build()

        Pyrogallol.setFormula("C6H3(OH)3", true)

        TwoThreeFourTrihydroxybenzophenone = new Material.Builder(15568, SuSyUtility.susyId('two_three_four_trihydroxybenzophenone'))
                .dust()
                .components(Carbon * 13, Hydrogen * 10, Oxygen * 4)
                .colorAverage()
                .build()

        TwoThreeFourTrihydroxybenzophenone.setFormula("C13H10O4", true)

        // FREE ID: 15569

        DiazonaphthoquinoneFiveSulfonateEster = new Material.Builder(15570, SuSyUtility.susyId('diazonaphthoquinone_five_sulfonate_ester'))
                .dust()
                .components(Carbon * 23, Hydrogen * 13, Nitrogen * 2, Oxygen * 7, Sulfur)
                .colorAverage()
                .build()

        DiazonaphthoquinoneFiveSulfonateEster.setFormula("C23H13N2SO7", true)



        MethylmagnesiumChlorideSolution = new Material.Builder(15574 , SuSyUtility.susyId('methylmagnesium_chloride_solution'))
                .liquid()
                .components(Carbon, Hydrogen * 3, Magnesium, Chlorine, Tetrahydrofuran * 6)
                .colorAverage()
                .build()

        Hexamethyldisilazane = new Material.Builder(15575, SuSyUtility.susyId('hexamethyldisilazane'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 19, Silicon * 2, Nitrogen)
                .colorAverage()
                .build()

        Hexamethyldisilazane.setFormula('C6H19NSi2', true)

        ParaTertbutyliodobenzene = new Material.Builder(15576 , SuSyUtility.susyId('para_tertbutyliodobenzene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 13, Iodine)
                .colorAverage()
                .build()

        // FREE ID: 15577
    }

    static void register2() {

        Tricyclodecane = new Material.Builder(15577, SuSyUtility.susyId('tricyclodecane'))
                .dust()
                .components(Carbon * 10, Hydrogen * 16)
                .color(0x3287a8)
                .build()

        Tricyclodecane.setFormula("C10H16", true)

        TriphenylsulfoniumTriflate = new Material.Builder(15578, SuSyUtility.susyId('triphenylsulfonium_triflate'))
                .dust()
                .components(Carbon * 19, Hydrogen * 15, Sulfur * 2, Fluorine * 3, Oxygen * 3)
                .color(0x32a898)
                .build()

        TriphenylsulfoniumTriflate.setFormula("(C18H15S)(CF3SO3)", true)

        TwoMethylTwoAdamantanol = new Material.Builder(15580, SuSyUtility.susyId('two_methyl_two_adamantanol'))
                .dust()
                .components(Carbon * 11, Hydrogen * 18, Oxygen)
                .color(0x74ada8)
                .build()

        AlphaHydroxyGammaButyrolactone = new Material.Builder(15581, SuSyUtility.susyId('alpha_hydroxy_gamma_butyrolactone'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 3)
                .color(0x7048db)
                .build()

        AlphaHydroxyGammaButyrolactone.setFormula("C4H6O3", true)

        TwoChloroanthraquinone = new Material.Builder(15582 , SuSyUtility.susyId('two_chloroanthraquinone'))
                .dust()
                .components(Carbon * 14, Hydrogen * 7, Oxygen * 2, Chlorine)
                .color(0xe0d7ab)
                .build()

        TwoChloroanthraquinone.setFormula('C14H7O2Cl', true)

        Sulfolane = new Material.Builder(15583, SuSyUtility.susyId('sulfolane'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 8, Sulfur, Oxygen * 2)
                .color(0xebd652)
                .build()

        Sulfolane.setFormula('(CH2)4SO2', true)

        NonaflicAcid = new Material.Builder(15584, SuSyUtility.susyId('nonaflic_acid'))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 4, Hydrogen, Fluorine * 9, Oxygen * 3, Sulfur)
                .color(0x97f7de)
                .build()

        NonaflicAcid.setFormula('C4F9SO3H', true)

        OneBromoadamantane = new Material.Builder(15585, SuSyUtility.susyId('one_bromoadamantane'))
                .dust()
                .components(Carbon * 10, Hydrogen * 15, Bromine)
                .color(0xc4b58c)
                .build()

        OneBromoadamantane.setFormula('C10H15Br', true)

        TwoAminoanthracene = new Material.Builder(15586, SuSyUtility.susyId('two_aminoanthracene'))
                .dust()
                .components(Carbon * 14, Hydrogen * 11, Nitrogen)
                .color(0xb9c991)
                .build()

        StyreneAnthracenylMaleimide = new Material.Builder(15587, SuSyUtility.susyId('styrene_anthracenyl_maleimide'))
                .dust()
                .components(Styrene, MaleicAnhydride, TwoAminoanthracene)
                .colorAverage()
                .build()

        // FREE IDs: 15588-15589

        TertButylbenzene = new Material.Builder(15591, SuSyUtility.susyId('tert_butylbenzene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 14)
                .color(0x3d0435)
                .build()

        // FREE IDs: 15592-15593

        ParaTertButylaniline = new Material.Builder(15594, SuSyUtility.susyId('para_tert_butylaniline'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 15, Nitrogen)
                .color(0x1e053b)
                .build()

        // FREE ID: 15595

        MetaChloroperoxybenzoicAcid = new Material.Builder(15596, SuSyUtility.susyId('meta_chloroperoxybenzoic_acid'))
                .dust()
                .components(Carbon * 7, Hydrogen * 5, Chlorine, Oxygen * 3)
                .color(0xb6d171)
                .build()

        MetaChloroperoxybenzoicAcid.setFormula("C7H5ClO3", true)

        AlphaBromoGammaButyrolactone = new Material.Builder(15597, SuSyUtility.susyId('alpha_bromo_gamma_butyrolactone'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 5, Bromine, Oxygen * 2)
                .color(0x61308c)
                .build()

        // FREE ID: 15598

        BisSodiumSulfopropylDisulfide = new Material.Builder(15599, SuSyUtility.susyId('bis_sodium_sulfopropyl_disulfide'))
                .dust()
                .components(Carbon * 6, Hydrogen * 15, Sodium, Oxygen * 6, Sulfur * 4)
                .color(0x656b43)
                .build()

        // FREE ID: 15600

        PropaneOneThreeSultone = new Material.Builder(15601, SuSyUtility.susyId('propane_one_three_sultone'))
                .dust()
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 3, Sulfur)
                .color(0x7d7d14)
                .build()

        // FREE ID: 15602

        BisFourTertButylphenyliodoniumNonaflate = new Material.Builder(15603, SuSyUtility.susyId('bis_four_tert_butylphenyliodonium_nonaflate'))
                .dust()
                .components(ParaTertbutyliodobenzene, NonaflicAcid)
                .colorAverage()
                .build()

        BisFourTertButylphenyliodoniumNonaflate.setFormula("(C20H26I)(C2F9SO3)")

        // FREE ID: 15604

        Hexamethoxymethylmelamine = new Material.Builder(15605, SuSyUtility.susyId('hexamethoxymethylmelamine'))
                .dust()
                .components(Carbon * 15, Hydrogen * 30, Nitrogen * 6, Oxygen * 6)
                .color(0x5b91a8)
                .build()

        ParaTertButylnitrobenzeneMixture = new Material.Builder(15606, SuSyUtility.susyId('para_tert_butylnitrobenzene_mixture'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 13, Nitrogen, Oxygen * 2)
                .colorAverage()
                .build()

        Melamine = new Material.Builder(15607, SuSyUtility.susyId('melamine'))
                .dust()
                .components(Carbon * 3, Hydrogen * 6, Nitrogen * 6)
                .color(0x86b8d9)
                .build()

        AlphaMethacryloxyGammaButyrolactone = new Material.Builder(15608, SuSyUtility.susyId('alpha_methacryloxy_gamma_butyrolactone'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 10, Oxygen * 4)
                .color(0x648b8c)
                .build()

        PerfluorobutanesulfonylFluoride = new Material.Builder(15609, SuSyUtility.susyId('perfluorobutanesulfonyl_fluoride'))
                .liquid()
                .components(Carbon * 4, Fluorine * 10, Oxygen * 2, Sulfur)
                .color(0x97e8dd)
                .build()

        PerfluorobutanesulfonylFluoride.setFormula("C4F10O2S", true)

        TrimethylsilylChloride = new Material.Builder(15610, SuSyUtility.susyId('trimethylsilyl_chloride'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 9, Silicon, Chlorine)
                .color(0x6e7a66)
                .build()

        OneHydroxyadamantane = new Material.Builder(15611, SuSyUtility.susyId('one_hydroxyadamantane'))
                .dust()
                .components(Carbon * 10, Hydrogen * 16, Oxygen)
                .color(0x9bb8a8)
                .build()

        OneHydroxyadamantane.setFormula('C10H15OH', true)

        TwoMethylTwoAdamantylMethacrylate = new Material.Builder(15612, SuSyUtility.susyId('two_methyl_two_adamantyl_methacrylate'))
                .liquid()
                .components(Carbon * 15, Hydrogen * 22, Oxygen * 2)
                .color(0x5a967f)
                .build()

        OneAdamantylMethacrylate = new Material.Builder(15613, SuSyUtility.susyId('one_adamantyl_methacrylate'))
                .dust()
                .components(Carbon * 14, Hydrogen * 20, Oxygen * 2)
                .color(0x65a08e)
                .build()

        TwoAminoanthraquinone = new Material.Builder(15614, SuSyUtility.susyId('two_aminoanthraquinone'))
                .dust()
                .components(Carbon * 14, Hydrogen * 9, Nitrogen, Oxygen * 2)
                .color(0xc4cf95)
                .build()

        TwoEthylOneThreeHexanediol = new Material.Builder(15615, SuSyUtility.susyId('two_ethyl_one_three_hexanediol'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 18, Oxygen * 2)
                .color(0x95a7cf)
                .build()

        IsopropylThiol = new Material.Builder(15616, SuSyUtility.susyId('isopropyl_thiol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 8, Sulfur)
                .color(0xddd86e)
                .build()

        IsopropylThiol.setFormula('(CH3)2CHSH', true)

        Sulfolene = new Material.Builder(15617, SuSyUtility.susyId('sulfolene'))
                .dust()
                .components(Carbon * 4, Hydrogen * 6, Oxygen * 2, Sulfur)
                .colorAverage()
                .build()

        Sulfolene.setFormula("C4H6O2S", true)

        // FREE ID: 15618

        GuanidiniumChloride = new Material.Builder(15656, SuSyUtility.susyId('guanidinium_chloride'))
                .dust()
                .components(Carbon, Hydrogen * 6, Chlorine, Nitrogen * 3)
                .colorAverage()
                .build()

        MethacrylateTerpolymer = new Material.Builder(15657, SuSyUtility.susyId('methacrylate_terpolymer'))
                .dust()
                .components(OneAdamantylMethacrylate, TwoMethylTwoAdamantylMethacrylate, AlphaMethacryloxyGammaButyrolactone)
                .color(0x4fdba2)
                .build()

        MethacrylateTerpolymer.setFormula('[(C14H20O2)(C15H22O2)(C4H6O2)]n', true)

        // FREE ID: 15658

        TrisTwoEthylhexylPhosphate = new Material.Builder(15659, SuSyUtility.susyId('tris_two_ethylhexyl_phosphate'))
                .liquid()
                .components(Carbon * 24, Hydrogen * 51, Oxygen * 4, Phosphorus)
                .color(0xe8e2a9)
                .build()

        // FREE ID: 15660

        Benzotrichloride = new Material.Builder(15660, SuSyUtility.susyId('benzotrichloride'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 5, Chlorine * 3)
                .color(0x8a9b7c)
                .build()

        DichloropropanolMixture = new Material.Builder(15661, SuSyUtility.susyId('dichloropropanol_mixture'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6, Chlorine * 2, Oxygen * 1)
                .color(0x7dc79a)
                .build()

        MetaChlorobenzoylChloride = new Material.Builder(15662, SuSyUtility.susyId('meta_chlorobenzoyl_chloride'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 4, Oxygen, Chlorine * 2)
                .color(0x39590b)
                .build()

        Butyraldol = new Material.Builder(15663, SuSyUtility.susyId('butyraldol'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 16, Oxygen * 2)
                .color(0x575947)
                .build()

        // FREE ID: 15664

        MetaCresol = new Material.Builder(15665, SuSyUtility.susyId('meta_cresol'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 8, Oxygen)
                .color(0x524834)
                .build()

        // FREE ID: 15666-15667

        Perfluorobutyltetrahydrofuran = new Material.Builder(15667, SuSyUtility.susyId('perfluorobutyltetrahydrofuran'))
                .liquid()
                .components(Carbon * 8, Fluorine * 16, Oxygen)
                .color(0x18edad)
                .build()

        Dimethoxymethane = new Material.Builder(15668, SuSyUtility.susyId('dimethoxymethane'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 8, Oxygen * 2)
                .color(0xcf5374)
                .build()

        DodecylsulfuricAcid = new Material.Builder(15669, SuSyUtility.susyId('dodecylsulfuric_acid'))
                .dust()
                .components(Carbon * 12, Hydrogen * 26, Sulfur, Oxygen * 4)
                .color(0xd1cea9)
                .build()

        FourTertOctylphenol = new Material.Builder(15670, SuSyUtility.susyId('four_tert_octylphenol'))
                .dust()
                .components(Carbon * 14, Hydrogen * 22, Oxygen)
                .color(0xbaa9d1)
                .build()

        TritonXOneHundred = new Material.Builder(15671, SuSyUtility.susyId('triton_x_one_hundred'))
                .liquid()
                .components(FourTertOctylphenol, EthyleneOxide * 10)
                .color(0xa17ad6)
                .build()

        TritonXOneHundred.setFormula("(C14H22O)(C2H4O)9C2H4OH", true)

        Ethylenimine = new Material.Builder(15672, SuSyUtility.susyId('ethylenimine'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 5, Nitrogen)
                .color(0x6d5bc9)
                .build()

        CrudePolyethylenimine = new Material.Builder(15673, SuSyUtility.susyId('crude_polyethylenimine'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 5, Nitrogen)
                .color(0x4b39a8)
                .build()

        CrudePolyethylenimine.setFormula("(?)(C2H5N)n", true)

        Polyvinylpyrrolidone = new Material.Builder(15674, SuSyUtility.susyId('polyvinylpyrrolidone'))
                .dust()
                .components(Carbon * 6, Hydrogen * 9, Nitrogen, Oxygen)
                .color(0x313985)
                .build()

        // FREE ID: 15675

        AllylAlcohol = new Material.Builder(15676, SuSyUtility.susyId('allyl_alcohol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6, Oxygen)
                .color(0xb8de8e)
                .build()

        BenzoylChloride = new Material.Builder(15677, SuSyUtility.susyId('benzoyl_chloride'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 5, Oxygen, Chlorine)
                .color(0x080f00)
                .build()

        ParaCresol = new Material.Builder(15678, SuSyUtility.susyId('para_cresol'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 8, Oxygen)
                .color(0x6b5f48)
                .build()

        TwoPyrrolidone = new Material.Builder(15679, SuSyUtility.susyId('two_pyrrolidone'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 7, Nitrogen, Oxygen)
                .color(0x1826c4)
                .build()

        Polyethylenimine = new Material.Builder(15680, SuSyUtility.susyId('polyethylenimine'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 5, Nitrogen)
                .color(0x3923a8)
                .build()

        Polyethylenimine.setFormula("(C2H5N)n", true)

        LacticAcid = new Material.Builder(15681, SuSyUtility.susyId('lactic_acid'))
                .dust()
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 3)
                .color(0x75567a)
                .build()

        TriflicAcid = new Material.Builder(15682, SuSyUtility.susyId("triflic_acid"))
                .liquid(new FluidBuilder().acidic())
                .components(Carbon * 1, Fluorine * 3, Sulfur * 1, Oxygen * 3, Hydrogen * 1)
                .colorAverage()
                .build()

        TriflicAcid.setFormula("CF3SO3H", true)

        TrifluoromethanesulfonylFluoride = new Material.Builder(15683, SuSyUtility.susyId('trifluoromethanesulfonyl_fluoride'))
                .liquid()
                .components(Carbon * 1, Fluorine * 4, Sulfur * 1, Oxygen * 2)
                .colorAverage()
                .build()

        PhenolicNovolacsResin = new Material.Builder(15684, SuSyUtility.susyId('phenolic_novolacs_resin'))
                .liquid()
                .color(0x85704a)
                .build()

        NVinylpyrrolidone = new Material.Builder(15685, SuSyUtility.susyId('n_vinylpyrrolidone'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 9, Nitrogen, Oxygen)
                .color(0x454fad)
                .build()

        SodiumTriflate = new Material.Builder(15686, SuSyUtility.susyId('sodium_triflate'))
                .dust()
                .components(TriflicAcid, SodiumHydroxide)
                .colorAverage()
                .build()

        SodiumTriflate.setFormula("CF3SO3Na", true)

        TetrapropylammoniumTriflate = new Material.Builder(15687, SuSyUtility.susyId('tetrapropylammonium_triflate'))
                .dust()
                .components(Carbon * 13, Hydrogen * 28, Nitrogen, Sulfur, Oxygen * 3)
                .colorAverage()
                .build()

        TetrapropylammoniumTriflate.setFormula("(C12H28N)(CF3SO3)", true)

        TetrakisDimethylamidoHafnium = new Material.Builder(15688, SuSyUtility.susyId('tetrakis_dimethylamido_hafnium'))
                .liquid(new FluidBuilder().temperature(302))
                .components(Hafnium, Nitrogen * 4, Carbon * 8, Hydrogen * 24)
                .color(0xd4c87a)
                .build()

        TetrakisDimethylamidoHafnium.setFormula('Hf(N(CH3)2)4', true)

        Tetrafluoroethane = new Material.Builder(15689, SuSyUtility.susyId('tetrafluoroethane'))
                .gas()
                .components(Carbon * 2, Hydrogen * 2, Fluorine * 4)
                .colorAverage()
                .build()

        // Surfactants and ArF photoresist chemistry

        MethacryloylChloride = new Material.Builder(15690, SuSyUtility.susyId('methacryloyl_chloride'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 5, Chlorine, Oxygen)
                .color(0x55ad8a)
                .build()

        MethacryloylChloride.setFormula('CH2C(CH3)COCl', true)

        Hexafluoroacetone = new Material.Builder(15691, SuSyUtility.susyId('hexafluoroacetone'))
                .gas()
                .components(Carbon * 3, Fluorine * 6, Oxygen)
                .color(0x584f82)
                .build()

        Hexafluoroacetone.setFormula('(CF3)2CO', true)

        Hexafluoroisopropanol = new Material.Builder(15692, SuSyUtility.susyId('hexafluoroisopropanol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 2, Fluorine * 6, Oxygen)
                .color(0x6b50a6)
                .build()

        Hexafluoroisopropanol.setFormula('(CF3)2CHOH', true)

        HexafluoroisopropylMethacrylate = new Material.Builder(15693, SuSyUtility.susyId('hexafluoroisopropyl_methacrylate'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 6, Fluorine * 6, Oxygen * 2)
                .color(0x6374bf)
                .build()

        HexafluoroisopropylMethacrylate.setFormula('CH2C(CH3)CO2CH(CF3)2', true)

        Trifluoroethanol = new Material.Builder(15694, SuSyUtility.susyId('trifluoroethanol'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 3, Fluorine * 3, Oxygen)
                .color(0xcfe6da)
                .build()

        Trifluoroethanol.setFormula('CF3CH2OH', true)

        TrifluoroethylMethacrylate = new Material.Builder(15695, SuSyUtility.susyId('trifluoroethyl_methacrylate'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 7, Fluorine * 3, Oxygen * 2)
                .color(0x9ec9b1)
                .build()

        TrifluoroethylMethacrylate.setFormula('CH2C(CH3)CO2CH2CF3', true)

        FluorinatedMethacrylateCopolymer = new Material.Builder(15696, SuSyUtility.susyId('fluorinated_methacrylate_copolymer'))
                .dust()
                .components(HexafluoroisopropylMethacrylate, TrifluoroethylMethacrylate)
                .color(0x44735c)
                .build()

        FluorinatedMethacrylateCopolymer.setFormula('[(C7H6F6O2)(C6H7F3O2)]n', true)

        BenzylMethacrylate = new Material.Builder(15697, SuSyUtility.susyId('benzyl_methacrylate'))
                .liquid()
                .components(Carbon * 11, Hydrogen * 12, Oxygen * 2)
                .color(0x859668)
                .build()

        BenzylMethacrylate.setFormula('C6H5CH2O2CC(CH3)CH2', true)

        HydroxypropylMethacrylate = new Material.Builder(15698, SuSyUtility.susyId('hydroxypropyl_methacrylate'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 12, Oxygen * 3)
                .color(0x909654)
                .build()

        HydroxypropylMethacrylate.setFormula('CH2C(CH3)CO2CH2CH(OH)CH3', true)

        AbsorbingMethacrylateCopolymer = new Material.Builder(15699, SuSyUtility.susyId('absorbing_methacrylate_copolymer'))
                .dust()
                .components(BenzylMethacrylate * 3, HydroxypropylMethacrylate)
                .color(0x667046)
                .build()

        AbsorbingMethacrylateCopolymer.setFormula('[(C11H12O2)3(C7H12O3)]n', true)

        BenzylAlcohol = new Material.Builder(15700, SuSyUtility.susyId('benzyl_alcohol'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 8, Oxygen)
                .color(0xad6a45)
                .build()

        BenzylAlcohol.setFormula('C6H5CH2OH', true)

        Glycidol = new Material.Builder(15701, SuSyUtility.susyId('glycidol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6, Oxygen * 2)
                .color(0xacd65e)
                .build()

        Glycidol.setFormula('C3H6O2', true)

        Fluoroform = new Material.Builder(15702, SuSyUtility.susyId('fluoroform'))
                .gas()
                .components(Carbon, Hydrogen, Fluorine * 3)
                .color(0x9ed1c4)
                .build()

        Pentafluoroiodoethane = new Material.Builder(15703, SuSyUtility.susyId('pentafluoroiodoethane'))
                .liquid()
                .components(Carbon * 2, Fluorine * 5, Iodine)
                .color(0x561cc9)
                .build()

        Pentafluoroiodoethane.setFormula('C2F5I', true)

        NonafluorobutylIodide = new Material.Builder(15704, SuSyUtility.susyId('nonafluorobutyl_iodide'))
                .liquid()
                .components(Carbon * 4, Fluorine * 9, Iodine)
                .color(0x5121a3)
                .build()

        NonafluorobutylIodide.setFormula('C4F9I', true)

        Methoxyperfluorobutane = new Material.Builder(15705, SuSyUtility.susyId('methoxyperfluorobutane'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 3, Fluorine * 9, Oxygen)
                .color(0x825991)
                .build()

        Methoxyperfluorobutane.setFormula('C4F9OCH3', true)

        NMethylethanolamine = new Material.Builder(15706, SuSyUtility.susyId('n_methylethanolamine'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 9, Nitrogen, Oxygen)
                .color(0x6180ad)
                .build()

        NMethylethanolamine.setFormula('CH3NHCH2CH2OH', true)

        NHydroxyethylNMethylPerfluorobutanesulfonamide = new Material.Builder(15707, SuSyUtility.susyId('n_hydroxyethyl_n_methyl_perfluorobutanesulfonamide'))
                .dust()
                .components(Carbon * 7, Hydrogen * 8, Fluorine * 9, Nitrogen, Oxygen * 3, Sulfur)
                .color(0xb5c4d6)
                .build()

        NHydroxyethylNMethylPerfluorobutanesulfonamide.setFormula('C4F9SO2N(CH3)CH2CH2OH', true)

        NAcryloxyethylNMethylPerfluorobutanesulfonamide = new Material.Builder(15708, SuSyUtility.susyId('n_acryloxyethyl_n_methyl_perfluorobutanesulfonamide'))
                .dust()
                .components(Carbon * 9, Hydrogen * 11, Fluorine * 9, Nitrogen, Oxygen * 4, Sulfur)
                .color(0x8ab5c4)
                .build()

        NAcryloxyethylNMethylPerfluorobutanesulfonamide.setFormula('C4F9SO2N(CH3)CH2CH2OCOCHCH2', true)

        AcryloylChloride = new Material.Builder(15709, SuSyUtility.susyId('acryloyl_chloride'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 3, Chlorine, Oxygen)
                .color(0xb5a87a)
                .build()

        AcryloylChloride.setFormula('CH2CHCOCl', true)

        PolyethyleneGlycolDiacrylate = new Material.Builder(15710, SuSyUtility.susyId('polyethylene_glycol_diacrylate'))
                .liquid()
                .components(PolyethyleneGlycol * 5, AcrylicAcid * 2)
                .colorAverage()
                .build()

        PolyethyleneGlycolDiacrylate.setFormula('(CH2CHCO)O(C2H4O)nCO(CHCH2)', true)

        Thioglycerol = new Material.Builder(15711, SuSyUtility.susyId('thioglycerol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 8, Oxygen * 2, Sulfur)
                .color(0xc8d984)
                .build()

        Thioglycerol.setFormula('HSCH2CH(OH)CH2OH', true)

        NonionicFluorosurfactant = new Material.Builder(15712, SuSyUtility.susyId('nonionic_fluorosurfactant'))
                .liquid()
                .components(NAcryloxyethylNMethylPerfluorobutanesulfonamide * 10, PolyethyleneGlycolDiacrylate, Thioglycerol * 3)
                .color(0x00bdff)
                .build()

        Methylbutynol = new Material.Builder(8787, SuSyUtility.susyId('methylbutynol'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 8, Oxygen)
                .colorAverage()
                .build()

        Methylbutenol = new Material.Builder(8788, SuSyUtility.susyId('methylbutenol'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 10, Oxygen)
                .colorAverage()
                .build()

        EDLCElectrodeSlurry = new Material.Builder(15715, SuSyUtility.susyId('edlc_electrode_slurry'))
                .liquid()
                .components(ActivatedCarbon * 4, PolyvinylideneFluoride, Carbon, IsopropylAlcohol * 4)
                .color(0x2b2b2b)
                .build()

        AlphaPinene = new Material.Builder(15716, SuSyUtility.susyId('alpha_pinene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 16)
                .color(0xad6615)
                .build()

        AlphaTerpinene = new Material.Builder(15717, SuSyUtility.susyId('alpha_terpinene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 16)
                .color(0xd4cd85)
                .build()

        Limonene = new Material.Builder(15718, SuSyUtility.susyId('limonene'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 16)
                .color(0x87d463)
                .build()

        DiethylammoniumChloride = new Material.Builder(15719, SuSyUtility.susyId('diethylammonium_chloride'))
                .dust()
                .components(Carbon * 4, Hydrogen * 12, Nitrogen, Chlorine)
                .color(0x0d5c5a)
                .build()

        DiethylammoniumChloride.setFormula('(C2H5)2NH2Cl', true)

        TerpineneMixture = new Material.Builder(15720, SuSyUtility.susyId('terpinene_mixture'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 16)
                .color(0xbab150)
                .build()

        Octafluorocyclobutane = new Material.Builder(15722, SuSyUtility.susyId('octafluorocyclobutane'))
                .gas()
                .components(Carbon * 4, Fluorine * 8)
                .color(0x3e6573)
                .build()

        TwoNaphthol = new Material.Builder(15723, SuSyUtility.susyId('two_naphthol'))
                .dust()
                .components(Carbon * 10, Hydrogen * 8, Oxygen)
                .color(0xb07f72)
                .build()

        SodiumNaphthaleneTwoSulfonate = new Material.Builder(15724, SuSyUtility.susyId('sodium_naphthalene_two_sulfonate'))
                .dust()
                .components(Carbon * 10, Hydrogen * 7, Sodium, Sulfur, Oxygen * 3)
                .color(0xb09a72)
                .build()

        NaphtholModifiedPhenolicNovolacsOligomer = new Material.Builder(15725, SuSyUtility.susyId('naphthol_modified_phenolic_novolacs_oligomer'))
                .liquid()
                .color(0x8a5a2b)
                .build()

        PyridiniumTosylate = new Material.Builder(15726, SuSyUtility.susyId('pyridinium_tosylate'))
                .dust()
                .components(Carbon * 12, Hydrogen * 13, Nitrogen, Oxygen * 3, Sulfur)
                .color(0x84a862)
                .build()

        PyridiniumTosylate.setFormula('(C5H5NH)(C7H7SO3)', true)

        Bromobenzene = new Material.Builder(8213, SuSyUtility.susyId('bromobenzene'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 5, Bromine)
                .colorAverage()
                .build()

        Triethylaluminium = new Material.Builder(8215, SuSyUtility.susyId('triethylaluminium'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 30, Aluminium * 2)
                .colorAverage()
                .build()

        Triethylaluminium.setFormula("Al2(C2H5)6", true)
                
        CarbonTetrabromide = new Material.Builder(8217, SuSyUtility.susyId('carbon_tetrabromide'))
                .dust().liquid(new FluidBuilder().temperature(368))
                .components(Carbon, Bromine * 4)
                .colorAverage()
                .build()

        Bromomethane = new Material.Builder(8218, SuSyUtility.susyId('bromomethane'))
                .gas()
                .components(Carbon, Hydrogen * 3, Bromine)
                .colorAverage()
                .build()

        Hexachloroethane = new Material.Builder(15731, SuSyUtility.susyId('hexachloroethane'))
                .dust()
                .components(Carbon * 2, Chlorine * 6)
                .color(0x15381f)
                .build()

        Tetrachloroethylene = new Material.Builder(15732, SuSyUtility.susyId('tetrachloroethylene'))
                .liquid()
                .components(Carbon * 2, Chlorine * 4)
                .color(0x6fad79)
                .build()

        Trichlorotrifluoroethane = new Material.Builder(15733, SuSyUtility.susyId('trichlorotrifluoroethane'))
                .liquid()
                .components(Carbon * 2, Chlorine * 3, Fluorine * 3)
                .color(0x6fada1)
                .build()

        Chlorotrifluoroethylene = new Material.Builder(15734, SuSyUtility.susyId('chlorotrifluoroethylene'))
                .gas()
                .components(Carbon * 2, Chlorine, Fluorine * 3)
                .color(0x6bd1bd)
                .build()

        Dichlorotrifluoroiodoethane = new Material.Builder(15735, SuSyUtility.susyId('dichlorotrifluoroiodoethane'))
                .liquid()
                .components(Carbon * 2, Iodine, Chlorine * 2, Fluorine * 3)
                .color(0x6d6bd1)
                .build()

        Tetrachlorohexafluorobutane = new Material.Builder(15736, SuSyUtility.susyId('tetrachlorohexafluorobutane'))
                .liquid()
                .components(Carbon * 4, Chlorine * 4, Fluorine * 6)
                .color(0x42d4c5)
                .build()

        Hexafluorobutadiene = new Material.Builder(15737, SuSyUtility.susyId('hexafluorobutadiene'))
                .gas()
                .components(Carbon * 4, Fluorine * 6)
                .color(0x10a0b0)
                .build()

        Hexafluorobutyne = new Material.Builder(15738, SuSyUtility.susyId('hexafluorobutyne'))
                .gas()
                .components(Carbon * 4, Fluorine * 6)
                .color(0x067c8a)
                .build()

        TriethylBorate = new Material.Builder(15739, SuSyUtility.susyId('triethyl_borate'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 15, Boron, Oxygen * 3)
                .color(0xb5f571)
                .build()

        ExpandedPolytetrafluoroethylene.setProperty(SuSyPropertyKey.FIBER, new FiberProperty(false, true, false))
        ExpandedPolytetrafluoroethylene.setFormula("[C2F4]n", true)
        
        Fluoromethane = new Material.Builder(15741, SuSyUtility.susyId('fluoromethane'))
                .gas()
                .components(Carbon, Hydrogen * 3, Fluorine)
                .color(0x9bd4d4)
                .build()

        CalciumOxalate = new Material.Builder(15742, SuSyUtility.susyId('calcium_oxalate'))
                .dust()
                .components(Calcium, Carbon * 2, Oxygen * 4)
                .color(0xE8E4E0)
                .build()

        Propylene = new Material.Builder(15743, SuSyUtility.susyId('propylene'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 6)
                .colorAverage()
                .build()
        
        Polyhydroxystyrene = new Material.Builder(15744, SuSyUtility.susyId('polyhydroxystyrene'))
                .dust()
                .components(Styrene, Oxygen)
                .color(0xacc2a3)
                .build()

        Polyhydroxystyrene.setFormula('[C8H7OH]n', true)

        Benzaldehyde = new Material.Builder(15745, SuSyUtility.susyId('benzaldehyde'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 6, Oxygen)
                .color(0x9c7b4f)
                .build()

        PotassiumTertButoxide = new Material.Builder(15746, SuSyUtility.susyId('potassium_tert_butoxide'))
                .dust()
                .components(Potassium, Carbon * 4, Hydrogen * 9, Oxygen)
                .colorAverage()
                .build()

        DiTertButylDicarbonate = new Material.Builder(15747, SuSyUtility.susyId('di_tert_butyl_dicarbonate'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 18, Oxygen * 5)
                .colorAverage()
                .build()

        Octamethylcyclotetrasiloxane = new Material.Builder(15748, SuSyUtility.susyId('octamethylcyclotetrasiloxane'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 24, Oxygen * 4, Silicon * 4)
                .color(0x484f42)
                .build()

        ProtectedPolyhydroxystyrene = new Material.Builder(15749, SuSyUtility.susyId('protected_polyhydroxystyrene'))
                .dust()
                .components(Polyhydroxystyrene, DiTertButylDicarbonate)
                .colorAverage()
                .build()

        Diethoxymethylsilane = new Material.Builder(15750, SuSyUtility.susyId('diethoxymethylsilane'))
                .liquid()
                .components(Carbon * 5, Hydrogen * 14, Oxygen * 2, Silicon)
                .color(0x69f564)
                .build()

        ParaEthylbenzenesulfonicAcid = new Material.Builder(15751, SuSyUtility.susyId('para_ethylbenzenesulfonic_acid'))
                .dust()
                .components(Ethylbenzene, SulfuricAcid)
                .colorAverage()
                .build()

        ParaEthylbenzenesulfonicAcid.setFormula('C8H10O3S', true)

        DimethylOneThreeDioxane = new Material.Builder(8786, SuSyUtility.susyId('dimethyl_one_three_dioxane'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 12, Oxygen * 2)
                .colorAverage()
                .build()

        ParaEthylphenol = new Material.Builder(15752, SuSyUtility.susyId('para_ethylphenol'))
                .dust()
                .components(Carbon * 8, Hydrogen * 10, Oxygen)
                .color(0x8f6f3f)
                .build()

        ParaEthylphenol.setFormula('C8H9OH', true)

        ParaVinylphenol = new Material.Builder(15753, SuSyUtility.susyId('para_vinylphenol'))
                .dust()
                .components(Carbon * 8, Hydrogen * 8, Oxygen)
                .color(0x91a15c)
                .build()

        MichlersKetone = new Material.Builder(15754, SuSyUtility.susyId('michlers_ketone'))
                .dust()
                .components(Carbon * 19, Hydrogen * 20, Nitrogen * 2, Oxygen)
                .color(0x8a8feb)
                .build()

        MichlersKetone.setFormula('[(CH3)2NC6H4]2CO', true)


        Dimethylaniline = new Material.Builder(15755, SuSyUtility.susyId('dimethylaniline'))
                .liquid()
                .components(Carbon * 8, Hydrogen * 11, Nitrogen)
                .color(0x73b369)
                .build()

        PropyleneGlycol = new Material.Builder(15756, SuSyUtility.susyId('propylene_glycol'))
                .liquid()
                .components(Carbon * 3, Hydrogen * 8, Oxygen * 2)
                .color(0x71b091)
                .build()

        PropyleneGlycolMethylEther = new Material.Builder(15757, SuSyUtility.susyId('propylene_glycol_methyl_ether'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Oxygen * 2)
                .color(0x71b0a1)
                .build()

        PropyleneGlycolMethylEtherAcetate = new Material.Builder(15758, SuSyUtility.susyId('propylene_glycol_methyl_ether_acetate'))
                .liquid()
                .components(Carbon * 6, Hydrogen * 12, Oxygen * 3)
                .color(0x567a6e)
                .build()
        
        Dihydrooxaphosphaphenanthreneoxide = new Material.Builder(15759, SuSyUtility.susyId('dihydrooxaphosphaphenanthreneoxide'))
                .dust()
                .components(Carbon * 12, Hydrogen * 9, Oxygen * 2, Phosphorus)
                .colorAverage()
                .build()
        
        TwoPhenylphenol = new Material.Builder(15760, SuSyUtility.susyId('two_phenylphenol'))
                .dust()
                .components(Carbon * 12, Hydrogen * 10, Oxygen)
                .color(0x6d0840)
                .build()

        TwoPhenylphenol.setFormula('C6H5-C6H4OH', false)

        TwoCyclohexenylCyclohexanone = new Material.Builder(15761, SuSyUtility.susyId('two_cyclohexenylcyclohexanone'))
                .liquid()
                .components(Carbon * 12, Hydrogen * 18, Oxygen)
                .color(0x937993)
                .build()

        TwoCyclohexenylcyclohexanoneSolution = new Material.Builder(15762, SuSyUtility.susyId('two_cyclohexenylcyclohexanone_solution'))
                .liquid()
                .components(TwoCyclohexenylCyclohexanone, Water * 2)
                .color(0x776077)
                .build()

        BenzalChloride = new Material.Builder(15763, SuSyUtility.susyId('benzal_chloride'))
                .liquid()
                .components(Carbon * 7, Hydrogen * 6, Chlorine * 2)
                .color(0xdb7b21)
                .build()
        
        SodiumMethylcyclopentadienide = new Material.Builder(15764, SuSyUtility.susyId('sodium_methylcyclopentadienide'))
                .components(Sodium * 1, Carbon * 6, Hydrogen * 7)
                .color(0xD6FF8C)
                .build()

        SodiumMethylcyclopentadienide.setFormula('Na(MeCp)', true)

        BismethylcyclopentadienylBeryllium = new Material.Builder(15765, SuSyUtility.susyId('bismethylcyclopentadienyl_beryllium'))
                .dust().gas(new FluidBuilder().temperature(506))
                .components(Beryllium * 1, Carbon * 12, Hydrogen * 14)
                .color(0xB9FF9E)
                .build()

        BismethylcyclopentadienylBeryllium.setFormula('Be(MeCp)2', true)

        AbieticAcid = new Material.Builder(15767, SuSyUtility.susyId('abietic_acid'))
            .dust()
            .components(Carbon * 20, Hydrogen * 30, Oxygen * 2)
            .color(0x874F3B)
            .iconSet(WOOD)
            .build()

        DisproportionatedAbieticAcid = new Material.Builder(15768, SuSyUtility.susyId('disproportionated_abietic_acid'))
            .dust()
            .components(Carbon * 20, Hydrogen * 30, Oxygen * 2)
            .color(0x843B22)
            .iconSet(WOOD)
            .build()

        AbieticAcidEmulsifier = new Material.Builder(15769, SuSyUtility.susyId('abietic_acid_emulsifier'))
            .liquid()
            .components(Carbon * 20, Hydrogen * 29, Oxygen * 2, Sodium * 1, Water * 1)
            .color(0x843B22)
            .build()

        AbieticAcidEmulsifier.setFormula('(C20H29O2Na)(H2O)', true)

        DodecylamineAcetate = new Material.Builder(15770, SuSyUtility.susyId('dodecylamine_acetate'))
            .dust()
            .components(Carbon * 14, Hydrogen * 31, Nitrogen * 1, Oxygen * 2)
            .color(0xf0ecd8)
            .build()

        DodecylamineAcetate.setFormula('(C12H25NH3)(CH3COO)', true)

        Lauronitrile = new Material.Builder(15771, SuSyUtility.susyId('lauronitrile'))
            .liquid()
            .components(Carbon * 12, Hydrogen * 23, Nitrogen * 1)
            .color(0xd8d4a0)
            .build()

        Lauronitrile.setFormula('CH3(CH2)10CN', true)

        Dodecylamine = new Material.Builder(15772, SuSyUtility.susyId('dodecylamine'))
            .liquid(new FluidBuilder().basic())
            .components(Carbon * 12, Hydrogen * 27, Nitrogen * 1)
            .color(0xe6e2c8)
            .build()

        Dodecylamine.setFormula('CH3(CH2)11NH2', true)

        EthylCellulose = new Material.Builder(15773, SuSyUtility.susyId('ethyl_cellulose'))
                .dust()
                .components(Carbon * 12, Hydrogen * 22, Oxygen * 5)
                .color(0xede7c0)
                .build()
                
        EthylCellulose.setFormula('[C6H7O2(OC2H6)3]n', true)

        EthyleneBisStearamide = new Material.Builder(15774, SuSyUtility.susyId('ethylene_bis_stearamide'))
                .dust()
                .components(Carbon * 38, Hydrogen * 76, Nitrogen * 2, Oxygen * 2)
                .color(0xcdb2d4)
                .build()

        TerpinHydrate = new Material.Builder(15775, SuSyUtility.susyId('terpin_hydrate'))
                .dust()
                .components(Carbon * 10, Hydrogen * 20, Oxygen * 2, Water)
                .color(0x9b83cc)
                .build()

        TerpinHydrate.setFormula('(C10H18O2)(H2O)', true)

        Terpineol = new Material.Builder(15776, SuSyUtility.susyId('terpineol'))
                .liquid()
                .components(Carbon * 10, Hydrogen * 18, Oxygen)
                .color(0x7f6aa1)
                .build()

        Diethylzinc = new Material.Builder(15777, SuSyUtility.susyId('diethylzinc'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Zinc)
                .color(0xa5a6d9)
                .build()
                
        Diethyltelluride = new Material.Builder(15778, SuSyUtility.susyId('diethyltelluride'))
                .liquid()
                .components(Carbon * 4, Hydrogen * 10, Tellurium)
                .color(0xa9b36d)
                .build()

        Bromoethane = new Material.Builder(15779, SuSyUtility.susyId('bromoethane'))
                .liquid()
                .components(Carbon * 2, Hydrogen * 5, Bromine)
                .color(0xc9a27a)
                .build()

        Bromoethane.setFormula('C2H5Br', true)

        TetrakisDimethylamidoZirconium = new Material.Builder(15780, SuSyUtility.susyId('tetrakis_dimethylamido_zirconium'))
                .liquid(new FluidBuilder().temperature(333))
                .components(Zirconium, Nitrogen * 4, Carbon * 8, Hydrogen * 24)
                .color(0xc9d47a)
                .build()

        TetrakisDimethylamidoZirconium.setFormula('Zr(N(CH3)2)4', true)

        BisDiethylaminoSilane = new Material.Builder(15781, SuSyUtility.susyId('bis_diethylamino_silane'))
                .liquid()
                .components(Silicon, Nitrogen * 2, Carbon * 8, Hydrogen * 22)
                .color(0xd9b98c)
                .build()

        BisDiethylaminoSilane.setFormula('SiH2(N(C2H5)2)2', true)

    }
}
