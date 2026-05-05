package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.d f26779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.e f26780b;

    public k(@NonNull Context context) {
        i.d dVar = new i.d(context, "OTT_DEFAULT_USER");
        this.f26779a = dVar;
        this.f26780b = new i.e(dVar);
    }

    @NonNull
    public String a() {
        return this.f26779a.a().getString("OTT_CONSENT_LOG_DATA", "");
    }

    public void b(int i11) {
        this.f26780b.f35762a.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", i11).apply();
    }

    public void c(@NonNull Context context, @NonNull String str) {
        i.f fVar;
        OTLogger.a(4, "consentLoggingDH", "override data subject identifier : " + str);
        JSONObject jSONObject = new JSONObject();
        if (this.f26780b.i().equals(str)) {
            return;
        }
        e(str);
        f();
        if (!c.b.n(a())) {
            jSONObject = new JSONObject(a());
        }
        if (jSONObject.length() > 0) {
            boolean z11 = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getInt("OTT_USER_CONSENT_STATUS", -1) == 1) {
                OTLogger.a(4, "consentLoggingDH", "Consent logging with overridden data subject identifier");
                if (jSONObject.getJSONObject("consentPayload").getJSONArray("purposes").length() > 0) {
                    new h.e(context).e("https://cookies2-ds.dev.otdev.org/request/v1/", jSONObject.getString("consentApi"), jSONObject.getJSONObject("consentPayload").toString(), 1);
                }
            }
        }
    }

    public void d(@NonNull g.a aVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("identifier", aVar.f30798b.f30801c);
        jSONObject.put("purposes", aVar.f30798b.f30800b);
        jSONObject.put("requestInformation", aVar.f30798b.f30799a);
        jSONObject2.put("consentApi", aVar.f30797a);
        jSONObject2.put("consentPayload", jSONObject);
        OTLogger.a(3, "consent data", "data" + jSONObject2);
        this.f26779a.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject2.toString()).apply();
        this.f26779a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        if (this.f26779a.a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
            return;
        }
        String string = this.f26779a.a().getString("OT_CL_DEFAULT_PAYLOAD", "");
        String string2 = this.f26779a.a().getString("OT_CL_DEFAULT_TRANSACTION_VALUES", "");
        JSONObject jSONObject3 = new JSONObject(string);
        jSONObject3.getJSONObject("consentPayload").put("purposes", new JSONArray(string2));
        OTLogger.a(3, "consentLoggingDH", "default payload " + jSONObject3);
        this.f26779a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject3.toString()).apply();
    }

    public void e(@NonNull String str) {
        this.f26780b.f35762a.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str).apply();
    }

    public void f() {
        try {
            if (c.b.n(a())) {
                return;
            }
            OTLogger.a(4, "consentLoggingDH", "setting DSID to Consent payload");
            JSONObject jSONObject = new JSONObject(a());
            String strI = this.f26780b.i();
            jSONObject.getJSONObject("consentPayload").put("identifier", strI);
            this.f26779a.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject.toString()).apply();
            if (this.f26779a.a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(this.f26779a.a().getString("OT_CL_DEFAULT_PAYLOAD", ""));
            jSONObject2.getJSONObject("consentPayload").put("identifier", strI);
            this.f26779a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        } catch (Exception e11) {
            OTLogger.a(6, "consentLoggingDH", "error while setting DSID to consent payload" + e11.getMessage());
        }
    }
}
