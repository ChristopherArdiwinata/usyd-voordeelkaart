package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zd implements mr.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.c2 f16965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16966b;

    zd(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.c2 c2Var) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16966b = appMeasurementDynamiteService;
        this.f16965a = c2Var;
    }

    @Override // mr.w
    public final void a(String str, String str2, Bundle bundle, long j11) {
        try {
            this.f16965a.G(str, str2, bundle, j11);
        } catch (RemoteException e11) {
            w6 w6Var = this.f16966b.f15863a;
            if (w6Var != null) {
                w6Var.a().r().b("Event listener threw exception", e11);
            }
        }
    }
}
