package ia0;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;
import s5.f;
import x60.r;

/* JADX INFO: compiled from: GsesIndicatorInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\n\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"%\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000f8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lia0/a;", "", "c", "(Lia0/a;Lz3/q;I)Ljava/lang/String;", "", "indicatorName", "d", "(Ljava/util/List;Ljava/lang/String;)Lia0/a;", "", "b", "(Lia0/a;)Ljava/lang/Integer;", "a", "Ljava/util/List;", "()Ljava/util/List;", "gsesIndicators", "", "Ljava/util/Map;", "getGsesTooltipKeyResourceMapping", "()Ljava/util/Map;", "gsesTooltipKeyResourceMapping", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<GsesIndicatorInfo> f37216a = u.q(new GsesIndicatorInfo("gsesCradleToGate", "Info", "Scope"), new GsesIndicatorInfo("gsesCircularFootprint", null, "Circular Footprint"), new GsesIndicatorInfo("gsesPlasticFreePack", "Package 2", "Plastic-Free Packaging"), new GsesIndicatorInfo("gsesPackagingFreeProduct", "Recycling", "Packaging Free Product"), new GsesIndicatorInfo("gsesHighRecyclContentPack", "Recycling", "High Recycled Content in Packaging"), new GsesIndicatorInfo("gsesRecycledContentUsedPack", "Recycling", "Recycled Content Used (Packaging)"), new GsesIndicatorInfo("gsesRecycledContentUsedProd", "Recycling", "Recycled Content Used (Product)"), new GsesIndicatorInfo("gsesProductDesignedForReuse", "Home Improvement And Tools", "Single use replacement"), new GsesIndicatorInfo("gsesRecyclContentAfterUsePack", "Published With Changes", "Recyclable Content After Use (Packaging)"), new GsesIndicatorInfo("gsesRecyclContentAfterUseProd", "Published With Changes", "Recyclable Content After Use (Product)"), new GsesIndicatorInfo("gsesReusableRefillablePack", "Package", "Reusable/Refillable Packaging"), new GsesIndicatorInfo("gsesKIDVrecyclecheckScore", "Autorenew", "KIDV Recyclecheck Score"), new GsesIndicatorInfo("gsesBiobasedContentUsedPack", "Potted Plant", "Biobased Content Used (Packaging)"), new GsesIndicatorInfo("gsesBiobasedContentUsedProd", "Potted Plant", "Biobased Content Used (Product)"), new GsesIndicatorInfo("gsesMicroplasticFreeProd", "Biotech", "Microplastic Free Product"), new GsesIndicatorInfo("gsesComposContentAfterUsePack", "Compost", "Compostable Content After Use (Packaging)"), new GsesIndicatorInfo("gsesComposContentAfterUseProd", "Compost", "Compostable Content After Use (Product)"), new GsesIndicatorInfo("gsesEasilySeparableProd", "Library Add Check", "Easily Separable (Product)"), new GsesIndicatorInfo("gsesUnsoldProdManagement", "Enterprise Off", "Unsold Product Management"), new GsesIndicatorInfo("gsesFLWProtocolReport", "No Food", "FLW Protocol Report"), new GsesIndicatorInfo("gsesExtendedWarranty", "More Time", "Warranty period"), new GsesIndicatorInfo("gsesEnvironmentalFootprint", null, "Environmental Footprint"), new GsesIndicatorInfo("gsesClimateChangePotProdPack", "Co2", "Climate Change Potential (Product and Packaging)"), new GsesIndicatorInfo("gsesClimateChangePotProd", "Co2", "Climate Change Potential (Product)"), new GsesIndicatorInfo("gsesClimateChangePotPack", "Co2", "Climate Change Potential (Packaging)"), new GsesIndicatorInfo("gsesClimateChangePotKg", "Co2", null), new GsesIndicatorInfo("gsesWaterUseProdPack", "Water Drop", "Water use (Product and Packaging)"), new GsesIndicatorInfo("gsesWaterUseProd", "Water Drop", "Water use (Product)"), new GsesIndicatorInfo("gsesWaterUsePack", "Water Drop", "Water use (Packaging)"), new GsesIndicatorInfo("gsesWaterUseKg", "Water Drop", null), new GsesIndicatorInfo("gsesPrimaryEnergyNRTotProdPack", "Electric Bolt", "Primary Energy, Non-Renewable, Total (Product and Packaging)"), new GsesIndicatorInfo("gsesPrimaryEnergyNRTotProd", "Electric Bolt", "Primary Energy, Non-Renewable, Total (Product)"), new GsesIndicatorInfo("gsesPrimaryEnergyNRTotPack", "Electric Bolt", "Primary Energy, Non-Renewable, Total (Packaging)"), new GsesIndicatorInfo("gsesPrimaryEnergyNRTotKg", "Electric Bolt", null), new GsesIndicatorInfo("gsesAcidifPotentProdPack", "Airwave", "Acidification Potential (Product and Packaging)"), new GsesIndicatorInfo("gsesAcidifPotentProd", "Airwave", "Acidification Potential (Product)"), new GsesIndicatorInfo("gsesAcidifPotentPack", "Airwave", "Acidification Potential (Packaging)"), new GsesIndicatorInfo("gsesAcidifPotentKg", "Airwave", null), new GsesIndicatorInfo("gsesHealthFootprint", null, "Health Footprint"), new GsesIndicatorInfo("gsesCertifiedOrganic", "Eco", "Certified Organic"), new GsesIndicatorInfo("gsesBPAAndPFASFreePack", "Science Off", "PFAS/BPA free packaging"), new GsesIndicatorInfo("gsesREACHCompliance", "Lab Profile", "REACH Compliance"), new GsesIndicatorInfo("gsesAddProdHealthSafetyDecl", "Shield With Heart", "Additional Product Health Safety Declarations"), new GsesIndicatorInfo("gsesEcotoxFreshwaterProdPack", "Total Dissolved Solids", "Ecotoxicity, freshwater (Product and Packaging)"), new GsesIndicatorInfo("gsesEcotoxFreshwaterProd", "Total Dissolved Solids", "Ecotoxicity, freshwater (Product)"), new GsesIndicatorInfo("gsesEcotoxFreshwaterPack", "Total Dissolved Solids", "Ecotoxicity, freshwater (Packaging)"), new GsesIndicatorInfo("gsesEcotoxFreshwaterKg", "Total Dissolved Solids", null), new GsesIndicatorInfo("gsesHumanToxCancerProdPack", "Medical Services", "Human toxicity, cancer (Product and Packaging)"), new GsesIndicatorInfo("gsesHumanToxCancerProd", "Medical Services", "Human toxicity, cancer (Product)"), new GsesIndicatorInfo("gsesHumanToxCancerPack", "Medical Services", "Human toxicity, cancer (Packaging)"), new GsesIndicatorInfo("gsesHumanToxCancerKg", "Medical Services", null), new GsesIndicatorInfo("gsesHumanToxNonCancerProdPack", "Health And Safety", "Human toxicity, non-cancer (Product and Packaging)"), new GsesIndicatorInfo("gsesHumanToxNonCancerProd", "Health And Safety", "Human toxicity, non-cancer (Product)"), new GsesIndicatorInfo("gsesHumanToxNonCancerPack", "Health And Safety", "Human toxicity, non-cancer (Packaging)"), new GsesIndicatorInfo("gsesHumanToxNonCancerKg", "Health And Safety", null));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, Integer> f37217b = r0.l(z.a("Scope", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_scope)), z.a("Circular Footprint", null), z.a("Environmental Footprint", null), z.a("Health Footprint", null), z.a("Plastic-Free Packaging", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_plastic_free_packaging)), z.a("Biobased Content Used (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_biobased_content_used_packaging)), z.a("Biobased Content Used (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_biobased_content_used_product)), z.a("Compostable Content After Use (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_compostable_content_after_use_packaging)), z.a("Compostable Content After Use (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_compostable_content_after_use_product)), z.a("Detachability Index", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_detachability_index)), z.a("Easily Separable (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_easily_separable_product)), z.a("FLW Protocol Report", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_flw_protocol_report)), z.a("High Recycled Content in Packaging", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_high_recycled_content_in_packaging)), z.a("Lifespan", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_lifespan)), z.a("Microplastic Free Product", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_microplastic_free_product)), z.a("Potential recyclability (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_potential_recyclability_packaging)), z.a("Potential recyclability (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_potential_recyclability_product)), z.a("Single use replacement", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_single_use_replacement)), z.a("Recyclable Content After Use (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_recyclable_content_after_use_packaging)), z.a("Recyclable Content After Use (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_recyclable_content_after_use_product)), z.a("Recycled Content Used (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_recycled_content_used_packaging)), z.a("Recycled Content Used (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_recycled_content_used_product)), z.a("Reusable/Refillable Packaging", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_reusable_refillable_packaging)), z.a("Unsold Product Management", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_unsold_product_management)), z.a("Warranty period", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_warranty_period)), z.a("Acidification Potential (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_acidification_potential_product_and_packaging)), z.a("Acidification Potential (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_acidification_potential_product)), z.a("Acidification Potential (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_acidification_potential_packaging)), z.a("Climate Change Potential (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_climate_change_potential_packaging)), z.a("Climate Change Potential (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_climate_change_potential_product_and_packaging)), z.a("Climate Change Potential (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_climate_change_potential_product)), z.a("Ecotoxicity, freshwater (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_ecotoxicity_freshwater_product_and_packaging)), z.a("Ecotoxicity, freshwater (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_ecotoxicity_freshwater_product)), z.a("Ecotoxicity, freshwater (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_ecotoxicity_freshwater_packaging)), z.a("Human toxicity, cancer (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_human_toxicity_cancer_product_and_packaging)), z.a("Human toxicity, cancer (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_human_toxicity_cancer_product)), z.a("Human toxicity, cancer (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_human_toxicity_cancer_packaging)), z.a("Human toxicity, non-cancer (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_human_toxicity_non_cancer_product_and_packaging)), z.a("Human toxicity, non-cancer (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_human_toxicity_non_cancer_product)), z.a("Human toxicity, non-cancer (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_human_toxicity_non_cancer_packaging)), z.a("Primary Energy, Non-Renewable, Total (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_primary_energy_non_renewable_total_product_and_packaging)), z.a("Primary Energy, Non-Renewable, Total (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_primary_energy_non_renewable_total_product)), z.a("Primary Energy, Non-Renewable, Total (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_primary_energy_non_renewable_total_packaging)), z.a("Water use (Product and Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_water_use_product_and_packaging)), z.a("Water use (Product)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_water_use_product)), z.a("Water use (Packaging)", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_water_use_packaging)), z.a("Additional Product Health Safety Declarations", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_additional_product_health_safety_declarations)), z.a("Certified Organic", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_certified_organic)), z.a("Lab tested", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_lab_tested)), z.a("PFAS/BPA free packaging", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_pfas_bpa_free_packaging)), z.a("REACH Compliance", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_reach_compliance)), z.a("Packaging Free Product", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_packaging_free_product)), z.a("KIDV Recyclecheck Score", Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.gses_kidv_recyclecheck_score)));

    public static final List<GsesIndicatorInfo> a() {
        return f37216a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Integer b(GsesIndicatorInfo gsesIndicatorInfo) {
        String iconName = gsesIndicatorInfo != null ? gsesIndicatorInfo.getIconName() : null;
        if (iconName != null) {
            switch (iconName.hashCode()) {
                case -1922251848:
                    if (iconName.equals("Electric Bolt")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_electric_bolt);
                    }
                    break;
                case -1679816319:
                    if (iconName.equals("Compost")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_compost);
                    }
                    break;
                case -1636933277:
                    if (iconName.equals("Shield With Heart")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_shield_with_heart);
                    }
                    break;
                case -1396387507:
                    if (iconName.equals("Medical Services")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_medical_services);
                    }
                    break;
                case -1208904343:
                    if (iconName.equals("Potted Plant")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_potted_plant);
                    }
                    break;
                case -1024764304:
                    if (iconName.equals("Recycling")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_recycling);
                    }
                    break;
                case -757585450:
                    if (iconName.equals("Lab Profile")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_lab_profile);
                    }
                    break;
                case -612597218:
                    if (iconName.equals("Autorenew")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_autorenew);
                    }
                    break;
                case -579572899:
                    if (iconName.equals("No Food")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_no_food);
                    }
                    break;
                case -536713032:
                    if (iconName.equals("More Time")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_more_time);
                    }
                    break;
                case -488939848:
                    if (iconName.equals("Package 2")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_package_2);
                    }
                    break;
                case -450618479:
                    if (iconName.equals("Total Dissolved Solids")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_total_dissolved_solids);
                    }
                    break;
                case -399687528:
                    if (iconName.equals("Water Drop")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_water_drop);
                    }
                    break;
                case -202296973:
                    if (iconName.equals("Science Off")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_science_off);
                    }
                    break;
                case -50124752:
                    if (iconName.equals("Enterprise Off")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_enterprise_off);
                    }
                    break;
                case 67878:
                    if (iconName.equals("Co2")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_co2);
                    }
                    break;
                case 69489:
                    if (iconName.equals("Eco")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_eco);
                    }
                    break;
                case 2283726:
                    if (iconName.equals("Info")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_info);
                    }
                    break;
                case 474200775:
                    if (iconName.equals("Home Improvement And Tools")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_home_improvement_and_tools);
                    }
                    break;
                case 673181475:
                    if (iconName.equals("Airwave")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_airwave);
                    }
                    break;
                case 857590822:
                    if (iconName.equals("Package")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_package);
                    }
                    break;
                case 1171062596:
                    if (iconName.equals("Library Add Check")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_library_add_check);
                    }
                    break;
                case 1411066271:
                    if (iconName.equals("Health And Safety")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_health_and_safety);
                    }
                    break;
                case 1557828478:
                    if (iconName.equals("Biotech")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_biotech);
                    }
                    break;
                case 1630364283:
                    if (iconName.equals("Published With Changes")) {
                        return Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_published_with_changes);
                    }
                    break;
            }
        }
        return null;
    }

    public static final String c(GsesIndicatorInfo gsesIndicatorInfo, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(260831785, i11, -1, "nl.kruidvat.customer.app.model.gses.getTooltipText (GsesIndicatorInfo.kt:215)");
        }
        Map<String, Integer> map = f37217b;
        String strB = null;
        String tooltipKey = gsesIndicatorInfo != null ? gsesIndicatorInfo.getTooltipKey() : null;
        if (tooltipKey == null) {
            tooltipKey = "";
        }
        Integer num = map.get(tooltipKey);
        if (num == null) {
            interfaceC3901q.Y(843993650);
        } else {
            interfaceC3901q.Y(843993651);
            strB = f.b(num.intValue(), interfaceC3901q, 0);
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return strB;
    }

    public static final GsesIndicatorInfo d(List<GsesIndicatorInfo> list, String str) {
        Object next;
        s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (r.H(((GsesIndicatorInfo) next).getIndicatorName(), str, true)) {
                break;
            }
        }
        return (GsesIndicatorInfo) next;
    }
}
