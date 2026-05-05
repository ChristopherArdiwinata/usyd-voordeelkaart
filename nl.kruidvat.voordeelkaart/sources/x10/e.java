package x10;

import java.io.IOException;

/* JADX INFO: compiled from: CmapTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d[] f85109g;

    e(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        c0Var.d0();
        int iD0 = c0Var.d0();
        this.f85109g = new d[iD0];
        for (int i11 = 0; i11 < iD0; i11++) {
            d dVar = new d();
            dVar.g(c0Var);
            this.f85109g[i11] = dVar;
        }
        int iI0 = g0Var.i0();
        for (int i12 = 0; i12 < iD0; i12++) {
            this.f85109g[i12].h(this, iI0, c0Var);
        }
        this.f85114e = true;
    }

    public d[] j() {
        return this.f85109g;
    }

    public d k(int i11, int i12) {
        for (d dVar : this.f85109g) {
            if (dVar.f() == i11 && dVar.e() == i12) {
                return dVar;
            }
        }
        return null;
    }
}
