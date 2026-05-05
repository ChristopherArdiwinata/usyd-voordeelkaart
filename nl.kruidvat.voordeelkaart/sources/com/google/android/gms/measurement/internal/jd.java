package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class jd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f16324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kd f16325d;

    jd(kd kdVar, String str, String str2, Bundle bundle) {
        this.f16322a = str;
        this.f16323b = str2;
        this.f16324c = bundle;
        Objects.requireNonNull(kdVar);
        this.f16325d = kdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pd pdVar = this.f16325d.f16347a;
        yd ydVarN0 = pdVar.N0();
        long jA = pdVar.e().a();
        String str = this.f16322a;
        pdVar.i((g0) kq.q.l(ydVarN0.R(str, this.f16323b, this.f16324c, "auto", jA, false, true)), str);
    }
}
