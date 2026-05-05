package mw;

import qw.g;

/* JADX INFO: compiled from: FirebasePerfGaugeMetricValidator.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f50104b;

    b(g gVar) {
        this.f50104b = gVar;
    }

    @Override // mw.e
    public boolean c() {
        if (!this.f50104b.n0()) {
            return false;
        }
        if (this.f50104b.j0() > 0 || this.f50104b.i0() > 0) {
            return true;
        }
        return this.f50104b.m0() && this.f50104b.l0().e0();
    }
}
