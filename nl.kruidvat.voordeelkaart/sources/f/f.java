package f;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static JSONArray b(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray) {
        return jSONObject.has("consentPayload") ? jSONObject.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray;
    }

    public static void e(@NonNull String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArrayB = b(jSONObject, jSONArray);
            JSONArray jSONArrayB2 = b(jSONObject2, jSONArray2);
            for (int i11 = 0; i11 < jSONArrayB.length(); i11++) {
                Locale locale = Locale.ENGLISH;
                if (str.toLowerCase(locale).equals(jSONArrayB.getJSONObject(i11).getString("Id").toLowerCase(locale))) {
                    jSONArrayB.remove(i11);
                }
                if (str.toLowerCase(locale).equals(jSONArrayB2.getJSONObject(i11).getString("Id").toLowerCase(locale))) {
                    jSONArrayB2.remove(i11);
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "exception while removing no toggle purposes from saved Consent data" + e11.toString());
        }
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull JSONArray jSONArray) {
        if (jSONObject2.has(str)) {
            String string = jSONObject2.getString(str);
            jSONObject2.remove(str);
            if (jSONObject.has(string)) {
                jSONObject.remove(string);
            }
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                if (string.equals(jSONArray.getString(i11))) {
                    jSONArray.remove(i11);
                }
            }
        }
    }

    public static boolean h(JSONObject jSONObject, String str) {
        if (!c.b.n(str)) {
            try {
                JSONArray jSONArrayNames = new JSONObject(str).names();
                if (jSONArrayNames == null) {
                    return true;
                }
                for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                    jSONObject.put(jSONArrayNames.getString(i11).toLowerCase(), -1);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "AppDataUtils", "checkAndUpdateConsentMap: " + e11);
            }
        }
        return false;
    }

    public static boolean i(@NonNull JSONObject jSONObject, boolean z11) {
        if (jSONObject.optBoolean("IsIabPurpose") && jSONObject.optString("Status", "").contains("always")) {
            return true;
        }
        return !z11 ? jSONObject.optBoolean("HasConsentOptOut") : jSONObject.optBoolean("HasConsentOptOut") || jSONObject.optBoolean("HasLegIntOptOut");
    }

    @NonNull
    public String a(@NonNull i.d dVar) {
        String string = dVar.a().getString("OT_TEMPLATE_TYPE", "");
        return c.b.n(string) ? "" : string;
    }

    public void c(SharedPreferences sharedPreferences, boolean z11, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, boolean z12) {
        if (!z11 || !z12 || c.a.c(jSONArray)) {
            OTLogger.a(3, "OneTrust", "No changes in purpose toggle configurations found");
            return;
        }
        String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "{}");
        String string2 = sharedPreferences.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "{}");
        String string3 = sharedPreferences.getString("OTT_CONSENTABLE_PARENT_GROUPS", "{}");
        String string4 = sharedPreferences.getString("OTT_CONSENT_LOG_DATA", "{}");
        String string5 = sharedPreferences.getString("OT_CL_DEFAULT_PAYLOAD", "{}");
        try {
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObject2 = new JSONObject(string2);
            JSONArray jSONArray3 = new JSONArray(string3);
            JSONObject jSONObject3 = new JSONObject(string4);
            JSONObject jSONObject4 = new JSONObject(string5);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string6 = jSONArray.getString(i11);
                f(jSONObject, jSONObject2, string6, jSONArray3);
                e(string6, jSONObject3, jSONObject4);
            }
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                String string7 = jSONArray.getString(i12);
                f(jSONObject, jSONObject2, string7, jSONArray3);
                d(string7, jSONObject3);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("OTT_CONSENT_STATUS", jSONObject.toString());
            editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject2.toString());
            editorEdit.putString("OTT_PARENT_GROUPS", jSONArray3.toString());
            editorEdit.putString("OTT_CONSENT_LOG_DATA", jSONObject3.toString());
            editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", jSONObject4.toString());
            editorEdit.apply();
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "exception while removing no toggle purposes from saved Data " + e11.toString());
        }
    }

    public void d(@NonNull String str, @NonNull JSONObject jSONObject) {
        try {
            JSONArray jSONArrayB = b(jSONObject, new JSONArray());
            for (int i11 = 0; i11 < jSONArrayB.length(); i11++) {
                if (str.equalsIgnoreCase(jSONArrayB.getJSONObject(i11).getString("Id"))) {
                    jSONArrayB.getJSONObject(i11).put("TransactionType", "OPT_OUT");
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "exception while changing no  LI toggle purposes from saved Consent data" + e11.toString());
        }
    }

    public boolean g(@NonNull JSONObject jSONObject) {
        return jSONObject.optString("IabType").equals("IAB2");
    }

    public boolean j(@NonNull i.d dVar) {
        return "IAB2".equalsIgnoreCase(a(dVar));
    }
}
