package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ff implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ff f15372b = new ff();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15373a = ct.v.b(new hf());

    @SideEffectFree
    public static boolean a() {
        return f15372b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final gf get() {
        return (gf) this.f15373a.get();
    }
}
