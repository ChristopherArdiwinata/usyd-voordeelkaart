package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class dd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ qd f16106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ pd f16107b;

    dd(pd pdVar, qd qdVar) {
        this.f16106a = qdVar;
        Objects.requireNonNull(pdVar);
        this.f16107b = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pd pdVar = this.f16107b;
        pdVar.u0(this.f16106a);
        pdVar.A0();
    }
}
