package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16442a;

    nc(Map map) {
        HashMap map2 = new HashMap();
        this.f16442a = map2;
        map2.putAll(map);
    }

    private final Bundle f() {
        int iG;
        Map map = this.f16442a;
        if ("1".equals(map.get("GoogleConsent")) && (iG = g()) >= 0) {
            String str = (String) map.get("PurposeConsents");
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                String str2 = "denied";
                if (str.length() > 0) {
                    bundle.putString(mr.r.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str.length() > 3) {
                    bundle.putString(mr.r.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str.length() > 6 && iG >= 4) {
                    String str3 = mr.r.AD_USER_DATA.zze;
                    if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                        str2 = "granted";
                    }
                    bundle.putString(str3, str2);
                }
                return bundle;
            }
        }
        return Bundle.EMPTY;
    }

    private final int g() {
        try {
            String str = (String) this.f16442a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final String a() {
        StringBuilder sb2 = new StringBuilder();
        dt.k kVar = pc.f16510a;
        int size = kVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str = (String) kVar.get(i11);
            Map map = this.f16442a;
            if (map.containsKey(str)) {
                if (sb2.length() > 0) {
                    sb2.append(";");
                }
                sb2.append(str);
                sb2.append("=");
                sb2.append((String) map.get(str));
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle b() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.nc.b():android.os.Bundle");
    }

    public final String c() {
        String str = (String) this.f16442a.get("PurposeDiagnostics");
        return TextUtils.isEmpty(str) ? "200000" : str;
    }

    public final String d(nc ncVar) {
        Map map = ncVar.f16442a;
        boolean zIsEmpty = map.isEmpty();
        String str = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
        String str2 = (zIsEmpty || ((String) map.get("Version")) != null) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1";
        Bundle bundleB = b();
        Bundle bundleB2 = ncVar.b();
        if (bundleB.size() != bundleB2.size() || !Objects.equals(bundleB.getString("ad_storage"), bundleB2.getString("ad_storage")) || !Objects.equals(bundleB.getString("ad_personalization"), bundleB2.getString("ad_personalization")) || !Objects.equals(bundleB.getString("ad_user_data"), bundleB2.getString("ad_user_data"))) {
            str = "1";
        }
        return str2.concat(str);
    }

    public final String e() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1");
        int i11 = -1;
        try {
            String str = (String) this.f16442a.get("CmpSdkID");
            if (!TextUtils.isEmpty(str)) {
                i11 = Integer.parseInt(str);
            }
        } catch (NumberFormatException unused) {
        }
        if (i11 < 0 || i11 > 4095) {
            sb2.append("00");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 >> 6));
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 & 63));
        }
        int iG = g();
        if (iG < 0 || iG > 63) {
            sb2.append(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iG));
        }
        kq.q.a(true);
        Map map = this.f16442a;
        int i12 = true != "1".equals(map.get("gdprApplies")) ? 0 : 2;
        boolean zEquals = "1".equals(map.get("EnableAdvertiserConsentMode"));
        int i13 = i12 | 4;
        if (zEquals) {
            i13 = i12 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i13));
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nc) {
            return a().equalsIgnoreCase(((nc) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
