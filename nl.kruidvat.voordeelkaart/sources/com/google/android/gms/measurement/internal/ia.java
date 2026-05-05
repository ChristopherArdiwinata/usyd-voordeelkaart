package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ia implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ da f16286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f16287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ la f16288c;

    ia(la laVar, da daVar, long j11) {
        this.f16286a = daVar;
        this.f16287b = j11;
        Objects.requireNonNull(laVar);
        this.f16288c = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.f16288c;
        laVar.C(this.f16286a, false, this.f16287b);
        laVar.f16368e = null;
        laVar.f16952a.J().u(null);
    }
}
