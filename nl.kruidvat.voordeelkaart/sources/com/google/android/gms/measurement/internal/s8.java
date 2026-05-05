package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16645b;

    s8(w9 w9Var, AtomicReference atomicReference) {
        this.f16644a = atomicReference;
        Objects.requireNonNull(w9Var);
        this.f16645b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f16644a;
        synchronized (atomicReference) {
            try {
                try {
                    w9 w9Var = this.f16645b;
                    atomicReference.set(Boolean.valueOf(w9Var.f16952a.w().H(w9Var.f16952a.L().q(), c5.f15979b0)));
                } finally {
                    this.f16644a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
