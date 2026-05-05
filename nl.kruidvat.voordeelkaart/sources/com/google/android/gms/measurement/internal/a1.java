package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f15870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b2 f15871b;

    a1(b2 b2Var, long j11) {
        this.f15870a = j11;
        Objects.requireNonNull(b2Var);
        this.f15871b = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15871b.n(this.f15870a);
    }
}
