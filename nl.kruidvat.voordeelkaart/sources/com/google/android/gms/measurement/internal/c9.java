package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16046b;

    c9(w9 w9Var, AtomicReference atomicReference) {
        this.f16045a = atomicReference;
        Objects.requireNonNull(w9Var);
        this.f16046b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f16045a;
        synchronized (atomicReference) {
            try {
                try {
                    w9 w9Var = this.f16046b;
                    atomicReference.set(Long.valueOf(w9Var.f16952a.w().D(w9Var.f16952a.L().q(), c5.f15985d0)));
                } finally {
                    this.f16045a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
