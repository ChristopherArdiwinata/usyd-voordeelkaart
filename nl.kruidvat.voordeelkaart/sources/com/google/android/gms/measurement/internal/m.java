package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends z7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f16383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f16385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f16386e;

    m(w6 w6Var) {
        super(w6Var);
        this.f16385d = k.f16326a;
    }

    public static final long n() {
        return ((Long) c5.f15987e.b(null)).longValue();
    }

    public static final int o() {
        return Math.max(0, ((Integer) c5.f16002j.b(null)).intValue());
    }

    public static final long p() {
        return ((Integer) c5.f16008l.b(null)).intValue();
    }

    public static final long q() {
        return ((Long) c5.S.b(null)).longValue();
    }

    public static final long r() {
        return ((Long) c5.N.b(null)).longValue();
    }

    private final String s(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            kq.q.l(str3);
            return str3;
        } catch (ClassNotFoundException e11) {
            this.f16952a.a().o().b("Could not find SystemProperties class", e11);
            return "";
        } catch (IllegalAccessException e12) {
            this.f16952a.a().o().b("Could not access SystemProperties.get()", e12);
            return "";
        } catch (NoSuchMethodException e13) {
            this.f16952a.a().o().b("Could not find SystemProperties.get() method", e13);
            return "";
        } catch (InvocationTargetException e14) {
            this.f16952a.a().o().b("SystemProperties.get() threw an exception", e14);
            return "";
        }
    }

    public final long A() {
        this.f16952a.c();
        return 133005L;
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean B() {
        if (this.f16386e == null) {
            synchronized (this) {
                try {
                    if (this.f16386e == null) {
                        w6 w6Var = this.f16952a;
                        ApplicationInfo applicationInfo = w6Var.d().getApplicationInfo();
                        String strA = com.google.android.gms.common.util.m.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z11 = false;
                            if (str != null && str.equals(strA)) {
                                z11 = true;
                            }
                            this.f16386e = Boolean.valueOf(z11);
                        }
                        if (this.f16386e == null) {
                            this.f16386e = Boolean.TRUE;
                            w6Var.a().o().a("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f16386e.booleanValue();
    }

    public final String C(String str, b5 b5Var) {
        return TextUtils.isEmpty(str) ? (String) b5Var.b(null) : (String) b5Var.b(this.f16385d.f(str, b5Var.a()));
    }

    public final long D(String str, b5 b5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) b5Var.b(null)).longValue();
        }
        String strF = this.f16385d.f(str, b5Var.a());
        if (TextUtils.isEmpty(strF)) {
            return ((Long) b5Var.b(null)).longValue();
        }
        try {
            return ((Long) b5Var.b(Long.valueOf(Long.parseLong(strF)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) b5Var.b(null)).longValue();
        }
    }

    public final int E(String str, b5 b5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) b5Var.b(null)).intValue();
        }
        String strF = this.f16385d.f(str, b5Var.a());
        if (TextUtils.isEmpty(strF)) {
            return ((Integer) b5Var.b(null)).intValue();
        }
        try {
            return ((Integer) b5Var.b(Integer.valueOf(Integer.parseInt(strF)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) b5Var.b(null)).intValue();
        }
    }

    public final int F(String str, b5 b5Var, int i11, int i12) {
        return Math.max(Math.min(E(str, b5Var), i12), i11);
    }

    public final double G(String str, b5 b5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) b5Var.b(null)).doubleValue();
        }
        String strF = this.f16385d.f(str, b5Var.a());
        if (TextUtils.isEmpty(strF)) {
            return ((Double) b5Var.b(null)).doubleValue();
        }
        try {
            return ((Double) b5Var.b(Double.valueOf(Double.parseDouble(strF)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) b5Var.b(null)).doubleValue();
        }
    }

    public final boolean H(String str, b5 b5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) b5Var.b(null)).booleanValue();
        }
        String strF = this.f16385d.f(str, b5Var.a());
        return TextUtils.isEmpty(strF) ? ((Boolean) b5Var.b(null)).booleanValue() : ((Boolean) b5Var.b(Boolean.valueOf("1".equals(strF)))).booleanValue();
    }

    final Bundle I() {
        try {
            w6 w6Var = this.f16952a;
            if (w6Var.d().getPackageManager() == null) {
                w6Var.a().o().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = rq.d.a(w6Var.d()).c(w6Var.d().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            w6Var.a().o().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            this.f16952a.a().o().b("Failed to load metadata: Package name not found", e11);
            return null;
        }
    }

    final Boolean J(String str) {
        kq.q.f(str);
        Bundle bundleI = I();
        if (bundleI == null) {
            this.f16952a.a().o().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleI.containsKey(str)) {
            return Boolean.valueOf(bundleI.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List K(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r4 = "analytics.safelisted_events"
            kq.q.f(r4)
            android.os.Bundle r0 = r3.I()
            r1 = 0
            if (r0 != 0) goto L1d
            com.google.android.gms.measurement.internal.w6 r4 = r3.f16952a
            com.google.android.gms.measurement.internal.p5 r4 = r4.a()
            com.google.android.gms.measurement.internal.n5 r4 = r4.o()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.a(r0)
        L1b:
            r4 = r1
            goto L2c
        L1d:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L24
            goto L1b
        L24:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L2c:
            if (r4 == 0) goto L58
            com.google.android.gms.measurement.internal.w6 r0 = r3.f16952a     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.Context r0 = r0.d()     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L48
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L48
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            if (r4 != 0) goto L43
            return r1
        L43:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            return r4
        L48:
            r4 = move-exception
            com.google.android.gms.measurement.internal.w6 r0 = r3.f16952a
            com.google.android.gms.measurement.internal.p5 r0 = r0.a()
            com.google.android.gms.measurement.internal.n5 r0 = r0.o()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.b(r2, r4)
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.m.K(java.lang.String):java.util.List");
    }

    public final boolean L() {
        this.f16952a.c();
        Boolean boolJ = J("firebase_analytics_collection_deactivated");
        return boolJ != null && boolJ.booleanValue();
    }

    public final boolean M() {
        Boolean boolJ = J("google_analytics_adid_collection_enabled");
        return boolJ == null || boolJ.booleanValue();
    }

    public final boolean N() {
        Boolean boolJ = J("google_analytics_automatic_screen_reporting_enabled");
        return boolJ == null || boolJ.booleanValue();
    }

    public final mr.q O(String str, boolean z11) {
        Object obj;
        kq.q.f(str);
        w6 w6Var = this.f16952a;
        Bundle bundleI = I();
        if (bundleI == null) {
            w6Var.a().o().a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleI.get(str);
        }
        if (obj == null) {
            return mr.q.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return mr.q.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return mr.q.DENIED;
        }
        if (z11 && "eu_consent_policy".equals(obj)) {
            return mr.q.POLICY;
        }
        w6Var.a().r().b("Invalid manifest metadata for", str);
        return mr.q.UNINITIALIZED;
    }

    public final boolean P() {
        Boolean boolJ = J("google_analytics_sgtm_upload_enabled");
        if (boolJ == null) {
            return false;
        }
        return boolJ.booleanValue();
    }

    public final void Q(String str) {
        this.f16384c = str;
    }

    public final String R() {
        return this.f16384c;
    }

    public final String i() {
        return s("debug.firebase.analytics.app", "");
    }

    public final String j() {
        return s("debug.deferred.deeplink", "");
    }

    public final boolean k(String str) {
        return "1".equals(this.f16385d.f(str, "gaia_collection_enabled"));
    }

    public final boolean l(String str) {
        return "1".equals(this.f16385d.f(str, "measurement.event_sampling_enabled"));
    }

    final boolean m() {
        if (this.f16383b == null) {
            Boolean boolJ = J("app_measurement_lite");
            this.f16383b = boolJ;
            if (boolJ == null) {
                this.f16383b = Boolean.FALSE;
            }
        }
        return this.f16383b.booleanValue() || !this.f16952a.G();
    }

    final void t(l lVar) {
        this.f16385d = lVar;
    }

    final String u() {
        this.f16952a.c();
        return "FA";
    }

    public final int v() {
        return this.f16952a.C().V(201500000, true) ? 100 : 25;
    }

    public final int w(String str) {
        return F(str, c5.Y, 25, 100);
    }

    final int x(String str, boolean z11) {
        if (z11) {
            return F(str, c5.f16000i0, 100, 500);
        }
        return 500;
    }

    final int y(String str, boolean z11) {
        return Math.max(x(str, z11), 256);
    }

    final int z(String str) {
        return F(str, c5.X, 500, 2000);
    }
}
