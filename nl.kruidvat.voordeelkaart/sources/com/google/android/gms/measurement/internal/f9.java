package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Boolean f16178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16179b;

    f9(w9 w9Var, Boolean bool) {
        this.f16178a = bool;
        Objects.requireNonNull(w9Var);
        this.f16179b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16179b.W(this.f16178a, true);
    }
}
