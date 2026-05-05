package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class fg implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final fg f15374b = new fg();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15375a = ct.v.b(new hg());

    @SideEffectFree
    public static boolean a() {
        return f15374b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final gg get() {
        return (gg) this.f15375a.get();
    }
}
