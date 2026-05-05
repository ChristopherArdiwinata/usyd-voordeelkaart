package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f15508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ q1 f15509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u3 f15510h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m2(u3 u3Var, String str, String str2, q1 q1Var) {
        super(u3Var, true);
        this.f15507e = str;
        this.f15508f = str2;
        this.f15509g = q1Var;
        Objects.requireNonNull(u3Var);
        this.f15510h = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15510h.k())).getConditionalUserProperties(this.f15507e, this.f15508f, this.f15509g);
    }

    @Override // com.google.android.gms.internal.measurement.j3
    protected final void b() {
        this.f15509g.B(null);
    }
}
