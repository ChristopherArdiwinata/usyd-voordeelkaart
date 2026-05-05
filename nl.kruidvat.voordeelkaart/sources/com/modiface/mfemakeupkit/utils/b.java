package com.modiface.mfemakeupkit.utils;

import android.graphics.Color;
import android.util.Log;
import com.modiface.mfemakeupkit.effects.MFEMakeupLook;
import com.modiface.mfemakeupkit.effects.MFEMakeupProduct;
import com.modiface.mfemakeupkit.effects.MFEMakeupProductCategory;
import com.modiface.mfemakeupkit.effects.MFEMakeupProductInfo;
import com.modiface.mfemakeupkit.effects.MFEMakeupShadeInfo;
import com.modiface.mfemakeupkit.utils.MFEMakeupProductInfoParser;
import com.modiface.mfemakeupkit.utils.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21057a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: com.modiface.mfemakeupkit.utils.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0290a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21058a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f21059b;

            static {
                int[] iArr = new int[com.modiface.mfemakeupkit.utils.a.values().length];
                try {
                    iArr[com.modiface.mfemakeupkit.utils.a.v36.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.modiface.mfemakeupkit.utils.a.v35.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.modiface.mfemakeupkit.utils.a.v33.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f21058a = iArr;
                int[] iArr2 = new int[MFEMakeupProductCategory.values().length];
                try {
                    iArr2[MFEMakeupProductCategory.Lip.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.EyeShadow.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.EyeLiner.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Foundation.ordinal()] = 4;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Highlight.ordinal()] = 5;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Contour.ordinal()] = 6;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Blush.ordinal()] = 7;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Concealer.ordinal()] = 8;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Mascara.ordinal()] = 9;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.LipLiner.ordinal()] = 10;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Cushion.ordinal()] = 11;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.SettingSpray.ordinal()] = 12;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Primer.ordinal()] = 13;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Brow.ordinal()] = 14;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.FalseLash.ordinal()] = 15;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr2[MFEMakeupProductCategory.Undefined.ordinal()] = 16;
                } catch (NoSuchFieldError unused19) {
                }
                f21059b = iArr2;
            }
        }

        static final class bc extends kotlin.jvm.internal.u implements z30.l<Double, Double> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final bc f21060a = new bc();

            bc() {
                super(1);
            }

            public final Double a(double d11) {
                return Double.valueOf(d11 / 255.0d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Double invoke(Double d11) {
                return a(d11.doubleValue());
            }
        }

        static final class bf extends kotlin.jvm.internal.u implements z30.l<Double, Double> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final bf f21061a = new bf();

            bf() {
                super(1);
            }

            public final Double a(double d11) {
                return Double.valueOf((d11 * ((double) (-1))) + ((double) 1));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Double invoke(Double d11) {
                return a(d11.doubleValue());
            }
        }

        static final class bz extends kotlin.jvm.internal.u implements z30.l<Double, Double> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final bz f21062a = new bz();

            bz() {
                super(1);
            }

            public final Double a(double d11) {
                return Double.valueOf(d11 * (-1.0d));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Double invoke(Double d11) {
                return a(d11.doubleValue());
            }
        }

        static final class e extends kotlin.jvm.internal.u implements z30.l<Double, Double> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f21063a = new e();

            e() {
                super(1);
            }

            public final Double a(double d11) {
                return Double.valueOf(d11 / 255.0d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Double invoke(Double d11) {
                return a(d11.doubleValue());
            }
        }

        static final class g extends kotlin.jvm.internal.u implements z30.l<Double, Double> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final g f21064a = new g();

            g() {
                super(1);
            }

            public final Double a(double d11) {
                return Double.valueOf(d11 / 255.0d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ Double invoke(Double d11) {
                return a(d11.doubleValue());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int b(String str) {
            if (kotlin.jvm.internal.s.e(str, "MFEMakeupLayerSideLeft")) {
                return 1;
            }
            return kotlin.jvm.internal.s.e(str, "MFEMakeupLayerSideRight") ? 2 : 3;
        }

        public final MFEMakeupProductInfoParser.Result a(String dataString, String str, String str2) throws MFEMakeupProductInfoParser.ParserException {
            JSONObject jSONObject;
            String str3;
            a aVar = this;
            String str4 = "placement";
            kotlin.jvm.internal.s.i(dataString, "dataString");
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject2 = new JSONObject(dataString);
                if (str != null) {
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (JSONException e11) {
                        Log.e("PlacementData", "Error parsing placement data: " + e11.getMessage());
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
                JSONObject jSONObject3 = jSONObject;
                String cmsVersionStr = jSONObject2.getString("cmsVersion");
                a.C0289a c0289a = com.modiface.mfemakeupkit.utils.a.f21051b;
                kotlin.jvm.internal.s.h(cmsVersionStr, "cmsVersionStr");
                com.modiface.mfemakeupkit.utils.a aVarA = c0289a.a(cmsVersionStr);
                if (aVarA == null) {
                    throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.VersionMismatch, "Data version (" + cmsVersionStr + ") is incompatible with parser expected versions.");
                }
                JSONObject jSONObject4 = jSONObject2.getJSONObject("products");
                if (jSONObject4.length() == 0) {
                    throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "No values for brands");
                }
                Iterator<String> itKeys = jSONObject4.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray(next);
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() != 0) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject(next);
                        if (jSONObject5.length() == 0) {
                            throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "No values for categories");
                        }
                        Iterator<String> itKeys2 = jSONObject5.keys();
                        while (itKeys2.hasNext()) {
                            String categoryString = itKeys2.next();
                            kotlin.jvm.internal.s.h(categoryString, "categoryString");
                            MFEMakeupProductCategory mFEMakeupProductCategoryA = aVar.a(categoryString);
                            if (mFEMakeupProductCategoryA == MFEMakeupProductCategory.Undefined) {
                                throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "Undefined value for category");
                            }
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(categoryString);
                            if (jSONObject6.length() == 0) {
                                throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "No values for UPCs");
                            }
                            Iterator<String> itKeys3 = jSONObject6.keys();
                            while (itKeys3.hasNext()) {
                                String next2 = itKeys3.next();
                                JSONArray jSONArray = jSONObject6.getJSONObject(next2).getJSONArray("shadeArray");
                                if (jSONArray.length() == 0) {
                                    throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "No values for shades");
                                }
                                ArrayList arrayList2 = new ArrayList();
                                JSONObject jSONObject7 = jSONObject4;
                                int length = jSONArray.length();
                                Iterator<String> it = itKeys;
                                int i11 = 0;
                                while (i11 < length) {
                                    int i12 = length;
                                    JSONArray jSONArray2 = jSONArray;
                                    JSONObject shadeJson = jSONArray2.getJSONObject(i11);
                                    if (shadeJson.length() == 0) {
                                        throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "Empty shade found");
                                    }
                                    kotlin.jvm.internal.s.h(shadeJson, "shadeJson");
                                    JSONObject jSONObject8 = jSONObject6;
                                    MFEMakeupProduct mFEMakeupProductA = aVar.a(shadeJson, aVarA);
                                    String strOptString = shadeJson.optString(str4, "");
                                    kotlin.jvm.internal.s.h(strOptString, str4);
                                    String str5 = next2;
                                    String str6 = str4;
                                    ArrayList arrayList3 = arrayList2;
                                    com.modiface.mfemakeupkit.utils.a aVar2 = aVarA;
                                    JSONObject jSONObject9 = jSONObject3;
                                    MFEMakeupShadeInfo mFEMakeupShadeInfo = new MFEMakeupShadeInfo(aVar.a(mFEMakeupProductA, mFEMakeupProductCategoryA, strOptString, shadeJson, aVarA, jSONObject3, str2));
                                    MFEMakeupProductCategory mFEMakeupProductCategory = mFEMakeupProductCategoryA;
                                    kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(mFEMakeupShadeInfo) { // from class: com.modiface.mfemakeupkit.utils.b.a.ba
                                        @Override // kotlin.jvm.internal.x, g40.m
                                        public Object get() {
                                            return Float.valueOf(((MFEMakeupShadeInfo) this.receiver).lipPlumping);
                                        }

                                        @Override // kotlin.jvm.internal.x, g40.i
                                        public void set(Object obj) {
                                            ((MFEMakeupShadeInfo) this.receiver).lipPlumping = ((Number) obj).floatValue();
                                        }
                                    };
                                    int i13 = C0290a.f21058a[aVar2.ordinal()];
                                    if (i13 == 1 || i13 == 2) {
                                        str3 = "lipVolume";
                                    } else {
                                        if (i13 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        str3 = "lipPlumping";
                                    }
                                    a(this, shadeJson, xVar, str3, f40.k.b(0.0d, 1.0d), null, 16, null);
                                    arrayList3.add(mFEMakeupShadeInfo);
                                    next2 = str5;
                                    arrayList2 = arrayList3;
                                    mFEMakeupProductCategoryA = mFEMakeupProductCategory;
                                    length = i12;
                                    jSONArray = jSONArray2;
                                    jSONObject6 = jSONObject8;
                                    str4 = str6;
                                    jSONObject3 = jSONObject9;
                                    aVarA = aVar2;
                                    jSONObject5 = jSONObject5;
                                    i11++;
                                    aVar = this;
                                }
                                MFEMakeupProductCategory mFEMakeupProductCategory2 = mFEMakeupProductCategoryA;
                                String upcString = next2;
                                MFEMakeupProductInfo mFEMakeupProductInfo = new MFEMakeupProductInfo(next, mFEMakeupProductCategory2, upcString, arrayList2);
                                arrayList.add(mFEMakeupProductInfo);
                                kotlin.jvm.internal.s.h(upcString, "upcString");
                                map.put(upcString, mFEMakeupProductInfo);
                                aVar = this;
                                jSONObject4 = jSONObject7;
                                mFEMakeupProductCategoryA = mFEMakeupProductCategory2;
                                jSONObject6 = jSONObject6;
                                str4 = str4;
                                jSONObject3 = jSONObject3;
                                aVarA = aVarA;
                                jSONObject5 = jSONObject5;
                                itKeys = it;
                            }
                            aVar = this;
                        }
                        aVar = this;
                    }
                }
                return new MFEMakeupProductInfoParser.Result(arrayList, map);
            } catch (JSONException e12) {
                throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "JSON exception thrown", e12);
            }
        }

        private a() {
        }

        public final MFEMakeupLook a(JSONArray lookObject, String str, String str2) throws MFEMakeupProductInfoParser.ParserException {
            JSONObject jSONObject;
            a aVar = this;
            kotlin.jvm.internal.s.i(lookObject, "lookObject");
            MFEMakeupLook mFEMakeupLook = new MFEMakeupLook();
            if (str != null) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException e11) {
                    Log.e("PlacementData", "Error parsing placement data: " + e11.getMessage());
                    jSONObject = null;
                }
            } else {
                jSONObject = null;
            }
            JSONObject jSONObject2 = jSONObject;
            try {
                if (lookObject.length() != 0) {
                    int length = lookObject.length();
                    int i11 = 0;
                    while (i11 < length) {
                        JSONObject shadeJson = lookObject.getJSONObject(i11);
                        kotlin.jvm.internal.s.h(shadeJson, "shadeJson");
                        com.modiface.mfemakeupkit.utils.a aVar2 = com.modiface.mfemakeupkit.utils.a.v36;
                        MFEMakeupProduct mFEMakeupProductA = aVar.a(shadeJson, aVar2);
                        String string = shadeJson.getString("category");
                        kotlin.jvm.internal.s.h(string, "shadeJson.getString(kCategory)");
                        MFEMakeupProductCategory mFEMakeupProductCategoryA = aVar.a(string);
                        String placement = shadeJson.optString("placement", "");
                        kotlin.jvm.internal.s.h(placement, "placement");
                        MFEMakeupShadeInfo mFEMakeupShadeInfo = new MFEMakeupShadeInfo(aVar.a(mFEMakeupProductA, mFEMakeupProductCategoryA, placement, shadeJson, aVar2, jSONObject2, str2));
                        a(this, shadeJson, new kotlin.jvm.internal.x(mFEMakeupShadeInfo) { // from class: com.modiface.mfemakeupkit.utils.b.a.bb
                            @Override // kotlin.jvm.internal.x, g40.m
                            public Object get() {
                                return Float.valueOf(((MFEMakeupShadeInfo) this.receiver).lipPlumping);
                            }

                            @Override // kotlin.jvm.internal.x, g40.i
                            public void set(Object obj) {
                                ((MFEMakeupShadeInfo) this.receiver).lipPlumping = ((Number) obj).floatValue();
                            }
                        }, "lipVolume", f40.k.b(0.0d, 1.0d), null, 16, null);
                        mFEMakeupShadeInfo.applyToLook(mFEMakeupLook, mFEMakeupProductCategoryA, false);
                        i11++;
                        aVar = this;
                        jSONObject2 = jSONObject2;
                    }
                    return mFEMakeupLook;
                }
                throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "No values for look products");
            } catch (JSONException e12) {
                throw new MFEMakeupProductInfoParser.ParserException(MFEMakeupProductInfoParser.ErrorCode.DataFormat, "JSON exception thrown", e12);
            }
        }

        private final void a(JSONObject jSONObject, g40.i<Boolean> iVar, String str) {
            iVar.set(Boolean.valueOf(jSONObject.optBoolean(str, iVar.get().booleanValue())));
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void a(a aVar, JSONObject jSONObject, g40.i iVar, String str, f40.c cVar, z30.l lVar, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                cVar = null;
            }
            if ((i11 & 16) != 0) {
                lVar = null;
            }
            aVar.a(jSONObject, iVar, str, cVar, lVar);
        }

        private final void a(JSONObject jSONObject, g40.i<Float> iVar, String str, f40.c<Double> cVar, z30.l<? super Double, Double> lVar) {
            double dOptDouble = jSONObject.optDouble(str);
            if (Double.isNaN(dOptDouble)) {
                return;
            }
            if (cVar != null) {
                dOptDouble = ((Number) f40.k.r(Double.valueOf(dOptDouble), cVar)).doubleValue();
            }
            if (lVar != null) {
                dOptDouble = lVar.invoke(Double.valueOf(dOptDouble)).doubleValue();
            }
            iVar.set(Float.valueOf((float) dOptDouble));
        }

        static /* synthetic */ void a(a aVar, JSONObject jSONObject, g40.i iVar, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                str4 = null;
            }
            aVar.a(jSONObject, iVar, str, str2, str3, str4);
        }

        private final void a(JSONObject jSONObject, g40.i<Integer> iVar, String str, String str2, String str3, String str4) {
            try {
                iVar.set(Integer.valueOf(Color.argb(str4 != null ? f40.k.n(jSONObject.getInt(str4), 0, 255) : 255, f40.k.n(jSONObject.getInt(str), 0, 255), f40.k.n(jSONObject.getInt(str2), 0, 255), f40.k.n(jSONObject.getInt(str3), 0, 255))));
            } catch (JSONException unused) {
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final MFEMakeupProductCategory a(String str) {
            switch (str.hashCode()) {
                case -2080897869:
                    if (str.equals("foundation")) {
                        return MFEMakeupProductCategory.Foundation;
                    }
                    break;
                case -1967758803:
                    if (str.equals("falselash")) {
                        return MFEMakeupProductCategory.FalseLash;
                    }
                    break;
                case -1356498067:
                    if (str.equals("eyeliner")) {
                        return MFEMakeupProductCategory.EyeLiner;
                    }
                    break;
                case -979984941:
                    if (str.equals("primer")) {
                        return MFEMakeupProductCategory.Primer;
                    }
                    break;
                case -894198404:
                    if (str.equals("concealer")) {
                        return MFEMakeupProductCategory.Concealer;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return MFEMakeupProductCategory.Highlight;
                    }
                    break;
                case 3032632:
                    if (str.equals("brow")) {
                        return MFEMakeupProductCategory.Brow;
                    }
                    break;
                case 93838592:
                    if (str.equals("blush")) {
                        return MFEMakeupProductCategory.Blush;
                    }
                    break;
                case 535204957:
                    if (str.equals("settingspray")) {
                        return MFEMakeupProductCategory.SettingSpray;
                    }
                    break;
                case 839932140:
                    if (str.equals("mascara")) {
                        return MFEMakeupProductCategory.Mascara;
                    }
                    break;
                case 951540442:
                    if (str.equals("contour")) {
                        return MFEMakeupProductCategory.Contour;
                    }
                    break;
                case 1097325201:
                    if (str.equals("eyeshadow")) {
                        return MFEMakeupProductCategory.EyeShadow;
                    }
                    break;
                case 1127569505:
                    if (str.equals("cushion")) {
                        return MFEMakeupProductCategory.Cushion;
                    }
                    break;
                case 1244868784:
                    if (str.equals("lipcolor")) {
                        return MFEMakeupProductCategory.Lip;
                    }
                    break;
                case 1253003339:
                    if (str.equals("lipliner")) {
                        return MFEMakeupProductCategory.LipLiner;
                    }
                    break;
            }
            return MFEMakeupProductCategory.Undefined;
        }

        private final String a(MFEMakeupProductCategory mFEMakeupProductCategory) {
            switch (C0290a.f21059b[mFEMakeupProductCategory.ordinal()]) {
                case 1:
                    return "lipcolor";
                case 2:
                    return "eyeshadow";
                case 3:
                    return "eyeliner";
                case 4:
                    return "foundation";
                case 5:
                    return "highlight";
                case 6:
                    return "contour";
                case 7:
                    return "blush";
                case 8:
                    return "concealer";
                case 9:
                    return "mascara";
                case 10:
                    return "lipliner";
                case 11:
                    return "cushion";
                case 12:
                    return "settingspray";
                case 13:
                    return "primer";
                case 14:
                    return "brow";
                case 15:
                    return "falselash";
                case 16:
                    return "undefined";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        private final MFEMakeupProduct a(JSONObject jSONObject, com.modiface.mfemakeupkit.utils.a aVar) throws JSONException {
            MFEMakeupProduct mFEMakeupProduct = new MFEMakeupProduct();
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bm
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).intensity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).intensity = ((Number) obj).floatValue();
                }
            }, "intensity", f40.k.b(0.0d, 1.0d), null, 16, null);
            int i11 = C0290a.f21058a[aVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bx
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Integer.valueOf(((MFEMakeupProduct) this.receiver).color);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).color = ((Number) obj).intValue();
                    }
                }, "colorR", "colorG", "colorB", "colorA");
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cj
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).gloss);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).gloss = ((Number) obj).floatValue();
                    }
                }, "gloss", f40.k.b(0.0d, 5.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cr
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleIntensity);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).sparkleIntensity = ((Number) obj).floatValue();
                    }
                }, "sparkleIntensity", f40.k.b(0.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cs
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Integer.valueOf(((MFEMakeupProduct) this.receiver).sparkleColor);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).sparkleColor = ((Number) obj).intValue();
                    }
                }, "sparkleR", "sparkleG", "sparkleB", null, 32, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.ct
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).specularCoarseness);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).specularCoarseness = ((Number) obj).floatValue();
                    }
                }, "specularCoarseness", f40.k.b(0.0d, 1.0d), null, 16, null);
            } else if (i11 == 3) {
                a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cu
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Integer.valueOf(((MFEMakeupProduct) this.receiver).color);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).color = ((Number) obj).intValue();
                    }
                }, "color_r", "color_g", "color_b", "color_a");
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cv
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).gloss);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).gloss = ((Number) obj).floatValue();
                    }
                }, "gamma", f40.k.b(0.0d, 5.0d), null, 16, null);
                a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cw
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleIntensity);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).sparkleIntensity = ((Number) obj).floatValue();
                    }
                }, "sparkle_a", f40.k.b(0.0d, 255.0d), bc.f21060a);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bd
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Integer.valueOf(((MFEMakeupProduct) this.receiver).sparkleColor);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).sparkleColor = ((Number) obj).intValue();
                    }
                }, "sparkle_r", "sparkle_g", "sparkle_b", null, 32, null);
                a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.be
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).specularCoarseness);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).specularCoarseness = ((Number) obj).floatValue();
                    }
                }, "metallicRoughness", f40.k.b(0.0d, 1.0d), bf.f21061a);
            }
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bg
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).glossDetail);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).glossDetail = ((Number) obj).floatValue();
                }
            }, "glossDetail", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bh
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).matteness);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).matteness = ((Number) obj).floatValue();
                }
            }, "matteness", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bi
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).envMappingIntensity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).envMappingIntensity = ((Number) obj).floatValue();
                }
            }, "envMappingIntensity", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bj
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Integer.valueOf(((MFEMakeupProduct) this.receiver).envMappingColor);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).envMappingColor = ((Number) obj).intValue();
                }
            }, "envMappingR", "envMappingG", "envMappingB", null, 32, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bk
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).envMappingRotationY);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).envMappingRotationY = ((Number) obj).floatValue();
                }
            }, "envMappingRotationY", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bl
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).envMappingCurve);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).envMappingCurve = ((Number) obj).floatValue();
                }
            }, "envMappingCurve", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bn
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).envMappingBumpIntensity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).envMappingBumpIntensity = ((Number) obj).floatValue();
                }
            }, "envMappingBumpIntensity", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bo
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleDensity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).sparkleDensity = ((Number) obj).floatValue();
                }
            }, "sparkleDensity", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bp
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleSize);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).sparkleSize = ((Number) obj).floatValue();
                }
            }, "sparkleSize", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bq
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleBaseReflectivity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).sparkleBaseReflectivity = ((Number) obj).floatValue();
                }
            }, "sparkleBaseReflectivity", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.br
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleColorVariation);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).sparkleColorVariation = ((Number) obj).floatValue();
                }
            }, "sparkleColorVariation", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bs
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleSizeVariation);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).sparkleSizeVariation = ((Number) obj).floatValue();
                }
            }, "sparkleSizeVariation", null, null, 24, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bt
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).skinClearing);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).skinClearing = ((Number) obj).floatValue();
                }
            }, "skinClearing", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bu
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).skinGlow);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).skinGlow = ((Number) obj).floatValue();
                }
            }, "skinGlow", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bv
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Boolean.valueOf(((MFEMakeupProduct) this.receiver).isSkinGlowDynamicByRotation);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).isSkinGlowDynamicByRotation = ((Boolean) obj).booleanValue();
                }
            }, "isSkinGlowDynamicByRotation");
            a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.bw
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).contrastBoost);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).contrastBoost = ((Number) obj).floatValue();
                }
            }, "contrastBoost", f40.k.b(0.0d, 1.0d), bz.f21062a);
            a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.ca
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Boolean.valueOf(((MFEMakeupProduct) this.receiver).useDynamicColor);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).useDynamicColor = ((Boolean) obj).booleanValue();
                }
            }, "enableDynamicColor");
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cb
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).metallicIntensity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).metallicIntensity = ((Number) obj).floatValue();
                }
            }, "metallicIntensity", f40.k.b(0.0d, 1.0d), null, 16, null);
            a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cc
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return Float.valueOf(((MFEMakeupProduct) this.receiver).vinylIntensity);
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((MFEMakeupProduct) this.receiver).vinylIntensity = ((Number) obj).floatValue();
                }
            }, "vinylIntensity", f40.k.b(0.0d, 1.0d), null, 16, null);
            if (aVar == com.modiface.mfemakeupkit.utils.a.v36) {
                a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cd
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Boolean.valueOf(((MFEMakeupProduct) this.receiver).useIntenseDynamicColorParameters);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).useIntenseDynamicColorParameters = ((Boolean) obj).booleanValue();
                    }
                }, "useIntenseDynamicColorParameters");
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.ce
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).sparkleGlowSize);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).sparkleGlowSize = ((Number) obj).floatValue();
                    }
                }, "sparkleGlowSize", null, null, 24, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cf
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Integer.valueOf(((MFEMakeupProduct) this.receiver).sparkleGlowColor);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).sparkleGlowColor = ((Number) obj).intValue();
                    }
                }, "sparkleGlowR", "sparkleGlowG", "sparkleGlowB", null, 32, null);
                a(jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cg
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Boolean.valueOf(((MFEMakeupProduct) this.receiver).useLegacyGlitter);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).useLegacyGlitter = ((Boolean) obj).booleanValue();
                    }
                }, "useLegacyGlitter");
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.ch
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).twinkleIntensity);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).twinkleIntensity = ((Number) obj).floatValue();
                    }
                }, "twinkleIntensity", f40.k.b(0.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.ci
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).twinkleDensity);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).twinkleDensity = ((Number) obj).floatValue();
                    }
                }, "twinkleDensity", f40.k.b(0.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.ck
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Integer.valueOf(((MFEMakeupProduct) this.receiver).twinkleColor);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).twinkleColor = ((Number) obj).intValue();
                    }
                }, "twinkleR", "twinkleG", "twinkleB", null, 32, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cl
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).twinkleSize);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).twinkleSize = ((Number) obj).floatValue();
                    }
                }, "twinkleSize", f40.k.b(0.5d, 1.2d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cm
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).twinkleSizeVariation);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).twinkleSizeVariation = ((Number) obj).floatValue();
                    }
                }, "twinkleSizeVariation", f40.k.b(0.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cn
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).twinkleColorVariation);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).twinkleColorVariation = ((Number) obj).floatValue();
                    }
                }, "twinkleColorVariation", f40.k.b(0.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.co
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).textureBoost);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).textureBoost = ((Number) obj).floatValue();
                    }
                }, "textureBoost", f40.k.b(-1.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cp
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).lustre);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).lustre = ((Number) obj).floatValue();
                    }
                }, "lustre", f40.k.b(0.0d, 1.0d), null, 16, null);
                a(this, jSONObject, new kotlin.jvm.internal.x(mFEMakeupProduct) { // from class: com.modiface.mfemakeupkit.utils.b.a.cq
                    @Override // kotlin.jvm.internal.x, g40.m
                    public Object get() {
                        return Float.valueOf(((MFEMakeupProduct) this.receiver).blushGlow);
                    }

                    @Override // kotlin.jvm.internal.x, g40.i
                    public void set(Object obj) {
                        ((MFEMakeupProduct) this.receiver).blushGlow = ((Number) obj).floatValue();
                    }
                }, "blushGlow", f40.k.b(0.0d, 1.0d), null, 16, null);
                return mFEMakeupProduct;
            }
            mFEMakeupProduct.useLegacyGlitter = true;
            return mFEMakeupProduct;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:100:0x054e  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x058d  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x05ba  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x05e0  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x060a  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x0634  */
        /* JADX WARN: Removed duplicated region for block: B:174:0x065e  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0667  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x068f  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x06b7  */
        /* JADX WARN: Removed duplicated region for block: B:224:0x0713  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01ad  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01b1  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x054b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final com.modiface.mfemakeupkit.effects.MFEMakeupLayer a(com.modiface.mfemakeupkit.effects.MFEMakeupProduct r23, com.modiface.mfemakeupkit.effects.MFEMakeupProductCategory r24, java.lang.String r25, org.json.JSONObject r26, com.modiface.mfemakeupkit.utils.a r27, org.json.JSONObject r28, java.lang.String r29) {
            /*
                Method dump skipped, instruction units count: 1890
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.modiface.mfemakeupkit.utils.b.a.a(com.modiface.mfemakeupkit.effects.MFEMakeupProduct, com.modiface.mfemakeupkit.effects.MFEMakeupProductCategory, java.lang.String, org.json.JSONObject, com.modiface.mfemakeupkit.utils.a, org.json.JSONObject, java.lang.String):com.modiface.mfemakeupkit.effects.MFEMakeupLayer");
        }
    }

    public static final MFEMakeupProductInfoParser.Result a(String str, String str2, String str3) throws MFEMakeupProductInfoParser.ParserException {
        return f21057a.a(str, str2, str3);
    }

    public static final MFEMakeupLook a(JSONArray jSONArray, String str, String str2) throws MFEMakeupProductInfoParser.ParserException {
        return f21057a.a(jSONArray, str, str2);
    }
}
