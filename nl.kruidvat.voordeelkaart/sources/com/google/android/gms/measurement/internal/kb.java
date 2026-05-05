package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class kb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ mr.d f16341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ pb f16342b;

    kb(pb pbVar, mr.d dVar) {
        this.f16341a = dVar;
        Objects.requireNonNull(pbVar);
        this.f16342b = pbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pb pbVar = this.f16342b;
        synchronized (pbVar) {
            try {
                pbVar.d(false);
                vb vbVar = pbVar.f16509c;
                if (!vbVar.W()) {
                    vbVar.f16952a.a().v().a("Connected to remote service");
                    vbVar.z(this.f16341a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        vb vbVar2 = this.f16342b.f16509c;
        if (vbVar2.P() != null) {
            vbVar2.P().shutdownNow();
            vbVar2.Q(null);
        }
    }
}
