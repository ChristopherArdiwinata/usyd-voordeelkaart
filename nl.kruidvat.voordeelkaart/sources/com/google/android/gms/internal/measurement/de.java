package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class de implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final de f15335b = new de();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15336a = ct.v.b(new fe());

    @SideEffectFree
    public static long a() {
        return f15335b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ee get() {
        return (ee) this.f15336a.get();
    }
}
