package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p7 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f16499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y7 f16500c;

    p7(y7 y7Var, ae aeVar, Bundle bundle) {
        this.f16498a = aeVar;
        this.f16499b = bundle;
        Objects.requireNonNull(y7Var);
        this.f16500c = y7Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        y7 y7Var = this.f16500c;
        y7Var.y3().E();
        return y7Var.y3().q0(this.f16498a, this.f16499b);
    }
}
