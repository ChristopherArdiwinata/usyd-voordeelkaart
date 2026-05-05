package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class mf implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final mf f15540b = new mf();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15541a = ct.v.b(new of());

    @SideEffectFree
    public static boolean a() {
        return f15540b.get().zza();
    }

    @SideEffectFree
    public static long b() {
        return f15540b.get().zzb();
    }

    @SideEffectFree
    public static double c() {
        return f15540b.get().e();
    }

    @SideEffectFree
    public static long d() {
        return f15540b.get().g();
    }

    @SideEffectFree
    public static long e() {
        return f15540b.get().f();
    }

    @SideEffectFree
    public static String f() {
        return f15540b.get().h();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final nf get() {
        return (nf) this.f15541a.get();
    }
}
