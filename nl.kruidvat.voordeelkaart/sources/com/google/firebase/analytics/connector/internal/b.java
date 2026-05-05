package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import dt.k;
import dt.m;
import mr.u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f18957a = m.r("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k f18958b = k.x("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f18959c = k.v("auto", "app", "am");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f18960d = k.t("_r", "_dbg");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k f18961e = new k.a().i(u.f50017a).i(u.f50018b).k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final k f18962f = k.t("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f18963g = 0;

    public static boolean a(String str) {
        return !f18959c.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(String str, Bundle bundle) {
        if (f18958b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        k kVar = f18960d;
        int size = kVar.size();
        int i11 = 0;
        while (i11 < size) {
            boolean zContainsKey = bundle.containsKey((String) kVar.get(i11));
            i11++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String str) {
        return !f18957a.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f18961e.contains(str2)) {
            return false;
        }
        k kVar = f18962f;
        int size = kVar.size();
        int i11 = 0;
        while (i11 < size) {
            boolean zMatches = str2.matches((String) kVar.get(i11));
            i11++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!a(str) || bundle == null) {
            return false;
        }
        k kVar = f18960d;
        int size = kVar.size();
        int i11 = 0;
        while (i11 < size) {
            boolean zContainsKey = bundle.containsKey((String) kVar.get(i11));
            i11++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    bundle.putString("_cis", "fiam_integration");
                    return true;
                }
            } else if (str.equals("fdl")) {
                bundle.putString("_cis", "fdl_integration");
                return true;
            }
        } else if (str.equals("fcm")) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        return false;
    }
}
