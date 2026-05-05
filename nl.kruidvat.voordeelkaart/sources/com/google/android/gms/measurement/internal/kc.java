package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f16343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f16344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f16345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ mc f16346d;

    public kc(mc mcVar) {
        Objects.requireNonNull(mcVar);
        this.f16346d = mcVar;
        this.f16345c = new ic(this, mcVar.f16952a);
        long jC = mcVar.f16952a.e().c();
        this.f16343a = jC;
        this.f16344b = jC;
    }

    final void a(long j11) {
        this.f16346d.h();
        this.f16345c.d();
        this.f16343a = j11;
        this.f16344b = j11;
    }

    final void b(long j11) {
        this.f16345c.d();
    }

    final void c() {
        this.f16345c.d();
        long jC = this.f16346d.f16952a.e().c();
        this.f16343a = jC;
        this.f16344b = jC;
    }

    public final boolean d(boolean z11, boolean z12, long j11) {
        mc mcVar = this.f16346d;
        mcVar.h();
        mcVar.j();
        if (mcVar.f16952a.g()) {
            w6 w6Var = mcVar.f16952a;
            w6Var.x().f16075q.b(w6Var.e().a());
        }
        long j12 = j11 - this.f16343a;
        if (!z11 && j12 < 1000) {
            mcVar.f16952a.a().w().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j12));
            return false;
        }
        if (!z12) {
            j12 = j11 - this.f16344b;
            this.f16344b = j11;
        }
        w6 w6Var2 = mcVar.f16952a;
        w6Var2.a().w().b("Recording user engagement, ms", Long.valueOf(j12));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j12);
        boolean z13 = !w6Var2.w().N();
        w6 w6Var3 = mcVar.f16952a;
        yd.k0(w6Var3.I().q(z13), bundle, true);
        if (!z12) {
            w6Var3.B().t("auto", "_e", bundle);
        }
        this.f16343a = j11;
        x xVar = this.f16345c;
        xVar.d();
        xVar.b(((Long) c5.f16022r0.b(null)).longValue());
        return true;
    }
}
