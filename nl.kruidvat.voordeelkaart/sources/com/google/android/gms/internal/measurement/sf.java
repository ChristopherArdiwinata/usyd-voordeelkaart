package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class sf implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sf f15663b = new sf();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15664a = ct.v.b(new uf());

    @SideEffectFree
    public static boolean a() {
        return f15663b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final tf get() {
        return (tf) this.f15664a.get();
    }
}
