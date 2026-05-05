package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f15442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Object f15443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f15444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ u3 f15445i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j2(u3 u3Var, String str, String str2, Object obj, boolean z11) {
        super(u3Var, true);
        this.f15441e = str;
        this.f15442f = str2;
        this.f15443g = obj;
        this.f15444h = z11;
        Objects.requireNonNull(u3Var);
        this.f15445i = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15445i.k())).setUserProperty(this.f15441e, this.f15442f, sq.d.t3(this.f15443g), this.f15444h, this.f15446a);
    }
}
