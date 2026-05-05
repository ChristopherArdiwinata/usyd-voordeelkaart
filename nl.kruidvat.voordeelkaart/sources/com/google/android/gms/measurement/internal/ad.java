package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class ad extends vc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15892c;

    ad(pd pdVar) {
        super(pdVar);
        this.f16779b.e0();
    }

    final boolean i() {
        return this.f15892c;
    }

    protected final void j() {
        if (!i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void k() {
        if (this.f15892c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f16779b.f0();
        this.f15892c = true;
    }

    protected abstract boolean l();
}
