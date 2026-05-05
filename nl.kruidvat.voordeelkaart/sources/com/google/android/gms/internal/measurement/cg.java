package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class cg implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final cg f15314b = new cg();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15315a = ct.v.b(new eg());

    @SideEffectFree
    public static boolean a() {
        f15314b.get().zza();
        return true;
    }

    @SideEffectFree
    public static boolean b() {
        return f15314b.get().zzb();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final dg get() {
        return (dg) this.f15315a.get();
    }
}
