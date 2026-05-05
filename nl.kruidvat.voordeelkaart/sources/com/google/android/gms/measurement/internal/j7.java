package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y7 f16306b;

    j7(y7 y7Var, ae aeVar) {
        this.f16305a = aeVar;
        Objects.requireNonNull(y7Var);
        this.f16306b = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.f16306b;
        y7Var.y3().E();
        pd pdVarY3 = y7Var.y3();
        pdVarY3.b().h();
        pdVarY3.O0();
        ae aeVar = this.f16305a;
        kq.q.f(aeVar.f15893a);
        pdVarY3.P0(aeVar);
        pdVarY3.Q0(aeVar);
    }
}
