package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16468b;

    o8(w9 w9Var, long j11) {
        this.f16467a = j11;
        Objects.requireNonNull(w9Var);
        this.f16468b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w6 w6Var = this.f16468b.f16952a;
        a6 a6Var = w6Var.x().f16070l;
        long j11 = this.f16467a;
        a6Var.b(j11);
        w6Var.a().v().b("Session timeout duration set", Long.valueOf(j11));
    }
}
