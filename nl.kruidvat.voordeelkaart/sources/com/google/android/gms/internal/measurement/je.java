package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class je implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final je f15466b = new je();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15467a = ct.v.b(new le());

    @SideEffectFree
    public static boolean a() {
        return f15466b.get().zza();
    }

    @SideEffectFree
    public static boolean b() {
        return f15466b.get().zzb();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final ke get() {
        return (ke) this.f15467a.get();
    }
}
