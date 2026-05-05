package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class mc extends e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f16413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final lc f16415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final kc f16416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final hc f16417g;

    mc(w6 w6Var) {
        super(w6Var);
        this.f16414d = true;
        this.f16415e = new lc(this);
        this.f16416f = new kc(this);
        this.f16417g = new hc(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void q() {
        h();
        if (this.f16413c == null) {
            this.f16413c = new com.google.android.gms.internal.measurement.p1(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final boolean m() {
        return false;
    }

    final void o(boolean z11) {
        h();
        this.f16414d = z11;
    }

    final boolean p() {
        h();
        return this.f16414d;
    }

    final /* synthetic */ void r(long j11) {
        h();
        q();
        w6 w6Var = this.f16952a;
        w6Var.a().w().b("Activity resumed, time", Long.valueOf(j11));
        if (w6Var.w().H(null, c5.V0)) {
            if (w6Var.w().N() || this.f16414d) {
                this.f16416f.a(j11);
            }
        } else if (w6Var.w().N() || w6Var.x().f16078t.a()) {
            this.f16416f.a(j11);
        }
        this.f16417g.a();
        lc lcVar = this.f16415e;
        mc mcVar = lcVar.f16377a;
        mcVar.h();
        if (mcVar.f16952a.g()) {
            lcVar.b(mcVar.f16952a.e().a(), false);
        }
    }

    final /* synthetic */ void s(long j11) {
        h();
        q();
        w6 w6Var = this.f16952a;
        w6Var.a().w().b("Activity paused, time", Long.valueOf(j11));
        this.f16417g.b(j11);
        if (w6Var.w().N()) {
            this.f16416f.b(j11);
        }
    }

    final /* synthetic */ Handler t() {
        return this.f16413c;
    }
}
