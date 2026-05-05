package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f16043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y7 f16044b;

    c7(y7 y7Var, i iVar) {
        this.f16043a = iVar;
        Objects.requireNonNull(y7Var);
        this.f16044b = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.f16044b;
        y7Var.y3().E();
        i iVar = this.f16043a;
        if (iVar.f16260c.f() == null) {
            y7Var.y3().l0(iVar);
        } else {
            y7Var.y3().j0(iVar);
        }
    }
}
