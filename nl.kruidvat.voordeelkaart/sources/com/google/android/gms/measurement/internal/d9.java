package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16093b;

    d9(w9 w9Var, AtomicReference atomicReference) {
        this.f16092a = atomicReference;
        Objects.requireNonNull(w9Var);
        this.f16093b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f16092a;
        synchronized (atomicReference) {
            try {
                try {
                    w9 w9Var = this.f16093b;
                    atomicReference.set(Integer.valueOf(w9Var.f16952a.w().E(w9Var.f16952a.L().q(), c5.f15988e0)));
                } finally {
                    this.f16092a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
