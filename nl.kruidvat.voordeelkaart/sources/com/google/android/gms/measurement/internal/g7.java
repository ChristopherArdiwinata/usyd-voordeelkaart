package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g7 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ y7 f16211d;

    g7(y7 y7Var, String str, String str2, String str3) {
        this.f16208a = str;
        this.f16209b = str2;
        this.f16210c = str3;
        Objects.requireNonNull(y7Var);
        this.f16211d = y7Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        y7 y7Var = this.f16211d;
        y7Var.y3().E();
        return y7Var.y3().F0().H0(this.f16208a, this.f16209b, this.f16210c);
    }
}
