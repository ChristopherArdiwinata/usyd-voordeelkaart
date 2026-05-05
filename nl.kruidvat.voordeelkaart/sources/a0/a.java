package a0;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f459a;

    public a(@NonNull Context context) {
        this.f459a = context;
    }

    @NonNull
    public static Map<String, Integer> a(@NonNull JSONObject jSONObject, JSONObject jSONObject2, @NonNull z.d dVar) {
        int iA;
        int iA2;
        if (jSONObject.optBoolean("knownChildApplicable")) {
            iA = dVar.a(jSONObject2.optString("knownChildSell"));
            iA2 = dVar.a(jSONObject2.optString("knownChildSharePI"));
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA));
        map.put("knownChildShare", Integer.valueOf(iA2));
        return map;
    }

    public static void c(Map<String, Integer> map, StringBuilder sb2, String[] strArr) {
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb2.append(z.f.a(num.intValue(), 2));
            }
        }
    }

    public void b() {
        String str = "";
        try {
            Context context = this.f459a;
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
                if ("CPRA".equalsIgnoreCase(str)) {
                    String strD = d();
                    OTLogger.a(4, "OneTrust", "Gpp - California/CPRA String : " + strD);
                    if (c.b.n(strD)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f459a).edit().putString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strD).apply();
                }
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "compute California/CPRA String failed:" + e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01db  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String d() {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.d():java.lang.String");
    }
}
