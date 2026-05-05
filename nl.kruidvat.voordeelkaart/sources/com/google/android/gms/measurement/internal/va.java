package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class va extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ vb f16770e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    va(vb vbVar, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(vbVar);
        this.f16770e = vbVar;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        vb vbVar = this.f16770e;
        vbVar.h();
        if (vbVar.W()) {
            vbVar.f16952a.a().w().a("Inactivity, disconnecting from the service");
            vbVar.A();
        }
    }
}
