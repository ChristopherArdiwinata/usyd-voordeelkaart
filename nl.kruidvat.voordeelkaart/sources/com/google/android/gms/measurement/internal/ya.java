package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ya implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g0 f16922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ vb f16925d;

    ya(vb vbVar, g0 g0Var, String str, com.google.android.gms.internal.measurement.w1 w1Var) {
        this.f16922a = g0Var;
        this.f16923b = str;
        this.f16924c = w1Var;
        Objects.requireNonNull(vbVar);
        this.f16925d = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.w1 w1Var;
        yd ydVarC;
        vb vbVar;
        mr.d dVarN;
        byte[] bArrM0 = null;
        try {
            try {
                vbVar = this.f16925d;
                dVarN = vbVar.N();
            } catch (RemoteException e11) {
                this.f16925d.f16952a.a().o().b("Failed to send event to the service to bundle", e11);
            }
            if (dVarN == null) {
                w6 w6Var = vbVar.f16952a;
                w6Var.a().o().a("Discarding data. Failed to send event to service to bundle");
                ydVarC = w6Var.C();
                w1Var = this.f16924c;
                ydVarC.d0(w1Var, bArrM0);
            }
            bArrM0 = dVarN.M0(this.f16922a, this.f16923b);
            vbVar.J();
            vb vbVar2 = this.f16925d;
            w1Var = this.f16924c;
            ydVarC = vbVar2.f16952a.C();
            ydVarC.d0(w1Var, bArrM0);
        } catch (Throwable th2) {
            vb vbVar3 = this.f16925d;
            vbVar3.f16952a.C().d0(this.f16924c, null);
            throw th2;
        }
    }
}
