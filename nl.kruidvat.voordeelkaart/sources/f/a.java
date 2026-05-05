package f;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void c(@NonNull i.d dVar, @NonNull JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has("IabV2Data") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("IabV2Data")) != null && jSONObjectOptJSONObject.has("vendorListVersion")) {
            dVar.a().edit().putInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", Integer.parseInt(jSONObjectOptJSONObject.optString("vendorListVersion"))).apply();
        }
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        String str2;
        OTLogger.a(2, "VendorUtils", "getting details of " + str + "from GVL");
        JSONArray jSONArray = new JSONArray();
        if (str.equals("legIntPurposes") || str.equals("flexiblePurposes")) {
            OTLogger.a(2, "VendorUtils", "contains legIntPurposes/flexiblePurposes details");
            str2 = "purposes";
        } else {
            str2 = str;
        }
        for (int i11 = 0; i11 < jSONObject2.getJSONArray(str).length(); i11++) {
            jSONArray.put(jSONObject.getJSONObject(str2).get(jSONObject2.getJSONArray(str).get(i11).toString()));
        }
        jSONObject2.put(str, jSONArray);
    }

    public JSONObject a(@NonNull Context context, int i11, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        i.e eVar = new i.e(context);
        String strM = eVar.m();
        boolean zG = g(eVar.g());
        if (c.b.n(strM)) {
            e(eVar.g(), eVar);
            strM = eVar.m();
        }
        if (c.b.n(strM)) {
            OTLogger.a(5, "VendorUtils", "Empty Vendor List to fetch Details");
            return null;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(strM);
            if (jSONObject2.getJSONArray("purposes").length() > 0) {
                f(jSONObject3, jSONObject2, "purposes");
            }
            if (jSONObject2.getJSONArray("legIntPurposes").length() > 0 && zG) {
                f(jSONObject3, jSONObject2, "legIntPurposes");
            } else if (!zG) {
                jSONObject2.put("legIntPurposes", new JSONArray());
            }
            if (jSONObject2.getJSONArray("specialFeatures").length() > 0) {
                f(jSONObject3, jSONObject2, "specialFeatures");
            }
            if (jSONObject2.getJSONArray("specialPurposes").length() > 0) {
                f(jSONObject3, jSONObject2, "specialPurposes");
            }
            if (jSONObject2.getJSONArray("features").length() > 0) {
                f(jSONObject3, jSONObject2, "features");
            }
            if (jSONObject2.getJSONArray("flexiblePurposes").length() > 0) {
                f(jSONObject3, jSONObject2, "flexiblePurposes");
            }
            OTLogger.a(4, "VendorUtils", "Vendor details for ID " + i11 + " : " + jSONObject2);
            return jSONObject2;
        } catch (Exception e11) {
            OTLogger.a(6, "VendorUtils", "Could not fetch Vendor details for ID " + i11 + " : " + e11.getMessage());
            return null;
        }
    }

    @NonNull
    public JSONObject b(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", str);
        jSONObject2.put("name", str2);
        jSONObject.put(str, jSONObject2);
        return jSONObject;
    }

    public void d(@NonNull i.e eVar, @NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject6 = jSONArray.getJSONObject(i11);
            if (jSONObject6.getBoolean("IsIabPurpose")) {
                String strP = t.p(jSONObject6.optString("CustomGroupId", "-1"));
                String string = jSONObject6.getString("Type");
                String string2 = jSONObject6.getString("GroupName");
                if (string.equals("IAB2_PURPOSE")) {
                    jSONObject4 = b(jSONObject4, strP, string2);
                }
                if (string.equals("IAB2_FEATURE")) {
                    jSONObject2 = b(jSONObject2, strP, string2);
                }
                if (string.equals("IAB2_SPL_PURPOSE")) {
                    jSONObject5 = b(jSONObject5, strP, string2);
                }
                if (string.equals("IAB2_SPL_FEATURE")) {
                    jSONObject3 = b(jSONObject3, strP, string2);
                }
            }
        }
        jSONObject.put("features", jSONObject2);
        jSONObject.put("purposes", jSONObject4);
        jSONObject.put("specialFeatures", jSONObject3);
        jSONObject.put("specialPurposes", jSONObject5);
        eVar.f35762a.a().edit().putString("OT_IAB_PURPOSES_TRANSLATED", jSONObject.toString()).apply();
    }

    public void e(JSONObject jSONObject, @NonNull i.e eVar) {
        if (jSONObject.length() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("Groups");
            if (c.a.c(jSONArray)) {
                return;
            }
            d(eVar, jSONArray);
        } catch (JSONException e11) {
            OTLogger.a(6, "VendorUtils", "error while constructing IAB purposes object, err:" + e11.toString());
        }
    }

    public boolean g(@NonNull JSONObject jSONObject) {
        if (jSONObject.isNull("LegIntSettings") || !jSONObject.getJSONObject("LegIntSettings").has("PAllowLI")) {
            return true;
        }
        return jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
    }
}
