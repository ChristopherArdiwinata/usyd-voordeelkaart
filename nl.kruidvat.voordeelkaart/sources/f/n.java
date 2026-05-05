package f;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f26792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f26793b;

    public n(@NonNull JSONObject jSONObject) {
        new JSONObject();
        this.f26792a = jSONObject;
    }

    public void a(@NonNull String str, boolean z11) {
        String str2;
        if (this.f26792a.has(str)) {
            try {
                JSONObject jSONObject = this.f26792a.getJSONObject(str);
                if (-1 != jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1)) {
                    jSONObject.put(OTVendorUtils.CONSENT_TYPE, z11 ? 1 : 0);
                    OTLogger.a(4, "GeneralVendors", "Consent updated for Vendor: " + str + " as " + z11);
                    return;
                }
                return;
            } catch (JSONException e11) {
                str2 = "error while updating Vendor status:" + e11;
            }
        } else {
            str2 = "Given Vendor ID " + str + " does not match with any existing vendors. Please check and pass the correct Vendor ID";
        }
        OTLogger.a(6, "GeneralVendors", str2);
    }
}
