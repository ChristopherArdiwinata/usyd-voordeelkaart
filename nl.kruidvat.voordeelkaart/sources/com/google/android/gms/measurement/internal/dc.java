package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class dc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ mc f16105b;

    dc(mc mcVar, long j11) {
        this.f16104a = j11;
        Objects.requireNonNull(mcVar);
        this.f16105b = mcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16105b.r(this.f16104a);
    }
}
