package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f15888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ vb f15889b;

    ab(vb vbVar, ae aeVar) {
        this.f15888a = aeVar;
        Objects.requireNonNull(vbVar);
        this.f15889b = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f15889b;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            ae aeVar = this.f15888a;
            kq.q.l(aeVar);
            dVarN.G0(aeVar);
            vbVar.J();
        } catch (RemoteException e11) {
            this.f15889b.f16952a.a().o().b("Failed to send measurementEnabled to the service", e11);
        }
    }
}
