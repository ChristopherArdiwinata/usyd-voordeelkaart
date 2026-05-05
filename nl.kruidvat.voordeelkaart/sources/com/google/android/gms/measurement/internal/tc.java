package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class tc extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ uc f16690e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    tc(uc ucVar, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(ucVar);
        this.f16690e = ucVar;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        uc ucVar = this.f16690e;
        ucVar.n();
        ucVar.f16952a.a().w().a("Starting upload from DelayedRunnable");
        ucVar.f16779b.r();
    }
}
