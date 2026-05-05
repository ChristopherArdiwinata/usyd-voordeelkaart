package j;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import f.k;
import f.s;
import f.t;
import f.x;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry.f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.d f40823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f40824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f40825c;

    public d(@NonNull Context context) {
        this.f40825c = context;
        i.d dVar = new i.d(context, "OTT_DEFAULT_USER", false);
        this.f40823a = dVar;
        this.f40824b = new b(context, dVar);
    }

    public static boolean g(@NonNull String str, @NonNull i.d dVar) {
        String string = dVar.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!c.b.n(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e11.getMessage());
            }
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (k(jSONArray, lowerCase)) {
            return false;
        }
        OTLogger.a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
        jSONArray.put(lowerCase);
        String string2 = dVar.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
        String string3 = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!lowerCase.equalsIgnoreCase(string3)) {
            string3 = UUID.randomUUID().toString();
        }
        jSONObject.put(lowerCase, string3);
        dVar.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        dVar.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    public static boolean k(@NonNull JSONArray jSONArray, @NonNull String str) {
        return -1 != l(jSONArray, str);
    }

    public static int l(@NonNull JSONArray jSONArray, @NonNull String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            if (lowerCase.equalsIgnoreCase(jSONArray.getString(i11))) {
                return i11;
            }
        }
        return -1;
    }

    public String a(OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (oTSdkParams != null && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!c.b.n(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return p();
            }
        }
        return this.f40823a.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
    }

    public final void b(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        i.d dVar = new i.d(this.f40825c, "OTT_DEFAULT_USER", false);
        Context context = this.f40825c;
        new h.e(context).d(null, x.e(dVar), null, null, oTPublishersHeadlessSDK, false);
        new t(context).j(context, dVar.a().getString("OT_IAB_GLOBAL_VENDORLIST", ""));
        new s(context).d(context, dVar.a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null));
        OTLogger.a(4, "MultiprofileConsent", "The user’s profile has been switched successfully. Profile switched to : " + str);
    }

    public final void c(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback) {
        OTLogger.a(3, "MultiprofileConsent", "Switch profile with data download failed, so switching profile without data download now.");
        b(str, oTPublishersHeadlessSDK);
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.f40825c.getResources().getString(f.f66690j), ""));
        }
    }

    public boolean d() {
        String string = this.f40823a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (c.b.n(string)) {
            return true;
        }
        JSONArray jSONArray = new JSONArray(string);
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            e(jSONArray.getString(i11));
        }
        return true;
    }

    public boolean e(@NonNull String str) {
        String str2;
        String lowerCase = str.toLowerCase(Locale.US);
        String strS = s(lowerCase);
        boolean z11 = true;
        if (!c.b.n(strS)) {
            String str3 = "com.onetrust.otpublishers.headless.preference.OTT_USER_" + strS;
            this.f40825c.getSharedPreferences(str3, 0).edit().clear().apply();
            if (this.f40825c.deleteSharedPreferences(str3)) {
                OTLogger.a(4, "MultiprofileConsent", "Profile file " + str3 + " deleted.");
                str2 = "Profile " + lowerCase + " deleted.";
            } else {
                OTLogger.a(4, "MultiprofileConsent", "Failed to delete profile file " + str3 + " .");
                str2 = "Failed to delete profile " + lowerCase + " .";
                z11 = false;
            }
            OTLogger.a(4, "MultiprofileConsent", str2);
        }
        n(lowerCase);
        return z11;
    }

    public boolean f(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z11, String str2, String str3) {
        boolean zE;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            zE = e(lowerCase);
        } catch (JSONException e11) {
            OTLogger.a(6, "MultiprofileConsent", "Exception on profile delete for id = " + lowerCase + " . Exception = " + e11.getMessage());
            zE = false;
        }
        if (zE) {
            if (lowerCase.equalsIgnoreCase(this.f40823a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null))) {
                this.f40823a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
            }
            if (lowerCase.equalsIgnoreCase(m())) {
                w("");
                o(p(), oTPublishersHeadlessSDK, oTCallback, z11, str2, str3);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.f40825c.getResources().getString(f.f66693m), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.f40825c.getResources().getString(f.f66692l), ""));
        }
        return zE;
    }

    public boolean h(@NonNull String str, @NonNull String str2) {
        String string = this.f40823a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (!c.b.n(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                if (!k(jSONArray, str)) {
                    OTLogger.a(5, "MultiprofileConsent", "No user profile found with ID " + str + ". Please pass a valid user ID to update");
                    return false;
                }
                if (k(jSONArray, str2)) {
                    OTLogger.a(5, "MultiprofileConsent", "Two users cannot have the same user ID " + str2 + ". Thus, pass a unique user ID");
                    return false;
                }
                OTLogger.a(5, "MultiprofileConsent", "Renaming profile ID from  " + str + " , to " + str2 + " .");
                String strM = m();
                String string2 = this.f40823a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                if (i(str2, str, this.f40823a)) {
                    return j(str, str2, strM, string2);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiprofileConsent", "JSON error on renameProfile. Error = " + e11.getMessage());
            }
        }
        return false;
    }

    public boolean i(@NonNull String str, @NonNull String str2, @NonNull i.d dVar) {
        String string = dVar.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!c.b.n(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e11.getMessage());
            }
        }
        Locale locale = Locale.US;
        String lowerCase = str.toLowerCase(locale);
        if (k(jSONArray, lowerCase)) {
            return false;
        }
        String strQ = q(str2.toLowerCase(locale));
        n(str2);
        OTLogger.a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
        jSONArray.put(lowerCase);
        String string2 = dVar.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
        jSONObject.put(lowerCase, strQ);
        dVar.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        dVar.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    public final boolean j(@NonNull String str, @NonNull String str2, String str3, String str4) {
        if (str.equalsIgnoreCase(str3)) {
            this.f40824b.a(str2);
        }
        if (str.equalsIgnoreCase(str4)) {
            this.f40823a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
        }
        try {
            k kVar = new k(this.f40825c);
            kVar.c(this.f40825c, str2);
            kVar.b(2);
            return true;
        } catch (JSONException e11) {
            OTLogger.a(6, "MultiprofileConsent", "error in updating consent : " + e11.getMessage());
            return false;
        }
    }

    public String m() {
        return this.f40823a.a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    public final boolean n(@NonNull String str) {
        String string = this.f40823a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string2 = this.f40823a.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (c.b.n(string) || c.b.n(string2)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray(string);
        JSONObject jSONObject = new JSONObject(string2);
        int iL = l(jSONArray, str);
        if (-1 == iL) {
            return false;
        }
        jSONObject.remove(jSONArray.getString(iL));
        jSONArray.remove(iL);
        this.f40823a.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        this.f40823a.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d A[Catch: Exception -> 0x0027, TRY_LEAVE, TryCatch #1 {Exception -> 0x0027, blocks: (B:3:0x0011, B:5:0x0021, B:12:0x0047, B:14:0x004d, B:11:0x0042, B:10:0x002a), top: B:71:0x0011, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean o(@androidx.annotation.NonNull java.lang.String r14, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r15, com.onetrust.otpublishers.headless.Public.OTCallback r16, boolean r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.o(java.lang.String, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Public.OTCallback, boolean, java.lang.String, java.lang.String):boolean");
    }

    @NonNull
    public String p() {
        String string = this.f40823a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!c.b.n(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        x(string2);
        return string2;
    }

    @NonNull
    public String q(@NonNull String str) {
        String strS = s(str);
        return strS != null ? strS : p();
    }

    public int r() {
        String string = this.f40823a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (c.b.n(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e11) {
            OTLogger.a(6, "MultiprofileConsent", "Error on getting profilemap JSON. Error = " + e11.getMessage());
            return -1;
        }
    }

    public final String s(@NonNull String str) {
        String string = this.f40823a.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!c.b.n(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!c.b.n(string2)) {
                    return string2;
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiprofileConsent", "Error on profile ID file name map. Error = " + e11.getMessage());
            }
        }
        Context context = this.f40825c;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        String string3 = sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string4 = sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!c.b.n(string3) && c.b.n(string4) && context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0L) < 63900) {
            try {
                this.f40825c.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                return str;
            } catch (IllegalArgumentException e12) {
                OTLogger.a(6, "MultiprofileConsent", "Error on file creation, file name = " + str);
                OTLogger.a(6, "MultiprofileConsent", "Error on file creation, error = " + e12.getMessage());
            }
        }
        return null;
    }

    public boolean t() {
        return x.v(this.f40823a.a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false);
    }

    public boolean u(String str) {
        if (str == null) {
            return false;
        }
        if (!c.b.n(this.f40823a.a().getString("OT_MULTI_PROFILE_ID_MAP", null))) {
            try {
                return !k(new JSONArray(r1), str);
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting profilemap. Error = " + e11.getMessage());
            }
        }
        return false;
    }

    public int v(String str) {
        String strM = m();
        if (!c.b.n(strM) && strM.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!c.b.n(str)) {
            this.f40824b.b(strM, str, true, true);
            return 1;
        }
        if (str == null && c.b.n(strM)) {
            this.f40824b.b(strM, p(), false, false);
            return 2;
        }
        if (str == null && !c.b.n(strM)) {
            return 3;
        }
        if (str == null || !str.isEmpty()) {
            return -1;
        }
        this.f40824b.b(strM, p(), true, true);
        return 4;
    }

    public void w(@NonNull String str) {
        this.f40823a.a().edit().putString("OT_ACTIVE_PROFILE_ID", str.toLowerCase(Locale.US)).apply();
    }

    public void x(@NonNull String str) {
        this.f40823a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", str).apply();
    }
}
