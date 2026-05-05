package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class xa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f16880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e0 f16881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f16882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ vb f16883e;

    xa(vb vbVar, boolean z11, ae aeVar, boolean z12, e0 e0Var, Bundle bundle) {
        this.f16879a = aeVar;
        this.f16880b = z12;
        this.f16881c = e0Var;
        this.f16882d = bundle;
        Objects.requireNonNull(vbVar);
        this.f16883e = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16883e;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Failed to send default event parameters to service");
            return;
        }
        if (vbVar.f16952a.w().H(null, c5.f15983c1)) {
            ae aeVar = this.f16879a;
            kq.q.l(aeVar);
            this.f16883e.b0(dVarN, this.f16880b ? null : this.f16881c, aeVar);
            return;
        }
        try {
            ae aeVar2 = this.f16879a;
            kq.q.l(aeVar2);
            dVarN.H2(this.f16882d, aeVar2);
            vbVar.J();
        } catch (RemoteException e11) {
            this.f16883e.f16952a.a().o().b("Failed to send default event parameters to service", e11);
        }
    }
}
