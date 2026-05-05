package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16129b;

    e9(w9 w9Var, AtomicReference atomicReference) {
        this.f16128a = atomicReference;
        Objects.requireNonNull(w9Var);
        this.f16129b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f16128a;
        synchronized (atomicReference) {
            try {
                try {
                    w9 w9Var = this.f16129b;
                    atomicReference.set(Double.valueOf(w9Var.f16952a.w().G(w9Var.f16952a.L().q(), c5.f15991f0)));
                } finally {
                    this.f16128a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
