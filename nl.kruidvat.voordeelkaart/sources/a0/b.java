package a0;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f460a;

    public b(@NonNull Context context) {
        this.f460a = context;
    }

    public void a() {
        String str = "";
        try {
            Context context = this.f460a;
            i.d dVar = new i.d(context, "OTT_DEFAULT_USER");
            i.d dVar2 = new i.d(context, "OTT_DEFAULT_USER");
            new z.b(context);
            if (dVar2.a().getBoolean("OT_GPP_IS_ENABLED", false)) {
                String string = dVar.a().getString("OT_TEMPLATE_TYPE", "");
                if (!c.b.n(string)) {
                    str = string;
                }
                if (dVar.a().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    str = "USNATIONAL";
                }
                if ("COLORADO".equalsIgnoreCase(str)) {
                    String strB = b();
                    OTLogger.a(4, "OneTrust", "Gpp - CPA (Colorado) String : " + strB);
                    if (c.b.n(strB)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f460a).edit().putString(OTGppKeys.IAB_GPP_USCO_STRING, strB).apply();
                }
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "computeColoradoString failed:" + e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b() {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.b.b():java.lang.String");
    }
}
