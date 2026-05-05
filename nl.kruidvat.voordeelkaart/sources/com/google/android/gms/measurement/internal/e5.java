package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class e5 extends d4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16119b;

    e5(w6 w6Var) {
        super(w6Var);
        this.f16952a.k();
    }

    final boolean i() {
        return this.f16119b;
    }

    protected final void j() {
        if (!i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void k() {
        if (this.f16119b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (m()) {
            return;
        }
        this.f16952a.l();
        this.f16119b = true;
    }

    public final void l() {
        if (this.f16119b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        n();
        this.f16952a.l();
        this.f16119b = true;
    }

    protected abstract boolean m();

    protected void n() {
    }
}
