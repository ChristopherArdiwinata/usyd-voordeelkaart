package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y7 f16951b;

    z6(y7 y7Var, ae aeVar) {
        this.f16950a = aeVar;
        Objects.requireNonNull(y7Var);
        this.f16951b = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        y7 y7Var = this.f16951b;
        y7Var.y3().E();
        y7Var.y3().i0(this.f16950a);
    }
}
