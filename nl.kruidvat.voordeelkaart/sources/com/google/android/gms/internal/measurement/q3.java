package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class q3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f15612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ q1 f15613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ t3 f15614g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q3(t3 t3Var, Activity activity, q1 q1Var) {
        super(t3Var.f15668a, true);
        this.f15612e = activity;
        this.f15613f = q1Var;
        Objects.requireNonNull(t3Var);
        this.f15614g = t3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15614g.f15668a.k())).onActivitySaveInstanceStateByScionActivityInfo(h2.f(this.f15612e), this.f15613f, this.f15447b);
    }
}
