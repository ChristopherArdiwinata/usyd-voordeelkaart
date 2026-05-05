package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class me implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final me f15538b = new me();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15539a = ct.v.b(new oe());

    @SideEffectFree
    public static boolean a() {
        f15538b.get().zza();
        return true;
    }

    @SideEffectFree
    public static boolean b() {
        return f15538b.get().zzb();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final ne get() {
        return (ne) this.f15539a.get();
    }
}
