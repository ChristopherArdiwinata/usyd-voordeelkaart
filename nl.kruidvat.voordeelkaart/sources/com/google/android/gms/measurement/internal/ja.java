package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ja implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16317d;

    ja(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.w1 w1Var, String str, String str2) {
        this.f16314a = w1Var;
        this.f16315b = str;
        this.f16316c = str2;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16317d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16317d.f15863a.J().f0(this.f16314a, this.f16315b, this.f16316c);
    }
}
