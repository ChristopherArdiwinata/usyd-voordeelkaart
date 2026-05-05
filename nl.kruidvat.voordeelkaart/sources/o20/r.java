package o20;

/* JADX INFO: compiled from: PDFontDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f55633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f55634b = Float.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f55635c = Float.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55636d = -1;

    r() {
        g20.d dVar = new g20.d();
        this.f55633a = dVar;
        dVar.x2(g20.i.Oa, g20.i.f31093t5);
    }

    private boolean p(int i11) {
        return (i11 & e()) != 0;
    }

    private void y(int i11, boolean z11) {
        int iE = e();
        z(z11 ? i11 | iE : (~i11) & iE);
    }

    public void A(l20.g gVar) {
        this.f55633a.x2(g20.i.f31083s5, gVar != null ? gVar.b() : null);
    }

    public void B(String str) {
        this.f55633a.x2(g20.i.f31103u5, str != null ? new g20.o(str) : null);
    }

    public void C(String str) {
        this.f55633a.x2(g20.i.f31157z5, str != null ? g20.i.D0(str) : null);
    }

    public void D(float f11) {
        this.f55633a.t2(g20.i.f31051p6, f11);
    }

    public void E(boolean z11) {
        y(32, z11);
    }

    public void F(float f11) {
        this.f55633a.t2(g20.i.W9, f11);
    }

    public void G(boolean z11) {
        y(4, z11);
    }

    public void H(float f11) {
        this.f55633a.t2(g20.i.f31129wb, f11);
        this.f55634b = f11;
    }

    public float a() {
        return this.f55633a.Y1(g20.i.f31131x1, 0.0f);
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f55633a;
    }

    public float c() {
        if (this.f55635c == Float.NEGATIVE_INFINITY) {
            this.f55635c = Math.abs(this.f55633a.Y1(g20.i.I2, 0.0f));
        }
        return this.f55635c;
    }

    public float d() {
        return this.f55633a.Y1(g20.i.V3, 0.0f);
    }

    public int e() {
        if (this.f55636d == -1) {
            this.f55636d = this.f55633a.c2(g20.i.f31028n5, 0);
        }
        return this.f55636d;
    }

    public l20.g f() {
        g20.a aVarB1 = this.f55633a.b1(g20.i.f31083s5);
        if (aVarB1 != null) {
            return new l20.g(aVarB1);
        }
        return null;
    }

    public String g() {
        g20.o oVar = (g20.o) this.f55633a.U1(g20.i.f31103u5);
        if (oVar != null) {
            return oVar.A0();
        }
        return null;
    }

    public l20.h h() {
        g20.b bVarU1 = this.f55633a.U1(g20.i.f31113v5);
        if (bVarU1 instanceof g20.n) {
            return new l20.h((g20.n) bVarU1);
        }
        return null;
    }

    public l20.h i() {
        g20.b bVarU1 = this.f55633a.U1(g20.i.f31123w5);
        if (bVarU1 instanceof g20.n) {
            return new l20.h((g20.n) bVarU1);
        }
        return null;
    }

    public l20.h j() {
        g20.b bVarU1 = this.f55633a.U1(g20.i.f31135x5);
        if (bVarU1 instanceof g20.n) {
            return new l20.h((g20.n) bVarU1);
        }
        return null;
    }

    public String k() {
        g20.b bVarU1 = this.f55633a.U1(g20.i.f31157z5);
        if (bVarU1 instanceof g20.i) {
            return ((g20.i) bVarU1).A0();
        }
        return null;
    }

    public float l() {
        return this.f55633a.Y1(g20.i.B5, 0.0f);
    }

    public float m() {
        return this.f55633a.Y1(g20.i.f31041o7, 0.0f);
    }

    public v n() {
        g20.d dVar = (g20.d) this.f55633a.U1(g20.i.f30923da);
        if (dVar == null) {
            return null;
        }
        byte[] bArrR0 = ((g20.o) dVar.U1(g20.i.f31075r8)).r0();
        if (bArrR0.length >= 12) {
            return new v(bArrR0);
        }
        return null;
    }

    public boolean o() {
        return p(1);
    }

    public boolean q() {
        return p(64);
    }

    public boolean r() {
        return p(2);
    }

    public boolean s() {
        return p(4);
    }

    public void t(float f11) {
        this.f55633a.t2(g20.i.f31131x1, f11);
    }

    public void u(float f11) {
        this.f55633a.t2(g20.i.f30893b2, f11);
    }

    public void v(float f11) {
        this.f55633a.t2(g20.i.I2, f11);
        this.f55635c = f11;
    }

    public void w(String str) {
        this.f55633a.x2(g20.i.S2, str != null ? new g20.o(str) : null);
    }

    public void x(float f11) {
        this.f55633a.t2(g20.i.V3, f11);
    }

    public void z(int i11) {
        this.f55633a.v2(g20.i.f31028n5, i11);
        this.f55636d = i11;
    }

    public r(g20.d dVar) {
        this.f55633a = dVar;
    }
}
