package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ec implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ mc f16141b;

    ec(mc mcVar, long j11) {
        this.f16140a = j11;
        Objects.requireNonNull(mcVar);
        this.f16141b = mcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16141b.s(this.f16140a);
    }
}
