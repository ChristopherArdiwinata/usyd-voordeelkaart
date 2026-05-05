package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f15866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ b2 f15867c;

    a(b2 b2Var, String str, long j11) {
        this.f15865a = str;
        this.f15866b = j11;
        Objects.requireNonNull(b2Var);
        this.f15867c = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15867c.l(this.f15865a, this.f15866b);
    }
}
