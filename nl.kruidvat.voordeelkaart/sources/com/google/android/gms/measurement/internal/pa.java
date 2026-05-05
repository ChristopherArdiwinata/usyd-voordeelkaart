package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class pa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f16504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ud f16505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ vb f16506d;

    pa(vb vbVar, ae aeVar, boolean z11, ud udVar) {
        this.f16503a = aeVar;
        this.f16504b = z11;
        this.f16505c = udVar;
        Objects.requireNonNull(vbVar);
        this.f16506d = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16506d;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Discarding data. Failed to set user property");
            return;
        }
        ae aeVar = this.f16503a;
        kq.q.l(aeVar);
        vbVar.b0(dVarN, this.f16504b ? null : this.f16505c, aeVar);
        vbVar.J();
    }
}
