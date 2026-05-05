package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class db implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f16101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i f16102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ vb f16103d;

    db(vb vbVar, boolean z11, ae aeVar, boolean z12, i iVar, i iVar2) {
        this.f16100a = aeVar;
        this.f16101b = z12;
        this.f16102c = iVar;
        Objects.requireNonNull(vbVar);
        this.f16103d = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16103d;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        ae aeVar = this.f16100a;
        kq.q.l(aeVar);
        vbVar.b0(dVarN, this.f16101b ? null : this.f16102c, aeVar);
        vbVar.J();
    }
}
