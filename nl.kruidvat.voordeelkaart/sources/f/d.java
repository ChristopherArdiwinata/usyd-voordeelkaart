package f;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f26763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.d f26764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i.e f26765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g.d f26766d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONArray f26768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONArray f26769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f26771i = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26767e = false;

    public d(@NonNull Context context) {
        this.f26763a = context;
        this.f26764b = new i.d(context, "OTT_DEFAULT_USER");
        this.f26765c = new i.e(context);
        this.f26766d = new g.d(context);
    }

    public static void C(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        D(jSONObject, jSONObject2, "PcTextColor");
        D(jSONObject, jSONObject2, "PcButtonColor");
        D(jSONObject, jSONObject2, "PcButtonColor");
        D(jSONObject, jSONObject2, "PcButtonTextColor");
        D(jSONObject, jSONObject2, "PcBackgroundColor");
        D(jSONObject, jSONObject2, "PcMenuColor");
        D(jSONObject, jSONObject2, "PcMenuHighLightColor");
        D(jSONObject, jSONObject2, "PcLinksTextColor");
        D(jSONObject, jSONObject2, "OptanonLogo");
        m(jSONObject, jSONObject2, "ShowCookieList");
        m(jSONObject, jSONObject2, "PCShowCookieHost");
        m(jSONObject, jSONObject2, "PCShowCookieDuration");
        m(jSONObject, jSONObject2, "PCShowCookieType");
        m(jSONObject, jSONObject2, "PCShowCookieCategory");
        D(jSONObject, jSONObject2, "BConsentText");
        D(jSONObject, jSONObject2, "BLegitInterestText");
        if (jSONObject2.has("PCShowCookieDescription") && !jSONObject2.isNull("PCShowCookieDescription")) {
            jSONObject.put("PCShowCookieDescription", jSONObject2.get("PCShowCookieDescription").toString());
        }
        D(jSONObject, jSONObject2, "AllowHostOptOut");
        D(jSONObject, jSONObject2, "IabLegalTextUrl");
        jSONObject.put("BConsentPurposesText", jSONObject2.optString("BConsentPurposesText", ""));
        jSONObject.put("BLegitimateInterestPurposesText", jSONObject2.optString("BLegitimateInterestPurposesText", ""));
        jSONObject.put("BSpecialFeaturesText", jSONObject2.optString("BSpecialFeaturesText", ""));
        jSONObject.put("BSpecialPurposesText", jSONObject2.optString("BSpecialPurposesText", ""));
        jSONObject.put("BFeaturesText", jSONObject2.optString("BFeaturesText", ""));
    }

    public static void D(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getString(str));
            } catch (JSONException e11) {
                OTLogger.a(6, "OTData", "Error in appending pc data key. key = " + str + "Error message : " + e11.getMessage());
            }
        }
    }

    public static void F(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        D(jSONObject, jSONObject2, "MainText");
        D(jSONObject, jSONObject2, "MainInfoText");
        D(jSONObject, jSONObject2, "AboutText");
        D(jSONObject, jSONObject2, "AboutLink");
        D(jSONObject, jSONObject2, "AlwaysActiveText");
        D(jSONObject, jSONObject2, "VendorLevelOptOut");
        D(jSONObject, jSONObject2, "PreferenceCenterPosition");
        D(jSONObject, jSONObject2, "PreferenceCenterConfirmText");
        D(jSONObject, jSONObject2, "VendorListText");
        D(jSONObject, jSONObject2, "PCGrpDescLinkPosition");
        D(jSONObject, jSONObject2, "ThirdPartyCookieListText");
        D(jSONObject, jSONObject2, "PreferenceCenterManagePreferencesText");
        m(jSONObject, jSONObject2, "ShowPreferenceCenterCloseButton");
        D(jSONObject, jSONObject2, "CloseText");
        D(jSONObject, jSONObject2, "AddLinksToCookiepedia");
        D(jSONObject, jSONObject2, "CookieListEnabled");
        D(jSONObject, jSONObject2, "Center");
        D(jSONObject, jSONObject2, "Panel");
        D(jSONObject, jSONObject2, "Popup");
        D(jSONObject, jSONObject2, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d);
        D(jSONObject, jSONObject2, "Tab");
        D(jSONObject, jSONObject2, "PCFirstPartyCookieListText");
        D(jSONObject, jSONObject2, "PCViewCookiesText");
        D(jSONObject, jSONObject2, "PCenterBackText");
        D(jSONObject, jSONObject2, "PCenterVendorsListText");
        D(jSONObject, jSONObject2, "PCIABVendorsText");
        D(jSONObject, jSONObject2, "PCenterViewPrivacyPolicyText");
        D(jSONObject, jSONObject2, "PCenterClearFiltersText");
        D(jSONObject, jSONObject2, "PCenterApplyFiltersText");
        D(jSONObject, jSONObject2, "PCenterAllowAllConsentText");
        D(jSONObject, jSONObject2, "PCenterRejectAllButtonText");
        m(jSONObject, jSONObject2, "PCenterShowRejectAllButton");
        D(jSONObject, jSONObject2, "ConfirmText");
        D(jSONObject, jSONObject2, "PCenterCookiesListText");
        D(jSONObject, jSONObject2, "PCenterCancelFiltersText");
        m(jSONObject, jSONObject2, "PCenterEnableAccordion");
        m(jSONObject, jSONObject2, "IsIabEnabled");
        D(jSONObject, jSONObject2, "PCGrpDescType");
        D(jSONObject, jSONObject2, "PCVendorFullLegalText");
        D(jSONObject, jSONObject2, "IabType");
        D(jSONObject, jSONObject2, "PCenterVendorListDescText");
        D(jSONObject, jSONObject2, "PCPrivacyLinkActionAriaLabel");
        D(jSONObject, jSONObject2, "PCLogoScreenReader");
        D(jSONObject, jSONObject2, "PCDSIDCopyAriaLabel");
        D(jSONObject, jSONObject2, "CloseText");
        D(jSONObject, jSONObject2, "PCenterVendorListSearch");
        D(jSONObject, jSONObject2, "PCenterCookieListSearch");
        D(jSONObject, jSONObject2, "PCenterVendorListFilterAria");
        D(jSONObject, jSONObject2, "PCenterCookieListFilterAria");
        D(jSONObject, jSONObject2, "PCVendorListFilterUnselectedAriaLabel");
        D(jSONObject, jSONObject2, "PCVendorListFilterSelectedAriaLabel");
        jSONObject.put("PCenterViewPrivacyPolicyText", jSONObject2.optString("PCenterViewPrivacyPolicyText", ""));
        jSONObject.put("PCenterVendorListLifespan", jSONObject2.optString("PCenterVendorListLifespan", ""));
        jSONObject.put("PCenterVendorListDisclosure", jSONObject2.optString("PCenterVendorListDisclosure", ""));
        jSONObject.put("PCenterVendorListNonCookieUsage", jSONObject2.optString("PCenterVendorListNonCookieUsage", ""));
        jSONObject.put("PCenterVendorListLifespanDay", jSONObject2.optString("PCenterVendorListLifespanDay", ""));
        jSONObject.put("PCenterVendorListLifespanDays", jSONObject2.optString("PCenterVendorListLifespanDays", ""));
        jSONObject.put("PCenterVendorListLifespanMonth", jSONObject2.optString("PCenterVendorListLifespanMonth", ""));
        jSONObject.put("PCenterVendorListLifespanMonths", jSONObject2.optString("PCenterVendorListLifespanMonths", ""));
        jSONObject.put("PCenterVendorListStorageIdentifier", jSONObject2.optString("PCenterVendorListStorageIdentifier", ""));
        jSONObject.put("PCenterVendorListStorageType", jSONObject2.optString("PCenterVendorListStorageType", ""));
        jSONObject.put("PCenterVendorListStorageDomain", jSONObject2.optString("PCenterVendorListStorageDomain", ""));
        jSONObject.put("PCenterVendorListStoragePurposes", jSONObject2.optString("PCenterVendorListStoragePurposes", ""));
        jSONObject.put("useGoogleVendors", jSONObject2.optString("useGoogleVendors", ""));
        jSONObject.put("PCVLSDomainsUsed", jSONObject2.optString("PCVLSDomainsUsed", ""));
        jSONObject.put("PCVLSUse", jSONObject2.optString("PCVLSUse", ""));
    }

    public static int a(@NonNull String str) {
        if ("OPT_OUT".equalsIgnoreCase(str) || "PENDING".equalsIgnoreCase(str) || "EXPIRED".equalsIgnoreCase(str) || "WITHDRAWN".equalsIgnoreCase(str)) {
            return 0;
        }
        return "ACTIVE".equalsIgnoreCase(str) ? 1 : -1;
    }

    public static void d(@NonNull String str, @NonNull JSONObject jSONObject) {
        boolean zEquals = str.equals("purposeLegitimateInterests");
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i11 = 0; i11 < jSONObject2.length(); i11++) {
                jSONObject2.put(jSONArrayNames.getString(i11), zEquals ? 1 : 0);
            }
            jSONObject.put(str, jSONObject2);
        }
    }

    public static void f(@NonNull JSONArray jSONArray, JSONArray jSONArray2) {
        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Name", jSONArray2.getJSONObject(i11).getString("Name"));
            jSONObject.put("SdkId", jSONArray2.getJSONObject(i11).getString("SdkId"));
            jSONObject.put("Description", jSONArray2.getJSONObject(i11).getString("Description"));
            jSONArray.put(jSONObject);
        }
    }

    public static void i(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, int i11, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray3) {
        String strOptString;
        if (c.b.n(jSONArray2.getJSONObject(i11).optString("PurposeId"))) {
            strOptString = "OT_PURPOSE_ID_" + i11;
        } else {
            jSONObject2.put("Id", jSONArray2.getJSONObject(i11).optString("PurposeId"));
            jSONObject2.put("TransactionType", oTPublishersHeadlessSDK.getConsentStatusForGroupId(jSONArray2.getJSONObject(i11).optString("CustomGroupId"), jSONArray2.getJSONObject(i11).getString("Status")) == 0 ? "NOTGIVEN" : "CONFIRMED");
            jSONArray.put(jSONObject2);
            strOptString = jSONArray2.getJSONObject(i11).optString("PurposeId");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("Id", jSONArray2.getJSONObject(i11).optString("PurposeId"));
            jSONObject3.put("TransactionType", jSONArray2.getJSONObject(i11).getString("Status").equals("inactive") ? "NOTGIVEN" : "CONFIRMED");
            jSONArray3.put(jSONObject3);
        }
        jSONObject.put(strOptString, jSONArray2.getJSONObject(i11).optString("CustomGroupId", ""));
    }

    public static void l(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        if (jSONObject2.has("IsIabEnabled") && jSONObject2.has("IabType")) {
            jSONObject.put("IsIabEnabled", jSONObject2.getBoolean("IsIabEnabled"));
            jSONObject.put("IabType", jSONObject2.getString("IabType"));
            if (!jSONObject2.getBoolean("IsIabEnabled") || "".equals(jSONObject2.getString("IabType"))) {
                return;
            }
            D(jSONObject, jSONObject2, "BannerDPDTitle");
            if (!jSONObject2.has("BannerDPDDescription") || jSONObject2.isNull("BannerDPDDescription")) {
                return;
            }
            jSONObject.put("BannerDPDDescription", jSONObject2.get("BannerDPDDescription").toString());
        }
    }

    public static void m(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getBoolean(str));
            } catch (JSONException e11) {
                OTLogger.a(6, "OTData", "Error in appending pc boolean data. key = " + str + "Error message : " + e11.getMessage());
            }
        }
    }

    public static void o(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str) {
        jSONObject.put(str.toLowerCase(Locale.ENGLISH), -1);
        if (jSONObject3.getString("Status").contains("always")) {
            jSONObject2.put(str, jSONObject3.getString("Status"));
        }
    }

    public static boolean r(@NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, boolean z11, @NonNull String str) {
        if (jSONObject.has(str) || z11) {
            return z11;
        }
        sharedPreferences.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", true).apply();
        return true;
    }

    public static boolean x(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3, boolean z11) {
        int iA = a(str2);
        if (iA == -1 || iA == jSONObject.getInt(str3)) {
            return z11;
        }
        OTLogger.a(4, "OTData", "Status setting to " + iA + ", groupID = " + str3 + ", purpose id = " + str);
        jSONObject.put(str3, iA);
        return true;
    }

    public static boolean y(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, boolean z11) {
        int iA = a(str2);
        if (!jSONObject.has(str) || iA == -1 || iA == jSONObject.getInt(str)) {
            return z11;
        }
        OTLogger.a(4, "OTData", "Parent status setting to " + iA + ", groupID = " + str);
        jSONObject.put(str, iA);
        return true;
    }

    public final void A(@NonNull JSONArray jSONArray, boolean z11, @NonNull JSONObject jSONObject) {
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            j(jSONArray, jSONObject, i11);
        }
        if (z11) {
            return;
        }
        this.f26764b.a().edit().putString("OTT_CONSENT_STATUS", jSONObject.toString()).apply();
        String string = this.f26764b.a().getString("OT_IAB_DEFAULT_AVL", "");
        if (c.b.n(string)) {
            return;
        }
        this.f26764b.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", string).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void B(@androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r6 = this;
            java.lang.String r0 = "enableConsent"
            java.lang.String r1 = "general"
            java.lang.String r2 = "googleAd"
            java.lang.String r3 = "prompts"
            r4 = 0
            boolean r5 = r7.has(r3)     // Catch: org.json.JSONException -> L28
            if (r5 == 0) goto L4a
            org.json.JSONObject r7 = r7.getJSONObject(r3)     // Catch: org.json.JSONException -> L28
            boolean r3 = r7.has(r2)     // Catch: org.json.JSONException -> L28
            if (r3 == 0) goto L2a
            org.json.JSONObject r7 = r7.getJSONObject(r2)     // Catch: org.json.JSONException -> L28
            boolean r2 = r7.has(r1)     // Catch: org.json.JSONException -> L28
            if (r2 == 0) goto L2a
            org.json.JSONObject r7 = r7.getJSONObject(r1)     // Catch: org.json.JSONException -> L28
            goto L2b
        L28:
            r7 = move-exception
            goto L2f
        L2a:
            r7 = r4
        L2b:
            if (r7 == 0) goto L4a
            r4 = r7
            goto L4a
        L2f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error in  parse GoogleAddGeneralData , message = "
            r1.append(r2)
            java.lang.String r7 = r7.getMessage()
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 4
            java.lang.String r2 = "AppDataParser"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r7)
        L4a:
            if (r4 == 0) goto L87
            boolean r7 = r4.has(r0)     // Catch: org.json.JSONException -> L6b
            if (r7 == 0) goto L87
            boolean r7 = r4.getBoolean(r0)     // Catch: org.json.JSONException -> L6b
            if (r7 == 0) goto L87
            android.content.Context r7 = r6.f26763a     // Catch: org.json.JSONException -> L6b
            boolean r7 = c.b.u(r7)     // Catch: org.json.JSONException -> L6b
            if (r7 == 0) goto L87
            f.q r7 = new f.q     // Catch: org.json.JSONException -> L6b
            r7.<init>()     // Catch: org.json.JSONException -> L6b
            android.content.Context r0 = r6.f26763a     // Catch: org.json.JSONException -> L6b
            r7.e(r0, r4)     // Catch: org.json.JSONException -> L6b
            goto L87
        L6b:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error on checking google add consent logging state. Error = "
            r0.append(r1)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 6
            java.lang.String r1 = "GoogleAdInfo"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r7)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.B(org.json.JSONObject):void");
    }

    public void E(@NonNull JSONObject jSONObject) {
        String str;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        c0 c0Var;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONObject jSONObject3;
        Iterator<String> it;
        d dVar = this;
        String str2 = "UCPurposesDataHandler";
        String strOptString = "";
        String string = dVar.f26764b.a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        JSONObject jSONObject4 = new JSONObject(dVar.f26764b.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        JSONObject jSONObject5 = new JSONObject(dVar.f26764b.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
        JSONObject jSONObject6 = new JSONObject(dVar.f26764b.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
        JSONObject jSONObject7 = new JSONObject(string);
        if (jSONObject7.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject8 = jSONObject7.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject8.has("show")) {
                strOptString = jSONObject8.optString("show");
            }
        }
        if (!x.v(strOptString, false)) {
            OTLogger.a(3, "OTData", "UCP is not enabled from Admin UI for this app id!");
            return;
        }
        JSONArray jSONArray4 = new JSONArray();
        if (jSONObject.has("profile")) {
            JSONObject jSONObject9 = jSONObject.getJSONObject("profile");
            if (jSONObject9.has("sync")) {
                JSONObject jSONObject10 = jSONObject9.getJSONObject("sync");
                if (jSONObject10.has("ucpreferences")) {
                    jSONArray4 = jSONObject10.getJSONArray("ucpreferences");
                }
            }
        }
        int i11 = 0;
        while (i11 < jSONArray4.length()) {
            JSONObject jSONObject11 = jSONArray4.getJSONObject(i11);
            String string2 = jSONObject11.getString("id");
            String string3 = jSONObject11.getString("status");
            JSONArray jSONArray5 = jSONObject11.getJSONArray("topics");
            JSONObject jSONObject12 = jSONObject11.getJSONObject("customPreferences");
            if (jSONObject4.has(string2)) {
                c0 c0Var2 = new c0(dVar.f26763a);
                try {
                    jSONObject2 = jSONObject12;
                    try {
                        c0Var = c0Var2;
                        jSONArray = jSONArray5;
                        try {
                            x.A(string3.equals("ACTIVE"), c0Var2.f26760d.optJSONObject(string2), "ACTIVE", "OPT_OUT", c0Var2.f26760d, string2);
                            string2 = string2;
                            try {
                                OTLogger.a(3, str2, "Updated purpose object : " + c0Var.f26760d.optJSONObject(string2));
                                x.r(c0Var.f26757a, c0Var.f26760d, c0Var.f26762f, c0Var.f26761e);
                                c0Var.r(c0Var.f26760d);
                            } catch (JSONException e11) {
                                e = e11;
                                OTLogger.a(6, str2, "Error in updating consent for purposes :" + e.getMessage());
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            string2 = string2;
                        }
                    } catch (JSONException e13) {
                        e = e13;
                        c0Var = c0Var2;
                        jSONArray = jSONArray5;
                    }
                } catch (JSONException e14) {
                    e = e14;
                    jSONArray = jSONArray5;
                    jSONObject2 = jSONObject12;
                    c0Var = c0Var2;
                }
                JSONArray jSONArrayS = c0Var.s(string2);
                for (int i12 = 0; i12 < jSONArrayS.length(); i12++) {
                    JSONObject jSONObject13 = jSONArrayS.getJSONObject(i12);
                    c0Var.p(jSONObject13.optString("purposeTopicId"), jSONObject13.optString("id"), false);
                }
                if (jSONArray.length() > 0) {
                    int i13 = 0;
                    while (i13 < jSONArray.length()) {
                        String strOptString2 = jSONArray.optString(i13);
                        String str3 = strOptString2 + string2;
                        JSONArray jSONArrayS2 = c0Var.s(string2);
                        String str4 = str2;
                        for (int i14 = 0; i14 < jSONArrayS2.length(); i14++) {
                            if (jSONArrayS2.getJSONObject(i14).getString("purposeTopicId").equals(str3) && jSONObject5.has(str3)) {
                                c0Var.p(str3, strOptString2, true);
                            }
                        }
                        i13++;
                        str2 = str4;
                    }
                }
                str = str2;
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayN = c0Var.n(next);
                        for (int i15 = 0; i15 < jSONArrayN.length(); i15++) {
                            JSONObject jSONObject14 = jSONArrayN.getJSONObject(i15);
                            c0Var.f(jSONObject14.optString("customPreferenceId"), jSONObject14.optString("purposeOptionsId"), false);
                        }
                        JSONArray jSONArrayC = c0Var.c(string2);
                        int i16 = 0;
                        while (i16 < jSONArrayC.length()) {
                            if (jSONArrayC.getJSONObject(i16).getString("id").equals(next) && string2.equals(jSONArrayC.getJSONObject(i16).getString("purposeId"))) {
                                JSONObject jSONObject15 = jSONObject2;
                                JSONArray jSONArray6 = new JSONArray(jSONObject15.getString(next));
                                it = itKeys;
                                if (jSONArray6.length() > 0) {
                                    int i17 = 0;
                                    while (i17 < jSONArray6.length()) {
                                        String strOptString3 = jSONArray6.optString(i17);
                                        JSONArray jSONArray7 = jSONArrayC;
                                        JSONArray jSONArrayN2 = c0Var.n(next);
                                        JSONObject jSONObject16 = jSONObject15;
                                        JSONArray jSONArray8 = jSONArray4;
                                        int i18 = 0;
                                        while (i18 < jSONArrayN2.length()) {
                                            String str5 = strOptString3 + string2 + next;
                                            String str6 = strOptString3;
                                            if (jSONArrayN2.getJSONObject(i18).getString("purposeOptionsId").equals(str5) && jSONObject6.has(str5)) {
                                                c0Var.f(next, str5, true);
                                            }
                                            i18++;
                                            strOptString3 = str6;
                                        }
                                        i17++;
                                        jSONArrayC = jSONArray7;
                                        jSONObject15 = jSONObject16;
                                        jSONArray4 = jSONArray8;
                                    }
                                }
                                jSONArray2 = jSONArrayC;
                                jSONObject3 = jSONObject15;
                                jSONArray3 = jSONArray4;
                            } else {
                                jSONArray2 = jSONArrayC;
                                jSONArray3 = jSONArray4;
                                jSONObject3 = jSONObject2;
                                it = itKeys;
                            }
                            i16++;
                            itKeys = it;
                            jSONArrayC = jSONArray2;
                            jSONObject2 = jSONObject3;
                            jSONArray4 = jSONArray3;
                        }
                    }
                }
            } else {
                str = str2;
            }
            i11++;
            dVar = this;
            str2 = str;
            jSONArray4 = jSONArray4;
        }
    }

    @NonNull
    public JSONArray b(@NonNull List<String> list, @NonNull JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    w.e.d(jSONArray, jSONArray2, i11, new JSONObject());
                } catch (JSONException e11) {
                    OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e11.getMessage());
                }
            }
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                if (jSONArray2.getJSONObject(i12).has("CustomGroupId")) {
                    arrayList.add(jSONArray2.getJSONObject(i12).getString("CustomGroupId"));
                }
            }
        } catch (JSONException e12) {
            OTLogger.a(6, "OTData", "error while computing all categories e:" + e12.toString());
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i13 = 0; i13 < list.size(); i13++) {
            try {
                h(jSONArray, jSONArray3, list.get(i13).trim());
            } catch (JSONException e13) {
                OTLogger.a(6, "OTData", "Error on parsing SDK list. Error msg = " + e13.getMessage());
            }
        }
        OTLogger.a(3, "ContentValues", "getSDKList Final: " + jSONArray3);
        return jSONArray3;
    }

    public void c() {
        String string = this.f26764b.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (c.b.n(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("purposes")) {
                d("purposes", jSONObject);
            }
            if (jSONObject.has("purposeLegitimateInterests")) {
                d("purposeLegitimateInterests", jSONObject);
            }
            if (jSONObject.has("special_feature_opt_ins")) {
                d("special_feature_opt_ins", jSONObject);
            }
            this.f26764b.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
            OTLogger.a(3, "OTData", "iab related values cleared on auto re-consent");
        } catch (JSONException e11) {
            OTLogger.a(6, "OTData", "Error when setting IAB default values on auto reconsent," + e11.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106 A[Catch: Exception -> 0x0124, TryCatch #5 {Exception -> 0x0124, blocks: (B:47:0x00fa, B:50:0x0106, B:52:0x0117, B:56:0x0126, B:58:0x0137, B:59:0x013c, B:60:0x0180, B:62:0x0186), top: B:77:0x00fa }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(@androidx.annotation.NonNull java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.e(java.lang.String, boolean):void");
    }

    public final void g(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, int i11) {
        JSONObject jSONObject = jSONArray2.getJSONObject(i11);
        if (jSONObject.has("SubGroups")) {
            if (jSONObject.getBoolean("ShowInPopup")) {
                jSONArray.put(jSONObject);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
        if (jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getString("Parent").isEmpty()) {
            if (jSONObject2.getJSONArray("FirstPartyCookies").length() <= 0) {
                return;
            }
        } else if (!jSONObject2.getBoolean("IsIabPurpose") || !jSONObject2.getString("Parent").isEmpty() || !jSONObject2.getBoolean("ShowInPopup") || !f.i(jSONObject2, this.f26770h)) {
            return;
        }
        jSONArray.put(jSONObject2);
    }

    public void h(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull String str) {
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONArray jSONArray3 = jSONArray.getJSONObject(i11).getJSONArray("FirstPartyCookies");
            String strOptString = jSONArray.getJSONObject(i11).optString("CustomGroupId", "");
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (strOptString.equals(str)) {
                f(jSONArray2, jSONArray3);
                if (!jSONObject.has("SubGroups") || jSONObject.optBoolean("ShowSubgroup")) {
                    return;
                }
                for (int i12 = 0; i12 < jSONObject.getJSONArray("SubGroups").length(); i12++) {
                    f(jSONArray2, jSONObject.getJSONArray("SubGroups").getJSONObject(i12).getJSONArray("FirstPartyCookies"));
                }
                return;
            }
            if (jSONObject.has("SubGroups") && !c.a.c(jSONObject.getJSONArray("SubGroups"))) {
                for (int i13 = 0; i13 < jSONObject.getJSONArray("SubGroups").length(); i13++) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i13);
                    if (str.equalsIgnoreCase(jSONObject2.optString("CustomGroupId", ""))) {
                        f(jSONArray2, jSONObject2.getJSONArray("FirstPartyCookies"));
                    }
                }
            }
        }
    }

    public void j(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i11) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
        boolean zEquals = jSONObject2.getString("Status").equals("inactive");
        int i12 = !zEquals ? 1 : 0;
        String strOptString = jSONObject2.optString("Parent");
        if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getBoolean("ShowInPopup") && f.i(jSONObject2, this.f26770h)) {
            jSONObject.put(jSONObject2.optString("CustomGroupId"), i12);
            boolean zF = this.f26765c.f(strOptString);
            if (c.b.n(strOptString) || !zEquals || zF || strOptString.startsWith("IABV2") || strOptString.startsWith("ISFV2")) {
                return;
            }
            jSONObject.put(strOptString, i12);
        }
    }

    public void k(@NonNull JSONArray jSONArray, boolean z11, @NonNull JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(this.f26764b.a().getString("OTT_CONSENT_STATUS", "{}"));
            if (!z11) {
                c();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() > 0) {
                A(jSONArray, z11, jSONObject);
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OTData", "error while clearing IAB values on re-consent, err : " + e11.getMessage());
        }
        s sVar = new s(this.f26763a);
        OTLogger.a(3, "GoogleVendorHelper", "Resetting user consent on Google vendor list.");
        i.d dVar = new i.d(sVar.f26799a, "OTT_DEFAULT_USER");
        String string = dVar.a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null);
        JSONObject jSONObject3 = new JSONObject();
        if (c.b.n(string)) {
            return;
        }
        try {
            jSONObject3 = new JSONObject(string);
        } catch (JSONException e12) {
            OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on clearUserConsent, error = " + e12.getMessage());
        }
        sVar.c(sVar.f26799a, dVar, new JSONObject(), jSONObject3);
    }

    public final void n(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject3, boolean z11, @NonNull JSONObject jSONObject4) {
        if (jSONObject3.has("CustomGroupId")) {
            String string = jSONObject3.getString("CustomGroupId");
            if (c.b.n(string)) {
                return;
            }
            o(jSONObject, jSONObject4, jSONObject3, string);
            if (jSONObject3.has("SubGroups")) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray("SubGroups");
                for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i11);
                    if (jSONObject5.has("CustomGroupId")) {
                        o(jSONObject, jSONObject4, jSONObject5, jSONObject5.getString("CustomGroupId"));
                    }
                }
            }
            if (z11 && jSONObject3.optString("Parent").isEmpty() && jSONObject3.getJSONArray("FirstPartyCookies").length() == 0 && !c.b.n(jSONObject3.optString("PurposeId"))) {
                JSONObject jSONObject6 = new JSONObject();
                String strOptString = jSONObject3.optString("PurposeId");
                String str = jSONObject3.optString("Status").contains("always") ? "NO_CHOICE" : new OTPublishersHeadlessSDK(this.f26763a).getConsentStatusForGroupId(jSONObject3.optString("CustomGroupId"), jSONObject3.optString("Status")) == 0 ? "NOTGIVEN" : "CONFIRMED";
                if (c.b.n(strOptString)) {
                    return;
                }
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    JSONObject jSONObject7 = jSONArray.getJSONObject(i12);
                    if (jSONObject7.has("Id") && strOptString.equalsIgnoreCase(jSONObject7.getString("Id"))) {
                        return;
                    }
                }
                if (f.i(jSONObject3, this.f26770h)) {
                    jSONObject6.put("Id", strOptString);
                    jSONObject6.put("TransactionType", str);
                    if (!jSONObject3.optString("Status").contains("always")) {
                        jSONObject2.put(jSONObject3.optString("PurposeId"), string);
                    }
                    jSONArray.put(jSONObject6);
                    jSONArray2.put(jSONObject6);
                }
            }
        }
    }

    public void p(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull JSONArray jSONArray) {
        jSONObject.getJSONObject("consentPayload").put("purposes", jSONArray);
        jSONObject2.getJSONObject("consentPayload").put("purposes", jSONArray);
        this.f26764b.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject.toString()).apply();
        this.f26764b.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        this.f26764b.a().edit().putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject3.toString()).apply();
    }

    public void q(boolean z11) {
        OTLogger.a(3, "ContentValues", "saveSyncNotificationShowFlag: " + z11);
        this.f26764b.a().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", z11 ? 12 : 10).apply();
    }

    public boolean s(@NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, boolean z11, JSONObject jSONObject2, String str) {
        if (str != null) {
            String strOptString = jSONObject2.optString(str.toLowerCase(Locale.ROOT));
            OTLogger.a(3, "OTData", "hasGrpConfigChanged: group type - " + strOptString + "group -" + str);
            if (!c.b.n(strOptString) && !"BRANCH".equalsIgnoreCase(strOptString) && !strOptString.equalsIgnoreCase("IAB2_STACK")) {
                return r(sharedPreferences, jSONObject, z11, str);
            }
        }
        return z11;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(34:0|2|(34:4|(1:6)(1:7)|(1:9)|10|(3:19|20|(0)(2:24|(0)(1:28)))(4:14|(0)(1:18)|20|(1:22))|31|333|32|(12:34|366|35|(15:37|38|368|39|378|40|41|347|42|43|362|44|45|(3:47|48|49)(1:54)|55)(1:60)|61|(1:66)(1:65)|67|68|326|69|(1:71)|(1:77))(1:81)|85|(1:87)|88|356|89|(1:91)|95|96|(2:341|98)|102|105|(3:352|107|(1:109))|113|364|114|(2:116|(13:118|119|354|120|121|376|122|(3:124|339|125)(1:128)|129|130|(2:132|(3:134|(1:136)(1:137)|138))|139|(6:141|(4:143|144|332|145)(1:149)|(2:374|151)|337|155|(2:157|(5:159|160|161|(1:163)|164)))(0))(1:178))(0)|180|(1:184)|185|380|186|187|351|188|(22:190|191|218|(3:330|220|(1:222))|226|(3:360|228|(2:230|(2:232|233)(1:236))(1:238))(0)|239|(3:370|241|(1:243))|247|(5:249|(1:251)(1:252)|253|(1:259)(1:258)|(3:345|261|(1:263)))(1:267)|268|(1:270)(1:271)|272|(1:274)(1:275)|(3:328|277|(6:279|(2:281|282)(1:285)|(1:287)|335|288|(6:349|290|297|(1:299)(1:302)|303|(1:305)(1:306))(5:296|297|(0)(0)|303|(0)(0))))|309|358|310|(2:314|(1:317))|320|(1:324)|325)(29:194|195|372|196|(2:198|199)(3:202|(3:205|343|203)|382)|208|(1:212)|217|191|218|(0)|226|(0)(0)|239|(0)|247|(0)(0)|268|(0)(0)|272|(0)(0)|(0)|309|358|310|(3:312|314|(1:317))|320|(0)|325))(1:30)|29|31|333|32|(0)(0)|85|(0)|88|356|89|(0)|95|96|(0)|102|105|(0)|113|364|114|(0)(0)|180|(2:182|184)|185|380|186|187|351|188|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03dd, code lost:
    
        com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, "OTData", "Error on parsing preference center data. Error msg = " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x05e0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x05e1, code lost:
    
        r11 = r17;
        r7 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0663, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0664, code lost:
    
        r31 = r9;
        r23 = r13;
        r10 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x06cd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x06ce, code lost:
    
        r34 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0274, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0275, code lost:
    
        r10 = r37;
        r30 = r4;
        r31 = "";
        r16 = "DomainData";
        r17 = "AppDataParser";
        r25 = "Groups";
        r12 = r20;
        r14 = "culture";
        r13 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x039a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x044b A[Catch: JSONException -> 0x05e0, TryCatch #20 {JSONException -> 0x05e0, blocks: (B:114:0x0440, B:116:0x044b, B:118:0x0457), top: B:364:0x0440 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0656 A[Catch: JSONException -> 0x0663, TryCatch #13 {JSONException -> 0x0663, blocks: (B:188:0x064d, B:190:0x0656, B:194:0x066c), top: B:351:0x064d }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x066c A[Catch: JSONException -> 0x0663, TRY_LEAVE, TryCatch #13 {JSONException -> 0x0663, blocks: (B:188:0x064d, B:190:0x0656, B:194:0x066c), top: B:351:0x064d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0947 A[Catch: Exception -> 0x0920, TRY_LEAVE, TryCatch #5 {Exception -> 0x0920, blocks: (B:288:0x090e, B:290:0x091a, B:297:0x0941, B:299:0x0947, B:296:0x093c, B:295:0x0923), top: B:335:0x090e, outer: #1, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x096d A[Catch: JSONException -> 0x0906, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0906, blocks: (B:277:0x08b6, B:279:0x08c1, B:281:0x08fb, B:303:0x0966, B:306:0x096d, B:301:0x094c, B:288:0x090e, B:290:0x091a, B:297:0x0941, B:299:0x0947, B:296:0x093c, B:295:0x0923), top: B:328:0x08b6, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0a06 A[Catch: JSONException -> 0x0a1c, TryCatch #17 {JSONException -> 0x0a1c, blocks: (B:310:0x09f1, B:312:0x0a06, B:314:0x0a0c, B:317:0x0a13, B:320:0x0a1e), top: B:358:0x09f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x03a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0417 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x073a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0785 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0392 A[Catch: JSONException -> 0x039a, TRY_LEAVE, TryCatch #16 {JSONException -> 0x039a, blocks: (B:89:0x02b5, B:91:0x0392, B:96:0x039e, B:102:0x03cd, B:101:0x03ad, B:98:0x03a4), top: B:356:0x02b5, inners: #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean t(@androidx.annotation.NonNull java.lang.String r33, com.onetrust.otpublishers.headless.Public.OTCallback r34, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.Response.OTResponse r35, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 2652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.t(java.lang.String, com.onetrust.otpublishers.headless.Public.OTCallback, com.onetrust.otpublishers.headless.Public.Response.OTResponse, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, boolean):boolean");
    }

    public final boolean u(@NonNull String str, OTCallback oTCallback, @NonNull OTResponse oTResponse, boolean z11) {
        boolean zW = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("domain")) {
                String strOptString = jSONObject.getJSONObject("domain").getJSONObject("ruleDetails").optString("type", "");
                f fVar = this.f26771i;
                i.d dVar = this.f26764b;
                fVar.getClass();
                dVar.a().edit().putString("OT_TEMPLATE_TYPE", strOptString).apply();
            }
            if (jSONObject.has("culture")) {
                zW = w(jSONObject, oTCallback, oTResponse, z11);
                JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
                if (jSONObject2.has("MobileData")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
                    if (this.f26771i.j(this.f26764b) && !jSONObject3.optJSONObject("ccpaData").optBoolean("computeCCPA")) {
                        new h(this.f26763a).b("1---");
                    }
                }
            }
            return zW;
        } catch (JSONException e11) {
            OTLogger.a(6, "OTData", "error in formatting ott data with err = " + e11.getMessage());
            return zW;
        }
    }

    public boolean v(@NonNull JSONObject jSONObject) {
        if (!jSONObject.has("profile")) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("profile");
        if (!jSONObject2.has("sync")) {
            return false;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("sync");
        if (jSONObject3.has("shouldShowBannerAsConsentExpired")) {
            return jSONObject3.getBoolean("shouldShowBannerAsConsentExpired");
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x03ad, code lost:
    
        r36 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x03b1, code lost:
    
        r36 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x03be, code lost:
    
        r36 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x03cb, code lost:
    
        r36 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x09c7  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03af A[PHI: r36
      0x03af: PHI (r36v9 org.json.JSONArray) = (r36v4 org.json.JSONArray), (r36v5 org.json.JSONArray), (r36v6 org.json.JSONArray), (r36v10 org.json.JSONArray) binds: [B:95:0x03d3, B:91:0x03c6, B:87:0x03b9, B:84:0x03ad] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(@androidx.annotation.NonNull org.json.JSONObject r54, com.onetrust.otpublishers.headless.Public.OTCallback r55, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.Response.OTResponse r56, boolean r57) {
        /*
            Method dump skipped, instruction units count: 3646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.w(org.json.JSONObject, com.onetrust.otpublishers.headless.Public.OTCallback, com.onetrust.otpublishers.headless.Public.Response.OTResponse, boolean):boolean");
    }

    public final void z() {
        String string = this.f26764b.a().getString("OTT_CONSENT_STATUS", "");
        String string2 = this.f26764b.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string3 = this.f26764b.a().getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!c.b.n(string)) {
                jSONObject = new JSONObject(string);
            }
            if (!c.b.n(string2)) {
                JSONArray jSONArrayNames = new JSONObject(string2).names();
                if (!c.a.c(jSONArrayNames)) {
                    for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                        jSONObject.put(jSONArrayNames.getString(i11), 1);
                    }
                }
            }
            new g(this.f26763a).b(jSONObject);
            if (c.b.n(string3)) {
                return;
            }
            Context context = this.f26763a;
            JSONObject jSONObject2 = new JSONObject(string3);
            if (c.a.d(jSONObject2)) {
                return;
            }
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int i12 = jSONObject2.getInt(next);
                    if (2 == i12) {
                        i12 = 1;
                    }
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i12);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i12);
                    intent.setPackage(context.getApplicationContext().getPackageName());
                    context.sendBroadcast(intent);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OTConsentChanges", "error in broadcasting SDK status. err = " + e11.getMessage() + " changedConsents = " + jSONObject2.toString());
            }
        } catch (JSONException e12) {
            OTLogger.a(6, "OTData", "error while broadcasting default consent values : " + e12.getMessage());
        }
    }
}
