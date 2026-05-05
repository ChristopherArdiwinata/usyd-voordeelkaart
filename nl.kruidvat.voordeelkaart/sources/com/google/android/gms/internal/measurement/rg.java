package com.google.android.gms.internal.measurement;

import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class rg implements ct.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rg f15642b = new rg();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u f15643a = ct.v.b(new tg());

    @SideEffectFree
    public static boolean a() {
        return f15642b.get().zza();
    }

    @Override // ct.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final sg get() {
        return (sg) this.f15643a.get();
    }
}
