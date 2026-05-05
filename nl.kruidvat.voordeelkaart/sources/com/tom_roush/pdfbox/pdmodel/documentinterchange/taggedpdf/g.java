package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

import g20.k;
import g20.o;

/* JADX INFO: compiled from: PDStandardAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final float f21730c = -1.0f;

    public g() {
    }

    protected void A(String str, float[] fArr) {
        g20.a aVar = new g20.a();
        for (float f11 : fArr) {
            aVar.A0(new g20.f(f11));
        }
        g20.b bVarW1 = d0().W1(str);
        d0().z2(str, aVar);
        j(bVarW1, d0().W1(str));
    }

    protected void B(String str, String[] strArr) {
        g20.b bVarW1 = d0().W1(str);
        g20.a aVar = new g20.a();
        for (String str2 : strArr) {
            aVar.A0(new o(str2));
        }
        d0().z2(str, aVar);
        j(bVarW1, d0().W1(str));
    }

    protected void C(String str, s20.f fVar) {
        g20.b bVarW1 = d0().W1(str);
        d0().A2(str, fVar);
        j(bVarW1, fVar == null ? null : fVar.d0());
    }

    protected void D(String str, c cVar) {
        g20.b bVarW1 = d0().W1(str);
        d0().A2(str, cVar);
        j(bVarW1, cVar == null ? null : cVar.d0());
    }

    protected void E(String str, int i11) {
        g20.b bVarW1 = d0().W1(str);
        d0().w2(str, i11);
        j(bVarW1, d0().W1(str));
    }

    protected void F(String str, String str2) {
        g20.b bVarW1 = d0().W1(str);
        d0().D2(str, str2);
        j(bVarW1, d0().W1(str));
    }

    protected void G(String str, float f11) {
        g20.b bVarW1 = d0().W1(str);
        d0().u2(str, f11);
        j(bVarW1, d0().W1(str));
    }

    protected void H(String str, int i11) {
        g20.b bVarW1 = d0().W1(str);
        d0().w2(str, i11);
        j(bVarW1, d0().W1(str));
    }

    protected void I(String str, String str2) {
        g20.b bVarW1 = d0().W1(str);
        d0().F2(str, str2);
        j(bVarW1, d0().W1(str));
    }

    protected String[] m(String str) {
        g20.b bVarW1 = d0().W1(str);
        if (!(bVarW1 instanceof g20.a)) {
            return null;
        }
        g20.a aVar = (g20.a) bVarW1;
        String[] strArr = new String[aVar.size()];
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            strArr[i11] = ((g20.i) aVar.R1(i11)).A0();
        }
        return strArr;
    }

    protected s20.f n(String str) {
        g20.a aVar = (g20.a) d0().W1(str);
        if (aVar != null) {
            return new s20.f(aVar);
        }
        return null;
    }

    protected Object o(String str) {
        g20.a aVar = (g20.a) d0().W1(str);
        if (aVar == null) {
            return null;
        }
        if (aVar.size() == 3) {
            return new s20.f(aVar);
        }
        if (aVar.size() == 4) {
            return new c(aVar);
        }
        return null;
    }

    protected int p(String str, int i11) {
        return d0().e2(str, i11);
    }

    protected String q(String str) {
        return d0().k2(str);
    }

    protected String r(String str, String str2) {
        return d0().l2(str, str2);
    }

    protected Object s(String str, String str2) {
        g20.b bVarW1 = d0().W1(str);
        if (!(bVarW1 instanceof g20.a)) {
            return bVarW1 instanceof g20.i ? ((g20.i) bVarW1).A0() : str2;
        }
        g20.a aVar = (g20.a) bVarW1;
        String[] strArr = new String[aVar.size()];
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            g20.b bVarR1 = aVar.R1(i11);
            if (bVarR1 instanceof g20.i) {
                strArr[i11] = ((g20.i) bVarR1).A0();
            }
        }
        return strArr;
    }

    protected float t(String str) {
        return d0().Z1(str);
    }

    protected float u(String str, float f11) {
        return d0().a2(str, f11);
    }

    protected Object v(String str, float f11) {
        g20.b bVarW1 = d0().W1(str);
        if (!(bVarW1 instanceof g20.a)) {
            if (bVarW1 instanceof k) {
                return Float.valueOf(((k) bVarW1).r0());
            }
            if (f11 == f21730c) {
                return null;
            }
            return Float.valueOf(f11);
        }
        g20.a aVar = (g20.a) bVarW1;
        float[] fArr = new float[aVar.size()];
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            g20.b bVarR1 = aVar.R1(i11);
            if (bVarR1 instanceof k) {
                fArr[i11] = ((k) bVarR1).r0();
            }
        }
        return fArr;
    }

    protected Object w(String str, String str2) {
        g20.b bVarW1 = d0().W1(str);
        return bVarW1 instanceof k ? Float.valueOf(((k) bVarW1).r0()) : bVarW1 instanceof g20.i ? ((g20.i) bVarW1).A0() : str2;
    }

    protected String x(String str) {
        return d0().n2(str);
    }

    public boolean y(String str) {
        return d0().W1(str) != null;
    }

    protected void z(String str, String[] strArr) {
        g20.b bVarW1 = d0().W1(str);
        g20.a aVar = new g20.a();
        for (String str2 : strArr) {
            aVar.A0(g20.i.D0(str2));
        }
        d0().z2(str, aVar);
        j(bVarW1, d0().W1(str));
    }

    public g(g20.d dVar) {
        super(dVar);
    }
}
