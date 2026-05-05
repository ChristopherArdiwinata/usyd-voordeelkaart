package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f26778b;

    public j(@NonNull Context context) {
        i.f fVar;
        this.f26777a = context;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f26778b = z11 ? fVar : sharedPreferences;
    }

    public void a(@NonNull JSONObject jSONObject, boolean z11) {
        String string = this.f26778b.getString("OTT_CONSENT_LOG_DATA", "");
        String string2 = this.f26778b.getString("OT_CL_DEFAULT_PAYLOAD", "");
        String str = "consentLogging not initialized.";
        if (!c.b.n(string)) {
            if (!z11 || !new OTPublishersHeadlessSDK(this.f26777a).shouldShowBanner()) {
                try {
                    JSONObject jSONObject2 = new JSONObject(string);
                    if (b(jSONObject2, jSONObject, z11)) {
                        i.d dVar = new i.d(this.f26777a, "OTT_DEFAULT_USER");
                        new i.e(dVar);
                        dVar.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject2.toString()).apply();
                        String string3 = jSONObject2.getString("consentApi");
                        String string4 = jSONObject2.getJSONObject("consentPayload").toString();
                        OTLogger.a(4, "ConsentLogging", "payloadObj" + string4);
                        OTLogger.a(4, "ConsentLogging", "consent obj" + jSONObject2);
                        new h.e(this.f26777a).e("https://cookies2-ds.dev.otdev.org/request/v1/", string3, string4, 1);
                        return;
                    }
                    return;
                } catch (JSONException e11) {
                    OTLogger.a(6, "ConsentLogging", "error in reading old consent data. error - " + e11.getMessage());
                    return;
                }
            }
            try {
                if (c.b.n(string2)) {
                    OTLogger.a(5, "ConsentLogging", "consentLogging not initialized.");
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(string2);
                OTLogger.a(4, "ConsentLogging", "payloadObj default" + jSONObject3.getJSONObject("consentPayload"));
                OTLogger.a(4, "ConsentLogging", "consent obj default" + jSONObject3);
                new h.e(this.f26777a).e("https://cookies2-ds.dev.otdev.org/request/v1/", jSONObject3.getString("consentApi"), jSONObject3.getJSONObject("consentPayload").toString(), 1);
                return;
            } catch (JSONException e12) {
                str = "Error while logging consent for default values." + e12.getMessage();
            }
        }
        OTLogger.a(5, "ConsentLogging", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(@androidx.annotation.NonNull org.json.JSONObject r20, @androidx.annotation.NonNull org.json.JSONObject r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.j.b(org.json.JSONObject, org.json.JSONObject, boolean):boolean");
    }
}
