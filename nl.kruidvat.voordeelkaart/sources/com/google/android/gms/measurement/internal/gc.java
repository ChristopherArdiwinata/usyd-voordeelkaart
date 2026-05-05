package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class gc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f16222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f16223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ hc f16224c;

    gc(hc hcVar, long j11, long j12) {
        Objects.requireNonNull(hcVar);
        this.f16224c = hcVar;
        this.f16222a = j11;
        this.f16223b = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16224c.f16247b.f16952a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.fc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                gc gcVar = this.f16190a;
                mc mcVar = gcVar.f16224c.f16247b;
                mcVar.h();
                w6 w6Var = mcVar.f16952a;
                w6Var.a().v().a("Application going to the background");
                w6Var.x().f16078t.b(true);
                mcVar.o(true);
                if (!w6Var.w().N()) {
                    long j11 = gcVar.f16223b;
                    kc kcVar = mcVar.f16416f;
                    kcVar.d(false, false, j11);
                    kcVar.b(j11);
                }
                w6Var.a().u().b("Application backgrounded at: timestamp_millis", Long.valueOf(gcVar.f16222a));
                w6 w6Var2 = mcVar.f16952a;
                w9 w9VarB = w6Var2.B();
                w9VarB.h();
                w6 w6Var3 = w9VarB.f16952a;
                w9VarB.j();
                vb vbVarJ = w6Var3.J();
                vbVarJ.h();
                vbVarJ.j();
                if (!vbVarJ.y() || vbVarJ.f16952a.C().W() >= 242600) {
                    w6Var3.J().t();
                }
                if (w6Var.w().H(null, c5.O0)) {
                    long jD = w6Var.C().P(w6Var.d().getPackageName(), w6Var.w().R()) ? 1000L : w6Var.w().D(w6Var.d().getPackageName(), c5.E);
                    w6Var.a().w().b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jD));
                    w6Var2.N().o(jD);
                }
            }
        });
    }
}
