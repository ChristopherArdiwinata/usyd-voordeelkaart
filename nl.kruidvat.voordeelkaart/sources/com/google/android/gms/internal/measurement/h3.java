package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ k3 f15401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ u3 f15402f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h3(u3 u3Var, k3 k3Var) {
        super(u3Var, true);
        this.f15401e = k3Var;
        Objects.requireNonNull(u3Var);
        this.f15402f = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15402f.k())).registerOnMeasurementEventListener(this.f15401e);
    }
}
