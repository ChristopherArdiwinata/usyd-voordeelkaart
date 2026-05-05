package f;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f26774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.d f26775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f26776c;

    public h(@NonNull Context context) {
        this.f26774a = context;
        this.f26776c = PreferenceManager.getDefaultSharedPreferences(context);
        this.f26775b = new i.d(context, "OTT_DEFAULT_USER");
    }

    public static boolean e(@NonNull OTGeolocationModel oTGeolocationModel, @NonNull String str, boolean z11) {
        String str2 = oTGeolocationModel.country;
        String str3 = oTGeolocationModel.state;
        OTLogger.a(3, "IABCCPA_Consent", "bannerLoaded country = " + str2 + " state = " + str3);
        if (!c.b.n(str2)) {
            OTLogger.a(4, "IABCCPA_Consent", "Initialized location for CCPA = " + str);
            if (OTCCPAGeolocationConstants.CA.equalsIgnoreCase(str) && (!"US".equalsIgnoreCase(str2) || !"CA".equalsIgnoreCase(str3))) {
                return false;
            }
            if (OTCCPAGeolocationConstants.US.equalsIgnoreCase(str) && !"US".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return z11;
    }

    @NonNull
    public String a() {
        i.f fVar;
        Context context = this.f26774a;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getString("OT_CCPA_CATEGORY_ID", "");
    }

    public void b(@NonNull String str) {
        i.f fVar;
        boolean z11;
        Context context = this.f26774a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        new z.b(context);
        if (z11) {
            sharedPreferences = fVar;
        }
        boolean z12 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false);
        boolean zEquals = this.f26776c.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "").equals(str);
        if (!z12) {
            c(str, zEquals);
        } else if (this.f26776c.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            c(str, zEquals);
        }
    }

    public final void c(@NonNull String str, boolean z11) {
        if (z11) {
            return;
        }
        this.f26776c.edit().putString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, str).apply();
        OTLogger.a(4, "IABCCPA_Consent", "Resetting CCPA String on template change");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(@NonNull JSONObject jSONObject) {
        String str;
        Object[] objArr;
        String strOptString = jSONObject.optString("parentCCPACategory", "");
        String strOptString2 = jSONObject.optString("ccpaGeo", "");
        boolean zOptBoolean = jSONObject.optBoolean("ccpaLspa", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("ccpaExpNotice", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("computeCCPA", false);
        this.f26775b.a().edit().putBoolean("OT_COMPUTE_CCPA_REGION", zOptBoolean3).apply();
        OTGeolocationModel oTGeolocationModel = null;
        i.f fVar = null;
        if (!zOptBoolean3) {
            b("1---");
            String string = this.f26775b.a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
            if (c.b.n(strOptString)) {
                str = "Compute CCPA disabled for this template from OneTrust UI";
            } else {
                new i.d(this.f26774a, "OTT_DEFAULT_USER");
                if (!c.b.n(string)) {
                    oTGeolocationModel = new OTGeolocationModel();
                    try {
                        JSONObject jSONObject2 = new JSONObject(string);
                        oTGeolocationModel.country = jSONObject2.optString("country");
                        oTGeolocationModel.state = jSONObject2.optString("state");
                    } catch (JSONException e11) {
                        OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e11.getMessage());
                    }
                }
                if (!OTCCPAGeolocationConstants.ALL.equalsIgnoreCase(strOptString2) && (c.b.n(strOptString2) || oTGeolocationModel == null || !oTGeolocationModel.compareLocation(strOptString2))) {
                    str = "CCPA string not updated for location " + strOptString2 + " as user's location " + string + " is out of ccpa configured region";
                }
            }
            OTLogger.a(5, "OneTrust", str);
        } else if (!c.b.n(strOptString)) {
            if (c.b.o(strOptString, this.f26775b.a().getString("OT_UI_VALID_GROUP_IDS", ""))) {
                Context context = this.f26774a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    objArr = true;
                } else {
                    objArr = false;
                }
                new z.b(context);
                if (objArr != false) {
                    sharedPreferences = fVar;
                }
                String str2 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_USP1_STRING : OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
                if (!this.f26776c.contains(str2)) {
                    this.f26776c.edit().putString(str2, "1---").apply();
                    OTLogger.a(4, "IABCCPA_Consent", "CCPA initialized? = " + this.f26776c.contains(str2));
                }
                SharedPreferences.Editor editorEdit = this.f26775b.a().edit();
                editorEdit.putString("OT_CCPA_CATEGORY_ID", strOptString);
                editorEdit.putString("OTT_CCPA_GEOLOCATIONS", strOptString2);
                editorEdit.putBoolean("OTT_EXPLICIT_NOTICE", zOptBoolean2);
                editorEdit.putBoolean("OTT_AGREEMENT_TERMS_APPLIES", zOptBoolean);
                editorEdit.apply();
                f(new i.e(this.f26774a).a(strOptString) == 1, false);
            } else {
                OTLogger.a(5, "OneTrust", "Invalid CCPA configuration. Please assign SDKs to the CCPA category or its subgroups.");
            }
        }
        if (c.b.n(a())) {
            return;
        }
        new JSONArray();
        String strA = a();
        try {
            JSONObject jSONObject3 = new JSONObject(this.f26775b.a().getString("OTT_PARENT_GROUPS", ""));
            if (jSONObject3.has(strA)) {
                this.f26775b.a().edit().putString("OTT_CCPA_CUSTOM_GROUP_IDS", jSONObject3.getJSONArray(strA).toString()).apply();
            }
        } catch (JSONException e12) {
            OTLogger.a(6, "IABCCPA_Consent", "Error when CCPA subgroups are fetched, err : " + e12.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0349 A[Catch: JSONException -> 0x02f4, TryCatch #0 {JSONException -> 0x02f4, blocks: (B:87:0x029d, B:88:0x02a8, B:90:0x02ae, B:92:0x02e9, B:96:0x02f9, B:99:0x0304, B:101:0x030c, B:103:0x0312, B:116:0x0349, B:119:0x0368, B:118:0x035d, B:110:0x032d, B:113:0x0343, B:120:0x036c), top: B:144:0x029d }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x035d A[Catch: JSONException -> 0x02f4, TryCatch #0 {JSONException -> 0x02f4, blocks: (B:87:0x029d, B:88:0x02a8, B:90:0x02ae, B:92:0x02e9, B:96:0x02f9, B:99:0x0304, B:101:0x030c, B:103:0x0312, B:116:0x0349, B:119:0x0368, B:118:0x035d, B:110:0x032d, B:113:0x0343, B:120:0x036c), top: B:144:0x029d }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean f(boolean r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 1015
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.h.f(boolean, boolean):boolean");
    }

    public final void g(@NonNull String str) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f26774a);
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, str).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(str.charAt(1))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(str.charAt(2))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(str.charAt(3))).apply();
    }
}
