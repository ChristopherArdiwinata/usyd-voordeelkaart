package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f15576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ t3 f15577f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o3(t3 t3Var, Activity activity) {
        super(t3Var.f15668a, true);
        this.f15576e = activity;
        Objects.requireNonNull(t3Var);
        this.f15577f = t3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15577f.f15668a.k())).onActivityPausedByScionActivityInfo(h2.f(this.f15576e), this.f15447b);
    }
}
