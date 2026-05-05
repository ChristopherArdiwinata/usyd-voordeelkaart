package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u2 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f15692a;

    u2(v2 v2Var, Runnable runnable) {
        this.f15692a = runnable;
        Objects.requireNonNull(v2Var);
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final void f() {
        this.f15692a.run();
    }
}
