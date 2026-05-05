package o20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: PDType0Font.java */
/* JADX INFO: loaded from: classes5.dex */
public class z extends q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f55650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u10.b f55651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private u10.b f55652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f55653m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f55654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<Integer> f55655o;

    public z(g20.d dVar) throws IOException {
        super(dVar);
        this.f55655o = new HashSet();
        g20.b bVarU1 = this.f55625a.U1(g20.i.U3);
        if (!(bVarU1 instanceof g20.a)) {
            throw new IOException("Missing descendant font array");
        }
        g20.a aVar = (g20.a) bVarU1;
        if (aVar.size() == 0) {
            throw new IOException("Descendant font array is empty");
        }
        g20.b bVarR1 = aVar.R1(0);
        if (!(bVarR1 instanceof g20.d)) {
            throw new IOException("Missing descendant font dictionary");
        }
        g20.i iVar = g20.i.f31072r5;
        g20.d dVar2 = (g20.d) bVarR1;
        if (!iVar.equals(dVar2.R1(g20.i.Oa, iVar))) {
            throw new IOException("Missing or wrong type in descendant font dictionary");
        }
        this.f55650j = s.a(dVar2, this);
        B();
        x();
    }

    private void B() throws IOException {
        g20.b bVarU1 = this.f55625a.U1(g20.i.N4);
        boolean z11 = true;
        if (bVarU1 instanceof g20.i) {
            this.f55651k = c.a(((g20.i) bVarU1).A0());
            this.f55653m = true;
        } else if (bVarU1 != null) {
            u10.b bVarS = s(bVarU1);
            this.f55651k = bVarS;
            if (bVarS == null) {
                throw new IOException("Missing required CMap");
            }
            if (!bVarS.k()) {
                Log.w("PdfBox-Android", "Invalid Encoding CMap in font " + getName());
            }
        }
        p pVarI = this.f55650j.i();
        if (pVarI != null) {
            String strA = pVarI.a();
            if (!"Adobe".equals(pVarI.b()) || (!"GB1".equals(strA) && !"CNS1".equals(strA) && !"Japan1".equals(strA) && !"Korea1".equals(strA))) {
                z11 = false;
            }
            this.f55654n = z11;
        }
    }

    private void x() throws IOException {
        g20.i iVarD1 = this.f55625a.d1(g20.i.N4);
        if ((!this.f55653m || iVarD1 == g20.i.f30897b6 || iVarD1 == g20.i.f30907c6) && !this.f55654n) {
            return;
        }
        String strA0 = null;
        if (this.f55654n) {
            p pVarI = this.f55650j.i();
            if (pVarI != null) {
                strA0 = pVarI.b() + "-" + pVarI.a() + "-" + pVarI.c();
            }
        } else if (iVarD1 != null) {
            strA0 = iVarD1.A0();
        }
        if (strA0 != null) {
            try {
                u10.b bVarA = c.a(strA0);
                this.f55652l = c.a(bVarA.h() + "-" + bVarA.g() + "-UCS2");
            } catch (IOException e11) {
                Log.w("PdfBox-Android", "Could not get " + strA0 + " UC2 map for font " + getName(), e11);
            }
        }
    }

    public m A() {
        return this.f55650j;
    }

    @Override // o20.q
    public float a() {
        return this.f55650j.c();
    }

    @Override // o20.q
    public a30.e c(int i11) throws IOException {
        return p() ? new a30.e(0.0f, this.f55650j.o(i11) / 1000.0f) : super.c(i11);
    }

    @Override // o20.q
    public r d() {
        return this.f55650j.m();
    }

    @Override // o20.q, o20.t
    public a30.c e() {
        return this.f55650j.e();
    }

    @Override // o20.t
    public z10.a f() throws IOException {
        return this.f55650j.f();
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        return this.f55650j.g(i11);
    }

    @Override // o20.t
    public String getName() {
        return y();
    }

    @Override // o20.t
    public boolean h() {
        return this.f55650j.h();
    }

    @Override // o20.q
    public a30.e i(int i11) {
        return this.f55650j.n(i11).c(-0.001f);
    }

    @Override // o20.q
    protected float l(int i11) {
        throw new UnsupportedOperationException("not supported");
    }

    @Override // o20.q
    public float m(int i11) throws IOException {
        return this.f55650j.p(i11);
    }

    @Override // o20.q
    public boolean o() {
        return false;
    }

    @Override // o20.q
    public boolean p() {
        u10.b bVar = this.f55651k;
        return bVar != null && bVar.j() == 1;
    }

    @Override // o20.q
    public int t(InputStream inputStream) throws IOException {
        u10.b bVar = this.f55651k;
        if (bVar != null) {
            return bVar.m(inputStream);
        }
        throw new IOException("required cmap is null");
    }

    @Override // o20.q
    public String toString() {
        return getClass().getSimpleName() + "/" + (A() != null ? A().getClass().getSimpleName() : null) + ", PostScript name: " + y();
    }

    @Override // o20.q
    public String u(int i11) throws IOException {
        x10.g0 g0VarW;
        String strU = super.u(i11);
        if (strU != null) {
            return strU;
        }
        if ((this.f55653m || this.f55654n) && this.f55652l != null) {
            return this.f55652l.w(w(i11));
        }
        m mVar = this.f55650j;
        if ((mVar instanceof o) && (g0VarW = ((o) mVar).w()) != null) {
            try {
                x10.c cVarP0 = g0VarW.P0(false);
                if (cVarP0 != null) {
                    List<Integer> listA = cVarP0.a(this.f55650j.h() ? this.f55650j.b(i11) : this.f55650j.a(i11));
                    if (listA != null && !listA.isEmpty()) {
                        return Character.toString((char) listA.get(0).intValue());
                    }
                }
            } catch (IOException e11) {
                Log.w("PdfBox-Android", "get unicode from font cmap fail", e11);
            }
        }
        if (this.f55655o.contains(Integer.valueOf(i11))) {
            return null;
        }
        Log.w("PdfBox-Android", "No Unicode mapping for " + ("CID+" + w(i11)) + " (" + i11 + ") in font " + getName());
        this.f55655o.add(Integer.valueOf(i11));
        return null;
    }

    public int w(int i11) {
        return this.f55650j.a(i11);
    }

    public String y() {
        return this.f55625a.i2(g20.i.f30937f2);
    }

    public u10.b z() {
        return this.f55651k;
    }
}
