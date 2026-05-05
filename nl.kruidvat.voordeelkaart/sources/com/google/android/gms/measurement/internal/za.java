package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class za extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ vb f16961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    za(vb vbVar, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(vbVar);
        this.f16961e = vbVar;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        this.f16961e.f16952a.a().r().a("Tasks have been queued for a long time");
    }
}
