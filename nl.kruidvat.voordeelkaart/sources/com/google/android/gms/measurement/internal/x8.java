package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ w9 f16878d;

    x8(w9 w9Var, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f16875a = atomicReference;
        this.f16876b = str2;
        this.f16877c = str3;
        Objects.requireNonNull(w9Var);
        this.f16878d = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16878d.f16952a.J().e0(this.f16875a, null, this.f16876b, this.f16877c);
    }
}
