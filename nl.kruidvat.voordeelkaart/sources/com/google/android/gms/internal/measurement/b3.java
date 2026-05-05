package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ q1 f15230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ u3 f15231f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b3(u3 u3Var, q1 q1Var) {
        super(u3Var, true);
        this.f15230e = q1Var;
        Objects.requireNonNull(u3Var);
        this.f15231f = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15231f.k())).getCurrentScreenClass(this.f15230e);
    }

    @Override // com.google.android.gms.internal.measurement.j3
    protected final void b() {
        this.f15230e.B(null);
    }
}
