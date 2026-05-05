package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ra implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f16598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ vb f16599c;

    ra(vb vbVar, AtomicReference atomicReference, ae aeVar) {
        this.f16597a = atomicReference;
        this.f16598b = aeVar;
        Objects.requireNonNull(vbVar);
        this.f16599c = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        vb vbVar;
        w6 w6Var;
        AtomicReference atomicReference2 = this.f16597a;
        synchronized (atomicReference2) {
            try {
                try {
                    vbVar = this.f16599c;
                    w6Var = vbVar.f16952a;
                } catch (RemoteException e11) {
                    this.f16599c.f16952a.a().o().b("Failed to get app instance id", e11);
                    atomicReference = this.f16597a;
                }
                if (w6Var.x().w().o(mr.r.ANALYTICS_STORAGE)) {
                    mr.d dVarN = vbVar.N();
                    if (dVarN != null) {
                        ae aeVar = this.f16598b;
                        kq.q.l(aeVar);
                        atomicReference2.set(dVarN.l1(aeVar));
                        String str = (String) atomicReference2.get();
                        if (str != null) {
                            vbVar.f16952a.B().E(str);
                            w6Var.x().f16066h.b(str);
                        }
                        vbVar.J();
                        atomicReference = this.f16597a;
                        atomicReference.notify();
                        return;
                    }
                    w6Var.a().o().a("Failed to get app instance id");
                } else {
                    w6Var.a().t().a("Analytics storage consent denied; will not get app instance id");
                    vbVar.f16952a.B().E(null);
                    w6Var.x().f16066h.b(null);
                    atomicReference2.set(null);
                }
                atomicReference2.notify();
            } catch (Throwable th2) {
                this.f16597a.notify();
                throw th2;
            }
        }
    }
}
