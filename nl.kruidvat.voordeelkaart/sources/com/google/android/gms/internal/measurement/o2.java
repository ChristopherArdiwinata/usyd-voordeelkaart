package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ h2 f15572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f15573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f15574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u3 f15575h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o2(u3 u3Var, h2 h2Var, String str, String str2) {
        super(u3Var, true);
        this.f15572e = h2Var;
        this.f15573f = str;
        this.f15574g = str2;
        Objects.requireNonNull(u3Var);
        this.f15575h = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15575h.k())).setCurrentScreenByScionActivityInfo(this.f15572e, this.f15573f, this.f15574g, this.f15446a);
    }
}
