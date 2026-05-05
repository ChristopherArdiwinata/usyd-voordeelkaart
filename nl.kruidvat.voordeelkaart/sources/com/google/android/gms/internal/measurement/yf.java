package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class yf implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final yf f15775b = new yf();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15776a = ct.v.b(new bg());

    @SideEffectFree
    public static boolean a() {
        return f15775b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zf get() {
        return (zf) this.f15776a.get();
    }
}
