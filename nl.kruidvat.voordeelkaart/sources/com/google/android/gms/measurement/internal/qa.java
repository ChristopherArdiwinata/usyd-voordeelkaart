package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class qa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ vb f16571b;

    qa(vb vbVar, ae aeVar) {
        this.f16570a = aeVar;
        Objects.requireNonNull(vbVar);
        this.f16571b = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16571b;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            ae aeVar = this.f16570a;
            kq.q.l(aeVar);
            dVarN.T1(aeVar);
        } catch (RemoteException e11) {
            this.f16571b.f16952a.a().o().b("Failed to reset data on the service: remote exception", e11);
        }
        this.f16571b.J();
    }
}
