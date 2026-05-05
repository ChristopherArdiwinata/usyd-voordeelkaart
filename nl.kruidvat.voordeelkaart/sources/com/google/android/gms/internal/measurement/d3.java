package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Object f15321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ u3 f15322g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d3(u3 u3Var, boolean z11, int i11, String str, Object obj, Object obj2, Object obj3) {
        super(u3Var, false);
        this.f15320e = str;
        this.f15321f = obj;
        Objects.requireNonNull(u3Var);
        this.f15322g = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15322g.k())).logHealthData(5, this.f15320e, sq.d.t3(this.f15321f), sq.d.t3(null), sq.d.t3(null));
    }
}
