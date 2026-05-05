package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ id f16404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16405b;

    m9(AppMeasurementDynamiteService appMeasurementDynamiteService, id idVar) {
        this.f16404a = idVar;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16405b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16405b.f15863a.B().I(this.f16404a);
    }
}
