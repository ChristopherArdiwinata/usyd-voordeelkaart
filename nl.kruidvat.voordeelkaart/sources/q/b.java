package q;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import f.x;
import org.json.JSONException;
import org.json.JSONObject;
import s.f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static b f62107w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f62108a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f62122o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f62126s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f62127t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62109b = "On";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f62110c = "Off";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62111d = "SUB-CATEGORIES";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62112e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62113f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62114g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62115h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f62116i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f62117j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f62118k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f62119l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f62120m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f62121n = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f62123p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f62124q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f62125r = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f62128u = new f();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f62129v = new f();

    public static synchronized b a() {
        try {
            if (f62107w == null) {
                f62107w = new b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62107w;
    }

    @NonNull
    public static f b(@NonNull JSONObject jSONObject) {
        f fVar = new f();
        if (jSONObject.has("color")) {
            fVar.f66767b = jSONObject.getString("color");
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
            fVar.f66768c = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        }
        return fVar;
    }

    public void c(@NonNull Context context) {
        String str;
        String str2;
        String str3;
        i.f fVar;
        boolean z11;
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = this.f62108a;
            if (jSONObject != null) {
                str = "showFilterIcon";
                str2 = OTVendorListMode.GENERAL;
                str3 = "vendorListData";
            } else {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                str = "showFilterIcon";
                SharedPreferences sharedPreferencesA = new i.d(context, "OTT_DEFAULT_USER", false).a();
                Boolean bool = Boolean.FALSE;
                boolean zV = x.v(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false);
                str2 = OTVendorListMode.GENERAL;
                if (zV) {
                    str3 = "vendorListData";
                    fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z11 = true;
                } else {
                    str3 = "vendorListData";
                    fVar = null;
                    z11 = false;
                }
                new i.d(context, "OTT_DEFAULT_USER");
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                i.f fVar2 = fVar;
                if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new i.f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (z11) {
                    sharedPreferences = fVar2;
                }
                String string = sharedPreferences.getString("OT_OTT_DATA", null);
                jSONObject = !c.b.n(string) ? new JSONObject(string) : null;
            }
            this.f62108a = jSONObject;
            if (c.a.d(jSONObject)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = this.f62108a.optJSONObject("preferenceCenterData");
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("purposeList") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("purposeList")) != null) {
                this.f62109b = jSONObjectOptJSONObject.optString("ActiveText");
                this.f62110c = jSONObjectOptJSONObject.optString("InactiveText");
                this.f62111d = jSONObjectOptJSONObject.optString("SubCategoryHeaderText");
                this.f62122o = jSONObjectOptJSONObject.optBoolean("InteractionChoiceIsConsentShow");
                OTLogger.a(3, "OTTDataParser", "isInteractionChoiceIsConsent: " + this.f62122o);
                this.f62123p = jSONObjectOptJSONObject.optString("InteractionChoiceText");
            }
            JSONObject jSONObject2 = this.f62108a.getJSONObject("bannerData");
            d(jSONObject2, true);
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                    this.f62129v = b(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES));
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    this.f62128u = b(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
            }
            JSONObject jSONObject4 = this.f62108a.getJSONObject("preferenceCenterData");
            d(jSONObject4, false);
            if (jSONObject4.has("menu")) {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("menu");
                this.f62116i = jSONObject5.optString("color");
                this.f62117j = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                this.f62118k = jSONObject5.optString("focusColor");
                this.f62119l = jSONObject5.optString("focusTextColor");
                this.f62120m = jSONObject5.optString("activeColor");
                this.f62121n = jSONObject5.optString("activeTextColor");
            }
            JSONObject jSONObject6 = this.f62108a;
            String str4 = str3;
            if (jSONObject6.has(str4)) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject(str4);
                String str5 = str2;
                if (jSONObject7.has(str5)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(str5);
                    String str6 = str;
                    if (jSONObject8.has(str6)) {
                        this.f62125r = jSONObject8.getBoolean(str6);
                    }
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while parsing OTT data, error: " + e11.getMessage());
        }
    }

    public final void d(@NonNull JSONObject jSONObject, boolean z11) {
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (!z11) {
                this.f62114g = jSONObject2.optString("buttonFocusColor");
                this.f62115h = jSONObject2.optString("buttonFocusTextColor");
                this.f62127t = jSONObject2.optBoolean("buttonBorderShow");
            } else {
                this.f62112e = jSONObject2.optString("buttonFocusColor");
                this.f62113f = jSONObject2.optString("buttonFocusTextColor");
                this.f62124q = jSONObject2.optString("layout", "right");
                this.f62126s = jSONObject2.optBoolean("buttonBorderShow");
            }
        }
    }
}
