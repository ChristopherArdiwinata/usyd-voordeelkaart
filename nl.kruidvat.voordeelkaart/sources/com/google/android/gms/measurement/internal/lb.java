package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class lb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ pb f16376a;

    lb(pb pbVar) {
        Objects.requireNonNull(pbVar);
        this.f16376a = pbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16376a.f16509c;
        w6 w6Var = vbVar.f16952a;
        Context contextD = w6Var.d();
        w6Var.c();
        vbVar.K(new ComponentName(contextD, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
