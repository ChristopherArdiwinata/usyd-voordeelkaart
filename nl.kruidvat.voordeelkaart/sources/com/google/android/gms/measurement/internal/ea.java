package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ea implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f16130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ da f16131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ da f16132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f16133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ la f16134e;

    ea(la laVar, Bundle bundle, da daVar, da daVar2, long j11) {
        this.f16130a = bundle;
        this.f16131b = daVar;
        this.f16132c = daVar2;
        this.f16133d = j11;
        Objects.requireNonNull(laVar);
        this.f16134e = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16134e.A(this.f16130a, this.f16131b, this.f16132c, this.f16133d);
    }
}
