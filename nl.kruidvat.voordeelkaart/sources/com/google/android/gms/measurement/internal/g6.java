package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final w6 f16207a;

    g6(pd pdVar) {
        this.f16207a = pdVar.g0();
    }

    final boolean a() {
        try {
            w6 w6Var = this.f16207a;
            rq.c cVarA = rq.d.a(w6Var.d());
            if (cVarA != null) {
                return cVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            w6Var.a().w().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e11) {
            this.f16207a.a().w().b("Failed to retrieve Play Store version for Install Referrer", e11);
            return false;
        }
    }
}
