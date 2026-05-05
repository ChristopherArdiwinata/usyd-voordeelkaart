package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f16361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16362b;

    l8(w9 w9Var, boolean z11) {
        this.f16361a = z11;
        Objects.requireNonNull(w9Var);
        this.f16362b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9 w9Var = this.f16362b;
        w6 w6Var = w9Var.f16952a;
        boolean zG = w6Var.g();
        boolean zF = w6Var.f();
        boolean z11 = this.f16361a;
        w6Var.P(z11);
        if (zF == z11) {
            w6Var.a().w().b("Default data collection state already set to", Boolean.valueOf(z11));
        }
        if (w6Var.g() == zG || w6Var.g() != w6Var.f()) {
            w6Var.a().t().c("Default data collection is different than actual status", Boolean.valueOf(z11), Boolean.valueOf(zG));
        }
        w9Var.Y();
    }
}
