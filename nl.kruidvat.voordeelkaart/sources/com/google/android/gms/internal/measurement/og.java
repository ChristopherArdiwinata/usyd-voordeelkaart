package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class og implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final og f15588b = new og();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15589a = ct.v.b(new qg());

    @SideEffectFree
    public static boolean a() {
        f15588b.get().zza();
        return true;
    }

    @SideEffectFree
    public static boolean b() {
        return f15588b.get().zzb();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final pg get() {
        return (pg) this.f15589a.get();
    }
}
