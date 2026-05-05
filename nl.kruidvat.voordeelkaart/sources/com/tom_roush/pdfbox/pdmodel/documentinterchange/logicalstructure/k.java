package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

/* JADX INFO: compiled from: PDUserProperty.java */
/* JADX INFO: loaded from: classes5.dex */
public class k extends l20.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f21650b;

    public k(j jVar) {
        this.f21650b = jVar;
    }

    private boolean e(Object obj, Object obj2) {
        return obj == null ? obj2 != null : !obj.equals(obj2);
    }

    private void g(Object obj, Object obj2) {
        if (e(obj, obj2)) {
            this.f21650b.q(this);
        }
    }

    public String b() {
        return d0().m2(g20.i.f30886a5);
    }

    public String c() {
        return d0().i2(g20.i.f31115v7);
    }

    public g20.b d() {
        return d0().U1(g20.i.f30902bb);
    }

    @Override // l20.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        j jVar = this.f21650b;
        if (jVar == null) {
            if (kVar.f21650b != null) {
                return false;
            }
        } else if (!jVar.equals(kVar.f21650b)) {
            return false;
        }
        return true;
    }

    public boolean f() {
        return d0().W0(g20.i.N5, false);
    }

    public void h(String str) {
        g(b(), str);
        d0().E2(g20.i.f30886a5, str);
    }

    @Override // l20.d
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        j jVar = this.f21650b;
        return iHashCode + (jVar == null ? 0 : jVar.hashCode());
    }

    public void i(boolean z11) {
        g(Boolean.valueOf(f()), Boolean.valueOf(z11));
        d0().r2(g20.i.N5, z11);
    }

    public void j(String str) {
        g(c(), str);
        d0().C2(g20.i.f31115v7, str);
    }

    public void k(g20.b bVar) {
        g(d(), bVar);
        d0().x2(g20.i.f30902bb, bVar);
    }

    public String toString() {
        return "Name=" + c() + ", Value=" + d() + ", FormattedValue=" + b() + ", Hidden=" + f();
    }

    public k(g20.d dVar, j jVar) {
        super(dVar);
        this.f21650b = jVar;
    }
}
