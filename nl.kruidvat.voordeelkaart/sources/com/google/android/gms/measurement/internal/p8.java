package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p8 extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ w9 f16501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    p8(w9 w9Var, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(w9Var);
        this.f16501e = w9Var;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        this.f16501e.r();
    }
}
