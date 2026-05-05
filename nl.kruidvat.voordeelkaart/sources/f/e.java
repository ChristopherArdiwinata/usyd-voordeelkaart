package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.d f26772a;

    public e(@NonNull i.d dVar) {
        this.f26772a = dVar;
    }

    public static void a(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i11, boolean z11) {
        if (!(jSONObject.getBoolean("IsIabPurpose") && jSONObject.getBoolean("ShowInPopup") && f.i(jSONObject, z11)) && jSONObject.getJSONArray("FirstPartyCookies").length() <= 0) {
            return;
        }
        if (jSONArray.getJSONObject(i11).has("SubGroups")) {
            jSONArray.getJSONObject(i11).getJSONArray("SubGroups").put(jSONObject);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject);
        jSONArray.getJSONObject(i11).put("SubGroups", jSONArray2);
    }

    public static void c(@NonNull JSONObject jSONObject, boolean z11) {
        JSONArray jSONArray = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            if (!jSONArray.getJSONObject(i11).getString("Parent").isEmpty()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                String string = jSONArray.getJSONObject(i11).getString("Parent");
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    try {
                        if (string.equals(jSONArray.getJSONObject(i12).optString("CustomGroupId"))) {
                            a(jSONArray, jSONObject2, i12, z11);
                        }
                    } catch (JSONException e11) {
                        OTLogger.a(6, "AppDataParser", "error while moving subgroups with err = " + e11.getMessage());
                    }
                }
            }
        }
    }

    public void b(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray, @NonNull Context context) {
        String str;
        g.a aVar = new g.a();
        g.b bVar = new g.b();
        if (jSONObject.getJSONObject("culture").getJSONObject("CommonData").has("ConsentIntegration")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture").getJSONObject("CommonData").getJSONObject("ConsentIntegration");
            if (jSONObject2.optString("ConsentApi") != null) {
                i.d dVar = new i.d(context, "OTT_DEFAULT_USER");
                String str2 = "";
                String string = dVar.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string == null) {
                    string = "";
                }
                if (c.b.n(string)) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    String string2 = sharedPreferences.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (c.b.n(string2)) {
                        string2 = UUID.randomUUID().toString();
                        sharedPreferences.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string2).apply();
                    }
                    str2 = string2;
                    dVar.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str2).apply();
                    dVar.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                } else {
                    String string3 = dVar.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string3 != null) {
                        str2 = string3;
                    }
                }
                bVar.f30801c = str2;
                bVar.f30800b = jSONArray;
                bVar.f30799a = jSONObject2.optString("RequestInformation");
                aVar.f30797a = jSONObject2.optString("ConsentApi");
                aVar.f30798b = bVar;
                try {
                    new k(context).d(aVar);
                    return;
                } catch (Exception unused) {
                    str = "could not construct consent logging data";
                }
            } else {
                str = "error while constructing consent payload";
            }
            OTLogger.a(4, "AppDataParser", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(boolean r17, @androidx.annotation.NonNull android.content.SharedPreferences r18, @androidx.annotation.NonNull org.json.JSONObject r19, @androidx.annotation.NonNull android.content.Context r20, i.e r21) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.e.d(boolean, android.content.SharedPreferences, org.json.JSONObject, android.content.Context, i.e):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(boolean r9, @androidx.annotation.NonNull android.content.SharedPreferences r10, @androidx.annotation.NonNull org.json.JSONObject r11, @androidx.annotation.NonNull android.content.Context r12, @androidx.annotation.NonNull i.e r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.e.e(boolean, android.content.SharedPreferences, org.json.JSONObject, android.content.Context, i.e, boolean, boolean):void");
    }

    public void f(boolean z11, @NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, @NonNull g.d dVar) {
        if (jSONObject.has("DomainData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("DomainData");
            g(z11, "culture data : ", jSONObject2.toString());
            sharedPreferences.edit().putString("OTT_CULTURE_DOMAIN_DATA", jSONObject2.toString()).apply();
            if (jSONObject2.has("LastReconsentDate") && dVar.a() == -1) {
                String string = !jSONObject2.isNull("LastReconsentDate") ? jSONObject2.get("LastReconsentDate").toString() : "";
                OTLogger.a(4, "ShowBanner", "Initializing the last re-consent date to - " + string);
                if (c.b.n(string) || jSONObject2.isNull("LastReconsentDate")) {
                    dVar.f30806b.edit().putString("OTT_LAST_RE_CONSENT_DATE", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2).apply();
                } else {
                    dVar.b(string);
                }
            }
        }
    }

    public void g(boolean z11, @NonNull String str, @NonNull String str2) {
        if (z11) {
            OTLogger.a(3, "AppDataParser", str + str2);
        }
    }
}
