package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ic extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ kc f16291e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ic(kc kcVar, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(kcVar);
        this.f16291e = kcVar;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        kc kcVar = this.f16291e;
        mc mcVar = kcVar.f16346d;
        mcVar.h();
        w6 w6Var = mcVar.f16952a;
        kcVar.d(false, false, w6Var.e().c());
        mcVar.f16952a.M().k(w6Var.e().c());
    }
}
