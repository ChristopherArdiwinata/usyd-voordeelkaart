package com.ovolab.asw.consumer2.network.model.beautyProfile.osa;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfile;
import com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfileOSA;
import com.ovolab.asw.consumer2.network.model.beautyProfile.OSASkinConcern;
import com.ovolab.asw.consumer2.network.model.beautyProfile.OSASkinType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SkinAdvisorMessageBodyPayload.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"toBeautyProfile", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorMessageBodyPayload;", "getCVValue", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/CvData;", "forName", "", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SkinAdvisorMessageBodyPayloadKt {
    public static final CvData getCVValue(List<CvData> list, String forName) {
        Object next;
        s.i(list, "<this>");
        s.i(forName, "forName");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((CvData) next).getName(), forName)) {
                break;
            }
        }
        return (CvData) next;
    }

    public static final List<BeautyProfile> toBeautyProfile(SkinAdvisorMessageBodyPayload skinAdvisorMessageBodyPayload) {
        SkinAdvisorUserData data;
        List<CvData> cvData;
        CvData cVValue;
        SkinAdvisorUserData data2;
        List<CvData> cvData2;
        CvData cVValue2;
        SkinAdvisorUserData data3;
        List<CvData> cvData3;
        CvData cVValue3;
        SkinAdvisorUserData data4;
        List<CvData> cvData4;
        CvData cVValue4;
        SkinAdvisorUserData data5;
        List<CvData> cvData5;
        CvData cVValue5;
        SkinAdvisorUserData data6;
        List<CvData> cvData6;
        CvData cVValue6;
        SkinAdvisorUserData data7;
        List<CvData> cvData7;
        CvData cVValue7;
        SkinAdvisorUserData data8;
        List<CvData> cvData8;
        CvData cVValue8;
        SkinAdvisorUserData data9;
        List<CvData> cvData9;
        CvData cVValue9;
        SkinAdvisorUserData data10;
        List<CvData> cvData10;
        CvData cVValue10;
        SkinAdvisorUserData data11;
        List<CvData> cvData11;
        CvData cVValue11;
        SkinAdvisorUserData data12;
        List<CvData> cvData12;
        CvData cVValue12;
        SkinAdvisorUserData data13;
        List<CvData> cvData13;
        CvData cVValue13;
        SkinAdvisorUserData data14;
        List<CvData> cvData14;
        CvData cVValue14;
        SkinAdvisorUserData data15;
        List<CvData> cvData15;
        CvData cVValue15;
        SkinAdvisorUserData data16;
        Products products;
        Morning morning;
        List<Standard> standard;
        SkinAdvisorUserData data17;
        String activeRoutine;
        SkinAdvisorUserData data18;
        ActiveSelections activeSelections;
        List<String> skin_concerns;
        SkinAdvisorUserData data19;
        ActiveSelections activeSelections2;
        String skin_type;
        s.i(skinAdvisorMessageBodyPayload, "<this>");
        ArrayList arrayList = new ArrayList();
        SkinAdvisorPayloadData data20 = skinAdvisorMessageBodyPayload.getData();
        if (data20 != null && (data19 = data20.getData()) != null && (activeSelections2 = data19.getActiveSelections()) != null && (skin_type = activeSelections2.getSkin_type()) != null) {
            arrayList.add(new OSASkinType(skin_type).toBeautyProfile());
        }
        SkinAdvisorPayloadData data21 = skinAdvisorMessageBodyPayload.getData();
        if (data21 != null && (data18 = data21.getData()) != null && (activeSelections = data18.getActiveSelections()) != null && (skin_concerns = activeSelections.getSkin_concerns()) != null) {
            ArrayList arrayList2 = new ArrayList(u.y(skin_concerns, 10));
            Iterator<T> it = skin_concerns.iterator();
            while (it.hasNext()) {
                arrayList2.add(new OSASkinConcern(true, (String) it.next()).toBeautyProfile());
            }
            arrayList.addAll(arrayList2);
        }
        SkinAdvisorPayloadData data22 = skinAdvisorMessageBodyPayload.getData();
        if (data22 != null && (data17 = data22.getData()) != null && (activeRoutine = data17.getActiveRoutine()) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_SKINCARE_ROUTINE_API_KEY, activeRoutine, Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data23 = skinAdvisorMessageBodyPayload.getData();
        if (data23 != null && (data16 = data23.getData()) != null && (products = data16.getProducts()) != null && (morning = products.getMorning()) != null && (standard = morning.getStandard()) != null) {
            ArrayList arrayList3 = new ArrayList(u.y(standard, 10));
            Iterator<T> it2 = standard.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new BeautyProfile(BeautyProfileOSA.OSA_SKIN_PRODUCT_API_KEY, String.valueOf(((Standard) it2.next()).getId()), Boolean.TRUE, null, 8, null));
            }
            arrayList.addAll(arrayList3);
        }
        SkinAdvisorPayloadData data24 = skinAdvisorMessageBodyPayload.getData();
        if (data24 != null && (data15 = data24.getData()) != null && (cvData15 = data15.getCvData()) != null && (cVValue15 = getCVValue(cvData15, "overall")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_OVERALL_API_KEY, cVValue15.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data25 = skinAdvisorMessageBodyPayload.getData();
        if (data25 != null && (data14 = data25.getData()) != null && (cvData14 = data14.getCvData()) != null && (cVValue14 = getCVValue(cvData14, "dullSkin")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_DULL_SKIN_API_KEY, cVValue14.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data26 = skinAdvisorMessageBodyPayload.getData();
        if (data26 != null && (data13 = data26.getData()) != null && (cvData13 = data13.getCvData()) != null && (cVValue13 = getCVValue(cvData13, "radiance")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_RADIANCE_API_KEY, cVValue13.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data27 = skinAdvisorMessageBodyPayload.getData();
        if (data27 != null && (data12 = data27.getData()) != null && (cvData12 = data12.getCvData()) != null && (cVValue12 = getCVValue(cvData12, "smoothness")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_SMOOTHNESS_API_KEY, cVValue12.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data28 = skinAdvisorMessageBodyPayload.getData();
        if (data28 != null && (data11 = data28.getData()) != null && (cvData11 = data11.getCvData()) != null && (cVValue11 = getCVValue(cvData11, "unevenSkinTone")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_UNEVEN_SKINTONE_API_KEY, cVValue11.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data29 = skinAdvisorMessageBodyPayload.getData();
        if (data29 != null && (data10 = data29.getData()) != null && (cvData10 = data10.getCvData()) != null && (cVValue10 = getCVValue(cvData10, "skinShine")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_SKIN_SHINE_API_KEY, cVValue10.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data30 = skinAdvisorMessageBodyPayload.getData();
        if (data30 != null && (data9 = data30.getData()) != null && (cvData9 = data9.getCvData()) != null && (cVValue9 = getCVValue(cvData9, "darkcircles")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_DARK_CIRCLES_API_KEY, cVValue9.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data31 = skinAdvisorMessageBodyPayload.getData();
        if (data31 != null && (data8 = data31.getData()) != null && (cvData8 = data8.getCvData()) != null && (cVValue8 = getCVValue(cvData8, "eyebags")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_EYE_BAGS_API_KEY, cVValue8.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data32 = skinAdvisorMessageBodyPayload.getData();
        if (data32 != null && (data7 = data32.getData()) != null && (cvData7 = data7.getCvData()) != null && (cVValue7 = getCVValue(cvData7, "texture")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_TEXTURE_API_KEY, cVValue7.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data33 = skinAdvisorMessageBodyPayload.getData();
        if (data33 != null && (data6 = data33.getData()) != null && (cvData6 = data6.getCvData()) != null && (cVValue6 = getCVValue(cvData6, "redness")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_REDNESS_API_KEY, cVValue6.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data34 = skinAdvisorMessageBodyPayload.getData();
        if (data34 != null && (data5 = data34.getData()) != null && (cvData5 = data5.getCvData()) != null && (cVValue5 = getCVValue(cvData5, "wrinkles")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_WRINKLES_API_KEY, cVValue5.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data35 = skinAdvisorMessageBodyPayload.getData();
        if (data35 != null && (data4 = data35.getData()) != null && (cvData4 = data4.getCvData()) != null && (cVValue4 = getCVValue(cvData4, "darkSpots")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_DARK_SPOTS_API_KEY, cVValue4.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data36 = skinAdvisorMessageBodyPayload.getData();
        if (data36 != null && (data3 = data36.getData()) != null && (cvData3 = data3.getCvData()) != null && (cVValue3 = getCVValue(cvData3, "hyperpigmentation")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_HYPER_PIGMENTATION_API_KEY, cVValue3.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data37 = skinAdvisorMessageBodyPayload.getData();
        if (data37 != null && (data2 = data37.getData()) != null && (cvData2 = data2.getCvData()) != null && (cVValue2 = getCVValue(cvData2, "melasma")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_MELASMA_API_KEY, cVValue2.getValue(), Boolean.FALSE, null, 8, null));
        }
        SkinAdvisorPayloadData data38 = skinAdvisorMessageBodyPayload.getData();
        if (data38 != null && (data = data38.getData()) != null && (cvData = data.getCvData()) != null && (cVValue = getCVValue(cvData, "freckles")) != null) {
            arrayList.add(new BeautyProfile(BeautyProfileOSA.OSA_FRECKLES_API_KEY, cVValue.getValue(), Boolean.FALSE, null, 8, null));
        }
        return arrayList;
    }
}
