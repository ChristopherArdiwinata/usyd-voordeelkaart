package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private gc f16246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ mc f16247b;

    hc(mc mcVar) {
        Objects.requireNonNull(mcVar);
        this.f16247b = mcVar;
    }

    final void a() {
        mc mcVar = this.f16247b;
        mcVar.h();
        gc gcVar = this.f16246a;
        if (gcVar != null) {
            mcVar.t().removeCallbacks(gcVar);
        }
        w6 w6Var = mcVar.f16952a;
        w6Var.x().f16078t.b(false);
        mcVar.o(false);
        if (w6Var.w().H(null, c5.U0)) {
            w6 w6Var2 = mcVar.f16952a;
            if (w6Var2.B().v0()) {
                w6Var.a().w().a("Retrying trigger URI registration in foreground");
                w6Var2.B().x0();
            }
        }
    }

    final void b(long j11) {
        mc mcVar = this.f16247b;
        this.f16246a = new gc(this, mcVar.f16952a.e().a(), j11);
        mcVar.t().postDelayed(this.f16246a, 2000L);
    }
}
