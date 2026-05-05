package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p6 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s6 f16497b;

    public p6(s6 s6Var, String str) {
        Objects.requireNonNull(s6Var);
        this.f16497b = s6Var;
        kq.q.l(str);
        this.f16496a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        this.f16497b.f16952a.a().o().b(this.f16496a, th2);
    }
}
