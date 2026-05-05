package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f15250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f15251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ q1 f15252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ u3 f15253i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c3(u3 u3Var, String str, String str2, boolean z11, q1 q1Var) {
        super(u3Var, true);
        this.f15249e = str;
        this.f15250f = str2;
        this.f15251g = z11;
        this.f15252h = q1Var;
        Objects.requireNonNull(u3Var);
        this.f15253i = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15253i.k())).getUserProperties(this.f15249e, this.f15250f, this.f15251g, this.f15252h);
    }

    @Override // com.google.android.gms.internal.measurement.j3
    protected final void b() {
        this.f15252h.B(null);
    }
}
