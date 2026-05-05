package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class vf implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final vf f15733b = new vf();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15734a = ct.v.b(new xf());

    @SideEffectFree
    public static boolean a() {
        return f15733b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final wf get() {
        return (wf) this.f15734a.get();
    }
}
