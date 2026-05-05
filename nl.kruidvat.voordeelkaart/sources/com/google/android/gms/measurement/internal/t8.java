package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class t8 extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ w9 f16682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t8(w9 w9Var, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(w9Var);
        this.f16682e = w9Var;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        w9 w9Var = this.f16682e;
        if (w9Var.f16952a.n()) {
            w9Var.c0().b(2000L);
        }
    }
}
