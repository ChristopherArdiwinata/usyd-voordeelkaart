package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class cb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f16049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ g0 f16050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ vb f16051d;

    cb(vb vbVar, boolean z11, ae aeVar, boolean z12, g0 g0Var, String str) {
        this.f16048a = aeVar;
        this.f16049b = z12;
        this.f16050c = g0Var;
        Objects.requireNonNull(vbVar);
        this.f16051d = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16051d;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Discarding data. Failed to send event to service");
            return;
        }
        ae aeVar = this.f16048a;
        kq.q.l(aeVar);
        vbVar.b0(dVarN, this.f16049b ? null : this.f16050c, aeVar);
        vbVar.J();
    }
}
