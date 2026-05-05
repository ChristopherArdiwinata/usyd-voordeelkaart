package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class na extends mr.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16440a;

    na(vb vbVar, AtomicReference atomicReference) {
        this.f16440a = atomicReference;
        Objects.requireNonNull(vbVar);
    }

    @Override // mr.g
    public final void i1(List list) {
        AtomicReference atomicReference = this.f16440a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
