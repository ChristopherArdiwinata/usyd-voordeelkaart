package w20;

import android.graphics.Paint;
import g20.i;
import g20.k;
import java.io.IOException;

/* JADX INFO: compiled from: PDExtendedGraphicsState.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f82450a;

    public a() {
        g20.d dVar = new g20.d();
        this.f82450a = dVar;
        dVar.x2(i.Oa, i.X4);
    }

    private float b(Float f11, float f12) {
        return f11 != null ? f11.floatValue() : f12;
    }

    private Float h(i iVar) {
        g20.b bVarU1 = this.f82450a.U1(iVar);
        if (bVarU1 instanceof k) {
            return Float.valueOf(((k) bVarU1).r0());
        }
        return null;
    }

    public void a(b bVar) throws IOException {
        for (i iVar : this.f82450a.p2()) {
            if (iVar.equals(i.W6)) {
                bVar.p(b(m(), 1.0f));
            } else if (iVar.equals(i.H6)) {
                bVar.m(j());
            } else if (iVar.equals(i.Q6)) {
                bVar.o(l());
            } else if (iVar.equals(i.f31074r7)) {
                bVar.q(b(n(), 10.0f));
            } else if (iVar.equals(i.G3)) {
                bVar.n(k());
            } else if (iVar.equals(i.f31010l9)) {
                bVar.v(r());
            } else if (iVar.equals(i.Z7)) {
                bVar.u(b(q(), 0.0f));
            } else if (iVar.equals(i.V7)) {
                bVar.t(v());
            } else if (iVar.equals(i.W7)) {
                bVar.s(p());
            } else if (iVar.equals(i.f31072r5)) {
                q20.a aVarI = i();
                if (aVarI != null) {
                    bVar.c().m(aVarI.a());
                    bVar.c().n(aVarI.b());
                }
            } else if (iVar.equals(i.f31017m5)) {
                bVar.l(b(g(), 1.0f));
            } else if (iVar.equals(i.I9)) {
                bVar.w(b(s(), 0.0f));
            } else if (iVar.equals(i.f31107u9)) {
                bVar.y(d());
            } else if (iVar.equals(i.D2)) {
                bVar.i(b(u(), 1.0f));
            } else if (iVar.equals(i.E2)) {
                bVar.r(b(o(), 1.0f));
            } else if (iVar.equals(i.f31142y)) {
                bVar.j(c());
            } else if (iVar.equals(i.f31152ya)) {
                bVar.c().p(w());
            } else if (iVar.equals(i.J9)) {
                c cVarT = t();
                if (cVarT != null) {
                    cVarT.c(bVar.b().clone());
                }
                bVar.x(cVarT);
            } else if (iVar.equals(i.f31090t2)) {
                bVar.k(e());
            } else if (iVar.equals(i.Ba)) {
                if (!this.f82450a.A0(i.Ca)) {
                    bVar.z(x());
                }
            } else if (iVar.equals(i.Ca)) {
                bVar.z(y());
            }
        }
    }

    public boolean c() {
        return this.f82450a.W0(i.f31142y, false);
    }

    public boolean d() {
        return this.f82450a.W0(i.f31107u9, false);
    }

    public r20.a e() {
        return r20.a.c(this.f82450a.U1(i.f31090t2));
    }

    @Override // l20.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f82450a;
    }

    public Float g() {
        return h(i.f31017m5);
    }

    public q20.a i() {
        g20.b bVarU1 = this.f82450a.U1(i.f31072r5);
        if (bVarU1 instanceof g20.a) {
            return new q20.a((g20.a) bVarU1);
        }
        return null;
    }

    public Paint.Cap j() {
        int iB2 = this.f82450a.b2(i.H6);
        if (iB2 == 0) {
            return Paint.Cap.BUTT;
        }
        if (iB2 == 1) {
            return Paint.Cap.ROUND;
        }
        if (iB2 != 2) {
            return null;
        }
        return Paint.Cap.SQUARE;
    }

    public q20.b k() {
        g20.b bVarU1 = this.f82450a.U1(i.G3);
        if (!(bVarU1 instanceof g20.a)) {
            return null;
        }
        g20.a aVar = (g20.a) bVarU1;
        if (aVar.size() != 2) {
            return null;
        }
        g20.b bVarR1 = aVar.R1(0);
        g20.b bVarR12 = aVar.R1(1);
        if ((bVarR1 instanceof g20.a) && (bVarR12 instanceof k)) {
            return new q20.b((g20.a) bVarR1, ((k) bVarR12).D0());
        }
        return null;
    }

    public Paint.Join l() {
        int iB2 = this.f82450a.b2(i.Q6);
        if (iB2 == 0) {
            return Paint.Join.MITER;
        }
        if (iB2 == 1) {
            return Paint.Join.ROUND;
        }
        if (iB2 != 2) {
            return null;
        }
        return Paint.Join.BEVEL;
    }

    public Float m() {
        return h(i.W6);
    }

    public Float n() {
        return h(i.f31074r7);
    }

    public Float o() {
        return h(i.E2);
    }

    public boolean p() {
        return this.f82450a.W0(i.W7, v());
    }

    public Float q() {
        return h(i.Z7);
    }

    public e r() {
        String strK2 = this.f82450a.k2("RI");
        if (strK2 != null) {
            return e.a(strK2);
        }
        return null;
    }

    public Float s() {
        return h(i.I9);
    }

    public c t() {
        g20.d dVar = this.f82450a;
        i iVar = i.J9;
        if (dVar.A0(iVar)) {
            return c.a(this.f82450a.U1(iVar));
        }
        return null;
    }

    public Float u() {
        return h(i.D2);
    }

    public boolean v() {
        return this.f82450a.W0(i.V7, false);
    }

    public boolean w() {
        return this.f82450a.W0(i.f31152ya, true);
    }

    public g20.b x() {
        g20.b bVarU1 = this.f82450a.U1(i.Ba);
        if (!(bVarU1 instanceof g20.a) || ((g20.a) bVarU1).size() == 4) {
            return bVarU1;
        }
        return null;
    }

    public g20.b y() {
        g20.b bVarU1 = this.f82450a.U1(i.Ca);
        if (!(bVarU1 instanceof g20.a) || ((g20.a) bVarU1).size() == 4) {
            return bVarU1;
        }
        return null;
    }

    public a(g20.d dVar) {
        this.f82450a = dVar;
    }
}
