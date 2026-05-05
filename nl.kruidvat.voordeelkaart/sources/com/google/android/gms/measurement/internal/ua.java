package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ua implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ vb f16719b;

    ua(vb vbVar, ae aeVar) {
        this.f16718a = aeVar;
        Objects.requireNonNull(vbVar);
        this.f16719b = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16719b;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().r().a("Failed to send app backgrounded");
            return;
        }
        try {
            ae aeVar = this.f16718a;
            kq.q.l(aeVar);
            dVarN.V2(aeVar);
            vbVar.J();
        } catch (RemoteException e11) {
            this.f16719b.f16952a.a().o().b("Failed to send app backgrounded to the service", e11);
        }
    }
}
