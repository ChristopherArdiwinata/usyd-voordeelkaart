package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class wd implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final wd f15747b = new wd();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15748a = ct.v.b(new zd());

    @SideEffectFree
    public static boolean a() {
        return f15747b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final yd get() {
        return (yd) this.f15748a.get();
    }
}
