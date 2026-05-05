package o20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PDTrueTypeFont.java */
/* JADX INFO: loaded from: classes5.dex */
public class y extends x {
    private static final Map<String, Integer> B = new HashMap(250);
    private z10.a A;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private x10.d f55643n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private x10.d f55644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private x10.d f55645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f55646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final x10.g0 f55647r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f55648x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f55649y;

    static {
        for (Map.Entry<Integer, String> entry : p20.f.f60123f.c().entrySet()) {
            Map<String, Integer> map = B;
            if (!map.containsKey(entry.getValue())) {
                map.put(entry.getValue(), entry.getKey());
            }
        }
    }

    public y(g20.d dVar) throws IOException {
        boolean z11;
        l20.h hVarI;
        g20.g gVarA;
        x10.d0 d0Var;
        super(dVar);
        x10.g0 g0VarD = null;
        this.f55643n = null;
        this.f55644o = null;
        this.f55645p = null;
        this.f55646q = false;
        if (d() == null || (hVarI = super.d().i()) == null) {
            z11 = false;
        } else {
            try {
                d0Var = new x10.d0(true);
                gVarA = hVarI.a();
            } catch (IOException e11) {
                e = e11;
                gVarA = null;
            }
            try {
                g0VarD = d0Var.d(gVarA);
                z11 = false;
            } catch (IOException e12) {
                e = e12;
                Log.w("PdfBox-Android", "Could not read embedded TTF for font " + H(), e);
                i20.a.b(gVarA);
                z11 = true;
            }
        }
        this.f55648x = g0VarD != null;
        this.f55649y = z11;
        if (g0VarD == null) {
            k<x10.g0> kVarC = j.a().c(H(), d());
            x10.g0 g0Var = (x10.g0) kVarC.a();
            if (kVarC.b()) {
                Log.w("PdfBox-Android", "Using fallback font '" + g0Var + "' for '" + H() + "'");
            }
            g0VarD = g0Var;
        }
        this.f55647r = g0VarD;
        C();
    }

    private void F() throws IOException {
        if (this.f55646q) {
            return;
        }
        x10.e eVarZ = this.f55647r.z();
        if (eVarZ != null) {
            for (x10.d dVar : eVarZ.j()) {
                if (3 == dVar.f()) {
                    if (1 == dVar.e()) {
                        this.f55643n = dVar;
                    } else if (dVar.e() == 0) {
                        this.f55644o = dVar;
                    }
                } else if (1 == dVar.f() && dVar.e() == 0) {
                    this.f55645p = dVar;
                } else if (dVar.f() == 0 && dVar.e() == 0) {
                    this.f55643n = dVar;
                } else if (dVar.f() == 0 && 3 == dVar.e()) {
                    this.f55643n = dVar;
                }
            }
        }
        this.f55646q = true;
    }

    private z10.a G() throws IOException {
        l20.g gVarF;
        return (d() == null || (gVarF = d().f()) == null) ? this.f55647r.f() : new z10.a(gVarF.d(), gVarF.e(), gVarF.f(), gVarF.g());
    }

    @Override // o20.x
    protected p20.c D() throws IOException {
        if (!h() && k() != null) {
            return new p20.j(k());
        }
        if (z() != null && !z().booleanValue()) {
            return p20.h.f60127d;
        }
        String strC = f0.c(getName());
        if (o() && !strC.equals("Symbol") && !strC.equals("ZapfDingbats")) {
            return p20.h.f60127d;
        }
        x10.y yVarP0 = this.f55647r.p0();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 <= 256; i11++) {
            int iE = E(i11);
            if (iE > 0) {
                String strK = yVarP0 != null ? yVarP0.k(iE) : null;
                if (strK == null) {
                    strK = Integer.toString(iE);
                }
                map.put(Integer.valueOf(i11), strK);
            }
        }
        return new p20.a(map);
    }

    public int E(int i11) throws IOException {
        x10.d dVar;
        Integer num;
        String strE;
        F();
        int iB = 0;
        if (!B()) {
            String strE2 = this.f55639j.e(i11);
            if (".notdef".equals(strE2)) {
                return 0;
            }
            if (this.f55643n != null && (strE = p20.d.a().e(strE2)) != null) {
                iB = this.f55643n.b(strE.codePointAt(0));
            }
            if (iB == 0 && this.f55645p != null && (num = B.get(strE2)) != null) {
                iB = this.f55645p.b(num.intValue());
            }
            return iB == 0 ? this.f55647r.X0(strE2) : iB;
        }
        x10.d dVar2 = this.f55643n;
        if (dVar2 != null) {
            p20.c cVar = this.f55639j;
            if ((cVar instanceof p20.k) || (cVar instanceof p20.g)) {
                String strE3 = cVar.e(i11);
                if (".notdef".equals(strE3)) {
                    return 0;
                }
                String strE4 = p20.d.a().e(strE3);
                if (strE4 != null) {
                    iB = this.f55643n.b(strE4.codePointAt(0));
                }
            } else {
                iB = dVar2.b(i11);
            }
        }
        x10.d dVar3 = this.f55644o;
        if (dVar3 != null) {
            iB = dVar3.b(i11);
            if (i11 >= 0 && i11 <= 255) {
                if (iB == 0) {
                    iB = this.f55644o.b(61440 + i11);
                }
                if (iB == 0) {
                    iB = this.f55644o.b(61696 + i11);
                }
                if (iB == 0) {
                    iB = this.f55644o.b(61952 + i11);
                }
            }
        }
        return (iB != 0 || (dVar = this.f55645p) == null) ? iB : dVar.b(i11);
    }

    public final String H() {
        return this.f55625a.i2(g20.i.f30937f2);
    }

    public x10.g0 I() {
        return this.f55647r;
    }

    @Override // o20.t
    public z10.a f() throws IOException {
        if (this.A == null) {
            this.A = G();
        }
        return this.A;
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        float fU = this.f55647r.u(E(i11));
        float fT0 = this.f55647r.T0();
        return fT0 != 1000.0f ? fU * (1000.0f / fT0) : fU;
    }

    @Override // o20.t
    public String getName() {
        return H();
    }

    @Override // o20.t
    public boolean h() {
        return this.f55648x;
    }

    @Override // o20.q
    public int t(InputStream inputStream) throws IOException {
        return inputStream.read();
    }
}
