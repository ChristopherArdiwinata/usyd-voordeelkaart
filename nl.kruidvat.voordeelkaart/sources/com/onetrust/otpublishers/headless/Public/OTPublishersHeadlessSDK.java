package com.onetrust.otpublishers.headless.Public;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import e.a;
import f.c;
import f.c0;
import f.h;
import f.k;
import f.l;
import f.t;
import f.w;
import f.x;
import f.y;
import f.z;
import h.j;
import i.d;
import i.e;
import i.f;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.i;
import v.c1;
import v.d0;
import v.g0;
import v.h2;
import v.j0;
import v.p2;
import v.q;
import v.x0;
import w.b;

/* JADX INFO: loaded from: classes4.dex */
public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f21265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OTVendorUtils f21266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c0 f21267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f21270g;

    public OTPublishersHeadlessSDK(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f21264a = applicationContext;
        this.f21265b = new l(applicationContext);
        this.f21266c = new OTVendorUtils(getVendorListData(), getVendorListData("google"), getVendorListData(OTVendorListMode.GENERAL));
        this.f21270g = new a();
        this.f21267d = new c0(this.f21264a);
    }

    @Keep
    public static void enableOTSDKLog(int i11) {
        OTLogger.f21209a = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:9:0x004e, B:11:0x005a, B:18:0x0080, B:20:0x0086, B:17:0x007b, B:16:0x0063), top: B:28:0x004e, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(@androidx.annotation.NonNull androidx.fragment.app.u r9, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.a(androidx.fragment.app.u, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    @Keep
    public void addEventListener(@NonNull u uVar, @NonNull OTEventListener oTEventListener) {
        if (!b.i(uVar, "OTPublishersHeadlessSDK")) {
            OTLogger.a(5, "OneTrust", "addEventListener: activity passed - null");
            return;
        }
        addEventListener(oTEventListener);
        a eventListenerSetter = this.f21270g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            String str = (String) arrayList.get(i11);
            Fragment fragmentFindFragmentByTag = c.b.j(uVar, str) ? uVar.getSupportFragmentManager().findFragmentByTag(str) : null;
            if (fragmentFindFragmentByTag instanceof q) {
                s.i(eventListenerSetter, "eventListenerSetter");
                ((q) fragmentFindFragmentByTag).f76904d = eventListenerSetter;
            }
            if (fragmentFindFragmentByTag instanceof g0) {
                ((g0) fragmentFindFragmentByTag).M = eventListenerSetter;
            }
            if (fragmentFindFragmentByTag instanceof d0) {
                ((d0) fragmentFindFragmentByTag).f76675i2 = eventListenerSetter;
            }
            if (fragmentFindFragmentByTag instanceof h2) {
                s.i(eventListenerSetter, "eventListenerSetter");
                ((h2) fragmentFindFragmentByTag).f76773d = eventListenerSetter;
            }
        }
    }

    @Keep
    public void appendCustomDataElements(@NonNull JSONObject jSONObject) {
        f fVar;
        Context context = this.f21264a;
        new JSONObject();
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
        sharedPreferences.edit().putString("OT_DS_DATA_ELEMENT_OBJECT", jSONObject.toString()).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:9:0x004e, B:11:0x005a, B:18:0x0080, B:20:0x0086, B:17:0x007b, B:16:0x0063), top: B:28:0x004e, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@androidx.annotation.NonNull androidx.fragment.app.u r9, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.b(androidx.fragment.app.u, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void callSetupUI(@androidx.annotation.NonNull androidx.fragment.app.u r18, int r19, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r20) {
        /*
            Method dump skipped, instruction units count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.callSetupUI(androidx.fragment.app.u, int, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #2 {Exception -> 0x0025, blocks: (B:3:0x000f, B:5:0x001f, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0028), top: B:52:0x000f, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void callShowConsentPreferencesUI(@androidx.annotation.NonNull androidx.fragment.app.u r7, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r8) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.callShowConsentPreferencesUI(androidx.fragment.app.u, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    @Keep
    public void clearOTSDKConfigurationData() {
        this.f21264a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit().clear().apply();
    }

    @Keep
    public void clearOTSDKData() {
        new c.b().x(this.f21264a);
        reInitiateLocalVariable();
    }

    @Keep
    public void deleteProfile(String str, @NonNull OTCallback oTCallback) {
        if (str == null || c.b.n(str)) {
            OTLogger.a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.f21264a.getResources().getString(ry.f.f66692l), ""));
            return;
        }
        new j.d(this.f21264a).f(str, this, oTCallback, this.f21264a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.f21268e, this.f21269f);
        reInitiateLocalVariable();
    }

    @Keep
    public void dismissUI(@NonNull u uVar) {
        if (!isOTUIPresent(uVar)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "No OneTrust UI is present.");
            return;
        }
        try {
            if (c.b.j(uVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag instanceof q) {
                    ((q) fragmentFindFragmentByTag).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag2 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag2 instanceof g0) {
                    ((g0) fragmentFindFragmentByTag2).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag3 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag3 instanceof d0) {
                    ((d0) fragmentFindFragmentByTag3).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag4 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag4 instanceof h2) {
                    ((h2) fragmentFindFragmentByTag4).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag5 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag5 instanceof p2) {
                    ((p2) fragmentFindFragmentByTag5).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag6 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag6 instanceof x0) {
                    ((x0) fragmentFindFragmentByTag6).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag7 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag7 instanceof j0) {
                    ((j0) fragmentFindFragmentByTag7).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag8 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag8 instanceof c1) {
                    ((c1) fragmentFindFragmentByTag8).dismiss();
                }
            }
            if (c.b.j(uVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag9 = uVar.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag9 instanceof i) {
                    ((i) fragmentFindFragmentByTag9).dismiss();
                }
            }
        } catch (Exception e11) {
            OTLogger.a(6, "UIUtils", "Something went wrong while closing UI: " + e11.getMessage());
        }
    }

    @Keep
    public int getAgeGatePromptValue() {
        f fVar;
        Context context = this.f21264a;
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
        int i11 = sharedPreferences.getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.a(3, "AgeGateConsentHandler", "Default Age Gate Consent status :" + i11);
        return i11;
    }

    @Keep
    public JSONObject getBannerData() {
        Context context = this.f21264a;
        d dVar = new d(context, "OTT_DEFAULT_USER");
        new e(context);
        new g.d(context);
        String string = dVar.a().getString("OTT_BANNER_DATA", null);
        if (c.b.n(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    @NonNull
    @Keep
    public JSONObject getCommonData() {
        String string = new d(this.f21264a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e11.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public int getConsentStatusForGroupId(@NonNull String str) {
        return new e(this.f21264a).a(str);
    }

    @Keep
    public int getConsentStatusForSDKId(@NonNull String str) {
        return this.f21265b.f26787g.a(str, false);
    }

    @Keep
    public String getCurrentActiveProfile() {
        return new d(this.f21264a, "OTT_DEFAULT_USER", false).a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @NonNull
    @Keep
    public JSONObject getDomainGroupData() {
        String string = new d(this.f21264a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e11.getMessage());
            }
        }
        return new JSONObject();
    }

    @NonNull
    @Keep
    public JSONObject getDomainInfo() {
        String string = new d(this.f21264a, "OTT_DEFAULT_USER").a().getString("OTT_DOMAIN_DATA", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e11.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public OTGeolocationModel getLastDataDownloadedLocation() {
        String string = new d(this.f21264a, "OTT_DEFAULT_USER").a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
        if (c.b.n(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
        } catch (JSONException e11) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e11.getMessage());
        }
        return oTGeolocationModel;
    }

    @Keep
    public OTGeolocationModel getLastUserConsentedLocation() {
        String string = new d(this.f21264a, "OTT_DEFAULT_USER").a().getString("OT_CONSENTED_LOCATION", "");
        if (c.b.n(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
        } catch (JSONException e11) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e11.getMessage());
        }
        return oTGeolocationModel;
    }

    @NonNull
    @Keep
    public OTCache getOTCache() {
        f fVar;
        Context context = this.f21264a;
        OTCache.OTCacheBuilder oTCacheBuilderNewInstance = OTCache.OTCacheBuilder.newInstance();
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        oTCacheBuilderNewInstance.setDataSubjectIdentifier(string != null ? string : "");
        return oTCacheBuilderNewInstance.build();
    }

    @Keep
    public String getOTConsentJSForWebView() {
        f fVar;
        boolean z11;
        Context context = this.f21264a;
        c cVar = new c(context);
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
        if (!com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2.equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2))) {
            return cVar.b(true);
        }
        OTLogger.a(3, "WebviewConsentHelper", "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
        return cVar.b(false);
    }

    @NonNull
    @Keep
    public OTVendorUtils getOtVendorUtils() {
        return this.f21266c;
    }

    @Keep
    public JSONObject getPreferenceCenterData() {
        String string = new d(this.f21264a, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", null);
        if (c.b.n(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #1 {Exception -> 0x0024, blocks: (B:3:0x000e, B:5:0x001e, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0027), top: B:29:0x000e, inners: #0 }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getPurposeConsentLocal(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            android.content.Context r2 = r6.f21264a
            i.d r3 = new i.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            r2 = 3
            android.content.SharedPreferences r3 = r3.a()     // Catch: java.lang.Exception -> L24
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r3.getString(r4, r1)     // Catch: java.lang.Exception -> L24
            boolean r4 = c.b.n(r3)     // Catch: java.lang.Exception -> L24
            if (r4 != 0) goto L40
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24 org.json.JSONException -> L26
            r4.<init>(r3)     // Catch: java.lang.Exception -> L24 org.json.JSONException -> L26
            goto L45
        L24:
            r3 = move-exception
            goto L50
        L26:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L24
            r4.<init>()     // Catch: java.lang.Exception -> L24
            java.lang.String r5 = "error while returning culture domain data, err: "
            r4.append(r5)     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Exception -> L24
            r4.append(r3)     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Exception -> L24
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r0, r3)     // Catch: java.lang.Exception -> L24
        L40:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r4.<init>()     // Catch: java.lang.Exception -> L24
        L45:
            int r3 = r4.length()     // Catch: java.lang.Exception -> L24
            if (r3 <= 0) goto L68
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L24
            goto L68
        L50:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "empty data as SDK not yet initialized "
            r4.append(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r0, r3)
        L68:
            boolean r0 = c.b.n(r1)
            r1 = -1
            r3 = 5
            java.lang.String r4 = "Purpose Consent Update for id "
            java.lang.String r5 = "OTPublishersHeadlessSDK"
            if (r0 == 0) goto L8c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r7)
            java.lang.String r7 = " : -1, SDK not finished processing"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r5, r7)
            return r1
        L8c:
            boolean r0 = c.b.n(r7)
            if (r0 == 0) goto L98
            java.lang.String r7 = "Empty purpose id passed to get Purpose Consent Update"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r5, r7)
            return r1
        L98:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r7)
            java.lang.String r1 = " : "
            r0.append(r1)
            f.l r1 = r6.f21265b
            int r1 = r1.n(r7)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r5, r0)
            f.l r0 = r6.f21265b
            int r7 = r0.n(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getPurposeConsentLocal(java.lang.String):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #1 {Exception -> 0x0024, blocks: (B:3:0x000e, B:5:0x001e, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0027), top: B:33:0x000e, inners: #0 }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getPurposeLegitInterestLocal(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.getPurposeLegitInterestLocal(java.lang.String):int");
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str) {
        if (!c.b.n(str)) {
            return this.f21267d.u(str);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    public c0 getUcpHandler() {
        return this.f21267d;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorDetails(@NonNull String str, int i11) {
        if ("google".equalsIgnoreCase(str)) {
            return getVendorDetails(str, String.valueOf(i11));
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return getVendorDetails(i11);
        }
        return null;
    }

    @Keep
    @Deprecated
    public final JSONObject getVendorListData() {
        f fVar;
        String str;
        Context context = this.f21264a;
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
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (c.b.n(string)) {
            str = "Vendor List is empty";
        } else {
            str = "Saved IAB Active Vendor List : " + string;
        }
        OTLogger.a(3, "IABHelper", str);
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on Json object creation, error msg = " + e11.getMessage());
            }
        }
        return null;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorListUI() {
        JSONObject vendorListWithUserSelection = this.f21266c.getVendorListWithUserSelection(OTVendorListMode.IAB);
        if ((vendorListWithUserSelection == null || vendorListWithUserSelection.length() <= 0) && (vendorListWithUserSelection = getVendorListData(OTVendorListMode.IAB)) == null) {
            vendorListWithUserSelection = new JSONObject();
        }
        Log.d("OTPublishersHeadlessSDK", "getVendorListUI: " + vendorListWithUserSelection.length() + "," + vendorListWithUserSelection);
        return vendorListWithUserSelection;
    }

    @Keep
    public int isBannerShown(@NonNull Context context) {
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
        int i11 = sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
        OTLogger.a(4, "OneTrust", "Banner shown status : " + i11);
        return i11;
    }

    @Keep
    public boolean isOTUIPresent(@NonNull u uVar) {
        return c.b.j(uVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || c.b.j(uVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || c.b.j(uVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    public void loadData(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull OTCallback oTCallback, boolean z11) {
        if (z11) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Starting OT SDK network call.");
            if (!c.b.r(str3)) {
                OTLogger.a(5, "OTPublishersHeadlessSDK", this.f21264a.getResources().getString(ry.f.f66699s));
            }
            new h.e(this.f21264a).g(str, str2, str3, oTCallback, this.f21268e, this.f21269f, this);
            return;
        }
        if (new d(this.f21264a, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false)) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            a(oTCallback);
            return;
        }
        OTLogger.a(6, "OTPublishersHeadlessSDK", "Server not reachable");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.f21264a.getResources().getString(ry.f.f66681a) + " as server was not reachable", ""));
    }

    @Keep
    public void optIntoSaleOfData() {
        f fVar;
        Context context = this.f21264a;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new h(this.f21264a).f(true, true)) {
            Context context2 = this.f21264a;
            OTLogger.a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    public void optOutOfSaleOfData() {
        f fVar;
        boolean z11;
        Context context = this.f21264a;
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
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new h(this.f21264a).f(false, true)) {
            Context context2 = this.f21264a;
            OTLogger.a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    @Deprecated
    public boolean overrideDataSubjectIdentifier(@NonNull String str) {
        if (str == null) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "overrideDataSubjectIdentifier: Pass a valid identifier!!");
            return false;
        }
        if (x.v(new d(this.f21264a, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "This method is now deprecated and replaced with renameProfile().");
            return c.b.n(str) ? switchUserProfile(str) : renameProfile("", str);
        }
        if (!str.isEmpty()) {
            try {
                k kVar = new k(this.f21264a);
                kVar.c(this.f21264a, str);
                kVar.b(2);
                return true;
            } catch (JSONException e11) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "error in updating consent : " + e11.getMessage());
                return false;
            }
        }
        Context context = this.f21264a;
        k kVar2 = new k(context);
        if (str.isEmpty()) {
            d dVar = new d(context, "OTT_DEFAULT_USER", false);
            String string = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (c.b.n(string)) {
                string = UUID.randomUUID().toString();
                dVar.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
            }
            str = string;
            OTLogger.a(4, "OTUtils", "Generated identifier = " + str);
            kVar2.b(1);
        } else {
            kVar2.b(2);
        }
        kVar2.e(str);
        kVar2.f();
        return true;
    }

    public void reInitVendorArray() {
        this.f21266c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData("google"), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.f21265b = new l(this.f21264a);
        this.f21267d = new c0(this.f21264a);
        reInitVendorArray();
    }

    @Keep
    public void renameProfile(@NonNull String str, @NonNull String str2, @NonNull OTCallback oTCallback) {
        if (c.b.n(str)) {
            OTLogger.a(5, "OneTrust", "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            str = new d(this.f21264a, "OTT_DEFAULT_USER", false).a().getString("OT_ACTIVE_PROFILE_ID", "");
            if (c.b.n(str)) {
                OTLogger.a(5, "OneTrust", "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.f21264a.getResources().getString(ry.f.f66694n), ""));
                return;
            }
        }
        if (c.b.n(str2)) {
            OTLogger.a(5, "OneTrust", "Empty newProfileID passed,  Please pass a valid user ID to update.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.f21264a.getResources().getString(ry.f.f66694n), ""));
        } else if (new j.d(this.f21264a).h(str, str2)) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.f21264a.getResources().getString(ry.f.f66695o), ""));
        } else {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.f21264a.getResources().getString(ry.f.f66694n), ""));
        }
    }

    @Keep
    public void resetUpdatedConsent() {
        OTLogger.a(4, "OTPublishersHeadlessSDK", "Clearing user selections/local variables.");
        reInitiateLocalVariable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a9 A[Catch: JSONException -> 0x03ca, TryCatch #11 {JSONException -> 0x03ca, blocks: (B:141:0x0394, B:144:0x03a9, B:145:0x03b0, B:147:0x03b6, B:156:0x03db, B:159:0x03e9), top: B:248:0x0394 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b8  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveConsent(@androidx.annotation.NonNull java.lang.String r27) {
        /*
            Method dump skipped, instruction units count: 1752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.saveConsent(java.lang.String):void");
    }

    @Keep
    public void setEnvironment(@NonNull String str) {
        this.f21268e = str;
    }

    @Keep
    public void setFetchDataURL(@NonNull String str) {
        this.f21269f = str;
    }

    public boolean setMultiProfileConfig(OTSdkParams oTSdkParams, @NonNull OTCallback oTCallback, @NonNull j.d dVar) {
        String strA = dVar.a(oTSdkParams);
        if (!dVar.u(strA)) {
            dVar.v(dVar.a(oTSdkParams));
            OTLogger.a(3, "MultiprofileConsent", "Downloading the data for dsid = " + dVar.m());
            return true;
        }
        SharedPreferences sharedPreferences = this.f21264a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (sharedPreferences.getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            int iR = dVar.r();
            int i11 = sharedPreferences.getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
            if (iR < i11) {
                OTLogger.a(3, "MultiprofileConsent", "setMultiProfileConfig: profile created and set to " + strA);
                dVar.v(dVar.a(oTSdkParams));
                return true;
            }
            OTLogger.a(5, "MultiprofileConsent", "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
            OTLogger.a(3, "MultiprofileConsent", "multiProfileCount = " + iR + ", multiProfileLimit = " + i11);
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.f21264a.getResources().getString(ry.f.f66682b), ""));
            return false;
        }
        String strM = dVar.m();
        OTLogger.a(4, "MultiprofileConsent", "Multi Profile Consent is disabled.");
        if (strM != null && !c.b.n(strM)) {
            try {
                dVar.e(strM);
                OTLogger.a(4, "MultiprofileConsent", "Deleting the current profile : " + strM);
            } catch (JSONException e11) {
                OTLogger.a(6, "MultiprofileConsent", "Error on profile delete : " + strM + " , error = " + e11.getMessage());
            }
            dVar.w("");
        }
        dVar.v(dVar.a(oTSdkParams));
        return true;
    }

    @Keep
    public boolean setOTCache(@NonNull OTCache oTCache) {
        return new w().a(this.f21264a, this, oTCache);
    }

    @Keep
    public void setOTOfflineData(@NonNull JSONObject jSONObject) {
        f fVar;
        boolean z11;
        f fVar2 = null;
        boolean z12 = true;
        try {
            new h.k().a(this.f21264a, this, jSONObject);
            Context context = this.f21264a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                fVar = null;
                z11 = false;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            sharedPreferences.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", true).apply();
        } catch (JSONException unused) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on setting offline data.");
            OTLogger.a(3, "OTPublishersHeadlessSDK", "Setting OfflineDataSetFlag to false.");
            Context context2 = this.f21264a;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar2 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z12 = false;
            }
            if (z12) {
                sharedPreferences2 = fVar2;
            }
            sharedPreferences2.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", false).apply();
        }
    }

    @Keep
    public boolean setOTUXParams(@NonNull OTUXParams oTUXParams) {
        return new y().a(this.f21264a, oTUXParams);
    }

    @Keep
    public void setupUI(@NonNull androidx.appcompat.app.c cVar, int i11) {
        callSetupUI(cVar, i11, null);
    }

    @Keep
    public boolean shouldShowBanner() {
        return showBannerReason() > -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #1 {Exception -> 0x0025, blocks: (B:4:0x000f, B:6:0x001f, B:13:0x0045, B:15:0x004b, B:12:0x0040, B:11:0x0028), top: B:28:0x000f, outer: #2, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int showBannerReason() {
        /*
            r7 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            r2 = 6
            r3 = -1
            android.content.Context r4 = r7.f21264a     // Catch: org.json.JSONException -> L80
            i.d r5 = new i.d     // Catch: org.json.JSONException -> L80
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r5.<init>(r4, r6)     // Catch: org.json.JSONException -> L80
            android.content.SharedPreferences r4 = r5.a()     // Catch: java.lang.Exception -> L25
            java.lang.String r5 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r4 = r4.getString(r5, r1)     // Catch: java.lang.Exception -> L25
            boolean r5 = c.b.n(r4)     // Catch: java.lang.Exception -> L25
            if (r5 != 0) goto L40
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25 org.json.JSONException -> L27
            r5.<init>(r4)     // Catch: java.lang.Exception -> L25 org.json.JSONException -> L27
            goto L45
        L25:
            r4 = move-exception
            goto L50
        L27:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L25
            r5.<init>()     // Catch: java.lang.Exception -> L25
            java.lang.String r6 = "error while returning culture domain data, err: "
            r5.append(r6)     // Catch: java.lang.Exception -> L25
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Exception -> L25
            r5.append(r4)     // Catch: java.lang.Exception -> L25
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Exception -> L25
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r0, r4)     // Catch: java.lang.Exception -> L25
        L40:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25
            r5.<init>()     // Catch: java.lang.Exception -> L25
        L45:
            int r4 = r5.length()     // Catch: java.lang.Exception -> L25
            if (r4 <= 0) goto L69
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L25
            goto L69
        L50:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L80
            r5.<init>()     // Catch: org.json.JSONException -> L80
            java.lang.String r6 = "empty data as SDK not yet initialized "
            r5.append(r6)     // Catch: org.json.JSONException -> L80
            java.lang.String r4 = r4.getMessage()     // Catch: org.json.JSONException -> L80
            r5.append(r4)     // Catch: org.json.JSONException -> L80
            java.lang.String r4 = r5.toString()     // Catch: org.json.JSONException -> L80
            r5 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r0, r4)     // Catch: org.json.JSONException -> L80
        L69:
            boolean r0 = c.b.n(r1)     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L70
            return r3
        L70:
            g.d r0 = new g.d     // Catch: org.json.JSONException -> L80
            android.content.Context r1 = r7.f21264a     // Catch: org.json.JSONException -> L80
            r0.<init>(r1)     // Catch: org.json.JSONException -> L80
            org.json.JSONObject r1 = r7.getBannerData()     // Catch: org.json.JSONException -> L80
            int r3 = r0.d(r1)     // Catch: org.json.JSONException -> L80
            goto L9b
        L80:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Error while computing show banner status,returning default value as false: "
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "OTPublishersHeadlessSDK"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r0)
        L9b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.showBannerReason():int");
    }

    @Keep
    public void showBannerUI(@NonNull androidx.appcompat.app.c cVar) {
        a(cVar, null);
    }

    @Keep
    public void showConsentPurposesUI(@NonNull u uVar) {
        callShowConsentPreferencesUI(uVar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #3 {Exception -> 0x0025, blocks: (B:3:0x000f, B:5:0x001f, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0028), top: B:47:0x000f, inners: #1 }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showConsentUI(@androidx.annotation.NonNull androidx.fragment.app.u r8, int r9, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r10, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTConsentUICallback r11) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.showConsentUI(androidx.fragment.app.u, int, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration, com.onetrust.otpublishers.headless.Public.OTConsentUICallback):void");
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull androidx.appcompat.app.c cVar) {
        b(cVar, null);
    }

    @Keep
    public void startSDK(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, @NonNull OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Keep
    @Deprecated
    public boolean switchUserProfile(@NonNull String str) {
        boolean zO = new j.d(this.f21264a).o(str, this, null, false, this.f21268e, this.f21269f);
        if (zO) {
            reInitiateLocalVariable();
        }
        return zO;
    }

    public void updateAllSDKConsentStatus(@NonNull JSONArray jSONArray, boolean z11) {
        z zVar = this.f21265b.f26787g;
        String string = zVar.f26807a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (c.b.n(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string2 = jSONArray.get(i11).toString();
                if (jSONObject.has(string2) && 2 != jSONObject.getInt(string2)) {
                    zVar.f26809c.put(string2, z11 ? 1 : 0);
                }
            }
            OTLogger.a(4, "SdkListHelper", "Updated All SDK status for  - " + zVar.f26809c);
        } catch (JSONException e11) {
            OTLogger.a(6, "SdkListHelper", "Error while updating all sdk status " + e11.getMessage());
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(@NonNull String str, boolean z11) {
        this.f21266c.updateAllVendorsConsentLocal(str, z11);
    }

    @Keep
    public void updatePurposeConsent(@NonNull String str, boolean z11) {
        this.f21265b.q(str, z11);
    }

    @Keep
    public void updatePurposeLegitInterest(@NonNull String str, boolean z11) {
        if (c.b.n(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty purpose id passed to update Purpose LegitInterest method.");
            return;
        }
        if (!str.startsWith("IABV2")) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid ID " + str + " passed to update Purpose LegitInterest");
            return;
        }
        l lVar = this.f21265b;
        try {
            if (!new JSONObject(lVar.f26784d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "")).getJSONObject("purposeLegitimateInterests").has(t.p(str))) {
                OTLogger.a(5, "CustomGroupDetails", "Legitimate Interest value not updated for Purpose " + str);
                return;
            }
            lVar.f26783c.put(str, z11 ? 1 : 0);
            OTLogger.a(4, "CustomGroupDetails", "Legitimate Interest value updated for Purpose " + str + " with value : " + z11);
        } catch (Exception e11) {
            OTLogger.a(6, "CustomGroupDetails", "error in updating purpose legitimate interest status. err = " + e11.getMessage());
        }
    }

    public void updateSDKConsentStatus(@NonNull String str, boolean z11) {
        this.f21265b.s(str, z11);
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z11) {
        if (c.b.n(str3) || c.b.n(str2) || c.b.n(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Custom Preference Options");
            return;
        }
        if (getUCPurposeConsent(str3) < 1) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
            return;
        }
        this.f21267d.g(str2, str.trim() + str3.trim() + str2.trim(), z11, str);
    }

    @Keep
    public void updateVendorConsent(@NonNull String str, @NonNull String str2, boolean z11) {
        if ("google".equalsIgnoreCase(str) || OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (c.b.n(str2)) {
                OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
        } else {
            if (!OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                return;
            }
            if (c.b.n(str2)) {
                OTLogger.a(5, "GeneralVendors", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            i.b bVar = new i.b(new d(this.f21264a, "OTT_DEFAULT_USER"));
            if (!bVar.b() || !bVar.c()) {
                OTLogger.a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
                return;
            }
        }
        this.f21266c.updateVendorConsentStatus(str, str2, z11);
    }

    @Keep
    public void updateVendorLegitInterest(@NonNull String str, @NonNull String str2, boolean z11) {
        if ("google".equalsIgnoreCase(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Legitimate Interest not supported for Google vendors.");
        } else {
            updateVendorLegitInterest(str2, z11);
        }
    }

    @Keep
    public void writeLogsToFile(boolean z11, boolean z12) {
        if (z11) {
            OTLogger.open(this.f21264a.getFilesDir() + "/OTPublisherHeadlessSDKLogs.log", 2, 1000000);
        } else if (z12 && !z11) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Write To File Should be Enabled!");
        }
        OTLogger.f21215g = z11;
        OTLogger.f21216h = z12;
    }

    @Keep
    public int getConsentStatusForGroupId(@NonNull String str, @NonNull String str2) {
        if (!c.b.n(str)) {
            int iA = new e(this.f21264a).a(str);
            return iA == -1 ? "active".equalsIgnoreCase(str2) ? 1 : 0 : iA;
        }
        OTLogger.a(4, "OTPublishersHeadlessSDK", "Invalid custom group Id passed - " + str);
        return -1;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorDetails(int i11) {
        try {
            JSONObject vendorListWithUserSelectionWithoutFallback = this.f21266c.getVendorListWithUserSelectionWithoutFallback(OTVendorListMode.IAB);
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = getVendorListData(OTVendorListMode.IAB);
            }
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = new JSONObject();
            }
            return new f.a().a(this.f21264a, i11, OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i11)));
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e11.getMessage());
            return null;
        }
    }

    @Keep
    public JSONObject getVendorListUI(@NonNull String str) {
        if (!"google".equalsIgnoreCase(str)) {
            return OTVendorListMode.IAB.equalsIgnoreCase(str) ? getVendorListUI() : this.f21266c.getVendorListWithUserSelection(OTVendorListMode.GENERAL);
        }
        JSONObject vendorListWithUserSelection = this.f21266c.getVendorListWithUserSelection(str);
        if (vendorListWithUserSelection.length() > 0) {
            return vendorListWithUserSelection;
        }
        JSONObject vendorListData = getVendorListData(str);
        return vendorListData == null ? new JSONObject() : vendorListData;
    }

    @Keep
    public void setupUI(@NonNull u uVar, int i11) {
        callSetupUI(uVar, i11, null);
    }

    @Keep
    public void showBannerUI(@NonNull u uVar) {
        a(uVar, null);
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull u uVar) {
        b(uVar, null);
    }

    @Keep
    public void startSDK(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, boolean z11, @NonNull OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, z11, oTCallback);
    }

    @Keep
    public void switchUserProfile(@NonNull String str, @NonNull OTCallback oTCallback) {
        if (new j.d(this.f21264a).o(str, this, oTCallback, this.f21264a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.f21268e, this.f21269f)) {
            reInitiateLocalVariable();
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(boolean z11) {
        this.f21266c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z11);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Keep
    public void updatePurposeConsent(@NonNull String str, boolean z11, boolean z12) {
        if (!z12) {
            updatePurposeConsent(str, z11);
            return;
        }
        l lVar = this.f21265b;
        if (lVar.q(str, z11)) {
            if (c.b.n(lVar.f26786f)) {
                try {
                    lVar.f26786f = lVar.a();
                } catch (JSONException unused) {
                    OTLogger.a(6, "CustomGroupDetails", "Error on creating valid consent able parent child map.");
                }
            }
            String str2 = lVar.f26786f;
            if (c.b.n(str2)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                boolean z13 = false;
                if (jSONObject.has(str)) {
                    JSONArray jSONArray = jSONObject.getJSONArray(str);
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        lVar.q(jSONArray.get(i11).toString(), z11);
                    }
                    return;
                }
                String strB = lVar.b(str);
                if (strB != null && !c.b.n(strB)) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray(strB);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= jSONArray2.length()) {
                            z13 = true;
                            break;
                        } else if (lVar.n(jSONArray2.get(i12).toString()) != 1) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    lVar.q(strB, z13);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "CustomGroupDetails", "Error on getting parent child JSON. Error message = " + e11.getMessage());
            }
        }
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str, @NonNull String str2) {
        if (!c.b.n(str2) && !c.b.n(str)) {
            return this.f21267d.a(str, str2);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Topic Consent Status");
        return -1;
    }

    @Keep
    public JSONObject getVendorDetails(@NonNull String str, @NonNull String str2) {
        try {
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                JSONObject vendorDetails = getVendorDetails(Integer.parseInt(str2));
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorDetails);
                return vendorDetails;
            }
            if ("google".equalsIgnoreCase(str)) {
                JSONObject vendorListWithUserSelectionWithoutFallback = this.f21266c.getVendorListWithUserSelectionWithoutFallback(str);
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = getVendorListData(str);
                }
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = new JSONObject();
                }
                JSONObject vendorsListObject = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, str2);
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject);
                return vendorsListObject;
            }
            JSONObject vendorListWithUserSelectionWithoutFallback2 = this.f21266c.getVendorListWithUserSelectionWithoutFallback(str);
            if (vendorListWithUserSelectionWithoutFallback2 == null) {
                vendorListWithUserSelectionWithoutFallback2 = getVendorListData(str);
            }
            if (vendorListWithUserSelectionWithoutFallback2 == null) {
                vendorListWithUserSelectionWithoutFallback2 = new JSONObject();
            }
            JSONObject vendorsListObject2 = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback2, str2);
            OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject2);
            return vendorsListObject2;
        } catch (JSONException e11) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e11.getMessage());
            return null;
        }
    }

    @Keep
    public void setupUI(@NonNull u uVar, int i11, @NonNull OTConfiguration oTConfiguration) {
        callSetupUI(uVar, i11, oTConfiguration);
    }

    public void showBannerUI(@NonNull u uVar, @NonNull OTConfiguration oTConfiguration) {
        a(uVar, oTConfiguration);
    }

    @Keep
    public void showPreferenceCenterUI(@NonNull u uVar, @NonNull OTConfiguration oTConfiguration) {
        b(uVar, oTConfiguration);
    }

    @Keep
    @Deprecated
    public void updateVendorLegitInterest(@NonNull String str, boolean z11) {
        if (c.b.n(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            if (getDomainGroupData().isNull("LegIntSettings")) {
                return;
            }
            if (getDomainGroupData().getJSONObject("LegIntSettings").getBoolean("PAllowLI")) {
                this.f21266c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z11);
                return;
            }
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Not updated LI value for vendor ID " + str + ", LI not configured for this vendor Id.");
        } catch (Exception e11) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error while checking LI feature toggle" + e11.getMessage());
        }
    }

    @Keep
    public int getUCPurposeConsent(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (!c.b.n(str3) && !c.b.n(str2) && !c.b.n(str)) {
            return this.f21267d.b(str, str3, str2);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, @NonNull String str2, boolean z11) {
        if (c.b.n(str2) || c.b.n(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Topics");
            return;
        }
        if (getUCPurposeConsent(str2) < 1) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
            return;
        }
        this.f21267d.t(str.trim() + str2.trim(), str, z11);
    }

    @Keep
    @Deprecated
    public boolean deleteProfile(String str) {
        if (str == null || c.b.n(str)) {
            OTLogger.a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean zF = new j.d(this.f21264a).f(str, this, null, false, this.f21268e, this.f21269f);
        reInitiateLocalVariable();
        return zF;
    }

    @Keep
    public void updateUCPurposeConsent(@NonNull String str, boolean z11) {
        if (c.b.n(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Purposes");
        } else {
            this.f21267d.h(str, z11);
        }
    }

    @Keep
    public JSONObject getVendorListData(@NonNull String str) {
        d dVar = new d(this.f21264a, "OTT_DEFAULT_USER");
        i.b bVar = new i.b(dVar);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            JSONObject jSONObjectA = bVar.a();
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Saved General Vendors : " + jSONObjectA);
            return jSONObjectA;
        }
        if ("google".equalsIgnoreCase(str)) {
            try {
                String string = dVar.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                if (!c.b.n(string)) {
                    return new JSONObject(string);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e11.getMessage());
            }
            return null;
        }
        return getVendorListData();
    }

    @Keep
    @Deprecated
    public void updateVendorConsent(@NonNull String str, boolean z11) {
        if (c.b.n(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.f21266c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z11);
        }
    }

    @Keep
    @Deprecated
    public boolean renameProfile(@NonNull String str, @NonNull String str2) {
        if (c.b.n(str)) {
            OTLogger.a(5, "OneTrust", "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            str = new d(this.f21264a, "OTT_DEFAULT_USER", false).a().getString("OT_ACTIVE_PROFILE_ID", "");
            if (c.b.n(str)) {
                OTLogger.a(5, "OneTrust", "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
                return false;
            }
        }
        if (c.b.n(str2)) {
            OTLogger.a(5, "OneTrust", "Empty newProfileID passed,  Please pass a valid user ID to update.");
            return false;
        }
        return new j.d(this.f21264a).h(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #1 {Exception -> 0x0064, blocks: (B:9:0x0052, B:11:0x005e, B:18:0x0085, B:20:0x008b, B:17:0x0080, B:16:0x0067), top: B:44:0x0052, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTCallback r13) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.a(com.onetrust.otpublishers.headless.Public.OTCallback):void");
    }

    @Keep
    public void addEventListener(@NonNull OTEventListener oTEventListener) {
        a aVar = this.f21270g;
        aVar.getClass();
        OTLogger.a(3, "EventListenerSetter", "clear OTEventListener.");
        aVar.f24611a.clear();
        a aVar2 = this.f21270g;
        aVar2.getClass();
        if (oTEventListener == null) {
            OTLogger.a(3, "EventListenerSetter", "OtEventListener set with null called.");
            return;
        }
        OTLogger.a(3, "EventListenerSetter", "Add OtEventListener, value = " + oTEventListener);
        aVar2.f24611a.add(oTEventListener);
    }

    public final void a(@NonNull String str, @NonNull String str2, @NonNull String str3, OTSdkParams oTSdkParams, boolean z11, @NonNull OTCallback oTCallback) {
        SharedPreferences fVar;
        boolean z12;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        int i11;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean multiProfileConfig;
        String str8;
        String str9;
        f fVar2;
        boolean z13;
        boolean z14;
        f fVar3;
        boolean z15;
        int i12;
        boolean z16;
        f fVar4;
        if (c.b.n(str) || c.b.n(str2)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "empty parameters passed");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.f21264a.getResources().getString(ry.f.f66682b), ""));
        }
        new l.a(this.f21264a).c();
        c.b bVar = new c.b();
        Context context = this.f21264a;
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        Boolean bool = Boolean.FALSE;
        if (x.v(sharedPreferences4.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            fVar = null;
            z12 = false;
        }
        SharedPreferences sharedPreferences5 = fVar;
        if (!z12) {
            fVar = sharedPreferences3;
        }
        boolean z17 = z12;
        String string = fVar.getString("OTT_BLOBLOCATION", "");
        if (z17) {
            sharedPreferences2 = sharedPreferences3;
            sharedPreferences = sharedPreferences5;
        } else {
            sharedPreferences = sharedPreferences3;
            sharedPreferences2 = sharedPreferences;
        }
        String string2 = sharedPreferences.getString("OTT_DOMAIN", "");
        String string3 = (z17 ? sharedPreferences5 : sharedPreferences2).getString("OTT_LANG_CODE", "");
        String str10 = string.trim() + string2.trim();
        String str11 = str.trim() + str2.trim();
        OTLogger.a(4, "OTUtils", "OTT data parameters" + str10 + "," + str11);
        boolean zEquals = str10.equals(str11);
        if (c.b.n(string) && c.b.n(string2) && c.b.n(string3)) {
            if (z17) {
                sharedPreferences2 = sharedPreferences5;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.putString("OTT_BLOBLOCATION", str);
            editorEdit.putString("OTT_DOMAIN", str2);
            editorEdit.putString("OTT_LANG_CODE", str3);
            editorEdit.apply();
            OTLogger.a(4, "OTUtils", "saving init parameters to preferences");
        } else {
            if (zEquals) {
                i11 = 4;
                str4 = "OTT data parameters not changed";
            } else {
                bVar.x(context);
                reInitiateLocalVariable();
                if (z17) {
                    sharedPreferences2 = sharedPreferences5;
                }
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putString("OTT_BLOBLOCATION", str);
                editorEdit2.putString("OTT_DOMAIN", str2);
                editorEdit2.putString("OTT_LANG_CODE", str3);
                editorEdit2.apply();
                i11 = 4;
                OTLogger.a(4, "OTUtils", "saving init parameters to preferences");
                str4 = "OTT data parameters changed";
            }
            OTLogger.a(i11, "OTUtils", str4);
        }
        j.d dVar = new j.d(this.f21264a);
        if (c.b.n(dVar.m()) || dVar.r() == 0) {
            OTLogger.a(3, "MultiprofileConsent", "Setting first profile configuration.");
            if (dVar.v(dVar.a(oTSdkParams)) < 0 || dVar.t()) {
                str5 = "OT_ENABLE_MULTI_PROFILE";
                str6 = "OTT_DEFAULT_USER";
                str7 = "com.onetrust.otpublishers.headless.preference";
            } else {
                OTLogger.a(3, "multiProfileEnabled", "startOTSDKFlow flow ,calling enableMultiProfile.");
                Context context2 = this.f21264a;
                StringBuilder sb2 = new StringBuilder();
                str7 = "com.onetrust.otpublishers.headless.preference";
                sb2.append(str7);
                str6 = "OTT_DEFAULT_USER";
                sb2.append(str6);
                SharedPreferences sharedPreferences6 = context2.getSharedPreferences(sb2.toString(), 0);
                OTLogger.a(3, "multiProfileEnabled", "enableMultiProfile called.");
                str5 = "OT_ENABLE_MULTI_PROFILE";
                sharedPreferences6.edit().putString(str5, Boolean.TRUE.toString()).apply();
                OTLogger.a(3, "multiProfileEnabled", "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            multiProfileConfig = true;
        } else {
            multiProfileConfig = setMultiProfileConfig(oTSdkParams, oTCallback, dVar);
            str5 = "OT_ENABLE_MULTI_PROFILE";
            str6 = "OTT_DEFAULT_USER";
            str7 = "com.onetrust.otpublishers.headless.preference";
        }
        if (multiProfileConfig) {
            Context context3 = this.f21264a;
            SharedPreferences sharedPreferences7 = context3.getSharedPreferences(str7 + str6, 0);
            if (x.v(context3.getSharedPreferences(str7 + str6, 0).getString(str5, bool.toString()), false)) {
                str8 = "OT_ACTIVE_PROFILE_ID";
                str9 = "";
                fVar2 = new f(context3, sharedPreferences7, sharedPreferences7.getString(str8, str9));
                z13 = true;
            } else {
                str8 = "OT_ACTIVE_PROFILE_ID";
                str9 = "";
                fVar2 = null;
                z13 = false;
            }
            if (z13) {
                sharedPreferences7 = fVar2;
            }
            SharedPreferences.Editor editorEdit3 = sharedPreferences7.edit();
            if (oTSdkParams != null) {
                if (oTSdkParams.getCreateProfile() != null) {
                    editorEdit3.putString("OTT_CREATE_CONSENT_PROFILE_STRING", oTSdkParams.getCreateProfile());
                }
                if (oTSdkParams.getOTCountryCode() != null) {
                    editorEdit3.putString("OTT_COUNTRY_CODE", oTSdkParams.getOTCountryCode());
                }
                if (oTSdkParams.getOTRegionCode() != null) {
                    editorEdit3.putString("OTT_REGION_CODE", oTSdkParams.getOTRegionCode());
                }
                if (oTSdkParams.getOTSdkAPIVersion() != null) {
                    editorEdit3.putString("OTT_SDK_API_VERSION", oTSdkParams.getOTSdkAPIVersion());
                }
                if (oTSdkParams.getOtBannerHeight() != null) {
                    editorEdit3.putString("OTT_BANNER_POSITION", oTSdkParams.getOtBannerHeight());
                } else {
                    editorEdit3.putString("OTT_BANNER_POSITION", str9);
                }
                boolean syncWebSDKConsent = oTSdkParams.getSyncWebSDKConsent();
                SharedPreferences sharedPreferences8 = context3.getSharedPreferences(str7 + str6, 0);
                if (x.v(context3.getSharedPreferences(str7 + str6, 0).getString(str5, bool.toString()), false)) {
                    fVar4 = new f(context3, sharedPreferences8, sharedPreferences8.getString(str8, str9));
                    z16 = true;
                } else {
                    z16 = false;
                    fVar4 = null;
                }
                if (!syncWebSDKConsent) {
                    if (z16) {
                        sharedPreferences8 = fVar4;
                    }
                    sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                    OTLogger.a(4, "OTUtils", "syncWebSDKConsent Disabled.");
                } else {
                    boolean z18 = z16;
                    String string4 = (z16 ? fVar4 : sharedPreferences8).getString("OTT_DOMAIN", str9);
                    SharedPreferences sharedPreferences9 = context3.getSharedPreferences(str7 + str6, 0);
                    f fVar5 = fVar4;
                    if (x.v(new d(context3, str6, false).a().getString(str5, bool.toString()), false)) {
                        new f(context3, sharedPreferences9, sharedPreferences9.getString(str8, str9));
                    }
                    if (!string4.trim().equals(context3.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", str9).trim())) {
                        if (z18) {
                            sharedPreferences8 = fVar5;
                        }
                        sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a(5, "OneTrust", "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if ((z18 ? fVar5 : sharedPreferences8).getInt("OT_MIGRATION_STATUS", 5) != 3) {
                            if (z18) {
                                sharedPreferences8 = fVar5;
                            }
                            sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                            OTLogger.a(4, "OneTrust", "Configured for Syncing data from Web SDK");
                        }
                    }
                }
                OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
                if (otProfileSyncParams != null) {
                    if (otProfileSyncParams.getSyncProfile() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams.getSyncProfile());
                    }
                    String identifier = otProfileSyncParams.getIdentifier();
                    if (identifier == null) {
                        OTLogger.a(4, "OTUtils", "setDataSubjectIdentifier: Pass a valid identifier.");
                        z14 = true;
                        fVar3 = null;
                    } else {
                        k kVar = new k(context3);
                        if (identifier.isEmpty()) {
                            SharedPreferences sharedPreferences10 = context3.getSharedPreferences(str7 + str6, 0);
                            fVar3 = null;
                            String string5 = sharedPreferences10.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (c.b.n(string5)) {
                                string5 = UUID.randomUUID().toString();
                                sharedPreferences10.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string5).apply();
                            }
                            identifier = string5;
                            OTLogger.a(4, "OTUtils", "Generated identifier = " + identifier);
                            z14 = true;
                            kVar.b(1);
                        } else {
                            z14 = true;
                            fVar3 = null;
                            kVar.b(2);
                        }
                        kVar.e(identifier);
                        kVar.f();
                    }
                    if (otProfileSyncParams.getSyncProfileAuth() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams.getSyncProfileAuth());
                    }
                    if (otProfileSyncParams.getTenantId() != null) {
                        editorEdit3.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams.getTenantId());
                    }
                    if (otProfileSyncParams.getSyncGroupId() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams.getSyncGroupId());
                    }
                    OTLogger.a(3, "OTUtils", "OTSync Profile params : " + otProfileSyncParams.toString());
                } else {
                    z14 = true;
                    fVar3 = null;
                }
                OTUXParams oTUXParams = oTSdkParams.getOTUXParams();
                if (oTUXParams != null) {
                    if (oTUXParams.getUxParam() != null) {
                        c.b.h(context3, oTUXParams.getUxParam());
                    }
                    if (oTUXParams.getOTSDKTheme() != null) {
                        c.b.q(context3, oTUXParams.getOTSDKTheme());
                    }
                }
            } else {
                z14 = true;
                fVar3 = null;
            }
            editorEdit3.putBoolean("OTT_LOAD_OFFLINE_DATA", z11);
            editorEdit3.apply();
            OTLogger.a(4, "OTUtils", "saving OTSDK parameters to preferences");
            Context context4 = this.f21264a;
            UiModeManager uiModeManager = (UiModeManager) context4.getSystemService("uimode");
            SharedPreferences sharedPreferences11 = context4.getSharedPreferences(str7 + str6, 0);
            if (x.v(new d(context4, str6, false).a().getString(str5, bool.toString()), false)) {
                fVar3 = new f(context4, sharedPreferences11, sharedPreferences11.getString(str8, str9));
                z15 = z14;
            } else {
                z15 = false;
            }
            if (uiModeManager.getCurrentModeType() == 4) {
                OTLogger.a(4, "OneTrust", "SDK rendering on TV device");
                i12 = 101;
            } else {
                OTLogger.a(4, "OneTrust", "SDK rendering on mobile device");
                i12 = 102;
            }
            if (z15) {
                sharedPreferences11 = fVar3;
            }
            sharedPreferences11.edit().putInt("OT_UI_MODE_TYPE", i12).apply();
            if (!z11) {
                loadData(str, str2, str3, oTCallback, new j().a(this.f21264a));
            } else {
                OTLogger.a(4, "OTPublishersHeadlessSDK", "Loading offline data.");
                a(oTCallback);
            }
        }
    }
}
