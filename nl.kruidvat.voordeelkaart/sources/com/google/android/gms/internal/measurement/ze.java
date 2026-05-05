package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ze implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ze f15789b = new ze();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15790a = ct.v.b(new bf());

    @SideEffectFree
    public static boolean a() {
        return f15789b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final af get() {
        return (af) this.f15790a.get();
    }
}
