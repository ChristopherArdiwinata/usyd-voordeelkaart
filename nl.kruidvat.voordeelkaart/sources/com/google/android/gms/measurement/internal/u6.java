package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f8 f16709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w6 f16710b;

    u6(w6 w6Var, f8 f8Var) {
        this.f16709a = f8Var;
        Objects.requireNonNull(w6Var);
        this.f16710b = w6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w6 w6Var = this.f16710b;
        f8 f8Var = this.f16709a;
        w6Var.p(f8Var);
        w6Var.v(f8Var.f16174d);
    }
}
