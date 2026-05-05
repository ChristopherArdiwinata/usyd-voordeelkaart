package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class fa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ da f16180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ da f16181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f16182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f16183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ la f16184e;

    fa(la laVar, da daVar, da daVar2, long j11, boolean z11) {
        this.f16180a = daVar;
        this.f16181b = daVar2;
        this.f16182c = j11;
        this.f16183d = z11;
        Objects.requireNonNull(laVar);
        this.f16184e = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16184e.B(this.f16180a, this.f16181b, this.f16182c, this.f16183d, null);
    }
}
