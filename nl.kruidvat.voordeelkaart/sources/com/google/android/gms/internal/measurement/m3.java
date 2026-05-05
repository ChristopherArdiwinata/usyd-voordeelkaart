package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f15511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ t3 f15512f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m3(t3 t3Var, Activity activity) {
        super(t3Var.f15668a, true);
        this.f15511e = activity;
        Objects.requireNonNull(t3Var);
        this.f15512f = t3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15512f.f15668a.k())).onActivityStartedByScionActivityInfo(h2.f(this.f15511e), this.f15447b);
    }
}
