package a0;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f464a;

    public f(@NonNull Context context) {
        this.f464a = context;
    }

    @NonNull
    public static StringBuilder a(@NonNull JSONObject jSONObject, JSONObject jSONObject2, @NonNull z.d dVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (jSONObject.optBoolean("sensitiveDataProcessApplicable")) {
            iA = dVar.a(jSONObject2.optString("race"));
            iA3 = dVar.a(jSONObject2.optString("religion"));
            iA4 = dVar.a(jSONObject2.optString("health"));
            iA5 = dVar.a(jSONObject2.optString("sexualOrientation"));
            iA6 = dVar.a(jSONObject2.optString("immigration"));
            iA7 = dVar.a(jSONObject2.optString("genetic"));
            iA8 = dVar.a(jSONObject2.optString("biometric"));
            iA2 = dVar.a(jSONObject2.optString("geolocation"));
        } else {
            iA = 0;
            iA2 = 0;
            iA3 = 0;
            iA4 = 0;
            iA5 = 0;
            iA6 = 0;
            iA7 = 0;
            iA8 = 0;
        }
        HashMap map = new HashMap();
        map.put("sdp1", Integer.valueOf(iA));
        map.put("sdp2", Integer.valueOf(iA3));
        map.put("sdp3", Integer.valueOf(iA4));
        map.put("sdp4", Integer.valueOf(iA5));
        map.put("sdp5", Integer.valueOf(iA6));
        map.put("sdp6", Integer.valueOf(iA7));
        map.put("sdp7", Integer.valueOf(iA8));
        map.put("sdp8", Integer.valueOf(iA2));
        return z.d.d(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8"});
    }

    public void b() {
        String str = "";
        try {
            Context context = this.f464a;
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
                if ("CDPA".equalsIgnoreCase(str)) {
                    String strC = c();
                    OTLogger.a(4, "OneTrust", "Gpp - CDPA (Virginia) String : " + strC);
                    if (c.b.n(strC)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f464a).edit().putString(OTGppKeys.IAB_GPP_USVA_STRING, strC).apply();
                }
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "computeVirginiaString failed:" + e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c() {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.f.c():java.lang.String");
    }
}
