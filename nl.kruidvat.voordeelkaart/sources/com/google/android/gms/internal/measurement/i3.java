package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class i3 extends j3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Long f15419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f15420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f15421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ Bundle f15422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f15423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f15424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ u3 f15425k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i3(u3 u3Var, Long l11, String str, String str2, Bundle bundle, boolean z11, boolean z12) {
        super(u3Var, true);
        this.f15419e = l11;
        this.f15420f = str;
        this.f15421g = str2;
        this.f15422h = bundle;
        this.f15423i = z11;
        this.f15424j = z12;
        Objects.requireNonNull(u3Var);
        this.f15425k = u3Var;
    }

    @Override // com.google.android.gms.internal.measurement.j3
    final void a() throws RemoteException {
        Long l11 = this.f15419e;
        ((t1) kq.q.l(this.f15425k.k())).logEvent(this.f15420f, this.f15421g, this.f15422h, this.f15423i, this.f15424j, l11 == null ? this.f15446a : l11.longValue());
    }
}
