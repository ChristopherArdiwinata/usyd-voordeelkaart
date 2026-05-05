package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ka implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ la f16340a;

    ka(la laVar) {
        Objects.requireNonNull(laVar);
        this.f16340a = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16340a.E(null);
    }
}
