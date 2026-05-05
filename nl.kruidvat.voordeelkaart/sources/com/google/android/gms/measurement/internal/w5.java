package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f16787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x5 f16788b;

    w5(x5 x5Var, boolean z11) {
        this.f16787a = z11;
        Objects.requireNonNull(x5Var);
        this.f16788b = x5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16788b.c().s0(this.f16787a);
    }
}
