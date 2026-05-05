package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class wa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ da f16842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ vb f16843b;

    wa(vb vbVar, da daVar) {
        this.f16842a = daVar;
        Objects.requireNonNull(vbVar);
        this.f16843b = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16843b;
        mr.d dVarN = vbVar.N();
        if (dVarN == null) {
            vbVar.f16952a.a().o().a("Failed to send current screen to service");
            return;
        }
        try {
            da daVar = this.f16842a;
            if (daVar == null) {
                dVarN.S1(0L, null, null, vbVar.f16952a.d().getPackageName());
            } else {
                dVarN.S1(daVar.f16096c, daVar.f16094a, daVar.f16095b, vbVar.f16952a.d().getPackageName());
            }
            vbVar.J();
        } catch (RemoteException e11) {
            this.f16843b.f16952a.a().o().b("Failed to send current screen to the service", e11);
        }
    }
}
