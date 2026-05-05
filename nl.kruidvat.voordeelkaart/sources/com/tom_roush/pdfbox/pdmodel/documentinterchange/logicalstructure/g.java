package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: PDStructureElement.java */
/* JADX INFO: loaded from: classes5.dex */
public class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21646b = "StructElem";

    public g(String str, h hVar) {
        super(f21646b);
        f0(str);
        c0(hVar);
    }

    private Map<String, Object> G() {
        i iVarI = I();
        if (iVarI != null) {
            return iVarI.v();
        }
        return null;
    }

    private i I() {
        h hVarE = E();
        while (hVarE instanceof g) {
            hVarE = ((g) hVarE).E();
        }
        if (hVarE instanceof i) {
            return (i) hVarE;
        }
        return null;
    }

    public String A() {
        return d0().m2(g20.i.Y5);
    }

    public String B() {
        return d0().m2(g20.i.F4);
    }

    public String C() {
        return d0().m2(g20.i.D6);
    }

    public k20.d D() {
        g20.b bVarU1 = d0().U1(g20.i.E8);
        if (bVarU1 instanceof g20.d) {
            return new k20.d((g20.d) bVarU1);
        }
        return null;
    }

    public h E() {
        g20.b bVarU1 = d0().U1(g20.i.f30998k8);
        if (bVarU1 instanceof g20.d) {
            return h.d((g20.d) bVarU1);
        }
        return null;
    }

    public int F() {
        return d0().c2(g20.i.V8, 0);
    }

    public String H() {
        String strJ = J();
        if (G().containsKey(strJ)) {
            Object obj = G().get(strJ);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return strJ;
    }

    public String J() {
        return d0().i2(g20.i.f31097t9);
    }

    public String K() {
        return d0().m2(g20.i.f31055pa);
    }

    public void L() {
        e0(F() + 1);
    }

    public void M(d dVar, Object obj) {
        l(dVar, obj);
    }

    public void N(e eVar, Object obj) {
        l(eVar, obj);
    }

    public void O(g20.h hVar, Object obj) {
        k(hVar, obj);
    }

    public void P(a aVar) {
        g20.i iVar = g20.i.f30936f;
        g20.b bVarU1 = d0().U1(iVar);
        if (bVarU1 instanceof g20.a) {
            g20.a aVar2 = (g20.a) bVarU1;
            aVar2.U1(aVar.d0());
            if (aVar2.size() == 2 && aVar2.getInt(1) == 0) {
                d0().x2(iVar, aVar2.R1(0));
            }
        } else {
            if (bVarU1 instanceof g20.l) {
                bVarU1 = ((g20.l) bVarU1).W0();
            }
            if (aVar.d0().equals(bVarU1)) {
                d0().x2(iVar, null);
            }
        }
        aVar.l(null);
    }

    public void Q(String str) {
        if (str == null) {
            return;
        }
        g20.i iVar = g20.i.A2;
        g20.b bVarU1 = d0().U1(iVar);
        g20.i iVarD0 = g20.i.D0(str);
        if (!(bVarU1 instanceof g20.a)) {
            if (bVarU1 instanceof g20.l) {
                bVarU1 = ((g20.l) bVarU1).W0();
            }
            if (iVarD0.equals(bVarU1)) {
                d0().x2(iVar, null);
                return;
            }
            return;
        }
        g20.a aVar = (g20.a) bVarU1;
        aVar.U1(iVarD0);
        if (aVar.size() == 2 && aVar.getInt(1) == 0) {
            d0().x2(iVar, aVar.R1(0));
        }
    }

    public void R(d dVar) {
        o(dVar);
    }

    public void S(e eVar) {
        o(eVar);
    }

    public void T(g20.h hVar) {
        n(hVar);
    }

    public void U(String str) {
        d0().E2(g20.i.f30991k, str);
    }

    public void V(String str) {
        d0().E2(g20.i.C, str);
    }

    public void W(l<a> lVar) {
        g20.i iVar = g20.i.f30936f;
        if (lVar.g() == 1 && lVar.d(0) == 0) {
            a aVarB = lVar.b(0);
            aVarB.l(this);
            d0().y2(iVar, aVarB);
            return;
        }
        g20.a aVar = new g20.a();
        for (int i11 = 0; i11 < lVar.g(); i11++) {
            a aVarB2 = lVar.b(i11);
            aVarB2.l(this);
            int iD = lVar.d(i11);
            if (iD < 0) {
                throw new IllegalArgumentException("The revision number shall be > -1");
            }
            aVar.D0(aVarB2);
            aVar.A0(g20.h.X0(iD));
        }
        d0().x2(iVar, aVar);
    }

    public void X(l<String> lVar) {
        if (lVar == null) {
            return;
        }
        g20.i iVar = g20.i.A2;
        if (lVar.g() == 1 && lVar.d(0) == 0) {
            d0().C2(iVar, lVar.b(0));
            return;
        }
        g20.a aVar = new g20.a();
        for (int i11 = 0; i11 < lVar.g(); i11++) {
            String strB = lVar.b(i11);
            int iD = lVar.d(i11);
            if (iD < 0) {
                throw new IllegalArgumentException("The revision number shall be > -1");
            }
            aVar.A0(g20.i.D0(strB));
            aVar.A0(g20.h.X0(iD));
        }
        d0().x2(iVar, aVar);
    }

    public void Y(String str) {
        d0().E2(g20.i.Y5, str);
    }

    public void Z(String str) {
        d0().E2(g20.i.F4, str);
    }

    public void a0(String str) {
        d0().E2(g20.i.D6, str);
    }

    public void b0(k20.d dVar) {
        d0().y2(g20.i.E8, dVar);
    }

    public final void c0(h hVar) {
        d0().y2(g20.i.f30998k8, hVar);
    }

    public void e0(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("The revision number shall be > -1");
        }
        d0().v2(g20.i.V8, i11);
    }

    public final void f0(String str) {
        d0().C2(g20.i.f31097t9, str);
    }

    public void g0(String str) {
        d0().E2(g20.i.f31055pa, str);
    }

    public void q(a aVar) {
        g20.a aVar2;
        g20.i iVar = g20.i.f30936f;
        aVar.l(this);
        g20.b bVarU1 = d0().U1(iVar);
        if (bVarU1 instanceof g20.a) {
            aVar2 = (g20.a) bVarU1;
        } else {
            g20.a aVar3 = new g20.a();
            if (bVarU1 != null) {
                aVar3.A0(bVarU1);
                aVar3.A0(g20.h.X0(0L));
            }
            aVar2 = aVar3;
        }
        d0().x2(iVar, aVar2);
        aVar2.D0(aVar);
        aVar2.A0(g20.h.X0(F()));
    }

    public void r(String str) {
        g20.a aVar;
        if (str == null) {
            return;
        }
        g20.i iVar = g20.i.A2;
        g20.b bVarU1 = d0().U1(iVar);
        if (bVarU1 instanceof g20.a) {
            aVar = (g20.a) bVarU1;
        } else {
            g20.a aVar2 = new g20.a();
            if (bVarU1 != null) {
                aVar2.A0(bVarU1);
                aVar2.A0(g20.h.X0(0L));
            }
            aVar = aVar2;
        }
        d0().x2(iVar, aVar);
        aVar.A0(g20.i.D0(str));
        aVar.A0(g20.h.X0(F()));
    }

    public void s(d dVar) {
        c(dVar);
    }

    public void t(e eVar) {
        c(eVar);
    }

    public void u(com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent.a aVar) {
        if (aVar == null) {
            return;
        }
        b(g20.h.X0(aVar.j()));
    }

    public void v(a aVar) {
        g20.i iVar = g20.i.f30936f;
        g20.b bVarU1 = d0().U1(iVar);
        if (!(bVarU1 instanceof g20.a)) {
            g20.a aVar2 = new g20.a();
            aVar2.A0(bVarU1);
            aVar2.A0(g20.h.X0(F()));
            d0().x2(iVar, aVar2);
            return;
        }
        g20.a aVar3 = (g20.a) bVarU1;
        for (int i11 = 0; i11 < aVar3.size(); i11++) {
            if (aVar3.R1(i11).equals(aVar.d0())) {
                int i12 = i11 + 1;
                if (aVar3.X0(i12) instanceof g20.h) {
                    aVar3.W1(i12, g20.h.X0(F()));
                }
            }
        }
    }

    public String w() {
        return d0().m2(g20.i.f30991k);
    }

    public String x() {
        return d0().m2(g20.i.C);
    }

    public l<a> y() {
        l<a> lVar = new l<>();
        g20.b bVarU1 = d0().U1(g20.i.f30936f);
        if (bVarU1 instanceof g20.a) {
            Iterator<g20.b> it = ((g20.a) bVarU1).iterator();
            a aVarD = null;
            while (it.hasNext()) {
                g20.b next = it.next();
                if (next instanceof g20.l) {
                    next = ((g20.l) next).W0();
                }
                if (next instanceof g20.d) {
                    aVarD = a.d((g20.d) next);
                    aVarD.l(this);
                    lVar.a(aVarD, 0);
                } else if (next instanceof g20.h) {
                    lVar.f(aVarD, ((g20.k) next).D0());
                }
            }
        }
        if (bVarU1 instanceof g20.d) {
            a aVarD2 = a.d((g20.d) bVarU1);
            aVarD2.l(this);
            lVar.a(aVarD2, 0);
        }
        return lVar;
    }

    public l<String> z() {
        g20.i iVar = g20.i.A2;
        l<String> lVar = new l<>();
        g20.b bVarU1 = d0().U1(iVar);
        if (bVarU1 instanceof g20.i) {
            lVar.a(((g20.i) bVarU1).A0(), 0);
        }
        if (bVarU1 instanceof g20.a) {
            Iterator<g20.b> it = ((g20.a) bVarU1).iterator();
            String strA0 = null;
            while (it.hasNext()) {
                g20.b next = it.next();
                if (next instanceof g20.l) {
                    next = ((g20.l) next).W0();
                }
                if (next instanceof g20.i) {
                    strA0 = ((g20.i) next).A0();
                    lVar.a(strA0, 0);
                } else if (next instanceof g20.h) {
                    lVar.f(strA0, ((g20.h) next).D0());
                }
            }
        }
        return lVar;
    }

    public g(g20.d dVar) {
        super(dVar);
    }
}
