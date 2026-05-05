package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final dt.k f16510a = dt.k.y("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    static int b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    static final boolean c(com.google.android.gms.internal.measurement.m9 m9Var, dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        int i16;
        int i17;
        dt.m mVar2;
        String str4;
        oc ocVar;
        char c11;
        int iE = e(m9Var, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true);
        if (iE > 0) {
            i17 = i13;
            if (i17 == 1) {
                i16 = i12;
                if (i16 != 1) {
                    i17 = 1;
                } else {
                    i16 = 1;
                    i17 = 1;
                }
            } else {
                i16 = i12;
            }
            cArr[iE] = '2';
        } else {
            i16 = i12;
            i17 = i13;
        }
        if (i(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i15, str, str2, str3, z11, z12, true) == com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c11 = '3';
        } else {
            int i18 = i15;
            if (m9Var == com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                mVar2 = mVar;
                str4 = str;
                if (i18 == 1) {
                    if (mVar2.contains(str4)) {
                        if (iE > 0 && cArr[iE] != '2') {
                            cArr[iE] = '1';
                        }
                        return true;
                    }
                    i18 = 1;
                }
            } else {
                mVar2 = mVar;
                str4 = str;
            }
            if (lVar.containsKey(m9Var) && (ocVar = (oc) lVar.get(m9Var)) != null) {
                int iOrdinal = ocVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return i(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true) == com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? h(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true) : g(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true);
                        }
                        if (iOrdinal == 3) {
                            return i(m9Var, lVar, lVar2, mVar2, cArr, i11, i16, i17, i14, i18, str4, str2, str3, z11, z12, true) == com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? g(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true) : h(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true);
                        }
                        c11 = '0';
                    } else if (i(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true) != com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return h(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true);
                    }
                } else if (i(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true) != com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return g(m9Var, lVar, lVar2, mVar, cArr, i11, i16, i17, i14, i18, str, str2, str3, z11, z12, true);
                }
                c11 = '8';
            } else {
                c11 = '0';
            }
        }
        if (iE <= 0 || cArr[iE] == '2') {
            return false;
        }
        cArr[iE] = c11;
        return false;
    }

    public static final Map d(dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        if (!z13) {
            return dt.l.l();
        }
        com.google.android.gms.internal.measurement.m9 m9Var = com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        com.google.android.gms.internal.measurement.n9 n9Var = (com.google.android.gms.internal.measurement.n9) lVar2.get(m9Var);
        com.google.android.gms.internal.measurement.m9 m9Var2 = com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        com.google.android.gms.internal.measurement.n9 n9Var2 = (com.google.android.gms.internal.measurement.n9) lVar2.get(m9Var2);
        com.google.android.gms.internal.measurement.m9 m9Var3 = com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        com.google.android.gms.internal.measurement.n9 n9Var3 = (com.google.android.gms.internal.measurement.n9) lVar2.get(m9Var3);
        com.google.android.gms.internal.measurement.m9 m9Var4 = com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        com.google.android.gms.internal.measurement.n9 n9Var4 = (com.google.android.gms.internal.measurement.n9) lVar2.get(m9Var4);
        return dt.l.b().f("Version", "2").f("VendorConsent", true != z11 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1").f("VendorLegitimateInterest", true != z12 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1").f("gdprApplies", i13 != 1 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1").f("EnableAdvertiserConsentMode", i12 != 1 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1").f("PolicyVersion", String.valueOf(i14)).f("CmpSdkID", String.valueOf(i11)).f("PurposeOneTreatment", i15 != 1 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1").f("PublisherCC", str).f("PublisherRestrictions1", String.valueOf(n9Var != null ? n9Var.zza() : com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED.zza())).f("PublisherRestrictions3", String.valueOf(n9Var2 != null ? n9Var2.zza() : com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED.zza())).f("PublisherRestrictions4", String.valueOf(n9Var3 != null ? n9Var3.zza() : com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED.zza())).f("PublisherRestrictions7", String.valueOf(n9Var4 != null ? n9Var4.zza() : com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED.zza())).i(dt.l.m("Purpose1", f(m9Var, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true), "Purpose3", f(m9Var2, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true), "Purpose4", f(m9Var3, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true), "Purpose7", f(m9Var4, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true))).i(dt.l.n("AuthorizePurpose1", true != c(m9Var, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1", "AuthorizePurpose3", true != c(m9Var2, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1", "AuthorizePurpose4", true != c(m9Var3, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1", "AuthorizePurpose7", true != c(m9Var4, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1", "PurposeDiagnostics", new String(cArr))).c();
    }

    private static final int e(com.google.android.gms.internal.measurement.m9 m9Var, dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        if (m9Var == com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (m9Var == com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (m9Var == com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return m9Var == com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final String f(com.google.android.gms.internal.measurement.m9 m9Var, dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        String strValueOf = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
        String strValueOf2 = (zIsEmpty || str2.length() < m9Var.zza()) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : String.valueOf(str2.charAt(m9Var.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= m9Var.zza()) {
            strValueOf = String.valueOf(str3.charAt(m9Var.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    private static final boolean g(com.google.android.gms.internal.measurement.m9 m9Var, dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        char c11;
        int iE = e(m9Var, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true);
        if (!z11) {
            c11 = '4';
        } else {
            if (str2.length() >= m9Var.zza()) {
                char cCharAt = str2.charAt(m9Var.zza() - 1);
                boolean z14 = cCharAt == '1';
                if (iE > 0 && cArr[iE] != '2') {
                    cArr[iE] = cCharAt != '1' ? '6' : '1';
                }
                return z14;
            }
            c11 = '0';
        }
        if (iE > 0 && cArr[iE] != '2') {
            cArr[iE] = c11;
        }
        return false;
    }

    private static final boolean h(com.google.android.gms.internal.measurement.m9 m9Var, dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        char c11;
        int iE = e(m9Var, lVar, lVar2, mVar, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, true);
        if (!z12) {
            c11 = '5';
        } else {
            if (str3.length() >= m9Var.zza()) {
                char cCharAt = str3.charAt(m9Var.zza() - 1);
                boolean z14 = cCharAt == '1';
                if (iE > 0 && cArr[iE] != '2') {
                    cArr[iE] = cCharAt != '1' ? '7' : '1';
                }
                return z14;
            }
            c11 = '0';
        }
        if (iE > 0 && cArr[iE] != '2') {
            cArr[iE] = c11;
        }
        return false;
    }

    private static final com.google.android.gms.internal.measurement.n9 i(com.google.android.gms.internal.measurement.m9 m9Var, dt.l lVar, dt.l lVar2, dt.m mVar, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        return (com.google.android.gms.internal.measurement.n9) lVar2.getOrDefault(m9Var, com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
