package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w9 f16403a;

    m8(w9 w9Var) {
        Objects.requireNonNull(w9Var);
        this.f16403a = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16403a.f16836r.a();
    }
}
