package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x6 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y7 f16872b;

    x6(y7 y7Var, String str) {
        this.f16871a = str;
        Objects.requireNonNull(y7Var);
        this.f16872b = y7Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        y7 y7Var = this.f16872b;
        y7Var.y3().E();
        return y7Var.y3().F0().C0(this.f16871a);
    }
}
