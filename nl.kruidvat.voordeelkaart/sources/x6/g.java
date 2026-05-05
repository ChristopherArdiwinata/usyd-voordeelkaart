package x6;

import x6.f;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f86070m;

    g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f86062e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f86062e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // x6.f
    public void d(int i11) {
        if (this.f86067j) {
            return;
        }
        this.f86067j = true;
        this.f86064g = i11;
        for (d dVar : this.f86068k) {
            dVar.a(dVar);
        }
    }
}
