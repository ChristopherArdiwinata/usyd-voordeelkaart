package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f15379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ u3 f15380f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g3(u3 u3Var, boolean z11) {
        super(u3Var, true);
        this.f15379e = z11;
        Objects.requireNonNull(u3Var);
        this.f15380f = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15380f.k())).setDataCollectionEnabled(this.f15379e);
    }
}
