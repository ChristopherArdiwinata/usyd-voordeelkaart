package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f15473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ u3 f15474f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k2(u3 u3Var, Bundle bundle) {
        super(u3Var, true);
        this.f15473e = bundle;
        Objects.requireNonNull(u3Var);
        this.f15474f = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15474f.k())).setConditionalUserProperty(this.f15473e, this.f15446a);
    }
}
