package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class jf implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jf f15468b = new jf();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15469a = ct.v.b(new lf());

    @SideEffectFree
    public static boolean a() {
        return f15468b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final kf get() {
        return (kf) this.f15469a.get();
    }
}
