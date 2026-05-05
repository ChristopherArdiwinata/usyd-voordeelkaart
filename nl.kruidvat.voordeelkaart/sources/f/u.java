package f;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f26801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f26802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i.e f26803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i.d f26804d;

    public u(@NonNull Context context) {
        this.f26802b = context;
        this.f26803c = new i.e(context);
        this.f26804d = new i.d(context, "OTT_DEFAULT_USER");
        this.f26801a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static int a(String str, int i11, int i12) {
        if (str == null || c.b.n(str) || i11 <= 0 || i11 > i12) {
            return 0;
        }
        return Integer.parseInt(String.valueOf(str.charAt(i11 - 1)));
    }

    public static void e(String str, JSONObject jSONObject, int i11, int i12, int i13) {
        while (i11 <= i13) {
            jSONObject.put(String.valueOf(i11), a(str, i11, i12));
            i11++;
        }
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull SharedPreferences.Editor editor, @NonNull String str, @NonNull String str2) {
        if (jSONObject.has(str)) {
            editor.putString(str2, jSONObject.getString(str));
        }
    }

    public static boolean h(String str, int i11, @NonNull JSONObject jSONObject, int i12, @NonNull String str2) {
        int iA;
        int iOptInt = jSONObject.optInt(str2, -1);
        if (iOptInt < 0 || (iA = a(str, i12, i11)) == iOptInt) {
            return false;
        }
        jSONObject.put(str2, iA);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x000d, B:5:0x001d, B:12:0x0044, B:14:0x004a, B:11:0x003f, B:10:0x0026), top: B:26:0x000d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            r5 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            android.content.Context r2 = r5.f26802b
            i.d r3 = new i.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            android.content.SharedPreferences r2 = r3.a()     // Catch: java.lang.Exception -> L23
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r2 = r2.getString(r3, r1)     // Catch: java.lang.Exception -> L23
            boolean r3 = c.b.n(r2)     // Catch: java.lang.Exception -> L23
            if (r3 != 0) goto L3f
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L23 org.json.JSONException -> L25
            r3.<init>(r2)     // Catch: java.lang.Exception -> L23 org.json.JSONException -> L25
            goto L44
        L23:
            r2 = move-exception
            goto L4f
        L25:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L23
            r3.<init>()     // Catch: java.lang.Exception -> L23
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch: java.lang.Exception -> L23
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Exception -> L23
            r3.append(r2)     // Catch: java.lang.Exception -> L23
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L23
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)     // Catch: java.lang.Exception -> L23
        L3f:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L23
            r3.<init>()     // Catch: java.lang.Exception -> L23
        L44:
            int r2 = r3.length()     // Catch: java.lang.Exception -> L23
            if (r2 <= 0) goto L68
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L23
            goto L68
        L4f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)
        L68:
            boolean r0 = c.b.n(r1)
            if (r0 == 0) goto L6f
            goto L97
        L6f:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r1)
            g.d r1 = new g.d
            android.content.Context r2 = r5.f26802b
            r1.<init>(r2)
            boolean r1 = r1.c(r0)
            if (r1 == 0) goto L97
            f.d r1 = new f.d
            android.content.Context r2 = r5.f26802b
            r1.<init>(r2)
            java.lang.String r2 = "Groups"
            org.json.JSONArray r0 = r0.getJSONArray(r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r3 = 0
            r1.k(r0, r3, r2)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.u.b():void");
    }

    public void c(String str, String str2) {
        int length = !c.b.n(str) ? str.length() : -1;
        int length2 = c.b.n(str2) ? -1 : str2.length();
        JSONObject jSONObjectR = this.f26803c.r();
        if (jSONObjectR == null) {
            OTLogger.a(4, "IABTCStringParser", "Empty vendor array, not updating the vendor status. Vendor status will be updated once vendor details fetched.");
            return;
        }
        Iterator<String> itKeys = jSONObjectR.keys();
        boolean z11 = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject = jSONObjectR.getJSONObject(next);
            int i11 = jSONObject.getInt("id");
            boolean zH = h(str, length, jSONObject, i11, OTVendorUtils.CONSENT_TYPE);
            boolean zH2 = h(str2, length2, jSONObject, i11, OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (zH || zH2) {
                jSONObjectR.put(next, jSONObject);
                z11 = true;
            }
        }
        if (z11) {
            this.f26804d.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObjectR.toString()).apply();
        }
    }

    public void d(String str, String str2, String str3) {
        int length = -1;
        int length2 = (str == null || c.b.n(str)) ? -1 : str.length();
        int length3 = (str2 == null || c.b.n(str2)) ? -1 : str2.length();
        if (str3 != null && !c.b.n(str3)) {
            length = str3.length();
        }
        String string = this.f26803c.f35762a.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = !c.b.n(string) ? new JSONObject(string) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        e(str, jSONObject2, 1, length2, 10);
        e(str2, jSONObject3, 2, length3, 10);
        e(str3, jSONObject4, 1, length, 2);
        jSONObject.put("purposes", jSONObject2);
        jSONObject.put("purposeLegitimateInterests", jSONObject3);
        jSONObject.put("special_feature_opt_ins", jSONObject4);
        this.f26804d.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
    }

    public boolean g(@NonNull String str) {
        if ("IAB2".equalsIgnoreCase(str) && this.f26803c.f35762a.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
            return c.b.k(this.f26803c.f35762a.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
        }
        return false;
    }

    @NonNull
    public final JSONObject i() {
        String string;
        JSONObject jSONObject = new JSONObject();
        i.e eVar = this.f26803c;
        eVar.getClass();
        try {
            string = eVar.f35762a.a().getString("OT_PROFILE_DATA", "");
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting profile data json, err: " + e11.getMessage());
        }
        JSONObject jSONObject2 = !c.b.n(string) ? new JSONObject(string) : new JSONObject();
        if (!jSONObject2.has("fetch")) {
            return jSONObject;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("fetch");
        return jSONObject3.has("syncGroups") ? jSONObject3.getJSONObject("syncGroups") : jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            Method dump skipped, instruction units count: 1316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.u.j():void");
    }
}
