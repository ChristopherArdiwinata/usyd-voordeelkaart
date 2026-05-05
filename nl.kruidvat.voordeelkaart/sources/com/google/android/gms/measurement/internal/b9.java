package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f15942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f15943b;

    b9(w9 w9Var, AtomicReference atomicReference) {
        this.f15942a = atomicReference;
        Objects.requireNonNull(w9Var);
        this.f15943b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f15942a;
        synchronized (atomicReference) {
            try {
                try {
                    w9 w9Var = this.f15943b;
                    atomicReference.set(w9Var.f16952a.w().C(w9Var.f16952a.L().q(), c5.f15982c0));
                } finally {
                    this.f15942a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
