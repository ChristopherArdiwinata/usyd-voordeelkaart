package a0;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f462a;

    public d(@NonNull Context context) {
        this.f462a = context;
    }

    public void a() {
        String str = "";
        try {
            Context context = this.f462a;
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
                if ("USNATIONAL".equalsIgnoreCase(str)) {
                    String strB = b();
                    OTLogger.a(4, "OneTrust", "Gpp - US NATIONAL String : " + strB);
                    if (c.b.n(strB)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f462a).edit().putString(OTGppKeys.IAB_GPP_US_NAT_STRING, strB).apply();
                }
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "computeUSNationalString failed:" + e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b() {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.d.b():java.lang.String");
    }
}
