package p6;

import java.util.ArrayList;
import p6.d;
import p6.i;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f61017e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f61013a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f61014b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f61015c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f61016d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f61018f = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        float a(i iVar, boolean z11);

        i b(int i11);

        void c();

        void clear();

        float d(i iVar);

        boolean e(i iVar);

        void f(i iVar, float f11, boolean z11);

        float g(b bVar, boolean z11);

        int h();

        void i(i iVar, float f11);

        float j(int i11);

        void k(float f11);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f61073m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iH = this.f61017e.h();
        i iVar2 = null;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < iH; i11++) {
            float fJ = this.f61017e.j(i11);
            if (fJ < 0.0f) {
                i iVarB = this.f61017e.b(i11);
                if ((zArr == null || !zArr[iVarB.f61063c]) && iVarB != iVar && (((aVar = iVarB.f61070j) == i.a.SLACK || aVar == i.a.ERROR) && fJ < f11)) {
                    f11 = fJ;
                    iVar2 = iVarB;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z11) {
        if (iVar == null || !iVar.f61067g) {
            return;
        }
        this.f61014b += iVar.f61066f * this.f61017e.d(iVar);
        this.f61017e.a(iVar, z11);
        if (z11) {
            iVar.d(this);
        }
        if (d.f61025u && this.f61017e.h() == 0) {
            this.f61018f = true;
            dVar.f61031b = true;
        }
    }

    public void B(d dVar, b bVar, boolean z11) {
        this.f61014b += bVar.f61014b * this.f61017e.g(bVar, z11);
        if (z11) {
            bVar.f61013a.d(this);
        }
        if (d.f61025u && this.f61013a != null && this.f61017e.h() == 0) {
            this.f61018f = true;
            dVar.f61031b = true;
        }
    }

    public void C(d dVar, i iVar, boolean z11) {
        if (iVar == null || !iVar.f61074n) {
            return;
        }
        float fD = this.f61017e.d(iVar);
        this.f61014b += iVar.f61076p * fD;
        this.f61017e.a(iVar, z11);
        if (z11) {
            iVar.d(this);
        }
        this.f61017e.f(dVar.f61044o.f61022d[iVar.f61075o], fD, z11);
        if (d.f61025u && this.f61017e.h() == 0) {
            this.f61018f = true;
            dVar.f61031b = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f61037h.length == 0) {
            return;
        }
        boolean z11 = false;
        while (!z11) {
            int iH = this.f61017e.h();
            for (int i11 = 0; i11 < iH; i11++) {
                i iVarB = this.f61017e.b(i11);
                if (iVarB.f61064d != -1 || iVarB.f61067g || iVarB.f61074n) {
                    this.f61016d.add(iVarB);
                }
            }
            int size = this.f61016d.size();
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    i iVar = this.f61016d.get(i12);
                    if (iVar.f61067g) {
                        A(dVar, iVar, true);
                    } else if (iVar.f61074n) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.f61037h[iVar.f61064d], true);
                    }
                }
                this.f61016d.clear();
            } else {
                z11 = true;
            }
        }
        if (d.f61025u && this.f61013a != null && this.f61017e.h() == 0) {
            this.f61018f = true;
            dVar.f61031b = true;
        }
    }

    @Override // p6.d.a
    public void a(i iVar) {
        int i11 = iVar.f61065e;
        float f11 = 1.0f;
        if (i11 != 1) {
            if (i11 == 2) {
                f11 = 1000.0f;
            } else if (i11 == 3) {
                f11 = 1000000.0f;
            } else if (i11 == 4) {
                f11 = 1.0E9f;
            } else if (i11 == 5) {
                f11 = 1.0E12f;
            }
        }
        this.f61017e.i(iVar, f11);
    }

    @Override // p6.d.a
    public void b(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f61013a = null;
            this.f61017e.clear();
            for (int i11 = 0; i11 < bVar.f61017e.h(); i11++) {
                this.f61017e.f(bVar.f61017e.b(i11), bVar.f61017e.j(i11), true);
            }
        }
    }

    @Override // p6.d.a
    public i c(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // p6.d.a
    public void clear() {
        this.f61017e.clear();
        this.f61013a = null;
        this.f61014b = 0.0f;
    }

    public b d(d dVar, int i11) {
        this.f61017e.i(dVar.o(i11, "ep"), 1.0f);
        this.f61017e.i(dVar.o(i11, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i11) {
        this.f61017e.i(iVar, i11);
        return this;
    }

    boolean f(d dVar) {
        boolean z11;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z11 = true;
        } else {
            x(iVarG);
            z11 = false;
        }
        if (this.f61017e.h() == 0) {
            this.f61018f = true;
        }
        return z11;
    }

    i g(d dVar) {
        int iH = this.f61017e.h();
        i iVar = null;
        float f11 = 0.0f;
        float f12 = 0.0f;
        boolean z11 = false;
        boolean z12 = false;
        i iVar2 = null;
        for (int i11 = 0; i11 < iH; i11++) {
            float fJ = this.f61017e.j(i11);
            i iVarB = this.f61017e.b(i11);
            if (iVarB.f61070j == i.a.UNRESTRICTED) {
                if (iVar == null || f11 > fJ) {
                    boolean zU = u(iVarB, dVar);
                    z11 = zU;
                    f11 = fJ;
                    iVar = iVarB;
                } else if (!z11 && u(iVarB, dVar)) {
                    f11 = fJ;
                    iVar = iVarB;
                    z11 = true;
                }
            } else if (iVar == null && fJ < 0.0f) {
                if (iVar2 == null || f12 > fJ) {
                    boolean zU2 = u(iVarB, dVar);
                    z12 = zU2;
                    f12 = fJ;
                    iVar2 = iVarB;
                } else if (!z12 && u(iVarB, dVar)) {
                    f12 = fJ;
                    iVar2 = iVarB;
                    z12 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // p6.d.a
    public i getKey() {
        return this.f61013a;
    }

    b h(i iVar, i iVar2, int i11, float f11, i iVar3, i iVar4, int i12) {
        if (iVar2 == iVar3) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar4, 1.0f);
            this.f61017e.i(iVar2, -2.0f);
            return this;
        }
        if (f11 == 0.5f) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar2, -1.0f);
            this.f61017e.i(iVar3, -1.0f);
            this.f61017e.i(iVar4, 1.0f);
            if (i11 > 0 || i12 > 0) {
                this.f61014b = (-i11) + i12;
                return this;
            }
        } else {
            if (f11 <= 0.0f) {
                this.f61017e.i(iVar, -1.0f);
                this.f61017e.i(iVar2, 1.0f);
                this.f61014b = i11;
                return this;
            }
            if (f11 >= 1.0f) {
                this.f61017e.i(iVar4, -1.0f);
                this.f61017e.i(iVar3, 1.0f);
                this.f61014b = -i12;
                return this;
            }
            float f12 = 1.0f - f11;
            this.f61017e.i(iVar, f12 * 1.0f);
            this.f61017e.i(iVar2, f12 * (-1.0f));
            this.f61017e.i(iVar3, (-1.0f) * f11);
            this.f61017e.i(iVar4, 1.0f * f11);
            if (i11 > 0 || i12 > 0) {
                this.f61014b = ((-i11) * f12) + (i12 * f11);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i11) {
        this.f61013a = iVar;
        float f11 = i11;
        iVar.f61066f = f11;
        this.f61014b = f11;
        this.f61018f = true;
        return this;
    }

    @Override // p6.d.a
    public boolean isEmpty() {
        return this.f61013a == null && this.f61014b == 0.0f && this.f61017e.h() == 0;
    }

    b j(i iVar, i iVar2, float f11) {
        this.f61017e.i(iVar, -1.0f);
        this.f61017e.i(iVar2, f11);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f11) {
        this.f61017e.i(iVar, -1.0f);
        this.f61017e.i(iVar2, 1.0f);
        this.f61017e.i(iVar3, f11);
        this.f61017e.i(iVar4, -f11);
        return this;
    }

    public b l(float f11, float f12, float f13, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f61014b = 0.0f;
        if (f12 == 0.0f || f11 == f13) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar2, -1.0f);
            this.f61017e.i(iVar4, 1.0f);
            this.f61017e.i(iVar3, -1.0f);
            return this;
        }
        if (f11 == 0.0f) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar2, -1.0f);
            return this;
        }
        if (f13 == 0.0f) {
            this.f61017e.i(iVar3, 1.0f);
            this.f61017e.i(iVar4, -1.0f);
            return this;
        }
        float f14 = (f11 / f12) / (f13 / f12);
        this.f61017e.i(iVar, 1.0f);
        this.f61017e.i(iVar2, -1.0f);
        this.f61017e.i(iVar4, f14);
        this.f61017e.i(iVar3, -f14);
        return this;
    }

    public b m(i iVar, int i11) {
        if (i11 < 0) {
            this.f61014b = i11 * (-1);
            this.f61017e.i(iVar, 1.0f);
            return this;
        }
        this.f61014b = i11;
        this.f61017e.i(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i11) {
        boolean z11 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z11 = true;
            }
            this.f61014b = i11;
        }
        if (z11) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar2, -1.0f);
            return this;
        }
        this.f61017e.i(iVar, -1.0f);
        this.f61017e.i(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i11) {
        boolean z11 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z11 = true;
            }
            this.f61014b = i11;
        }
        if (z11) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar2, -1.0f);
            this.f61017e.i(iVar3, -1.0f);
            return this;
        }
        this.f61017e.i(iVar, -1.0f);
        this.f61017e.i(iVar2, 1.0f);
        this.f61017e.i(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i11) {
        boolean z11 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z11 = true;
            }
            this.f61014b = i11;
        }
        if (z11) {
            this.f61017e.i(iVar, 1.0f);
            this.f61017e.i(iVar2, -1.0f);
            this.f61017e.i(iVar3, 1.0f);
            return this;
        }
        this.f61017e.i(iVar, -1.0f);
        this.f61017e.i(iVar2, 1.0f);
        this.f61017e.i(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f11) {
        this.f61017e.i(iVar3, 0.5f);
        this.f61017e.i(iVar4, 0.5f);
        this.f61017e.i(iVar, -0.5f);
        this.f61017e.i(iVar2, -0.5f);
        this.f61014b = -f11;
        return this;
    }

    void r() {
        float f11 = this.f61014b;
        if (f11 < 0.0f) {
            this.f61014b = f11 * (-1.0f);
            this.f61017e.c();
        }
    }

    boolean s() {
        i iVar = this.f61013a;
        if (iVar != null) {
            return iVar.f61070j == i.a.UNRESTRICTED || this.f61014b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f61017e.e(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f61013a;
        if (iVar2 != null) {
            this.f61017e.i(iVar2, -1.0f);
            this.f61013a.f61064d = -1;
            this.f61013a = null;
        }
        float fA = this.f61017e.a(iVar, true) * (-1.0f);
        this.f61013a = iVar;
        if (fA == 1.0f) {
            return;
        }
        this.f61014b /= fA;
        this.f61017e.k(fA);
    }

    public void y() {
        this.f61013a = null;
        this.f61017e.clear();
        this.f61014b = 0.0f;
        this.f61018f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String z() {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p6.b.z():java.lang.String");
    }

    public b(c cVar) {
        this.f61017e = new p6.a(this, cVar);
    }
}
