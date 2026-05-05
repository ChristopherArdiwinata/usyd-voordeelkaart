package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d8 f16238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f16239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f16240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ w9 f16241d;

    h9(w9 w9Var, d8 d8Var, long j11, boolean z11) {
        this.f16238a = d8Var;
        this.f16239b = j11;
        this.f16240c = z11;
        Objects.requireNonNull(w9Var);
        this.f16241d = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9 w9Var = this.f16241d;
        d8 d8Var = this.f16238a;
        w9Var.o(d8Var);
        w9Var.X(d8Var, this.f16239b, true, this.f16240c);
    }
}
