package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f16436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16437e;

    n8(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.w1 w1Var, String str, String str2, boolean z11) {
        this.f16433a = w1Var;
        this.f16434b = str;
        this.f16435c = str2;
        this.f16436d = z11;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16437e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16437e.f15863a.J().h0(this.f16433a, this.f16434b, this.f16435c, this.f16436d);
    }
}
