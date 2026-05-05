package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class r8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f16593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f16594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ w9 f16595e;

    r8(w9 w9Var, String str, String str2, Object obj, long j11) {
        this.f16591a = str;
        this.f16592b = str2;
        this.f16593c = obj;
        this.f16594d = j11;
        Objects.requireNonNull(w9Var);
        this.f16595e = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16595e.B(this.f16591a, this.f16592b, this.f16593c, this.f16594d);
    }
}
