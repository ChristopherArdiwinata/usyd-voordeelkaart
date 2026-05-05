package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class oa extends mr.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16471a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ vb f16472f;

    oa(vb vbVar, AtomicReference atomicReference) {
        this.f16471a = atomicReference;
        Objects.requireNonNull(vbVar);
        this.f16472f = vbVar;
    }

    @Override // mr.j
    public final void R2(yc ycVar) {
        AtomicReference atomicReference = this.f16471a;
        synchronized (atomicReference) {
            this.f16472f.f16952a.a().w().b("[sgtm] Got upload batches from service. count", Integer.valueOf(ycVar.f16928a.size()));
            atomicReference.set(ycVar);
            atomicReference.notifyAll();
        }
    }
}
