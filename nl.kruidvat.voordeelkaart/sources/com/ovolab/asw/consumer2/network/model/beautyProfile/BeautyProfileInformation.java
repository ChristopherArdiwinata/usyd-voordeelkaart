package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.beautyProfile.HCChosenColorEnum;
import com.ovolab.asw.consumer2.network.model.beautyProfile.HCCurrentColorEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: BeautyProfileInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u0017¢\u0006\u0002\u0010\u001bJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u001aHÖ\u0001J\t\u0010\"\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileInformation;", "", "attributes", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "<init>", "(Ljava/util/List;)V", "getAttributes", "()Ljava/util/List;", "getArmoData", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileArmo;", "getFFData", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileFF;", "getFOFData", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileFOF;", "getHCData", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileHC;", "getOSAData", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileOSA;", "getVMData", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileVM;", "retrieveBeautyProfileVM", "id", "", "value", "toIntOrNull", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfileInformation {
    private final List<BeautyProfile> attributes;

    public BeautyProfileInformation(List<BeautyProfile> attributes) {
        s.i(attributes, "attributes");
        this.attributes = attributes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BeautyProfileInformation copy$default(BeautyProfileInformation beautyProfileInformation, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = beautyProfileInformation.attributes;
        }
        return beautyProfileInformation.copy(list);
    }

    private final BeautyProfileVM retrieveBeautyProfileVM(String id2, String value) {
        List listP0 = r.P0(value, new String[]{","}, false, 0, 6, null);
        return new BeautyProfileVM(id2, (String) listP0.get(0), u.j0(listP0, 1));
    }

    public final List<BeautyProfile> component1() {
        return this.attributes;
    }

    public final BeautyProfileInformation copy(List<BeautyProfile> attributes) {
        s.i(attributes, "attributes");
        return new BeautyProfileInformation(attributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BeautyProfileInformation) && s.e(this.attributes, ((BeautyProfileInformation) other).attributes);
    }

    public final BeautyProfileArmo getArmoData() {
        Object next;
        Iterator<T> it = this.attributes.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((BeautyProfile) next).getName(), ArmoSeason.ARMO_SEASON_API_KEY)) {
                break;
            }
        }
        BeautyProfile beautyProfile = (BeautyProfile) next;
        if (beautyProfile == null) {
            return null;
        }
        Object value = beautyProfile.getValue();
        s.g(value, "null cannot be cast to non-null type kotlin.String");
        return new BeautyProfileArmo(ArmoSeason.valueOf((String) value));
    }

    public final List<BeautyProfile> getAttributes() {
        return this.attributes;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final BeautyProfileFF getFFData() {
        String str;
        List listP0;
        String str2;
        FFGenderEnum fFGenderEnumValueOfOrNull;
        String str3;
        FFScentEnum fFScentEnumValueOfOrNull;
        String str4;
        FFIntensityEnum fFIntensityEnumValueOfOrNull;
        ArrayList arrayList = new ArrayList();
        FFFavorites fFFavorites = null;
        FFGender fFGender = null;
        FFIntensity fFIntensity = null;
        for (BeautyProfile beautyProfile : this.attributes) {
            String name = beautyProfile.getName();
            switch (name.hashCode()) {
                case -1598062184:
                    if (name.equals(BeautyProfileFF.FF_FAVORITES_API_KEY) && (str = (String) beautyProfile.getValue()) != null && (listP0 = r.P0(str, new String[]{","}, false, 0, 6, null)) != null) {
                        fFFavorites = new FFFavorites(listP0);
                    }
                    break;
                case -839775456:
                    if (name.equals(BeautyProfileFF.FF_GENDER_API_KEY) && (str2 = (String) beautyProfile.getValue()) != null && (fFGenderEnumValueOfOrNull = FFGenderEnum.INSTANCE.valueOfOrNull(str2)) != null) {
                        fFGender = new FFGender(fFGenderEnumValueOfOrNull);
                    }
                    break;
                case -498330729:
                    if (name.equals(BeautyProfileFF.FF_SCENTS_API_KEY) && (str3 = (String) beautyProfile.getValue()) != null && (fFScentEnumValueOfOrNull = FFScentEnum.INSTANCE.valueOfOrNull(str3)) != null) {
                        Boolean active = beautyProfile.getActive();
                        arrayList.add(new FFScent(active != null ? active.booleanValue() : false, fFScentEnumValueOfOrNull));
                    }
                    break;
                case 686501748:
                    if (name.equals(BeautyProfileFF.FF_INTENSITY_API_KEY) && (str4 = (String) beautyProfile.getValue()) != null && (fFIntensityEnumValueOfOrNull = FFIntensityEnum.INSTANCE.valueOfOrNull(str4)) != null) {
                        fFIntensity = new FFIntensity(fFIntensityEnumValueOfOrNull);
                    }
                    break;
            }
        }
        return new BeautyProfileFF(fFFavorites, fFGender, fFIntensity, arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfileFOF getFOFData() {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfileInformation.getFOFData():com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfileFOF");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BeautyProfileHC getHCData() {
        n0 n0Var = new n0();
        n0 n0Var2 = new n0();
        for (BeautyProfile beautyProfile : this.attributes) {
            String name = beautyProfile.getName();
            if (s.e(name, BeautyProfileHC.HC_CURRENT_COLOR_API_KEY)) {
                HCCurrentColorEnum.Companion companion = HCCurrentColorEnum.INSTANCE;
                Object value = beautyProfile.getValue();
                s.g(value, "null cannot be cast to non-null type kotlin.String");
                HCCurrentColorEnum hCCurrentColorFromValue = companion.getHCCurrentColorFromValue((String) value);
                n0Var.f45123a = hCCurrentColorFromValue != null ? new HCCurrentColor(hCCurrentColorFromValue) : 0;
            } else if (s.e(name, BeautyProfileHC.HC_CHOSEN_COLOR_API_KEY)) {
                HCChosenColorEnum.Companion companion2 = HCChosenColorEnum.INSTANCE;
                Object value2 = beautyProfile.getValue();
                s.g(value2, "null cannot be cast to non-null type kotlin.String");
                HCChosenColorEnum hCChosenColorFromValue = companion2.getHCChosenColorFromValue((String) value2);
                n0Var2.f45123a = hCChosenColorFromValue != null ? new HCChosenColor(hCChosenColorFromValue) : 0;
            }
        }
        return new BeautyProfileHC((HCCurrentColor) n0Var.f45123a, (HCChosenColor) n0Var2.f45123a);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x004a. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final BeautyProfileOSA getOSAData() {
        OSASkinRoutine oSASkinRoutine;
        Integer num;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.attributes.iterator();
        OSASkinType oSASkinType = null;
        OSASkinRoutine oSASkinRoutine2 = null;
        Integer intOrNull = null;
        Integer intOrNull2 = null;
        Integer intOrNull3 = null;
        Integer intOrNull4 = null;
        Integer intOrNull5 = null;
        Integer intOrNull6 = null;
        Integer intOrNull7 = null;
        Integer intOrNull8 = null;
        Integer intOrNull9 = null;
        Integer intOrNull10 = null;
        Integer intOrNull11 = null;
        Integer intOrNull12 = null;
        Integer intOrNull13 = null;
        Integer intOrNull14 = null;
        Integer intOrNull15 = null;
        Integer intOrNull16 = null;
        Integer intOrNull17 = null;
        Integer intOrNull18 = null;
        Integer intOrNull19 = null;
        while (it.hasNext()) {
            BeautyProfile beautyProfile = (BeautyProfile) it.next();
            Iterator it2 = it;
            String name = beautyProfile.getName();
            OSASkinType oSASkinType2 = oSASkinType;
            switch (name.hashCode()) {
                case -2145019038:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_PORE_DILATION_API_KEY)) {
                        Object value = beautyProfile.getValue();
                        s.g(value, "null cannot be cast to non-null type kotlin.String");
                        intOrNull7 = toIntOrNull((String) value);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -2076622023:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_DARK_SPOTS_API_KEY)) {
                        Object value2 = beautyProfile.getValue();
                        s.g(value2, "null cannot be cast to non-null type kotlin.String");
                        intOrNull16 = toIntOrNull((String) value2);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -2040107243:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SKIN_SAGGING_API_KEY)) {
                        Object value3 = beautyProfile.getValue();
                        s.g(value3, "null cannot be cast to non-null type kotlin.String");
                        intOrNull8 = toIntOrNull((String) value3);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -1842880410:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SKIN_PRODUCT_API_KEY)) {
                        Object value4 = beautyProfile.getValue();
                        s.g(value4, "null cannot be cast to non-null type kotlin.String");
                        arrayList2.add((String) value4);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -1306337831:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_TEXTURE_API_KEY)) {
                        Object value5 = beautyProfile.getValue();
                        s.g(value5, "null cannot be cast to non-null type kotlin.String");
                        intOrNull12 = toIntOrNull((String) value5);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -1179510822:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_EYE_BAGS_API_KEY)) {
                        Object value6 = beautyProfile.getValue();
                        s.g(value6, "null cannot be cast to non-null type kotlin.String");
                        intOrNull5 = toIntOrNull((String) value6);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -1169815532:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SKIN_FIRMNESS_API_KEY)) {
                        Object value7 = beautyProfile.getValue();
                        s.g(value7, "null cannot be cast to non-null type kotlin.String");
                        intOrNull9 = toIntOrNull((String) value7);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -979819253:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_OVERALL_API_KEY)) {
                        Object value8 = beautyProfile.getValue();
                        s.g(value8, "null cannot be cast to non-null type kotlin.String");
                        intOrNull = toIntOrNull((String) value8);
                        oSASkinRoutine2 = oSASkinRoutine;
                        oSASkinType = oSASkinType2;
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -973296077:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_HYPER_PIGMENTATION_API_KEY)) {
                        Object value9 = beautyProfile.getValue();
                        s.g(value9, "null cannot be cast to non-null type kotlin.String");
                        intOrNull18 = toIntOrNull((String) value9);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -870809275:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_RADIANCE_API_KEY)) {
                        Object value10 = beautyProfile.getValue();
                        s.g(value10, "null cannot be cast to non-null type kotlin.String");
                        intOrNull15 = toIntOrNull((String) value10);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case -475345017:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SMOOTHNESS_API_KEY)) {
                        Object value11 = beautyProfile.getValue();
                        s.g(value11, "null cannot be cast to non-null type kotlin.String");
                        intOrNull14 = toIntOrNull((String) value11);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 12728107:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_DARK_CIRCLES_API_KEY)) {
                        Object value12 = beautyProfile.getValue();
                        s.g(value12, "null cannot be cast to non-null type kotlin.String");
                        intOrNull4 = toIntOrNull((String) value12);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 543860148:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SKINCARE_ROUTINE_API_KEY)) {
                        Object value13 = beautyProfile.getValue();
                        s.g(value13, "null cannot be cast to non-null type kotlin.String");
                        oSASkinRoutine2 = new OSASkinRoutine((String) value13);
                    } else {
                        oSASkinRoutine2 = oSASkinRoutine;
                    }
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1059420632:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_MELASMA_API_KEY)) {
                        Object value14 = beautyProfile.getValue();
                        s.g(value14, "null cannot be cast to non-null type kotlin.String");
                        intOrNull17 = toIntOrNull((String) value14);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1067480612:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_UNEVEN_SKINTONE_API_KEY)) {
                        Object value15 = beautyProfile.getValue();
                        s.g(value15, "null cannot be cast to non-null type kotlin.String");
                        intOrNull13 = toIntOrNull((String) value15);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1194957606:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_REDNESS_API_KEY)) {
                        Object value16 = beautyProfile.getValue();
                        s.g(value16, "null cannot be cast to non-null type kotlin.String");
                        intOrNull2 = toIntOrNull((String) value16);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1302191568:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_DULL_SKIN_API_KEY)) {
                        Object value17 = beautyProfile.getValue();
                        s.g(value17, "null cannot be cast to non-null type kotlin.String");
                        intOrNull11 = toIntOrNull((String) value17);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1604027921:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_WRINKLES_API_KEY)) {
                        Object value18 = beautyProfile.getValue();
                        s.g(value18, "null cannot be cast to non-null type kotlin.String");
                        intOrNull6 = toIntOrNull((String) value18);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1794513402:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SKIN_TYPE_API_KEY)) {
                        Object value19 = beautyProfile.getValue();
                        s.g(value19, "null cannot be cast to non-null type kotlin.String");
                        oSASkinType = new OSASkinType((String) value19);
                        oSASkinRoutine2 = oSASkinRoutine;
                        intOrNull = num;
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1812610892:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_SKIN_SHINE_API_KEY)) {
                        Object value20 = beautyProfile.getValue();
                        s.g(value20, "null cannot be cast to non-null type kotlin.String");
                        intOrNull10 = toIntOrNull((String) value20);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1916347963:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    if (name.equals(BeautyProfileOSA.OSA_FRECKLES_API_KEY)) {
                        Object value21 = beautyProfile.getValue();
                        s.g(value21, "null cannot be cast to non-null type kotlin.String");
                        intOrNull19 = toIntOrNull((String) value21);
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 1941701779:
                    oSASkinRoutine = oSASkinRoutine2;
                    if (name.equals(BeautyProfileOSA.OSA_SKIN_CONCERNS_API_KEY)) {
                        Boolean active = beautyProfile.getActive();
                        boolean zBooleanValue = active != null ? active.booleanValue() : false;
                        num = intOrNull;
                        Object value22 = beautyProfile.getValue();
                        s.g(value22, "null cannot be cast to non-null type kotlin.String");
                        arrayList.add(new OSASkinConcern(zBooleanValue, (String) value22));
                    } else {
                        num = intOrNull;
                    }
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                case 2029877595:
                    oSASkinRoutine = oSASkinRoutine2;
                    if (name.equals(BeautyProfileOSA.OSA_ACNE_API_KEY)) {
                        Object value23 = beautyProfile.getValue();
                        s.g(value23, "null cannot be cast to non-null type kotlin.String");
                        intOrNull3 = toIntOrNull((String) value23);
                        oSASkinRoutine2 = oSASkinRoutine;
                        oSASkinType = oSASkinType2;
                    }
                    num = intOrNull;
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
                default:
                    oSASkinRoutine = oSASkinRoutine2;
                    num = intOrNull;
                    oSASkinRoutine2 = oSASkinRoutine;
                    oSASkinType = oSASkinType2;
                    intOrNull = num;
                    break;
            }
            it = it2;
        }
        return new BeautyProfileOSA(oSASkinType, arrayList, oSASkinRoutine2, intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6, intOrNull7, intOrNull8, intOrNull9, intOrNull10, intOrNull11, intOrNull12, intOrNull13, intOrNull14, intOrNull15, intOrNull16, intOrNull17, intOrNull18, intOrNull19, arrayList2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<BeautyProfileVM> getVMData() {
        ArrayList arrayList = new ArrayList();
        for (BeautyProfile beautyProfile : this.attributes) {
            String name = beautyProfile.getName();
            int iHashCode = name.hashCode();
            if (iHashCode != 261043437) {
                switch (iHashCode) {
                    case 562610083:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_1_API_KEY)) {
                            Object value = beautyProfile.getValue();
                            s.g(value, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_1_API_KEY, (String) value));
                        }
                        break;
                    case 562610084:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_2_API_KEY)) {
                            Object value2 = beautyProfile.getValue();
                            s.g(value2, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_2_API_KEY, (String) value2));
                        }
                        break;
                    case 562610085:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_3_API_KEY)) {
                            Object value3 = beautyProfile.getValue();
                            s.g(value3, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_3_API_KEY, (String) value3));
                        }
                        break;
                    case 562610086:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_4_API_KEY)) {
                            Object value4 = beautyProfile.getValue();
                            s.g(value4, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_4_API_KEY, (String) value4));
                        }
                        break;
                    case 562610087:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_5_API_KEY)) {
                            Object value5 = beautyProfile.getValue();
                            s.g(value5, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_5_API_KEY, (String) value5));
                        }
                        break;
                    case 562610088:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_6_API_KEY)) {
                            Object value6 = beautyProfile.getValue();
                            s.g(value6, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_6_API_KEY, (String) value6));
                        }
                        break;
                    case 562610089:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_7_API_KEY)) {
                            Object value7 = beautyProfile.getValue();
                            s.g(value7, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_7_API_KEY, (String) value7));
                        }
                        break;
                    case 562610090:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_8_API_KEY)) {
                            Object value8 = beautyProfile.getValue();
                            s.g(value8, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_8_API_KEY, (String) value8));
                        }
                        break;
                    case 562610091:
                        if (name.equals(BeautyProfileVM.VM_CATEGORY_9_API_KEY)) {
                            Object value9 = beautyProfile.getValue();
                            s.g(value9, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_9_API_KEY, (String) value9));
                        }
                        break;
                }
            } else if (name.equals(BeautyProfileVM.VM_CATEGORY_10_API_KEY)) {
                Object value10 = beautyProfile.getValue();
                s.g(value10, "null cannot be cast to non-null type kotlin.String");
                arrayList.add(retrieveBeautyProfileVM(BeautyProfileVM.VM_CATEGORY_10_API_KEY, (String) value10));
            }
        }
        return arrayList;
    }

    public int hashCode() {
        return this.attributes.hashCode();
    }

    public final Integer toIntOrNull(String str) {
        s.i(str, "<this>");
        if (str.length() == 0) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    public String toString() {
        return "BeautyProfileInformation(attributes=" + this.attributes + ')';
    }
}
