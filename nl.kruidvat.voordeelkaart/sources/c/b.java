package c;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import f.x;
import i.d;
import i.f;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import r.i;
import r0.b;
import v.c1;
import v.d0;
import v.g0;
import v.h2;
import v.j0;
import v.p2;
import v.q;
import v.x0;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static int b(@NonNull JSONArray jSONArray, int i11) {
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            if (i11 == jSONArray.getInt(i12)) {
                return i12;
            }
        }
        return -1;
    }

    public static Date c(@NonNull String str) {
        try {
            return new Date(str);
        } catch (Exception e11) {
            OTLogger.a(6, "OTUtils", "Error on converting tc string date on update, message = " + e11.getMessage());
            return null;
        }
    }

    public static Date d(@NonNull String str, @NonNull String str2) {
        String str3;
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e11) {
            str3 = "Error on converting tc string date, message = " + e11.getMessage();
            OTLogger.a(6, "OTUtils", str3);
            return null;
        } catch (Exception e12) {
            str3 = "Error on converting date. Error msg = " + e12.getMessage();
            OTLogger.a(6, "OTUtils", str3);
            return null;
        }
    }

    @NonNull
    public static Date e(Date date) {
        Date date2 = new Date();
        return new Date(date2.getTime() - (date2.getTime() % 86400000));
    }

    public static void h(@NonNull Context context, @NonNull JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OTT_UX_PARAMS_JSON", jSONObject.toString());
        editorEdit.apply();
    }

    public static boolean i(Fragment fragment, @NonNull String str) {
        if (str.equals("LAYER_1")) {
            return (fragment instanceof q) || (fragment instanceof g0) || (fragment instanceof i);
        }
        if (str.equals("LAYER_2")) {
            return (fragment instanceof d0) || (fragment instanceof h2);
        }
        if (str.equals("LAYER_3")) {
            return (fragment instanceof p2) || (fragment instanceof x0) || (fragment instanceof j0) || (fragment instanceof c1);
        }
        return false;
    }

    public static boolean j(@NonNull u uVar, @NonNull String str) {
        Fragment fragmentFindFragmentByTag = uVar.getSupportFragmentManager().findFragmentByTag(str);
        return i(fragmentFindFragmentByTag, "LAYER_1") || i(fragmentFindFragmentByTag, "LAYER_2") || i(fragmentFindFragmentByTag, "LAYER_3");
    }

    public static boolean k(String str, boolean z11) {
        return n(str) ? z11 : Boolean.parseBoolean(str);
    }

    public static void m(@NonNull Context context, @NonNull String str) {
        String str2;
        try {
            Uri uri = Uri.parse(str);
            r0.b bVarA = new b.e().a();
            if (w.b.i(context, "OT_BANNERloadExternalURL")) {
                bVarA.b(context, uri);
            }
        } catch (ActivityNotFoundException unused) {
            str2 = "Could not load the url : URL passed may be invalid " + str;
            OTLogger.a(6, "OneTrust", str2);
        } catch (Exception unused2) {
            str2 = "Could not find class androidx.browser.customtabs.CustomTabsIntent$Builder, add implementation 'androidx.browser:browser:{version}' to gradle file";
            OTLogger.a(6, "OneTrust", str2);
        }
    }

    public static boolean n(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean o(@NonNull String str, String str2) {
        if (n(str2)) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        return new JSONObject(str2.toLowerCase(locale)).has(str.toLowerCase(locale));
    }

    public static void q(@NonNull Context context, @NonNull String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OT_UX_SDK_THEME", str);
        editorEdit.apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean r(java.lang.String r12) {
        /*
            boolean r0 = n(r12)
            r1 = 0
            if (r0 != 0) goto Lb0
            int r0 = r12.length()
            r2 = 3
            if (r0 != r2) goto L10
            goto Lb0
        L10:
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String[] r3 = java.util.Locale.getISOLanguages()
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.<init>(r3)
            java.util.HashSet r3 = new java.util.HashSet
            java.lang.String[] r4 = java.util.Locale.getISOCountries()
            java.util.List r4 = java.util.Arrays.asList(r4)
            r3.<init>(r4)
            java.util.HashSet r4 = new java.util.HashSet
            java.util.Locale[] r5 = java.util.Locale.getAvailableLocales()
            int r6 = r5.length
            r7 = 1
            int r6 = r6 + r7
            java.lang.String[] r6 = new java.lang.String[r6]
            r8 = r1
        L36:
            int r9 = r5.length
            java.lang.String r10 = "-"
            if (r8 >= r9) goto L50
            r9 = r5[r8]
            java.lang.String r9 = r9.toString()
            java.lang.String r11 = "_"
            java.lang.String r9 = r9.replace(r11, r10)
            java.lang.String r9 = r9.trim()
            r6[r8] = r9
            int r8 = r8 + 1
            goto L36
        L50:
            java.util.List r5 = java.util.Arrays.asList(r6)
            r4.<init>(r5)
            boolean r5 = r12.contains(r10)
            if (r5 != 0) goto L70
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r12 = r12.toLowerCase(r2)
            boolean r2 = r4.contains(r12)
            if (r2 != 0) goto L92
            boolean r12 = r0.contains(r12)
            if (r12 == 0) goto L95
            goto L92
        L70:
            java.lang.String[] r4 = r12.split(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            r4 = r4[r7]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.util.Locale r5 = java.util.Locale.ENGLISH     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.lang.String r4 = r4.toUpperCase(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.lang.String[] r12 = r12.split(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            r12 = r12[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.lang.String r12 = r12.toLowerCase(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            boolean r12 = r0.contains(r12)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            if (r12 == 0) goto L95
            boolean r12 = r3.contains(r4)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            if (r12 == 0) goto L95
        L92:
            return r7
        L93:
            r12 = move-exception
            goto L96
        L95:
            return r1
        L96:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Exception while validating language code, err: "
            r0.append(r3)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "OTUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r0, r12)
        Lb0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.r(java.lang.String):boolean");
    }

    @NonNull
    public static SimpleDateFormat t(String str) {
        return new SimpleDateFormat(str, Locale.getDefault(Locale.Category.FORMAT));
    }

    public static boolean u(@NonNull Context context) {
        boolean z11;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo != null) {
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr == null) {
                    OTLogger.a(3, "OTUtils", "App requestedPermissionsList is empty.");
                } else {
                    for (String str : strArr) {
                        if ("com.google.android.gms.permission.AD_ID".equalsIgnoreCase(str)) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                OTLogger.a(3, "GoogleAdInfo", "Is appRequestedGoogleAdPermission = " + z11);
                return z11;
            }
        } catch (PackageManager.NameNotFoundException e11) {
            OTLogger.a(6, "GoogleAdInfo", "Issue on reading PackageInfo for google ad permission. Error = " + e11.getMessage());
        }
        return false;
    }

    @NonNull
    public int a(@NonNull Context context) {
        f fVar;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
    }

    @NonNull
    public void f(@NonNull Context context, int i11) {
        f fVar;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i11).apply();
    }

    public void g(@NonNull Context context, @NonNull String str) {
        context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0).edit().clear().apply();
    }

    @NonNull
    public String l(@NonNull Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (n(string)) {
            string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        return n(string) ? "" : string;
    }

    @NonNull
    public String p(@NonNull Context context) {
        f fVar;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_SCRIPT_TYPE", "");
        return n(string) ? "" : string;
    }

    @NonNull
    public String s(@NonNull Context context) {
        f fVar;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_SYNC_GROUP_ID", "");
        return n(string) ? "" : string;
    }

    public boolean v(@NonNull Context context) {
        f fVar;
        boolean z11;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false);
    }

    public boolean w(@NonNull Context context) {
        boolean z11;
        f fVar;
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
        if (n(string)) {
            string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
        }
        boolean zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string);
        if (!zEqualsIgnoreCase) {
            String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (n(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN.equalsIgnoreCase(string2);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            z11 = false;
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string3 = sharedPreferences.getString("OT_MOBILE_DATA_OVERRIDE_THEME", null);
        if (!n(string3)) {
            OTLogger.a(3, "OTUtils", "Mobile data, overrideTheme = " + string3);
            if (OTThemeConstants.NO_SDK_THEME_OVERRIDE.equalsIgnoreCase(string3)) {
                return false;
            }
            if (OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string3)) {
                return true;
            }
        }
        return zEqualsIgnoreCase;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab A[PHI: r5
      0x00ab: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v1 java.lang.String) binds: [B:18:0x00a9, B:21:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x(android.content.Context r8) {
        /*
            r7 = this;
            j.d r0 = new j.d     // Catch: org.json.JSONException -> L9
            r0.<init>(r8)     // Catch: org.json.JSONException -> L9
            r0.d()     // Catch: org.json.JSONException -> L9
            goto L25
        L9:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error on clearing multi-profile files. Error = "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            java.lang.String r2 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L25:
            java.lang.String r0 = "OTT_DEFAULT_USER"
            r7.g(r8, r0)
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)
            i.d r2 = new i.d
            r2.<init>(r8, r0)
            java.lang.String r0 = "IABUSPrivacy_String"
            boolean r2 = r1.contains(r0)
            if (r2 == 0) goto L4e
            android.content.SharedPreferences$Editor r1 = r1.edit()
            android.content.SharedPreferences$Editor r0 = r1.remove(r0)
            r0.apply()
            java.lang.String r0 = "IABCCPA_Consent"
            java.lang.String r1 = "CCPA String deleted"
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r0, r1)
        L4e:
            z.b r0 = new z.b
            r0.<init>(r8)
            r0.a()
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)
            java.lang.String r1 = "IABTCF_AddtlConsent"
            boolean r2 = r0.contains(r1)
            if (r2 == 0) goto L6d
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            r0.apply()
        L6d:
            f.a0 r0 = f.a0.b()
            org.json.JSONObject r0 = r0.h(r8)
            java.lang.String r0 = r0.toString()
            boolean r0 = n(r0)
            if (r0 != 0) goto Lc0
            f.a0 r0 = f.a0.b()
            r0.getClass()
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.util.ArrayList<java.lang.String> r1 = f.a0.f26751b
            java.util.Iterator r1 = r1.iterator()
            java.lang.String r2 = ""
            r3 = r2
        L97:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lbd
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = ".int"
            boolean r6 = r4.endsWith(r5)
            if (r6 == 0) goto Lb0
        Lab:
            java.lang.String r3 = r4.replace(r5, r2)
            goto Lb9
        Lb0:
            java.lang.String r5 = ".string"
            boolean r6 = r4.endsWith(r5)
            if (r6 == 0) goto Lb9
            goto Lab
        Lb9:
            r0.remove(r3)
            goto L97
        Lbd:
            r0.apply()
        Lc0:
            r0 = -1
            r7.f(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.x(android.content.Context):void");
    }
}
