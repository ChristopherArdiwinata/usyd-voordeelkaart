package g;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.x;
import i.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f30806b;

    public d(@NonNull Context context) {
        f fVar;
        this.f30805a = context;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f30806b = z11 ? fVar : sharedPreferences;
    }

    public long a() {
        String string = this.f30806b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1L));
        if (!c.b.n(string)) {
            return Long.parseLong(string);
        }
        OTLogger.a(4, "ShowBanner", "Last re-consent date not initialized, it will be set once OT SDK initialized.");
        return -1L;
    }

    public void b(@NonNull String str) {
        this.f30806b.edit().putString("OTT_LAST_RE_CONSENT_DATE", str).apply();
    }

    public boolean c(@NonNull JSONObject jSONObject) {
        String str;
        if (!jSONObject.has("LastReconsentDate")) {
            return false;
        }
        String string = !jSONObject.isNull("LastReconsentDate") ? jSONObject.get("LastReconsentDate").toString() : null;
        if (!c.b.n(string) && !jSONObject.isNull("LastReconsentDate")) {
            long j11 = Long.parseLong(string);
            String string2 = this.f30806b.getString("OTT_LAST_GIVEN_CONSENT", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
            long j12 = c.b.n(string2) ? 0L : Long.parseLong(string2);
            long jA = a();
            if (j12 == 0 || j11 <= j12) {
                str = (j12 == 0 && jA != -1 && j11 > jA) ? "Reconsent Status: Show Banner is enabled for current geolocation rule and previous lastReconsentDateFromServer is older than lastReconsentDateFromServer" : "Reconsent Status: Show Banner is enabled for current geolocation rule and user consent is older than lastReconsentDateFromServer";
            }
            OTLogger.a(4, "ShowBanner", str);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[Catch: Exception -> 0x0062, TRY_LEAVE, TryCatch #2 {Exception -> 0x0062, blocks: (B:9:0x0050, B:11:0x005c, B:18:0x0082, B:20:0x0088, B:17:0x007d, B:16:0x0065), top: B:153:0x0050, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int d(org.json.JSONObject r24) {
        /*
            Method dump skipped, instruction units count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g.d.d(org.json.JSONObject):int");
    }
}
