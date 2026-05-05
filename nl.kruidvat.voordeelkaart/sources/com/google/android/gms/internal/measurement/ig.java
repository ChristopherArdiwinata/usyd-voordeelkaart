package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ig implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ig f15436b = new ig();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15437a = ct.v.b(new kg());

    @SideEffectFree
    public static boolean a() {
        return f15436b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final jg get() {
        return (jg) this.f15437a.get();
    }
}
