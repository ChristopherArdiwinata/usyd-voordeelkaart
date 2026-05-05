package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class hb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ mr.d f16244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ pb f16245b;

    hb(pb pbVar, mr.d dVar) {
        this.f16244a = dVar;
        Objects.requireNonNull(pbVar);
        this.f16245b = pbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pb pbVar = this.f16245b;
        synchronized (pbVar) {
            try {
                pbVar.d(false);
                vb vbVar = pbVar.f16509c;
                if (!vbVar.W()) {
                    vbVar.f16952a.a().w().a("Connected to service");
                    vbVar.z(this.f16244a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
