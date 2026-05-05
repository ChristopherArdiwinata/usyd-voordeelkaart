package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class yb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ pd f16926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f16927b;

    yb(cc ccVar, pd pdVar, Runnable runnable) {
        this.f16926a = pdVar;
        this.f16927b = runnable;
        Objects.requireNonNull(ccVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        pd pdVar = this.f16926a;
        pdVar.E();
        pdVar.D(this.f16927b);
        pdVar.r();
    }
}
