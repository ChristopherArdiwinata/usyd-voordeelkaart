package g;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f30802a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.d f30803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f30804c;

    public c(@NonNull Context context) {
        this.f30803b = new i.d(context, "OTT_DEFAULT_USER");
        this.f30804c = context;
    }

    public void a(@NonNull String str, String str2) {
        if (c.b.n(str2)) {
            return;
        }
        this.f30802a.put(str, str2);
    }

    public void b(@NonNull JSONObject jSONObject, @NonNull String str, String str2, String str3) {
        String str4;
        a("InteractionType", str);
        a("Country", str2);
        if (!c.b.n(str3)) {
            JSONObject jSONObject2 = new JSONObject(str3);
            if (jSONObject2.has("InteractionType") || jSONObject2.has("Country")) {
                jSONObject2.remove("InteractionType");
                jSONObject2.remove("Country");
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.f30802a.put(next, jSONObject2.get(next));
                } catch (JSONException e11) {
                    OTLogger.a(6, "DsDataElementPayload", "Error on merging appendedCustomDSElements. Error msg = " + e11.getMessage());
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        Context context = this.f30804c;
        sb2.append(context.getApplicationInfo().loadLabel(context.getPackageManager()).toString());
        sb2.append("/");
        Context context2 = this.f30804c;
        try {
            str4 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            OTLogger.a(6, "DsDataElementPayload", "Error on getting Application versionName. Error msg = " + e12.getMessage());
            str4 = "";
        }
        sb2.append(str4);
        a("UserAgent", sb2.toString() + " " + System.getProperty("http.agent"));
        jSONObject.put("dsDataElements", this.f30802a);
        OTLogger.a(4, "DsDataElementPayload", "DS DataElement Object : " + jSONObject.getJSONObject("dsDataElements"));
    }
}
