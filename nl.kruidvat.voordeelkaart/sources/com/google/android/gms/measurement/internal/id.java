package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class id implements mr.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.c2 f16292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f16293b;

    id(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.c2 c2Var) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f16293b = appMeasurementDynamiteService;
        this.f16292a = c2Var;
    }

    @Override // mr.v
    public final void a(String str, String str2, Bundle bundle, long j11) {
        try {
            this.f16292a.G(str, str2, bundle, j11);
        } catch (RemoteException e11) {
            w6 w6Var = this.f16293b.f15863a;
            if (w6Var != null) {
                w6Var.a().r().b("Event interceptor threw exception", e11);
            }
        }
    }
}
