package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Printer.java */
/* JADX INFO: loaded from: classes6.dex */
class w implements cj0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f58787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final aj0.g f58788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f.a f58789c;

    /* JADX INFO: compiled from: Printer.java */
    static class a extends b {
        a(t tVar, aj0.g gVar, f.a aVar) {
            super(tVar, gVar, aVar);
        }

        @Override // org.jsoup.nodes.w.b
        boolean m(t tVar) {
            return tVar != null;
        }

        @Override // org.jsoup.nodes.w.b
        boolean p(t tVar) {
            if (tVar == null || tVar == this.f58787a || this.f58790d || b.l(tVar)) {
                return false;
            }
            return ((tVar instanceof z) && tVar.X() == null && tVar.H() == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: Printer.java */
    static class b extends w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f58790d;

        b(t tVar, aj0.g gVar, f.a aVar) {
            super(tVar, gVar, aVar);
            this.f58790d = false;
            while (tVar != null) {
                if (q(org.jsoup.parser.s.f58949k, tVar)) {
                    this.f58790d = true;
                    return;
                }
                tVar = tVar.V();
            }
        }

        static boolean j(m mVar) {
            m mVarS0 = mVar.S0();
            for (int i11 = 0; i11 < 5 && mVarS0 != null; i11++) {
                if (mVarS0.g1() || !mVarS0.f58761d.j()) {
                    return true;
                }
                mVarS0 = mVarS0.G();
            }
            return false;
        }

        static boolean k(m mVar) {
            t tVarX = mVar.x();
            for (int i11 = 0; i11 < 5 && tVarX != null; i11++) {
                if (!(tVarX instanceof z)) {
                    return true;
                }
                tVarX = tVarX.H();
            }
            return false;
        }

        static boolean l(t tVar) {
            return (tVar instanceof z) && ((z) tVar).z0();
        }

        static t n(t tVar) {
            while (l(tVar)) {
                tVar = tVar.H();
            }
            return tVar;
        }

        static t o(t tVar) {
            t tVarX = tVar.X();
            while (l(tVarX)) {
                tVarX = tVarX.X();
            }
            return tVarX;
        }

        static boolean q(int i11, t tVar) {
            return (tVar instanceof m) && ((m) tVar).f58761d.c(i11);
        }

        @Override // org.jsoup.nodes.w
        void d(m mVar, int i11) {
            if (p(mVar)) {
                h(i11);
            }
            super.d(mVar, i11);
            if (q(org.jsoup.parser.s.f58949k, mVar)) {
                this.f58790d = true;
            }
        }

        @Override // org.jsoup.nodes.w
        void e(s sVar, int i11) {
            if (p(sVar)) {
                h(i11);
            }
            super.e(sVar, i11);
        }

        @Override // org.jsoup.nodes.w
        void f(m mVar, int i11) {
            if (p(n(mVar.x()))) {
                h(i11);
            }
            super.f(mVar, i11);
            if (this.f58790d && mVar.f58761d.c(org.jsoup.parser.s.f58949k)) {
                do {
                    mVar = mVar.T();
                    if (mVar == null) {
                        this.f58790d = false;
                        return;
                    }
                } while (!mVar.u1().n());
            }
        }

        @Override // org.jsoup.nodes.w
        void g(z zVar, int i11, int i12) {
            if (!this.f58790d) {
                i11 = r(zVar, i11 | 4);
                if (!zVar.z0() && m(zVar.f58779a) && p(zVar)) {
                    h(i12);
                }
            }
            super.g(zVar, i11, i12);
        }

        boolean m(t tVar) {
            if (tVar == null || !(tVar instanceof m)) {
                return false;
            }
            m mVar = (m) tVar;
            if (mVar.g1()) {
                return true;
            }
            return !mVar.f58761d.j() && ((mVar.f58779a instanceof f) || j(mVar));
        }

        boolean p(t tVar) {
            if (tVar != null && tVar != this.f58787a && !this.f58790d && !l(tVar)) {
                if (m(tVar)) {
                    return true;
                }
                t tVarO = o(tVar);
                if (m(tVarO)) {
                    return true;
                }
                m mVar = tVar.f58779a;
                if (m(mVar) && !mVar.u1().c(org.jsoup.parser.s.f58946h) && k(mVar)) {
                    return tVarO == null || (!(tVarO instanceof z) && (m(tVarO) || !(tVarO instanceof m)));
                }
            }
            return false;
        }

        int r(z zVar, int i11) {
            if (!m(zVar.f58779a)) {
                return i11;
            }
            t tVarX = zVar.X();
            t tVarH = zVar.H();
            if ((!(tVarX instanceof m) || m(tVarX)) && (tVarX == null || (!(tVarX instanceof z) && p(tVarX)))) {
                i11 |= 8;
            }
            if (tVarH == null || (!(tVarH instanceof z) && p(tVarH))) {
                return i11 | 16;
            }
            t tVarN = n(tVarH);
            return ((tVarN instanceof z) && aj0.t.o(tVarN.M().codePointAt(0))) ? i11 | 16 : i11;
        }
    }

    w(t tVar, aj0.g gVar, f.a aVar) {
        this.f58787a = tVar;
        this.f58788b = gVar;
        this.f58789c = aVar;
    }

    static w i(t tVar, aj0.g gVar) {
        f.a aVarA = v.a(tVar);
        return aVarA.k() ? new a(tVar, gVar, aVarA) : aVarA.l() ? new b(tVar, gVar, aVarA) : new w(tVar, gVar, aVarA);
    }

    @Override // cj0.h
    public void a(t tVar, int i11) {
        if (tVar instanceof m) {
            f((m) tVar, i11);
        }
    }

    @Override // cj0.h
    public void c(t tVar, int i11) {
        if (tVar.getClass() == z.class) {
            g((z) tVar, 0, i11);
        } else if (tVar instanceof m) {
            d((m) tVar, i11);
        } else {
            e((s) tVar, i11);
        }
    }

    void d(m mVar, int i11) {
        mVar.Q(this.f58788b, this.f58789c);
    }

    void e(s sVar, int i11) {
        sVar.Q(this.f58788b, this.f58789c);
    }

    void f(m mVar, int i11) {
        mVar.i1(this.f58788b, this.f58789c);
    }

    void g(z zVar, int i11, int i12) {
        o.l(this.f58788b, zVar.s0(), this.f58789c, i11 | 1);
    }

    void h(int i11) {
        this.f58788b.a('\n').b(aj0.t.u(i11 * this.f58789c.i(), this.f58789c.j()));
    }
}
