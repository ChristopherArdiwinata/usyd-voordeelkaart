package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b8 f16780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x f16781b;

    w(x xVar, b8 b8Var) {
        this.f16780a = b8Var;
        Objects.requireNonNull(xVar);
        this.f16781b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.f16780a;
        b8Var.c();
        if (f.a()) {
            b8Var.b().t(this);
            return;
        }
        x xVar = this.f16781b;
        boolean zC = xVar.c();
        xVar.e(0L);
        if (zC) {
            xVar.a();
        }
    }
}
