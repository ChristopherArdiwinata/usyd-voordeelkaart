package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f26800a;

    public t(@NonNull Context context) {
        this.f26800a = context;
    }

    public static int b(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull String str2, @NonNull String str3, int i11) {
        if (jSONObject2.getJSONObject(str).has(str2)) {
            return jSONObject2.getJSONObject(str).getInt(str2);
        }
        if (jSONObject.getJSONObject(str).getJSONArray(str3).length() > 0) {
            return i11;
        }
        return -1;
    }

    @NonNull
    public static JSONArray g(@NonNull JSONArray jSONArray, int i11) {
        jSONArray.remove(i11);
        return jSONArray;
    }

    public static void k(@NonNull i.d dVar, @NonNull JSONObject jSONObject) {
        if (c.b.n(dVar.a().getString("OT_IAB_DEFAULT_AVL", ""))) {
            dVar.a().edit().putString("OT_IAB_DEFAULT_AVL", jSONObject.toString()).apply();
        }
    }

    public static void m(@NonNull String str, @NonNull JSONObject jSONObject) {
        OTLogger.a(4, "IABHelper", str);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                try {
                    String string = jSONArrayNames.getString(i11);
                    OTLogger.a(4, "IABHelper", string + ": " + jSONObject.getString(string));
                } catch (JSONException e11) {
                    OTLogger.a(5, "IABHelper", "error while logging IAB encoder details : " + e11.getMessage());
                }
            }
        }
    }

    public static void n(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        if (jSONObject2.has(str3)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(str3);
            if (c.b.b(jSONArray, Integer.parseInt(str)) == -1) {
                jSONArray.put(str);
                jSONObject2.put(str3, jSONArray);
                jSONObject.put(str2, jSONObject2);
            }
        }
    }

    @NonNull
    public static String p(@NonNull String str) {
        try {
            return str.contains("_") ? str.split("_")[1] : "";
        } catch (Exception e11) {
            OTLogger.a(6, "IABHelper", "error while getting the iab group id " + e11.getMessage());
            return "";
        }
    }

    @NonNull
    public static JSONObject v(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("publisher")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("publisher");
            if (jSONObject3.has("restrictions")) {
                return jSONObject3.getJSONObject("restrictions");
            }
        }
        return jSONObject2;
    }

    public int a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull i.d dVar, boolean z11) {
        JSONObject jSONObject;
        boolean zC;
        String string = dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        String string2 = new i.d(this.f26800a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (c.b.n(string2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e11.getMessage());
                jSONObject = new JSONObject();
            }
        }
        try {
            zC = new g.d(this.f26800a).c(jSONObject);
        } catch (JSONException e12) {
            OTLogger.a(3, "IABHelper", "error on checking reconsent for IAB status, " + e12.toString());
            zC = false;
        }
        boolean zEqualsIgnoreCase = "active".equalsIgnoreCase(str3);
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.getJSONObject(str2).has(str)) {
                return !zC ? jSONObject2.getJSONObject(str2).getInt(str) : zEqualsIgnoreCase ? 1 : 0;
            }
            if (z11) {
                return zEqualsIgnoreCase ? 1 : 0;
            }
            return -1;
        } catch (JSONException e13) {
            OTLogger.a(3, "IABHelper", "unable to get iab consent status" + e13.toString());
            return zEqualsIgnoreCase ? 1 : 0;
        }
    }

    public String c() {
        i.f fVar;
        String str;
        Context context = this.f26800a;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (c.b.n(string)) {
            str = "Vendor List is empty";
        } else {
            str = "Saved IAB Active Vendor List : " + string;
        }
        OTLogger.a(3, "IABHelper", str);
        return string;
    }

    @NonNull
    public Date d(@NonNull i.d dVar) {
        Date dateE = c.b.e(null);
        SharedPreferences.Editor editorEdit = dVar.a().edit();
        editorEdit.putString("OT_IAB_TCStr_LastUpdated", dateE.toString());
        editorEdit.putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateE.getTime()).apply();
        OTLogger.a(3, "IABHelper", "Tc string updating date timestamp = " + dateE.getTime());
        return dateE;
    }

    @NonNull
    public Date e(@NonNull i.d dVar, Date date) {
        SharedPreferences.Editor editorEdit = dVar.a().edit();
        editorEdit.putString("OT_IAB_TCStr_Created", date.toString());
        editorEdit.putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", date.getTime()).apply();
        OTLogger.a(3, "IABHelper", "Tc string Created date timestamp = " + date.getTime());
        return date;
    }

    public JSONArray f(@NonNull String str) {
        i.f fVar;
        boolean z11;
        JSONObject jSONObject;
        int i11;
        JSONArray jSONArray;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Context context = this.f26800a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (c.b.n(string)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e11.getMessage());
                jSONObject = new JSONObject();
            }
        }
        try {
            boolean zG = new a().g(jSONObject);
            JSONObject jSONObject2 = new JSONObject(c());
            for (int i12 = 0; i12 < jSONObject2.length(); i12++) {
                String string2 = jSONObject2.names().get(i12).toString();
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string2);
                if (c.b.n(str)) {
                    if (jSONObject3.getInt(OTVendorUtils.CONSENT_TYPE) == 1) {
                        i11 = Integer.parseInt(string2);
                        jSONArray = jSONArray2;
                        jSONArray.put(i11);
                    }
                } else if (jSONObject3.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) == 1 || (jSONObject3.getJSONArray("purposes").length() == 0 && jSONObject3.getJSONArray("legIntPurposes").length() == 0 && jSONObject3.getJSONArray("specialPurposes").length() > 0 && zG)) {
                    i11 = Integer.parseInt(string2);
                    jSONArray = jSONArray3;
                    jSONArray.put(i11);
                }
            }
        } catch (Exception e12) {
            OTLogger.a(6, "IABHelper", "error in getting vendor ids : " + e12.getMessage());
        }
        OTLogger.a(3, "IABHelper", "vendor consent " + jSONArray2.toString() + "vendor legInt " + jSONArray3.toString());
        return c.b.n(str) ? jSONArray2 : jSONArray3;
    }

    public JSONArray h(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < jSONObject.length(); i11++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i11).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i11).toString()));
                }
            } catch (Exception e11) {
                OTLogger.a(6, "IABHelper", "error in getting purpose ids : " + e11.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "purposes consent " + jSONArray.toString());
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009c A[Catch: Exception -> 0x0071, TryCatch #4 {Exception -> 0x0071, blocks: (B:9:0x006b, B:18:0x009c, B:20:0x00ac, B:22:0x00bc, B:27:0x00e3, B:29:0x0104, B:31:0x0117, B:33:0x012a, B:35:0x0153, B:37:0x0162, B:39:0x0171, B:41:0x0180, B:43:0x0189, B:45:0x0194, B:47:0x019e, B:49:0x01a8, B:51:0x01b8, B:53:0x01c2, B:55:0x01dd, B:57:0x0211, B:61:0x0224, B:26:0x00de, B:25:0x00c3, B:14:0x0077, B:16:0x0095), top: B:79:0x006b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de A[Catch: Exception -> 0x0071, TryCatch #4 {Exception -> 0x0071, blocks: (B:9:0x006b, B:18:0x009c, B:20:0x00ac, B:22:0x00bc, B:27:0x00e3, B:29:0x0104, B:31:0x0117, B:33:0x012a, B:35:0x0153, B:37:0x0162, B:39:0x0171, B:41:0x0180, B:43:0x0189, B:45:0x0194, B:47:0x019e, B:49:0x01a8, B:51:0x01b8, B:53:0x01c2, B:55:0x01dd, B:57:0x0211, B:61:0x0224, B:26:0x00de, B:25:0x00c3, B:14:0x0077, B:16:0x0095), top: B:79:0x006b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0211 A[Catch: Exception -> 0x0071, TryCatch #4 {Exception -> 0x0071, blocks: (B:9:0x006b, B:18:0x009c, B:20:0x00ac, B:22:0x00bc, B:27:0x00e3, B:29:0x0104, B:31:0x0117, B:33:0x012a, B:35:0x0153, B:37:0x0162, B:39:0x0171, B:41:0x0180, B:43:0x0189, B:45:0x0194, B:47:0x019e, B:49:0x01a8, B:51:0x01b8, B:53:0x01c2, B:55:0x01dd, B:57:0x0211, B:61:0x0224, B:26:0x00de, B:25:0x00c3, B:14:0x0077, B:16:0x0095), top: B:79:0x006b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject i(@androidx.annotation.NonNull android.content.Context r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.t.i(android.content.Context):org.json.JSONObject");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02dc A[Catch: Exception -> 0x02bc, TryCatch #0 {Exception -> 0x02bc, blocks: (B:81:0x0244, B:83:0x0253, B:86:0x0285, B:88:0x028b, B:91:0x02a0, B:103:0x02c5, B:107:0x02d2, B:109:0x02dc, B:114:0x02ee, B:116:0x0323, B:94:0x02a7, B:96:0x02b1), top: B:120:0x0244 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0323 A[Catch: Exception -> 0x02bc, TRY_LEAVE, TryCatch #0 {Exception -> 0x02bc, blocks: (B:81:0x0244, B:83:0x0253, B:86:0x0285, B:88:0x028b, B:91:0x02a0, B:103:0x02c5, B:107:0x02d2, B:109:0x02dc, B:114:0x02ee, B:116:0x0323, B:94:0x02a7, B:96:0x02b1), top: B:120:0x0244 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091 A[Catch: Exception -> 0x00d3, TryCatch #6 {Exception -> 0x00d3, blocks: (B:14:0x007b, B:15:0x008b, B:17:0x0091, B:19:0x00b3, B:22:0x00d7, B:23:0x00de, B:25:0x0101, B:51:0x01aa, B:54:0x01b7, B:56:0x01bd, B:78:0x020e, B:59:0x01d2, B:63:0x01e0, B:65:0x01e6, B:77:0x0209, B:70:0x01f8, B:76:0x0206, B:79:0x0218), top: B:131:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137 A[Catch: Exception -> 0x0124, TryCatch #5 {Exception -> 0x0124, blocks: (B:37:0x0131, B:39:0x0137, B:41:0x013d, B:43:0x014a, B:45:0x0150, B:47:0x015b, B:49:0x0175, B:48:0x0162, B:36:0x012c, B:30:0x0120, B:25:0x0101), top: B:124:0x0101, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0162 A[Catch: Exception -> 0x0124, TryCatch #5 {Exception -> 0x0124, blocks: (B:37:0x0131, B:39:0x0137, B:41:0x013d, B:43:0x014a, B:45:0x0150, B:47:0x015b, B:49:0x0175, B:48:0x0162, B:36:0x012c, B:30:0x0120, B:25:0x0101), top: B:124:0x0101, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01aa A[Catch: Exception -> 0x00d3, TRY_ENTER, TryCatch #6 {Exception -> 0x00d3, blocks: (B:14:0x007b, B:15:0x008b, B:17:0x0091, B:19:0x00b3, B:22:0x00d7, B:23:0x00de, B:25:0x0101, B:51:0x01aa, B:54:0x01b7, B:56:0x01bd, B:78:0x020e, B:59:0x01d2, B:63:0x01e0, B:65:0x01e6, B:77:0x0209, B:70:0x01f8, B:76:0x0206, B:79:0x0218), top: B:131:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028b A[Catch: Exception -> 0x02bc, TryCatch #0 {Exception -> 0x02bc, blocks: (B:81:0x0244, B:83:0x0253, B:86:0x0285, B:88:0x028b, B:91:0x02a0, B:103:0x02c5, B:107:0x02d2, B:109:0x02dc, B:114:0x02ee, B:116:0x0323, B:94:0x02a7, B:96:0x02b1), top: B:120:0x0244 }] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v27, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(@androidx.annotation.NonNull android.content.Context r26, @androidx.annotation.NonNull java.lang.String r27) {
        /*
            Method dump skipped, instruction units count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.t.j(android.content.Context, java.lang.String):void");
    }

    public final void l(@NonNull i.d dVar, boolean z11, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str) {
        String str2;
        boolean z12;
        boolean z13;
        if (jSONObject3.length() > 0) {
            OTLogger.a(3, "IABHelper", "domain id contains overridden vendors");
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                    String string = jSONArrayNames.getString(i11);
                    if (jSONObject2.has(string)) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(string);
                        if (jSONObject4.getBoolean("active")) {
                            JSONObject jSONObject5 = jSONObject2.getJSONObject(string);
                            if (jSONObject4.has("disabledCP") && jSONObject5.has("purposes")) {
                                JSONArray jSONArray = jSONObject4.getJSONArray("disabledCP");
                                JSONArray jSONArray2 = jSONObject5.getJSONArray("purposes");
                                z12 = false;
                                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                    int iB = c.b.b(jSONArray2, jSONArray.getInt(i12));
                                    if (iB > -1) {
                                        jSONArray2 = g(jSONArray2, iB);
                                        z12 = true;
                                    }
                                }
                                if (z12) {
                                    jSONObject5.put("purposes", jSONArray2);
                                }
                            } else {
                                z12 = false;
                            }
                            if (jSONObject4.has("disabledLIP") && jSONObject5.has("legIntPurposes")) {
                                JSONArray jSONArray3 = jSONObject4.getJSONArray("disabledLIP");
                                JSONArray jSONArray4 = jSONObject5.getJSONArray("legIntPurposes");
                                z13 = false;
                                for (int i13 = 0; i13 < jSONArray3.length(); i13++) {
                                    int iB2 = c.b.b(jSONArray4, jSONArray3.getInt(i13));
                                    if (iB2 > -1) {
                                        jSONArray4 = g(jSONArray4, iB2);
                                        z13 = true;
                                    }
                                }
                                if (z13) {
                                    jSONObject5.put("legIntPurposes", jSONArray4);
                                }
                            } else {
                                z13 = false;
                            }
                            if (z12 || z13) {
                                jSONObject2.put(string, jSONObject5);
                            }
                        } else {
                            jSONObject2.remove(string);
                        }
                    }
                }
                o(jSONObject2, jSONObject, jSONObject3, str, z11);
            }
            OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list, applied overridden  vendors rules : " + jSONObject2.length() + " " + jSONObject2);
            str2 = "IAB TCF Active Vendor list,  applied toggle state : " + jSONObject2.length() + " " + jSONObject2;
        } else {
            OTLogger.a(3, "IABHelper", "domain id using global vendor list");
            o(jSONObject2, jSONObject, jSONObject3, str, z11);
            str2 = "IAB TCF Active Vendor list : " + jSONObject2.length() + " " + jSONObject2.toString();
        }
        OTLogger.a(4, "IABHelper", str2);
        dVar.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject2.toString()).apply();
        k(dVar, jSONObject2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9 A[PHI: r3
      0x00c9: PHI (r3v21 ??) = (r3v32 ??), (r3v33 ??), (r3v34 ??) binds: [B:28:0x00be, B:19:0x0090, B:21:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00db  */
    /* JADX WARN: Type inference failed for: r15v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(@androidx.annotation.NonNull org.json.JSONObject r17, @androidx.annotation.NonNull org.json.JSONObject r18, @androidx.annotation.NonNull org.json.JSONObject r19, @androidx.annotation.NonNull java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.t.o(org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, java.lang.String, boolean):void");
    }

    public JSONArray q(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < jSONObject.length(); i11++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i11).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i11).toString()));
                }
            } catch (Exception e11) {
                OTLogger.a(6, "IABHelper", "error in getting legInt ids : " + e11.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "legInt consent " + jSONArray.toString());
        return jSONArray;
    }

    public String r(@NonNull String str) {
        i.f fVar;
        Context context = this.f26800a;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OT_IAB_PURPOSE_TYPES", ""));
            if (jSONObject.has(str)) {
                OTLogger.a(3, "IABHelper", "IAB type of " + str + ": " + jSONObject.getString(str));
                return jSONObject.getString(str);
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "IABHelper", "Error while getting IAB type of updated group : " + e11.getMessage());
        }
        return "";
    }

    public JSONArray s(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < jSONObject.length(); i11++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i11).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i11).toString()));
                }
            } catch (Exception e11) {
                OTLogger.a(6, "IABHelper", "error in getting specialFeatureOptIns ids : " + e11.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "specialFeatureOptIns consent " + jSONArray.toString());
        return jSONArray;
    }

    public int t(String str) {
        OTLogger.a(3, "IABHelper", "active vendorList = " + str);
        int i11 = 0;
        if (c.b.n(str)) {
            return 0;
        }
        JSONArray jSONArrayNames = new JSONObject(str).names();
        if (jSONArrayNames != null) {
            int i12 = 0;
            while (i11 < jSONArrayNames.length()) {
                int i13 = Integer.parseInt(jSONArrayNames.getString(i11));
                if (i13 > i12) {
                    i12 = i13;
                }
                i11++;
            }
            i11 = i12;
        }
        OTLogger.a(4, "IABHelper", "maximumVendorId = " + i11);
        return i11;
    }

    @NonNull
    public String u(@NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (!jSONObject.has("Language") || jSONObject.isNull("Language")) {
            return "en";
        }
        try {
            jSONObject2 = jSONObject.getJSONObject("Language");
        } catch (JSONException e11) {
            OTLogger.a(6, "IABHelper", "Error while getting lang, err" + e11.toString());
        }
        String strOptString = c.b.n(jSONObject2.optString("Culture")) ? "en" : jSONObject2.optString("Culture");
        return (strOptString.length() <= 2 || !strOptString.contains("-")) ? strOptString : strOptString.split("-")[0].toLowerCase(Locale.ENGLISH);
    }

    public boolean w(@NonNull String str) {
        boolean z11 = false;
        if (!c.b.n(r(str)) && (r(str).equals("purposes") || r(str).equals("special_feature_opt_ins"))) {
            z11 = true;
        }
        OTLogger.a(3, "IABHelper", "IAB group " + str + " : " + z11);
        return z11;
    }
}
