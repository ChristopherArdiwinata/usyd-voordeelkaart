package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f15500a;

    ld(Unsafe unsafe) {
        this.f15500a = unsafe;
    }

    public abstract void a(Object obj, long j11, byte b11);

    public abstract boolean b(Object obj, long j11);

    public abstract void c(Object obj, long j11, boolean z11);

    public abstract float d(Object obj, long j11);

    public abstract void e(Object obj, long j11, float f11);

    public abstract double f(Object obj, long j11);

    public abstract void g(Object obj, long j11, double d11);
}
