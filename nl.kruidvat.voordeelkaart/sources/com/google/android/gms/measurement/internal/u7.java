package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g0 f16712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16714d;

    u7(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.w1 w1Var, g0 g0Var, String str) {
        this.f16711a = w1Var;
        this.f16712b = g0Var;
        this.f16713c = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16714d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16714d.f15863a.J().B(this.f16711a, this.f16712b, this.f16713c);
    }
}
