package i;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f35762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f35763b;

    public e(@NonNull Context context) {
        d dVar = new d(context, "OTT_DEFAULT_USER");
        this.f35762a = dVar;
        this.f35763b = new b(dVar);
    }

    public int a(@NonNull String str) {
        String str2;
        JSONObject jSONObject;
        if (f(str)) {
            return 1;
        }
        String string = this.f35762a.a().getString("OTT_CONSENT_STATUS", "");
        if (!c.b.n(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(string.toLowerCase(locale));
            } catch (JSONException unused) {
                jSONObject = null;
            }
            try {
                if (jSONObject.has(lowerCase)) {
                    return jSONObject.getInt(lowerCase);
                }
                return -1;
            } catch (JSONException unused2) {
                str2 = "error in json parsing for customGroup Value = " + jSONObject;
                OTLogger.a(4, "OTSPUtils", str2);
                return -1;
            }
        }
        str2 = "customGroup Value not set.";
        OTLogger.a(4, "OTSPUtils", str2);
        return -1;
    }

    public JSONObject b() {
        try {
            String string = this.f35762a.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
            if (!c.b.n(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e11.getMessage());
        }
        return null;
    }

    public void c(int i11) {
        this.f35762a.a().edit().putInt("OT_MIGRATION_STATUS", i11).apply();
    }

    public boolean d(@NonNull String str, String str2) {
        String str3;
        JSONObject jSONObject;
        if (str2 != null && !c.b.n(str2)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(str2.toLowerCase(locale));
            } catch (JSONException unused) {
                jSONObject = null;
            }
            try {
                return jSONObject.has(lowerCase);
            } catch (JSONException unused2) {
                str3 = "error in json parsing for customGroup Value = " + jSONObject;
                OTLogger.a(4, "OTSPUtils", str3);
                return false;
            }
        }
        str3 = "customGroup Value not set.";
        OTLogger.a(4, "OTSPUtils", str3);
        return false;
    }

    @NonNull
    public JSONObject e() {
        String string = this.f35762a.a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e11.getMessage());
            }
        }
        return new JSONObject();
    }

    public boolean f(@NonNull String str) {
        String string = this.f35762a.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (c.b.n(string)) {
            return false;
        }
        try {
            Locale locale = Locale.ENGLISH;
            return new JSONObject(string.toLowerCase(locale)).has(str.toLowerCase(locale));
        } catch (Exception e11) {
            OTLogger.a(6, "OTSPUtils", "Error in getting always active groups " + e11.getMessage());
            return false;
        }
    }

    @NonNull
    public JSONObject g() {
        String string = this.f35762a.a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e11.getMessage());
            }
        }
        return new JSONObject();
    }

    public void h(@NonNull String str) {
        Date dateD = c.b.d(str, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateD != null) {
            this.f35762a.a().edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateD.getTime()).apply();
            OTLogger.a(2, "TCStringDate", "Updating tc string Created date from profile sync value,Date = " + str + " , milliseconds = " + dateD.getTime());
        }
    }

    @NonNull
    public String i() {
        String string = this.f35762a.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        return string == null ? "" : string;
    }

    public void j(@NonNull String str) {
        Date dateD = c.b.d(str, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateD != null) {
            this.f35762a.a().edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateD.getTime()).apply();
            OTLogger.a(2, "TCStringDate", "Updating tc string updated date from profile sync value,Date = " + str + " , milliseconds = " + dateD.getTime());
        }
    }

    @NonNull
    public String k() {
        try {
            JSONObject jSONObjectG = g();
            return jSONObjectG.length() > 0 ? jSONObjectG.toString() : "";
        } catch (Exception e11) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e11.getMessage());
            return "";
        }
    }

    public void l(@NonNull String str) {
        OTLogger.a(4, "OTSPUtils", "Updating consent given time, timeStamp = " + str);
        this.f35762a.a().edit().putString("OTT_LAST_GIVEN_CONSENT", str).apply();
    }

    @NonNull
    public String m() {
        return this.f35762a.a().getString("OT_IAB_PURPOSES_TRANSLATED", "");
    }

    @NonNull
    public String n() {
        return this.f35762a.a().getString("OTT_LAST_GIVEN_CONSENT", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
    }

    public int o() {
        return this.f35762a.a().getInt("OT_MIGRATION_STATUS", 5);
    }

    @NonNull
    public JSONObject p() {
        try {
            String string = this.f35762a.a().getString("OT_MOBILE_DATA", "");
            if (!c.b.n(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e11.getMessage());
        }
        return new JSONObject();
    }

    @NonNull
    public String q() {
        String string = this.f35762a.a().getString("OT_TEMPLATE_TYPE", "");
        return c.b.n(string) ? "" : string;
    }

    public JSONObject r() {
        String string = this.f35762a.a().getString("OT_IAB_ACTIVE_VENDORLIST", null);
        if (c.b.n(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    public boolean s() {
        return this.f35762a.a().getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false);
    }

    public e(@NonNull d dVar) {
        this.f35762a = dVar;
        this.f35763b = new b(dVar);
    }
}
