package h;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import f.s;
import f.t;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {
    public void a(@NonNull Context context, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4 = jSONObject.has("otData") ? jSONObject.getJSONObject("otData") : null;
        if (jSONObject.has("vendorListData")) {
            JSONObject jSONObject5 = jSONObject.getJSONObject("vendorListData");
            jSONObject3 = jSONObject5.has("iabData") ? jSONObject5.getJSONObject("iabData") : null;
            jSONObject2 = jSONObject5.has("googleData") ? jSONObject5.getJSONObject("googleData") : null;
        } else {
            jSONObject2 = null;
            jSONObject3 = null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "") == null) {
            String string = sharedPreferences.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (c.b.n(string)) {
                string = UUID.randomUUID().toString();
                sharedPreferences.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
            }
            sharedPreferences.edit().putString("OT_ACTIVE_PROFILE_ID", string.toLowerCase(Locale.US)).apply();
        }
        if (jSONObject4 != null) {
            new e(context).d(null, jSONObject4.toString(), null, null, oTPublishersHeadlessSDK, false);
        }
        if (jSONObject3 != null) {
            new t(context).j(context, jSONObject3.toString());
        }
        if (jSONObject2 != null) {
            new s(context).d(context, jSONObject2.toString());
        }
    }
}
