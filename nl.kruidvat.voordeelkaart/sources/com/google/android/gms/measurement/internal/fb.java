package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class fb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ae f16187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ vb f16189e;

    fb(vb vbVar, String str, String str2, ae aeVar, com.google.android.gms.internal.measurement.w1 w1Var) {
        this.f16185a = str;
        this.f16186b = str2;
        this.f16187c = aeVar;
        this.f16188d = w1Var;
        Objects.requireNonNull(vbVar);
        this.f16189e = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.w1 w1Var;
        yd ydVarC;
        vb vbVar;
        mr.d dVarN;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                vbVar = this.f16189e;
                dVarN = vbVar.N();
            } catch (RemoteException e11) {
                this.f16189e.f16952a.a().o().d("Failed to get conditional properties; remote exception", this.f16185a, this.f16186b, e11);
            }
            if (dVarN == null) {
                w6 w6Var = vbVar.f16952a;
                w6Var.a().o().c("Failed to get conditional properties; not connected to service", this.f16185a, this.f16186b);
                ydVarC = w6Var.C();
                w1Var = this.f16188d;
                ydVarC.g0(w1Var, arrayList);
            }
            ae aeVar = this.f16187c;
            kq.q.l(aeVar);
            arrayList = yd.h0(dVarN.g3(this.f16185a, this.f16186b, aeVar));
            vbVar.J();
            vb vbVar2 = this.f16189e;
            w1Var = this.f16188d;
            ydVarC = vbVar2.f16952a.C();
            ydVarC.g0(w1Var, arrayList);
        } catch (Throwable th2) {
            vb vbVar3 = this.f16189e;
            vbVar3.f16952a.C().g0(this.f16188d, arrayList);
            throw th2;
        }
    }
}
