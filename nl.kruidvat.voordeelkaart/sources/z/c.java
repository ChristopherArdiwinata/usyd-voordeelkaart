package z;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.x;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.d f91294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f91295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f91296c;

    public c(@NonNull Context context) {
        this.f91295b = context;
        this.f91294a = new i.d(context, "OTT_DEFAULT_USER");
        this.f91296c = new b(context);
    }

    public static String a(String str, String str2) {
        if (c.b.n(str)) {
            return str2;
        }
        return str2 + "~" + str;
    }

    @NonNull
    public static String b(String str, @NonNull ArrayList<Integer> arrayList, int i11, @NonNull String str2) {
        if (c.b.n(str)) {
            return str2;
        }
        arrayList.add(Integer.valueOf(i11));
        return str;
    }

    public static void e(String str, int i11, boolean z11, StringBuilder sb2) {
        if (str.equals(String.valueOf(i11)) && z11) {
            if (c.b.n(sb2.toString())) {
                sb2.append(str);
            } else {
                sb2.append("_");
                sb2.append(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v41 */
    @NonNull
    public final String c(@NonNull ArrayList<Integer> arrayList) {
        boolean z11;
        i.f fVar;
        boolean z12;
        i.f fVar2;
        boolean z13;
        i.f fVar3;
        boolean z14;
        i.f fVar4;
        boolean z15;
        i.f fVar5;
        boolean z16;
        boolean z17;
        StringBuilder sb2 = new StringBuilder("");
        String string = this.f91294a.a().getString("OT_TEMPLATE_TYPE", "");
        if (c.b.n(string)) {
            string = "";
        }
        ?? r72 = 0;
        boolean z18 = this.f91294a.a().getBoolean("OT_COMPUTE_CCPA_REGION", false);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            String string2 = arrayList.get(i11).toString();
            if (string2.equals(String.valueOf(2)) && string.equals("IAB2")) {
                sb2.append(string2);
            }
            e(string2, 6, z18, sb2);
            Context context = this.f91295b;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r72);
            SharedPreferences sharedPreferencesA = new i.d(context, "OTT_DEFAULT_USER", r72).a();
            Boolean bool = Boolean.FALSE;
            String str = string;
            i.f fVar6 = null;
            if (x.v(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                z11 = z18;
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z12 = true;
            } else {
                z11 = z18;
                fVar = null;
                z12 = false;
            }
            String string3 = (z12 ? fVar : sharedPreferences).getString("OT_TEMPLATE_TYPE", "");
            if (c.b.n(string3)) {
                string3 = "";
            }
            if (z12) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string3 = "USNATIONAL";
            }
            e(string2, 7, "USNATIONAL".equalsIgnoreCase(string3), sb2);
            Context context2 = this.f91295b;
            int i12 = i11;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new i.f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z13 = true;
            } else {
                fVar2 = null;
                z13 = false;
            }
            String string4 = (z13 ? fVar2 : sharedPreferences2).getString("OT_TEMPLATE_TYPE", "");
            if (c.b.n(string4)) {
                string4 = "";
            }
            if (z13) {
                sharedPreferences2 = fVar2;
            }
            if (sharedPreferences2.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string4 = "USNATIONAL";
            }
            e(string2, 8, "CPRA".equalsIgnoreCase(string4), sb2);
            Context context3 = this.f91295b;
            SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context3, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar3 = new i.f(context3, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                fVar3 = null;
                z14 = false;
            }
            String string5 = (z14 ? fVar3 : sharedPreferences3).getString("OT_TEMPLATE_TYPE", "");
            if (c.b.n(string5)) {
                string5 = "";
            }
            if (z14) {
                sharedPreferences3 = fVar3;
            }
            if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string5 = "USNATIONAL";
            }
            e(string2, 9, "CDPA".equalsIgnoreCase(string5), sb2);
            Context context4 = this.f91295b;
            SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context4, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar4 = new i.f(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                z15 = true;
            } else {
                fVar4 = null;
                z15 = false;
            }
            String string6 = (z15 ? fVar4 : sharedPreferences4).getString("OT_TEMPLATE_TYPE", "");
            if (c.b.n(string6)) {
                string6 = "";
            }
            if (z15) {
                sharedPreferences4 = fVar4;
            }
            if (sharedPreferences4.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string6 = "USNATIONAL";
            }
            e(string2, 10, "COLORADO".equalsIgnoreCase(string6), sb2);
            Context context5 = this.f91295b;
            SharedPreferences sharedPreferences5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context5, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar5 = new i.f(context5, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                z16 = true;
            } else {
                fVar5 = null;
                z16 = false;
            }
            String string7 = (z16 ? fVar5 : sharedPreferences5).getString("OT_TEMPLATE_TYPE", "");
            if (c.b.n(string7)) {
                string7 = "";
            }
            if (z16) {
                sharedPreferences5 = fVar5;
            }
            if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string7 = "USNATIONAL";
            }
            e(string2, 11, "UCPA".equalsIgnoreCase(string7), sb2);
            Context context6 = this.f91295b;
            SharedPreferences sharedPreferences6 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(new i.d(context6, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar6 = new i.f(context6, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                z17 = true;
            } else {
                z17 = false;
            }
            String string8 = (z17 ? fVar6 : sharedPreferences6).getString("OT_TEMPLATE_TYPE", "");
            if (c.b.n(string8)) {
                string8 = "";
            }
            if (z17) {
                sharedPreferences6 = fVar6;
            }
            e(string2, 12, "CTDPA".equalsIgnoreCase(sharedPreferences6.getBoolean("OT_USE_GPP_USNATIONAL", false) ? "USNATIONAL" : string8), sb2);
            r72 = 0;
            z18 = z11;
            i11 = i12 + 1;
            string = str;
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b2 A[Catch: Exception -> 0x001e, TRY_LEAVE, TryCatch #1 {Exception -> 0x001e, blocks: (B:3:0x0011, B:6:0x001a, B:11:0x0025, B:14:0x0049, B:17:0x0058, B:20:0x007a, B:21:0x007e, B:24:0x0085, B:26:0x008b, B:28:0x009e, B:29:0x00a2, B:32:0x00a9, B:34:0x00e2, B:35:0x00ed, B:38:0x00f9, B:39:0x00fd, B:42:0x0104, B:44:0x010a, B:46:0x0112, B:48:0x012e, B:49:0x0132, B:52:0x0139, B:55:0x01ae, B:57:0x01b2), top: B:81:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.c.d():void");
    }

    @NonNull
    public JSONObject f() {
        String string = this.f91294a.a().getString("OT_GPP_DATA_BACKUP", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "GPPStringHandler", "getGppBackUpData: " + e11);
            }
        }
        return new JSONObject();
    }

    public boolean g() {
        return this.f91294a.a().getBoolean("OT_GPP_IS_ENABLED", false);
    }
}
