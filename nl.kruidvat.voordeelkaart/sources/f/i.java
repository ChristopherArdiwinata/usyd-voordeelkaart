package f;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static int a(@NonNull JSONObject jSONObject, int i11, @NonNull JSONObject jSONObject2, boolean z11, t tVar, i.d dVar) {
        JSONArray jSONArray = jSONObject2.getJSONArray("SubGroups");
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i14);
            if (jSONObject3.optString("Status", "").startsWith("always")) {
                i13++;
                i12++;
            } else {
                String strOptString = jSONObject3.optString("CustomGroupId", "-1");
                int i15 = (!z11 || tVar == null || dVar == null) ? jSONObject.has(strOptString) ? jSONObject.getInt(strOptString) : -1 : tVar.a(t.p(strOptString), "purposeLegitimateInterests", "active", dVar, false);
                if (i15 == 0) {
                    return 0;
                }
                if (i15 < 0) {
                    i13++;
                }
            }
        }
        if (i12 > 0) {
            if (i12 != jSONArray.length()) {
                return 1;
            }
        } else if (i13 != jSONArray.length()) {
            return 1;
        }
        return i11;
    }

    public static boolean d(JSONObject jSONObject, boolean z11) {
        return jSONObject != null ? jSONObject.getBoolean("PAllowLI") : z11;
    }

    public void b(@NonNull JSONArray jSONArray, @NonNull t tVar, @NonNull i.d dVar) {
        try {
            String string = dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject = new JSONObject();
            if (!c.b.n(string)) {
                jSONObject = new JSONObject(string);
            }
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                if (jSONObject2.has("SubGroups")) {
                    String strOptString = jSONObject2.optString("CustomGroupId", "-1");
                    int iA = tVar.a(t.p(strOptString), "purposeLegitimateInterests", "active", dVar, false);
                    int iA2 = a(new JSONObject(), iA, jSONObject2, true, tVar, dVar);
                    if (jSONObject.has("purposeLegitimateInterests")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("purposeLegitimateInterests");
                        if (iA >= 0 && iA != iA2) {
                            jSONObject3.put(t.p(strOptString), iA2);
                            jSONObject.put("purposeLegitimateInterests", jSONObject3);
                            OTLogger.a(3, "OneTrust", "setting LI status of " + strOptString + " to " + iA2 + "as per status configured for its subgroups");
                        }
                    }
                }
            }
            dVar.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while setting default LI status of parent category,err: " + e11.toString());
        }
    }

    public void c(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        int i11 = 0;
        while (i11 < jSONArray.length()) {
            try {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                if (jSONObject3.has("SubGroups") && jSONObject3.has("CustomGroupId") && !jSONObject3.getString("Status").contains("always")) {
                    String string = jSONObject3.getString("CustomGroupId");
                    int i12 = jSONObject.getInt(string);
                    jSONObject2 = jSONObject;
                    int iA = a(jSONObject2, i12, jSONObject3, false, null, null);
                    if (i12 >= 0 && i12 != iA) {
                        jSONObject2.put(string, iA);
                        OTLogger.a(3, "OneTrust", "setting consent status of " + string + " to " + iA + "as per status configured for its subgroups");
                    }
                } else {
                    jSONObject2 = jSONObject;
                }
                i11++;
                jSONObject = jSONObject2;
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while setting default consent status of parent category,err: " + e11.toString());
                return;
            }
        }
    }
}
