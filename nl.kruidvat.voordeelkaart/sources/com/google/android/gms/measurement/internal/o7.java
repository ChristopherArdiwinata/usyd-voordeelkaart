package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ud f16464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f16465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y7 f16466c;

    o7(y7 y7Var, ud udVar, ae aeVar) {
        this.f16464a = udVar;
        this.f16465b = aeVar;
        Objects.requireNonNull(y7Var);
        this.f16466c = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.f16466c;
        y7Var.y3().E();
        ud udVar = this.f16464a;
        if (udVar.f() != null) {
            y7Var.y3().c0(udVar, this.f16465b);
        } else {
            ae aeVar = this.f16465b;
            y7Var.y3().d0(udVar.f16725b, aeVar);
        }
    }
}
