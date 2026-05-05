package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class a8 extends z7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15886b;

    a8(w6 w6Var) {
        super(w6Var);
        this.f16952a.k();
    }

    protected abstract boolean i();

    final boolean k() {
        return this.f15886b;
    }

    protected final void l() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void m() {
        if (this.f15886b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (i()) {
            return;
        }
        this.f16952a.l();
        this.f15886b = true;
    }

    public final void n() {
        if (this.f15886b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        j();
        this.f16952a.l();
        this.f15886b = true;
    }

    protected void j() {
    }
}
