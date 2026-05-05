package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class bb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f15944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ vb f15945b;

    bb(vb vbVar, ae aeVar) {
        this.f15944a = aeVar;
        Objects.requireNonNull(vbVar);
        this.f15945b = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f15945b;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Failed to send consent settings to service");
            return;
        }
        try {
            ae aeVar = this.f15944a;
            kq.q.l(aeVar);
            dVarN.o3(aeVar);
            vbVar.J();
        } catch (RemoteException e11) {
            this.f15945b.f16952a.a().o().b("Failed to send consent settings to the service", e11);
        }
    }
}
