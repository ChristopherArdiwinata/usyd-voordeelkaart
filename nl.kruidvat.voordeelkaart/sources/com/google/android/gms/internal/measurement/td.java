package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class td implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final td f15689b = new td();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15690a = ct.v.b(new vd());

    @SideEffectFree
    public static boolean a() {
        return f15689b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ud get() {
        return (ud) this.f15690a.get();
    }
}
