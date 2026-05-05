package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class sa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ vb f16650c;

    sa(vb vbVar, ae aeVar, com.google.android.gms.internal.measurement.w1 w1Var) {
        this.f16648a = aeVar;
        this.f16649b = w1Var;
        Objects.requireNonNull(vbVar);
        this.f16650c = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.w1 w1Var;
        yd ydVarC;
        vb vbVar;
        w6 w6Var;
        String strL1 = null;
        try {
            try {
                vbVar = this.f16650c;
                w6Var = vbVar.f16952a;
            } catch (RemoteException e11) {
                this.f16650c.f16952a.a().o().b("Failed to get app instance id", e11);
            }
            if (w6Var.x().w().o(mr.r.ANALYTICS_STORAGE)) {
                mr.d dVarN = vbVar.N();
                if (dVarN != null) {
                    ae aeVar = this.f16648a;
                    kq.q.l(aeVar);
                    strL1 = dVarN.l1(aeVar);
                    if (strL1 != null) {
                        vbVar.f16952a.B().E(strL1);
                        w6Var.x().f16066h.b(strL1);
                    }
                    vbVar.J();
                    vb vbVar2 = this.f16650c;
                    w1Var = this.f16649b;
                    ydVarC = vbVar2.f16952a.C();
                    ydVarC.a0(w1Var, strL1);
                }
                w6Var.a().o().a("Failed to get app instance id");
            } else {
                w6Var.a().t().a("Analytics storage consent denied; will not get app instance id");
                vbVar.f16952a.B().E(null);
                w6Var.x().f16066h.b(null);
            }
            ydVarC = w6Var.C();
            w1Var = this.f16649b;
            ydVarC.a0(w1Var, strL1);
        } catch (Throwable th2) {
            vb vbVar3 = this.f16650c;
            vbVar3.f16952a.C().a0(this.f16649b, null);
            throw th2;
        }
    }
}
