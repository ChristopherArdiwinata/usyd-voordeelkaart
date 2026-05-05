package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class lg implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final lg f15504b = new lg();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15505a = ct.v.b(new ng());

    @SideEffectFree
    public static boolean a() {
        return f15504b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final mg get() {
        return (mg) this.f15505a.get();
    }
}
