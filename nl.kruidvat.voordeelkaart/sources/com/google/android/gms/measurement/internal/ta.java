package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ta implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ vb f16686b;

    ta(vb vbVar, ae aeVar, boolean z11) {
        this.f16685a = aeVar;
        Objects.requireNonNull(vbVar);
        this.f16686b = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16686b;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            ae aeVar = this.f16685a;
            kq.q.l(aeVar);
            w6 w6Var = vbVar.f16952a;
            m mVarW = w6Var.w();
            b5 b5Var = c5.f15983c1;
            if (mVarW.H(null, b5Var)) {
                vbVar.b0(dVarN, null, aeVar);
            }
            dVarN.Q2(aeVar);
            vbVar.f16952a.E().v();
            w6Var.w().H(null, b5Var);
            vbVar.b0(dVarN, null, aeVar);
            vbVar.J();
        } catch (RemoteException e11) {
            this.f16686b.f16952a.a().o().b("Failed to send app launch to the service", e11);
        }
    }
}
