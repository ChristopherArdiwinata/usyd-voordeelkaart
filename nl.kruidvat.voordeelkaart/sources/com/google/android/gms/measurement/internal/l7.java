package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g0 f16358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f16359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y7 f16360c;

    l7(y7 y7Var, g0 g0Var, ae aeVar) {
        this.f16358a = g0Var;
        this.f16359b = aeVar;
        Objects.requireNonNull(y7Var);
        this.f16360c = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = this.f16358a;
        ae aeVar = this.f16359b;
        y7 y7Var = this.f16360c;
        y7Var.C3(y7Var.D3(g0Var, aeVar), aeVar);
    }
}
