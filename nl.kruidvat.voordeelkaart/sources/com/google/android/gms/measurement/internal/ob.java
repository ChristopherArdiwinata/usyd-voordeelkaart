package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ob implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f16473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ pb f16474b;

    ob(pb pbVar, ConnectionResult connectionResult) {
        this.f16473a = connectionResult;
        Objects.requireNonNull(pbVar);
        this.f16474b = pbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vb vbVar = this.f16474b.f16509c;
        vbVar.O(null);
        if (this.f16473a.g() != 7777) {
            vbVar.L();
            return;
        }
        if (vbVar.P() == null) {
            vbVar.Q(Executors.newScheduledThreadPool(1));
        }
        vbVar.P().schedule(new Runnable() { // from class: com.google.android.gms.measurement.internal.mb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final vb vbVar2 = this.f16412a.f16474b.f16509c;
                vbVar2.f16952a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.nb
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        vbVar2.w();
                    }
                });
            }
        }, ((Long) c5.f15976a0.b(null)).longValue(), TimeUnit.MILLISECONDS);
    }
}
