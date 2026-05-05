package f;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f26790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f26791d;

    public m(@NonNull Context context) {
        this.f26791d = context;
    }

    public static void b(boolean z11, boolean z12, @NonNull i.e eVar) {
        String str;
        StringBuilder sb2;
        boolean zB = eVar.f35763b.b();
        boolean zC = eVar.f35763b.c();
        if (zB && zC) {
            JSONObject jSONObjectA = eVar.f35763b.a();
            new JSONObject();
            JSONArray jSONArrayNames = jSONObjectA.names();
            if (c.a.c(jSONArrayNames)) {
                jSONObjectA = null;
            } else {
                for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                    String string = jSONArrayNames.getString(i11);
                    if (jSONObjectA.has(string)) {
                        try {
                            JSONObject jSONObject = jSONObjectA.getJSONObject(string);
                            if (-1 != jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1)) {
                                jSONObject.put(OTVendorUtils.CONSENT_TYPE, z11 ? 1 : 0);
                                OTLogger.a(4, "GeneralVendors", "Consent updated for Vendor: " + string + " as " + z11);
                            }
                        } catch (JSONException e11) {
                            sb2 = new StringBuilder();
                            sb2.append("error while updating Vendor status:");
                            sb2.append(e11);
                            OTLogger.a(6, "GeneralVendors", sb2.toString());
                        }
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append("Given Vendor ID ");
                        sb2.append(string);
                        sb2.append(" does not match with any existing vendors. Please check and pass the correct Vendor ID");
                    }
                    OTLogger.a(6, "GeneralVendors", sb2.toString());
                }
            }
            if (z12) {
                OTLogger.a(4, "GeneralVendors", "General Vendors saved as :" + jSONObjectA);
                return;
            }
            if (jSONObjectA == null) {
                return;
            }
            eVar.f35763b.f35755a.a().edit().putString("OT_GENERAL_VENDORS", jSONObjectA.toString()).apply();
            str = "General Vendors saved as :" + jSONObjectA;
        } else {
            if (zC) {
                OTLogger.a(3, "GeneralVendors", "General Vendors consent not saved : No Vendors configured");
                return;
            }
            str = "General Vendors consent not saved : Vendor Opt-out disabled from admin settings";
        }
        OTLogger.a(4, "GeneralVendors", str);
    }

    @NonNull
    public m a() {
        try {
            JSONObject jSONObjectA = new s.r(this.f26791d).a();
            if (jSONObjectA.has("generalVendors")) {
                JSONObject jSONObject = jSONObjectA.getJSONObject("generalVendors");
                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                    this.f26788a = jSONObject2.optString("text");
                    this.f26790c = jSONObject2.optString("vendorListPrivacyPolicyText");
                    this.f26789b = jSONObject2.optString("vendorListLabelText");
                    return this;
                }
            }
            return this;
        } catch (JSONException e11) {
            OTLogger.a(6, "GeneralVendors", "Error while parsing General Vendor labels:" + e11);
            return this;
        }
    }
}
