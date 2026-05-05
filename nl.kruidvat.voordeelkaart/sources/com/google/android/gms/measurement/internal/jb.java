package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class jb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16319b;

    jb(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.w1 w1Var) {
        this.f16318a = w1Var;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16319b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f16319b;
        appMeasurementDynamiteService.f15863a.C().e0(this.f16318a, appMeasurementDynamiteService.f15863a.f());
    }
}
