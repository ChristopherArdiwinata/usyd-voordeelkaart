package f;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a0 f26750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList<String> f26751b;

    public static int a(JSONArray jSONArray) {
        int i11 = 0;
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            try {
                if (jSONArray.getInt(i12) > i11) {
                    i11 = jSONArray.getInt(i12);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "TCF2Encoder", "error while getting max int : " + e11.getMessage());
            }
        }
        return i11;
    }

    public static synchronized a0 b() {
        try {
            if (f26750a == null) {
                f26750a = new a0();
                f26751b = new ArrayList<>(Arrays.asList("IABTCF_CmpSdkID.int", "IABTCF_CmpSdkVersion.int", "IABTCF_PolicyVersion.int", "IABTCF_gdprApplies.int", "IABTCF_PublisherCC.string", "IABTCF_PurposeOneTreatment.int", "IABTCF_UseNonStandardStacks.int", "IABTCF_TCString.string", "IABTCF_VendorConsents.string", "IABTCF_VendorLegitimateInterests.string", "IABTCF_PurposeConsents.string", "IABTCF_PurposeLegitimateInterests.string", "IABTCF_SpecialFeaturesOptIns.string", "IABTCF_PublisherConsent.string", "IABTCF_PublisherLegitimateInterests.string", "IABTCF_PublisherCustomPurposesConsents.string", "IABTCF_PublisherCustomPurposesLegitimateInterests.string", "IABTCF_PublisherRestrictions1.string", "IABTCF_PublisherRestrictions2.string", "IABTCF_PublisherRestrictions3.string", "IABTCF_PublisherRestrictions4.string", "IABTCF_PublisherRestrictions5.string", "IABTCF_PublisherRestrictions6.string", "IABTCF_PublisherRestrictions7.string", "IABTCF_PublisherRestrictions8.string", "IABTCF_PublisherRestrictions9.string", "IABTCF_PublisherRestrictions10.string"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f26750a;
    }

    public static String c(Integer num, Integer num2) {
        String binaryString = Integer.toBinaryString(num.intValue());
        StringBuilder sb2 = new StringBuilder();
        for (int iIntValue = num2.intValue() - binaryString.length(); iIntValue > 0; iIntValue--) {
            sb2.append('0');
        }
        sb2.append(binaryString);
        return sb2.toString();
    }

    public static String d(String str) {
        int length = str.length() % 8;
        if (length > 0) {
            StringBuilder sb2 = new StringBuilder(str);
            for (int i11 = 8 - length; i11 > 0; i11--) {
                sb2.append('0');
            }
            str = sb2.toString();
        }
        int length2 = str.length() / 8;
        byte[] bArr = new byte[length2];
        for (int i12 = 0; i12 < length2; i12++) {
            int i13 = i12 * 8;
            bArr[i12] = Integer.valueOf(Integer.parseInt(str.substring(i13, i13 + 8), 2)).byteValue();
        }
        return new String(Base64.encode(bArr, 2)).replace("+", "-").replace("/", "_").replace("=", "");
    }

    @NonNull
    public static String e(@NonNull Date date, @NonNull Integer num) {
        String binaryString = Long.toBinaryString(date.getTime() / 100);
        StringBuilder sb2 = new StringBuilder();
        for (int iIntValue = num.intValue() - binaryString.length(); iIntValue > 0; iIntValue--) {
            sb2.append('0');
        }
        sb2.append(binaryString);
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0347 A[Catch: Exception -> 0x0360, JSONException -> 0x0367, TryCatch #10 {JSONException -> 0x0367, Exception -> 0x0360, blocks: (B:56:0x033c, B:58:0x0347, B:60:0x0358, B:65:0x036e, B:66:0x0376, B:68:0x037c, B:70:0x0390, B:72:0x0396, B:78:0x03a4), top: B:115:0x033c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String g(org.json.JSONObject r35, android.content.SharedPreferences.Editor r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 1223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a0.g(org.json.JSONObject, android.content.SharedPreferences$Editor, boolean, boolean):java.lang.String");
    }

    public static JSONObject i(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = new z.b(context).f91292b;
        if (!map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                if (!c.b.n(str)) {
                    Integer num = map.get(str);
                    if (Objects.equals(num, z.b.f91289d)) {
                        jSONObject.put(str, sharedPreferences.getInt(str, -1));
                    } else if (Objects.equals(num, z.b.f91290e)) {
                        jSONObject.put(str, sharedPreferences.getString(str, ""));
                    }
                }
            }
        }
        return jSONObject;
    }

    public static void j(SharedPreferences.Editor editor) {
        editor.remove("IABTCF_PublisherRestrictions1");
        editor.remove("IABTCF_PublisherRestrictions2");
        editor.remove("IABTCF_PublisherRestrictions3");
        editor.remove("IABTCF_PublisherRestrictions4");
        editor.remove("IABTCF_PublisherRestrictions5");
        editor.remove("IABTCF_PublisherRestrictions6");
        editor.remove("IABTCF_PublisherRestrictions7");
        editor.remove("IABTCF_PublisherRestrictions8");
        editor.remove("IABTCF_PublisherRestrictions9");
        editor.remove("IABTCF_PublisherRestrictions10");
        editor.apply();
    }

    public static void k(JSONObject jSONObject, SharedPreferences.Editor editor, String str, String str2, String str3, String str4, String str5) {
        editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, jSONObject.getInt("CmpId"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
        editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
        editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, jSONObject.getInt("UseNonStandardStacks"));
        editor.putString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, str);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, str3);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, str3);
        editor.putInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, jSONObject.getString("PublisherCC"));
        editor.putString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, str4);
        editor.putString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, str5);
    }

    public static boolean l(JSONArray jSONArray, Integer num) {
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
            } catch (JSONException e11) {
                OTLogger.a(6, "TCF2Encoder", "error while getting Array Integer : " + e11.getMessage());
            }
            if (jSONArray.getInt(i11) == num.intValue()) {
                return true;
            }
        }
        return false;
    }

    public static String m(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(Arrays.asList("A", "B", "C", m20.a.f49006c, "E", "F", "G", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "I", "J", "K", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "M", "N", "O", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Q", "R", m20.a.f49005b, "T", "U", "V", "W", "X", "Y", "Z"));
        for (int i11 = 0; i11 < upperCase.length(); i11++) {
            sb2.append(c(Integer.valueOf(arrayList.indexOf(String.valueOf(upperCase.charAt(i11)))), 6));
        }
        return sb2.toString();
    }

    public static String n(JSONArray jSONArray, Integer num) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < num.intValue()) {
            i11++;
            sb2.append(l(jSONArray, Integer.valueOf(i11)) ? "1" : com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        }
        return sb2.toString();
    }

    public static String o(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z11, boolean z12) {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(c(3, 3));
        jSONArray.put(n(jSONObject.getJSONArray("PurposesConsent"), 24));
        jSONArray.put(n(jSONObject.getJSONArray("PurposesLITransparency"), 24));
        int i11 = jSONObject.getInt("NumCustomPurposes");
        jSONArray.put(c(Integer.valueOf(i11), 6));
        if (z11) {
            str2 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
            str = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
        } else {
            str = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
            str2 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
        }
        if (i11 > 0) {
            jSONArray.put(n(jSONObject.getJSONArray("CustomPurposesConsent"), Integer.valueOf(i11)));
            editor.putString(str2, jSONArray.getString(jSONArray.length() - 1));
            if (z11 && z12) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, jSONArray.getString(jSONArray.length() - 1));
            }
            jSONArray.put(n(jSONObject.getJSONArray("CustomPurposesLITransparency"), Integer.valueOf(i11)));
            editor.putString(str, jSONArray.getString(jSONArray.length() - 1));
            if (z11 && z12) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, jSONArray.getString(jSONArray.length() - 1));
            }
        } else {
            editor.putString(str2, "");
            editor.putString(str, "");
            if (z11 && z12) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, "");
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, "");
            }
        }
        return d(jSONArray.toString().replace(",", "").replace("\"", "").replace("[", "").replace("]", ""));
    }

    public String f(JSONObject jSONObject, Context context) throws Throwable {
        SharedPreferences.Editor editorEdit;
        boolean z11;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = null;
        i.f fVar = null;
        try {
            editorEdit = defaultSharedPreferences.edit();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                z11 = false;
            }
            new z.b(context);
            if (z11) {
                sharedPreferences = fVar;
            }
            boolean z12 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false);
            boolean zContains = defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_TCSTRING);
            String str = g(jSONObject, editorEdit, z12, zContains) + "." + o(jSONObject, editorEdit, z12, zContains);
            editorEdit.putString(z12 ? OTGppKeys.IAB_GPP_TCFEU2_STRING : OTIABTCFKeys.IABTCF_TCSTRING, str);
            if (z12 && zContains) {
                editorEdit.putString(OTIABTCFKeys.IABTCF_TCSTRING, str);
            }
            editorEdit.apply();
            return str;
        } catch (Throwable th3) {
            th = th3;
            editor = editorEdit;
            if (editor != null) {
                editor.apply();
            }
            throw th;
        }
    }

    public JSONObject h(Context context) {
        i.f fVar;
        boolean z11;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        new z.b(context);
        if (z11) {
            sharedPreferences = fVar;
        }
        try {
            if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
                return i(context, defaultSharedPreferences);
            }
            for (String str : f26751b) {
                if (str.endsWith(".int")) {
                    String strReplace = str.replace(".int", "");
                    jSONObject.put(strReplace, defaultSharedPreferences.getInt(strReplace, -1));
                } else if (str.endsWith(".string")) {
                    String strReplace2 = str.replace(".string", "");
                    jSONObject.put(strReplace2, defaultSharedPreferences.getString(strReplace2, ""));
                }
            }
            return jSONObject;
        } catch (JSONException e11) {
            OTLogger.a(6, "TCF2Encoder", "error while getting all string : " + e11.getMessage());
            return jSONObject;
        }
    }
}
