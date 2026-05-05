package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ge implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ge f15392b = new ge();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15393a = ct.v.b(new ie());

    @SideEffectFree
    public static boolean a() {
        return f15392b.get().zza();
    }

    @SideEffectFree
    public static boolean b() {
        return f15392b.get().zzb();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final he get() {
        return (he) this.f15393a.get();
    }
}
