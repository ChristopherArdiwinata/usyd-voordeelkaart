package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f16939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ b2 f16940c;

    z(b2 b2Var, String str, long j11) {
        this.f16938a = str;
        this.f16939b = j11;
        Objects.requireNonNull(b2Var);
        this.f16940c = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16940c.m(this.f16938a, this.f16939b);
    }
}
