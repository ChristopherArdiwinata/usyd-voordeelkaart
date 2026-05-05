package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ u3 f15647f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s2(u3 u3Var, String str) {
        super(u3Var, true);
        this.f15646e = str;
        Objects.requireNonNull(u3Var);
        this.f15647f = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15647f.k())).beginAdUnitExposure(this.f15646e, this.f15447b);
    }
}
