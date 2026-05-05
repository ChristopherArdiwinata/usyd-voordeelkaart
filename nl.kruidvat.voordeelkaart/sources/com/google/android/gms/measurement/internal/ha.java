package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ha implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ la f16243b;

    ha(la laVar, long j11) {
        this.f16242a = j11;
        Objects.requireNonNull(laVar);
        this.f16243b = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.f16243b;
        laVar.f16952a.M().k(this.f16242a);
        laVar.f16368e = null;
    }
}
