package o20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PDType3Font.java */
/* JADX INFO: loaded from: classes5.dex */
public class e0 extends x {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k20.f f55576n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private g20.d f55577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a30.c f55578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private z10.a f55579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k20.h f55580r;

    public e0(g20.d dVar, k20.h hVar) throws IOException {
        super(dVar);
        this.f55580r = hVar;
        C();
    }

    private boolean E(g20.a aVar) {
        if (aVar == null || aVar.size() != 6) {
            return false;
        }
        Iterator<? extends g20.b> it = aVar.toList().iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof g20.k)) {
                return false;
            }
        }
        return true;
    }

    private z10.a F() {
        g20.d dVarH;
        l20.g gVarI = I();
        if (gVarI == null) {
            Log.w("PdfBox-Android", "FontBBox missing, returning empty rectangle");
            return new z10.a();
        }
        if (gVarI.d() == 0.0f && gVarI.e() == 0.0f && gVarI.f() == 0.0f && gVarI.g() == 0.0f && (dVarH = H()) != null) {
            Iterator<g20.i> it = dVarH.p2().iterator();
            while (it.hasNext()) {
                g20.n nVarT1 = dVarH.T1(it.next());
                if (nVarT1 != null) {
                    try {
                        l20.g gVarG = new d0(this, nVarT1).g();
                        if (gVarG != null) {
                            gVarI.i(Math.min(gVarI.d(), gVarG.d()));
                            gVarI.j(Math.min(gVarI.e(), gVarG.e()));
                            gVarI.k(Math.max(gVarI.f(), gVarG.f()));
                            gVarI.l(Math.max(gVarI.g(), gVarG.g()));
                        }
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return new z10.a(gVarI.d(), gVarI.e(), gVarI.f(), gVarI.g());
    }

    @Override // o20.x
    protected Boolean A() {
        return Boolean.FALSE;
    }

    @Override // o20.x
    protected final void C() throws IOException {
        g20.b bVarU1 = this.f55625a.U1(g20.i.N4);
        if (bVarU1 instanceof g20.i) {
            g20.i iVar = (g20.i) bVarU1;
            p20.c cVarD = p20.c.d(iVar);
            this.f55639j = cVarD;
            if (cVarD == null) {
                Log.w("PdfBox-Android", "Unknown encoding: " + iVar.A0());
            }
        } else if (bVarU1 instanceof g20.d) {
            this.f55639j = new p20.b((g20.d) bVarU1);
        }
        this.f55640k = p20.d.a();
    }

    @Override // o20.x
    protected p20.c D() throws IOException {
        throw new UnsupportedOperationException("not supported for Type 3 fonts");
    }

    public d0 G(int i11) {
        if (x() != null && H() != null) {
            g20.n nVarT1 = H().T1(g20.i.D0(x().e(i11)));
            if (nVarT1 != null) {
                return new d0(this, nVarT1);
            }
        }
        return null;
    }

    public g20.d H() {
        if (this.f55577o == null) {
            this.f55577o = this.f55625a.c1(g20.i.R2);
        }
        return this.f55577o;
    }

    public l20.g I() {
        g20.b bVarU1 = this.f55625a.U1(g20.i.f31083s5);
        if (bVarU1 instanceof g20.a) {
            return new l20.g((g20.a) bVarU1);
        }
        return null;
    }

    public k20.f J() {
        if (this.f55576n == null) {
            g20.b bVarU1 = this.f55625a.U1(g20.i.f30988j9);
            if (bVarU1 instanceof g20.d) {
                this.f55576n = new k20.f((g20.d) bVarU1, this.f55580r);
            }
        }
        return this.f55576n;
    }

    @Override // o20.q
    public a30.e c(int i11) throws IOException {
        return e().v(new a30.e(m(i11), 0.0f));
    }

    @Override // o20.q, o20.t
    public a30.c e() {
        if (this.f55578p == null) {
            g20.a aVarB1 = this.f55625a.b1(g20.i.f31147y5);
            this.f55578p = E(aVarB1) ? a30.c.e(aVarB1) : super.e();
        }
        return this.f55578p;
    }

    @Override // o20.t
    public z10.a f() {
        if (this.f55579q == null) {
            this.f55579q = F();
        }
        return this.f55579q;
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        d0 d0VarG = G(i11);
        if (d0VarG == null || d0VarG.f().d() == 0) {
            return 0.0f;
        }
        return d0VarG.h();
    }

    @Override // o20.t
    public String getName() {
        return this.f55625a.i2(g20.i.f31125w7);
    }

    @Override // o20.t
    public boolean h() {
        return true;
    }

    @Override // o20.q
    public float m(int i11) throws IOException {
        Float f11;
        int iC2 = this.f55625a.c2(g20.i.f30995k5, -1);
        int iC22 = this.f55625a.c2(g20.i.F6, -1);
        List<Float> listN = n();
        if (listN.isEmpty() || i11 < iC2 || i11 > iC22) {
            r rVarD = d();
            return rVarD != null ? rVarD.m() : g(i11);
        }
        int i12 = i11 - iC2;
        if (i12 < listN.size() && (f11 = listN.get(i12)) != null) {
            return f11.floatValue();
        }
        return 0.0f;
    }

    @Override // o20.x, o20.q
    public boolean o() {
        return false;
    }

    @Override // o20.q
    public int t(InputStream inputStream) throws IOException {
        return inputStream.read();
    }
}
