package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l2 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f15482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f15483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Bundle f15484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u3 f15485h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l2(u3 u3Var, String str, String str2, Bundle bundle) {
        super(u3Var, true);
        this.f15482e = str;
        this.f15483f = str2;
        this.f15484g = bundle;
        Objects.requireNonNull(u3Var);
        this.f15485h = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        ((t1) kq.q.l(this.f15485h.k())).clearConditionalUserProperty(this.f15482e, this.f15483f, this.f15484g);
    }
}
