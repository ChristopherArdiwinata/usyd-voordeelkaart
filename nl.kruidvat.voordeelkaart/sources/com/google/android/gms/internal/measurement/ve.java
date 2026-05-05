package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ve implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ve f15731b = new ve();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15732a = ct.v.b(new xe());

    @SideEffectFree
    public static boolean a() {
        return f15731b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final we get() {
        return (we) this.f15732a.get();
    }
}
