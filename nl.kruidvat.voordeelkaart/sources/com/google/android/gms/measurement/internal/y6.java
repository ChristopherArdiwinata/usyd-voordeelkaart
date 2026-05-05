package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y7 f16908b;

    y6(y7 y7Var, ae aeVar) {
        this.f16907a = aeVar;
        Objects.requireNonNull(y7Var);
        this.f16908b = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.f16908b;
        y7Var.y3().E();
        y7Var.y3().h0(this.f16907a);
    }
}
