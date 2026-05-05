package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class se implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final se f15661b = new se();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15662a = ct.v.b(new ue());

    @SideEffectFree
    public static boolean a() {
        f15661b.get().zza();
        return true;
    }

    @SideEffectFree
    public static boolean b() {
        return f15661b.get().zzb();
    }

    @SideEffectFree
    public static boolean c() {
        return f15661b.get().e();
    }

    @SideEffectFree
    public static boolean d() {
        return f15661b.get().g();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final te get() {
        return (te) this.f15662a.get();
    }
}
