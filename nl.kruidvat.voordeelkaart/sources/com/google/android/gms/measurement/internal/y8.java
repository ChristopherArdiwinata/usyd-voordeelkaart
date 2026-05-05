package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f16915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ w9 f16916e;

    y8(w9 w9Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z11) {
        this.f16912a = atomicReference;
        this.f16913b = str2;
        this.f16914c = str3;
        this.f16915d = z11;
        Objects.requireNonNull(w9Var);
        this.f16916e = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16916e.f16952a.J().g0(this.f16912a, null, this.f16913b, this.f16914c, this.f16915d);
    }
}
