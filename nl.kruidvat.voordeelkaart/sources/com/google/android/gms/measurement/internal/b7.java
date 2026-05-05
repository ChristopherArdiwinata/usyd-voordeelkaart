package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f15939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f15940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y7 f15941c;

    b7(y7 y7Var, i iVar, ae aeVar) {
        this.f15939a = iVar;
        this.f15940b = aeVar;
        Objects.requireNonNull(y7Var);
        this.f15941c = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.f15941c;
        y7Var.y3().E();
        i iVar = this.f15939a;
        if (iVar.f16260c.f() == null) {
            y7Var.y3().m0(iVar, this.f15940b);
        } else {
            y7Var.y3().k0(iVar, this.f15940b);
        }
    }
}
