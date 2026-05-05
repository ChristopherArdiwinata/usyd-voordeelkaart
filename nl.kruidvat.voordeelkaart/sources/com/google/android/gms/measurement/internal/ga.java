package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ga implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ la f16215a;

    ga(la laVar) {
        Objects.requireNonNull(laVar);
        this.f16215a = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.f16215a;
        laVar.f16368e = laVar.D();
    }
}
