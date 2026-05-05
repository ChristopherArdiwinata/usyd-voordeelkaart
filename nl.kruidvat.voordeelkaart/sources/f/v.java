package f;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.e f26805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f26806b;

    public v(@NonNull Context context) {
        this.f26806b = context;
        this.f26805a = new i.e(context);
    }

    public static void d(@NonNull JSONObject jSONObject, String str, boolean z11) {
        if (str != null) {
            int i11 = 0;
            while (i11 < str.length()) {
                int i12 = i11 + 1;
                jSONObject.put((z11 ? "IABV2_" : "ISFV2_") + i12, Integer.parseInt(str.substring(i11, i12)));
                i11 = i12;
            }
        }
    }

    public void a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                o oVar = new o(this.f26806b);
                oVar.b(1, jSONObject.optString("country"), jSONObject.optString("state"));
                oVar.b(3, jSONObject.optString("country"), jSONObject.optString("state"));
                OTLogger.a(2, "OTSDKMigration", "Saving Consent given location from Web SDK, country : " + jSONObject.optString("country") + "state : " + jSONObject.optString("state"));
            } catch (Exception e11) {
                OTLogger.a(3, "OTSDKMigration", "Error while migrating consent given location, err : " + e11.getMessage());
            }
        }
    }

    public void b(@NonNull JSONObject jSONObject) {
        this.f26805a.c(1);
        JSONObject jSONObject2 = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f26806b);
        SharedPreferences sharedPreferences = this.f26806b.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0);
        String string = defaultSharedPreferences.getString("optanonCookieConsentGroups", "");
        String string2 = defaultSharedPreferences.getString("completeOptanonCookie", "");
        String string3 = defaultSharedPreferences.getString("OTuserConsentGivenLocation", "");
        int i11 = sharedPreferences.getInt("OT_BANNER_SHOWN_TO_USER", -1);
        String string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "");
        String string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "");
        String string6 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "");
        String string7 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
        String string8 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
        try {
            JSONObject jSONObject3 = new JSONObject();
            if (!c.b.n(string)) {
                jSONObject3 = new JSONObject(string);
            }
            JSONArray jSONArray = new JSONArray(new JSONTokener(string2).nextValue().toString());
            int i12 = 0;
            while (true) {
                if (i12 >= jSONArray.length()) {
                    break;
                }
                if (jSONArray.getJSONObject(i12).optString("name", "").equals("OptanonAlertBoxClosed")) {
                    jSONObject2 = jSONArray.getJSONObject(i12);
                    break;
                }
                i12++;
            }
            JSONObject jSONObject4 = jSONObject2;
            e(jSONObject4);
            a(string3);
            c.b bVar = new c.b();
            if (bVar.a(this.f26806b) < 1 && i11 == 1) {
                bVar.f(this.f26806b, 1);
            }
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i13 = 0; i13 < jSONArrayNames.length(); i13++) {
                    jSONObject.put(jSONArrayNames.getString(i13), Integer.parseInt(jSONObject3.getString(jSONArrayNames.getString(i13))));
                }
            }
            c(jSONObject, string4, string5, string6, string7, string8, jSONObject4);
            if (this.f26805a.o() != 6) {
                this.f26805a.c(3);
            }
        } catch (JSONException e11) {
            this.f26805a.c(2);
            OTLogger.a(6, "OneTrust", "error while syncing data from Web SDK, err: " + e11.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(@androidx.annotation.NonNull org.json.JSONObject r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, @androidx.annotation.NonNull org.json.JSONObject r23) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.v.c(org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(@androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r6 = this;
            java.lang.String r0 = "value"
            boolean r1 = r7.has(r0)
            if (r1 == 0) goto L61
            java.lang.String r7 = r7.getString(r0)
            boolean r0 = c.b.n(r7)
            if (r0 != 0) goto L61
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd'T'HH:mm:ss"
            r0.<init>(r1)
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = j$.util.DesugarTimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            java.lang.String r1 = "OTSDKMigration"
            r2 = -1
            if (r7 == 0) goto L4d
            java.util.Date r7 = r0.parse(r7)     // Catch: java.text.ParseException -> L33
            if (r7 == 0) goto L4d
            long r4 = r7.getTime()     // Catch: java.text.ParseException -> L33
            goto L4e
        L33:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "Error while migrating consent given time, err : "
            r0.append(r4)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r7)
        L4d:
            r4 = r2
        L4e:
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L5b
            i.e r7 = r6.f26805a
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r7.l(r0)
        L5b:
            java.lang.String r7 = "Saving Consent given time from WebSDK"
            r0 = 2
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r7)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.v.e(org.json.JSONObject):void");
    }
}
