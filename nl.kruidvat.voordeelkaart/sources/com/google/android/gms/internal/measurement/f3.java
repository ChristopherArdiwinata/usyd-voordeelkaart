package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ q1 f15364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ u3 f15365g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f3(u3 u3Var, String str, q1 q1Var) {
        super(u3Var, true);
        this.f15363e = str;
        this.f15364f = q1Var;
        Objects.requireNonNull(u3Var);
        this.f15365g = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15365g.k())).getMaxUserProperties(this.f15363e, this.f15364f);
    }

    @Override // com.google.android.gms.internal.measurement.j3
    protected final void b() {
        this.f15364f.B(null);
    }
}
