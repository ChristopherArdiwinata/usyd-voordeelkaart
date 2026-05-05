package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g0 f16400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y7 f16402c;

    m7(y7 y7Var, g0 g0Var, String str) {
        this.f16400a = g0Var;
        this.f16401b = str;
        Objects.requireNonNull(y7Var);
        this.f16402c = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.f16402c;
        y7Var.y3().E();
        y7Var.y3().i(this.f16400a, this.f16401b);
    }
}
