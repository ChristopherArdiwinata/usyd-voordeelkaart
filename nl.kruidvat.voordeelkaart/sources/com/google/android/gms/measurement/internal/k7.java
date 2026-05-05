package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k7 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y7 f16337b;

    k7(y7 y7Var, ae aeVar) {
        this.f16336a = aeVar;
        Objects.requireNonNull(y7Var);
        this.f16337b = y7Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        y7 y7Var = this.f16337b;
        y7Var.y3().E();
        return new mr.a(y7Var.y3().S0(this.f16336a.f15893a));
    }
}
