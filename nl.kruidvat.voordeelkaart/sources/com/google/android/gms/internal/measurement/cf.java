package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class cf implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final cf f15312b = new cf();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15313a = ct.v.b(new ef());

    @SideEffectFree
    public static boolean a() {
        return f15312b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final df get() {
        return (df) this.f15313a.get();
    }
}
