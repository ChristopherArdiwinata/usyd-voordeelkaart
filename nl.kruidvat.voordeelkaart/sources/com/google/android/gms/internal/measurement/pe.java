package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class pe implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final pe f15602b = new pe();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15603a = ct.v.b(new re());

    @SideEffectFree
    public static boolean a() {
        f15602b.get().zza();
        return true;
    }

    @SideEffectFree
    public static boolean b() {
        return f15602b.get().zzb();
    }

    @SideEffectFree
    public static boolean c() {
        return f15602b.get().e();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final qe get() {
        return (qe) this.f15603a.get();
    }
}
