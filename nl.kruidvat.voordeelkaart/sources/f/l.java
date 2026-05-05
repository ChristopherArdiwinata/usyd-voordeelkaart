package f;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f26781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f26782b = new JSONObject();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f26783c = new JSONObject();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f26784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i.e f26785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f26787g;

    public l(@NonNull Context context) {
        i.f fVar;
        this.f26781a = context;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f26784d = z11 ? fVar : sharedPreferences;
        this.f26785e = new i.e(context);
        this.f26787g = new z(context);
    }

    @NonNull
    public final String a() {
        String string = this.f26785e.f35762a.a().getString("OTT_PARENT_CHILD_GROUPS", "");
        String string2 = this.f26784d.getString("OTT_CONSENT_STATUS", "");
        String string3 = this.f26785e.f35762a.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = new JSONObject();
        if (!c.b.n(string3)) {
            jSONObject = new JSONObject(string3).getJSONObject("purposes");
        }
        JSONObject jSONObject2 = new JSONObject(string);
        JSONObject jSONObject3 = new JSONObject();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject2.getJSONArray(next);
            JSONArray jSONArray2 = new JSONArray();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string4 = jSONArray.getString(i11);
                if (this.f26785e.d(string4, string2) && l(jSONObject, string4)) {
                    jSONArray2.put(string4);
                }
            }
            jSONObject3.put(next, jSONArray2);
        }
        return jSONObject3.toString();
    }

    public String b(@NonNull String str) {
        JSONObject jSONObject = new JSONObject(this.f26785e.f35762a.a().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public void c(@NonNull t tVar, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        for (int i11 = 0; i11 < jSONObject2.length(); i11++) {
            String string = jSONObject2.names().getString(i11);
            if (tVar.w(string)) {
                jSONObject.getJSONObject(tVar.r(string)).put(t.p(string), jSONObject2.getInt(string));
            }
        }
        OTLogger.a(3, "CustomGroupDetails", "IAB purposes updated : " + jSONObject);
    }

    public final void d(@NonNull String str, JSONObject jSONObject, boolean z11) throws Throwable {
        JSONObject jSONObject2;
        String string;
        boolean z12;
        i.f fVar;
        boolean z13;
        i.f fVar2;
        if (z11) {
            OTLogger.a(4, "CustomGroupDetails", "updated IAB user choices" + str);
            this.f26784d.edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", str).apply();
            if (jSONObject != null) {
                this.f26784d.edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject.toString()).apply();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("is IAB enabled : ");
            Context context = this.f26781a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferencesA = new i.d(context, "OTT_DEFAULT_USER", false).a();
            Boolean bool = Boolean.FALSE;
            if (x.v(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z12 = true;
            } else {
                z12 = false;
                fVar = null;
            }
            if (z12) {
                sharedPreferences = fVar;
            }
            sb2.append(sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false));
            OTLogger.a(4, "CustomGroupDetails", sb2.toString());
            Context context2 = this.f26781a;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new i.f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z13 = true;
            } else {
                z13 = false;
                fVar2 = null;
            }
            if (z13) {
                sharedPreferences2 = fVar2;
            }
            if (sharedPreferences2.getBoolean("IS_IAB2_TEMPLATE", false)) {
                Context context3 = this.f26781a;
                new t(context3).i(context3);
            }
        } else {
            OTLogger.a(4, "CustomGroupDetails", "updated IAB user choices " + str);
            this.f26784d.edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", str).apply();
            this.f26783c = new JSONObject();
            Context context4 = this.f26781a;
            new t(context4).i(context4);
        }
        Context context5 = this.f26781a;
        i.e eVar = this.f26785e;
        if (eVar.s()) {
            JSONObject jSONObjectB = eVar.b();
            try {
                jSONObject2 = null;
                try {
                    string = eVar.f35762a.a().getString("OT_GOOGLE_VENDOR_DATA", null);
                } catch (JSONException e11) {
                    e = e11;
                    OTLogger.a(6, "OneTrust", "error while getting culture data json on getGoogleVendorsData, err: " + e.getMessage());
                }
            } catch (JSONException e12) {
                e = e12;
                jSONObject2 = null;
            }
            JSONObject jSONObject3 = !c.b.n(string) ? new JSONObject(string) : jSONObject2;
            try {
                if (jSONObjectB == null) {
                    OTLogger.a(5, "GoogleVendorHelper", "Google additional string not generated: Google vendor data is null");
                    return;
                }
                String string2 = "" + ((jSONObject3 == null || !jSONObject3.has("vendorListVersion")) ? "1" : jSONObject3.getString("vendorListVersion")) + "~";
                JSONArray jSONArrayNames = jSONObjectB.names();
                if (jSONArrayNames != null) {
                    StringBuilder sb3 = new StringBuilder(string2);
                    boolean z14 = true;
                    for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                        String string3 = jSONArrayNames.getString(i11);
                        if ("1".equalsIgnoreCase(jSONObjectB.getJSONObject(string3).getString(OTVendorUtils.CONSENT_TYPE))) {
                            if (!z14) {
                                sb3.append(".");
                            }
                            sb3.append(string3);
                            z14 = false;
                        }
                    }
                    string2 = sb3.toString();
                }
                PreferenceManager.getDefaultSharedPreferences(context5).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, string2).apply();
                OTLogger.a(4, "GoogleVendorHelper", "Google consent string, IABTCF_AddtlConsent = " + string2);
            } catch (JSONException e13) {
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendor status.Error message = " + e13.getMessage());
            }
        }
    }

    public final void e(boolean z11) {
        Context context = this.f26781a;
        i.d dVar = new i.d(context, "OTT_DEFAULT_USER");
        new z.b(context);
        PreferenceManager.getDefaultSharedPreferences(this.f26781a).edit().putInt(dVar.a().getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_GDPRAPPLIES : OTIABTCFKeys.IABTCF_GDPRAPPLIES, z11 ? 1 : 0).apply();
        OTLogger.a(4, "CustomGroupDetails", "Setting gdprApplies value to 0.");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03e2 A[Catch: JSONException -> 0x040e, TryCatch #10 {JSONException -> 0x040e, blocks: (B:119:0x03d0, B:137:0x0413, B:122:0x03e2, B:124:0x03e8, B:126:0x03ee, B:129:0x03f9, B:131:0x03ff, B:133:0x0409, B:136:0x0410), top: B:204:0x03d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x050e A[Catch: JSONException -> 0x051d, TryCatch #9 {JSONException -> 0x051d, blocks: (B:147:0x0501, B:149:0x050e, B:151:0x0514, B:155:0x0520, B:157:0x0526), top: B:202:0x0501 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0566 A[Catch: Exception -> 0x0564, TRY_LEAVE, TryCatch #8 {Exception -> 0x0564, blocks: (B:163:0x054f, B:166:0x0560, B:169:0x0566, B:171:0x0570), top: B:200:0x054f }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(boolean r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 1536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.l.f(boolean, boolean):void");
    }

    public final void g(boolean z11, boolean z12, @NonNull JSONObject jSONObject, boolean z13) throws Throwable {
        String str;
        boolean z14;
        i.f fVar;
        boolean z15;
        i.f fVar2;
        boolean z16;
        i.f fVar3;
        String str2;
        if (jSONObject.length() > 0) {
            JSONArray jSONArrayNames = jSONObject.getJSONObject("purposes").names();
            JSONArray jSONArrayNames2 = jSONObject.getJSONObject("special_feature_opt_ins").names();
            JSONArray jSONArrayNames3 = jSONObject.getJSONObject("stacks").names();
            String str3 = "purposeLegitimateInterests";
            JSONArray jSONArrayNames4 = jSONObject.getJSONObject("purposeLegitimateInterests").names();
            Context context = this.f26781a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z15 = true;
            } else {
                z15 = false;
                fVar2 = null;
            }
            if (z15) {
                sharedPreferences = fVar2;
            }
            String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
            OTLogger.a(3, "IABHelper", c.b.n(string) ? "Vendor List is empty" : "Saved IAB Active Vendor List : " + string);
            JSONObject jSONObject2 = c.b.n(string) ? new JSONObject() : new JSONObject(string);
            if (z12) {
                str = "OTT_DEFAULT_USER";
            } else {
                Context context2 = this.f26781a;
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                str = "OTT_DEFAULT_USER";
                if (x.v(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar3 = new i.f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z16 = true;
                } else {
                    z16 = false;
                    fVar3 = null;
                }
                if (z16) {
                    sharedPreferences3 = fVar3;
                }
                if (sharedPreferences3.getBoolean("IS_IAB2_TEMPLATE", false)) {
                    if (jSONArrayNames != null && jSONArrayNames.length() > 0) {
                        for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                            jSONObject.getJSONObject("purposes").put(jSONArrayNames.getString(i11), z11 ? 1 : 0);
                        }
                    }
                    if (jSONArrayNames2 != null && jSONArrayNames2.length() > 0) {
                        for (int i12 = 0; i12 < jSONArrayNames2.length(); i12++) {
                            jSONObject.getJSONObject("special_feature_opt_ins").put(jSONArrayNames2.getString(i12), z11 ? 1 : 0);
                        }
                    }
                    if (jSONArrayNames3 != null && jSONArrayNames3.length() > 0) {
                        for (int i13 = 0; i13 < jSONArrayNames3.length(); i13++) {
                            jSONObject.getJSONObject("stacks").put(jSONArrayNames3.getString(i13), z11 ? 1 : 0);
                        }
                    }
                    OTLogger.a(3, "RejectAllFlow", "Is interaction type reject all = " + (!z11) + " , reject all type isRejectObjectToLI = " + z13);
                    if (z11 || z13) {
                        if (jSONArrayNames4 != null && jSONArrayNames4.length() > 0) {
                            int i14 = 0;
                            while (i14 < jSONArrayNames4.length()) {
                                JSONArray jSONArray = jSONArrayNames4;
                                if ("1".equals(jSONArray.getString(i14))) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                    jSONObject.getJSONObject(str2).put(jSONArray.getString(i14), z11 ? 1 : 0);
                                }
                                i14++;
                                jSONArrayNames4 = jSONArray;
                                str3 = str2;
                            }
                        }
                        for (int i15 = 0; i15 < jSONObject2.length(); i15++) {
                            JSONArray jSONArrayNames5 = jSONObject2.names();
                            if (jSONArrayNames5 != null) {
                                if (jSONObject2.getJSONObject(jSONArrayNames5.get(i15).toString()).getInt(OTVendorUtils.CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(jSONArrayNames5.get(i15).toString()).put(OTVendorUtils.CONSENT_TYPE, z11 ? 1 : 0);
                                }
                                if (jSONObject2.getJSONObject(jSONArrayNames5.get(i15).toString()).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(jSONArrayNames5.get(i15).toString()).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, z11 ? 1 : 0);
                                }
                            }
                        }
                    }
                }
            }
            z14 = true;
            d(jSONObject.toString(), jSONObject2, true);
        } else {
            str = "OTT_DEFAULT_USER";
            z14 = true;
        }
        Context context3 = this.f26781a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("com.onetrust.otpublishers.headless.preference");
        String str4 = str;
        sb2.append(str4);
        SharedPreferences sharedPreferences4 = context3.getSharedPreferences(sb2.toString(), 0);
        if (x.v(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str4, 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            z14 = false;
            fVar = null;
        }
        if (z14) {
            sharedPreferences4 = fVar;
        }
        if (sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
            return;
        }
        e(false);
    }

    public final void h(boolean z11, boolean z12, boolean z13) {
        if (!this.f26785e.s() || z12) {
            return;
        }
        if (z11 || z13) {
            SharedPreferences sharedPreferences = this.f26784d;
            JSONObject jSONObjectB = this.f26785e.b();
            if (jSONObjectB != null) {
                try {
                    s.f(new JSONObject(), jSONObjectB, z11 ? "1" : com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
                    sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", jSONObjectB.toString()).apply();
                } catch (JSONException e11) {
                    OTLogger.a(6, "GoogleVendorHelper", "Error in updating google vendor status. Error message : " + e11.getMessage());
                }
            }
        }
    }

    public final boolean i(@NonNull g.d dVar) {
        try {
            return dVar.c(this.f26785e.g());
        } catch (JSONException e11) {
            OTLogger.a(6, "CustomGroupDetails", "error while getting old consent " + e11.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(java.lang.String r12, @androidx.annotation.NonNull org.json.JSONObject r13, @androidx.annotation.NonNull org.json.JSONObject r14) {
        /*
            r11 = this;
            f.h r0 = new f.h
            android.content.Context r1 = r11.f26781a
            r0.<init>(r1)
            java.lang.String r1 = r0.a()
            boolean r2 = c.b.n(r12)
            if (r2 == 0) goto L17
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            goto L1d
        L17:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r12)
            r12 = r2
        L1d:
            java.util.Iterator r2 = r13.keys()
            r3 = 0
            r4 = r3
        L23:
            boolean r5 = r2.hasNext()
            java.lang.String r6 = "FIRST_TIME_CONSENT_LOG"
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            int r7 = r13.getInt(r5)
            boolean r8 = r12.has(r5)
            r9 = 1
            if (r8 == 0) goto L4a
            int r8 = r12.getInt(r5)
            android.content.SharedPreferences r10 = r11.f26784d
            boolean r6 = r10.getBoolean(r6, r9)
            if (r6 != 0) goto L4a
            if (r8 == r7) goto L51
        L4a:
            r12.put(r5, r7)
            r14.put(r5, r7)
            r4 = r9
        L51:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L23
            if (r7 != r9) goto L5a
            goto L5b
        L5a:
            r9 = r3
        L5b:
            r0.f(r9, r3)
            goto L23
        L5f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "consent values saved as  "
            r13.append(r14)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            r14 = 4
            java.lang.String r0 = "CustomGroupDetails"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r0, r13)
            android.content.SharedPreferences r13 = r11.f26784d
            android.content.SharedPreferences$Editor r13 = r13.edit()
            android.content.SharedPreferences$Editor r13 = r13.putBoolean(r6, r3)
            r13.apply()
            android.content.SharedPreferences r13 = r11.f26784d
            android.content.SharedPreferences$Editor r13 = r13.edit()
            java.lang.String r12 = r12.toString()
            java.lang.String r14 = "OTT_CONSENT_STATUS"
            android.content.SharedPreferences$Editor r12 = r13.putString(r14, r12)
            r12.apply()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f.l.j(java.lang.String, org.json.JSONObject, org.json.JSONObject):boolean");
    }

    public final boolean k(@NonNull String str, boolean z11) {
        try {
            if (this.f26785e.f(str)) {
                OTLogger.a(4, "CustomGroupDetails", "Consent not updated for Always Active group : " + str);
                return false;
            }
            this.f26782b.put(str, z11 ? 1 : 0);
            OTLogger.a(3, "CustomGroupDetails", "Consent updated for group : " + str + " with value : " + z11);
            return true;
        } catch (JSONException e11) {
            OTLogger.a(6, "CustomGroupDetails", "error in updating consent status. err = " + e11.getMessage());
            return false;
        }
    }

    public boolean l(@NonNull JSONObject jSONObject, @NonNull String str) {
        return !(str.startsWith("IAB") || str.startsWith("ISF")) || jSONObject.has(t.p(str));
    }

    public final boolean m(boolean z11, boolean z12, boolean z13, JSONArray jSONArray, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("purposes")) {
            jSONObject2 = jSONObject.getJSONObject("purposes");
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            OTLogger.a(6, "CustomGroupDetails", "No categories found to update");
            return z13;
        }
        int i11 = 0;
        while (true) {
            boolean z14 = true;
            if (i11 >= jSONArray.length()) {
                return true;
            }
            String string = jSONArray.getString(i11);
            if (l(jSONObject2, string)) {
                if (!z12) {
                    z14 = z11;
                } else if (this.f26785e.a(string) != 1) {
                    z14 = false;
                }
                q(string, z14);
            }
            i11++;
        }
    }

    public int n(@NonNull String str) {
        try {
            return this.f26782b.has(str) ? this.f26782b.getInt(str) : this.f26785e.a(str);
        } catch (JSONException e11) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e11.getMessage());
            return -1;
        }
    }

    public void o() {
        if (this.f26784d.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
            this.f26784d.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
        }
    }

    public void p(boolean z11, boolean z12) throws Throwable {
        JSONException jSONException;
        String string = this.f26784d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        this.f26784d.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string2 = this.f26784d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!this.f26784d.contains("OT_GROUP_ID_OBJECT")) {
            i.e eVar = this.f26785e;
            eVar.getClass();
            JSONArray jSONArray = new JSONArray();
            String string3 = eVar.f35762a.a().getString("OTT_PC_DATA", null);
            if (!c.b.n(string3)) {
                try {
                    jSONArray = new JSONObject(string3).getJSONArray("Groups");
                } catch (JSONException e11) {
                    OTLogger.a(6, "OTSPUtils", "Error on getting pc group array, message = " + e11.getMessage());
                }
            }
            x.t(jSONArray, this.f26784d);
        }
        String string4 = this.f26784d.getString("OT_GROUP_ID_OBJECT", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!c.b.n(string4)) {
                try {
                    jSONObject = new JSONObject(string4);
                } catch (JSONException e12) {
                    jSONException = e12;
                    OTLogger.a(6, "CustomGroupDetails", "error while fetching all categories" + jSONException.getMessage());
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            if (!c.b.n(string)) {
                jSONObject2 = new JSONObject(string);
            }
            JSONObject jSONObject3 = jSONObject2;
            try {
                boolean zM = m(z11, z12, false, jSONObject.names(), jSONObject3);
                boolean z13 = !"LIActiveIfLegalBasis".equalsIgnoreCase(new i.d(this.f26781a, "OTT_DEFAULT_USER").a().getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI"));
                h(z11, z12, z13);
                m.b(z11, z12, this.f26785e);
                g(z11, z12, jSONObject3, z13);
                if (zM && !c.b.n(string2) && string2 != null) {
                    JSONObject jSONObject4 = new JSONObject(string2);
                    Iterator<String> itKeys = jSONObject4.keys();
                    boolean z14 = false;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (jSONObject4.getInt(next) == 1) {
                            z14 = true;
                        } else if (jSONObject4.getInt(next) == 0) {
                            z14 = false;
                        }
                        if (z12) {
                            s(next, z14);
                        } else {
                            s(next, z11);
                        }
                    }
                    this.f26787g.f(string2);
                }
                f(z12, true);
            } catch (JSONException e13) {
                e = e13;
                jSONException = e;
                OTLogger.a(6, "CustomGroupDetails", "error while fetching all categories" + jSONException.getMessage());
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public boolean q(@NonNull String str, boolean z11) {
        boolean z12;
        i.f fVar;
        String str2;
        Context context = this.f26781a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        JSONObject jSONObject = null;
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            z12 = false;
            fVar = null;
        }
        if (z12) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "");
        if (string != null && !c.b.n(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                JSONObject jSONObject2 = new JSONObject(string.toLowerCase(locale));
                try {
                    if (jSONObject2.has(lowerCase)) {
                        return k(str, z11);
                    }
                } catch (JSONException unused) {
                    jSONObject = jSONObject2;
                    str2 = "error in json parsing for customGroup Value = " + jSONObject;
                    OTLogger.a(4, "OTSPUtils", str2);
                }
            } catch (JSONException unused2) {
            }
            OTLogger.a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
            return false;
        }
        str2 = "customGroup Value not set.";
        OTLogger.a(4, "OTSPUtils", str2);
        OTLogger.a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
        return false;
    }

    public int r(@NonNull String str) {
        try {
            if (this.f26783c.has(str)) {
                return this.f26783c.getInt(str);
            }
            return new t(this.f26781a).a(t.p(str), "purposeLegitimateInterests", "active", new i.d(this.f26781a, "OTT_DEFAULT_USER"), false);
        } catch (JSONException e11) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Legit Interest " + e11.getMessage());
            return -1;
        }
    }

    public void s(@NonNull String str, boolean z11) {
        z zVar = this.f26787g;
        try {
            JSONObject jSONObject = new JSONObject(zVar.f26807a.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            if (!jSONObject.has(str) || 2 == jSONObject.getInt(str)) {
                return;
            }
            zVar.f26809c.put(str, z11 ? 1 : 0);
            OTLogger.a(4, "SdkListHelper", "Updated SDK status for  - " + str + " To " + zVar.f26809c.get(str));
        } catch (JSONException e11) {
            OTLogger.a(6, "SdkListHelper", "Error while updating sdk status " + e11.getMessage());
        }
    }
}
