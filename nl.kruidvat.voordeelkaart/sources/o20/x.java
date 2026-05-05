package o20;

import android.util.Log;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PDSimpleFont.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x extends q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected p20.c f55639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected p20.d f55640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f55641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Integer> f55642m;

    x(String str) {
        super(str);
        this.f55642m = new HashSet();
        w(str);
    }

    private void w(String str) {
        if ("ZapfDingbats".equals(str)) {
            this.f55640k = p20.d.b();
        } else {
            this.f55640k = p20.d.a();
        }
    }

    protected Boolean A() {
        Boolean boolZ = z();
        if (boolZ != null) {
            return boolZ;
        }
        if (o()) {
            String strC = f0.c(getName());
            return Boolean.valueOf(strC.equals("Symbol") || strC.equals("ZapfDingbats"));
        }
        p20.c cVar = this.f55639j;
        if (cVar == null) {
            if (this instanceof y) {
                return Boolean.TRUE;
            }
            throw new IllegalStateException("PDFBox bug: encoding should not be null!");
        }
        if ((cVar instanceof p20.k) || (cVar instanceof p20.g) || (cVar instanceof p20.h)) {
            return Boolean.FALSE;
        }
        if (!(cVar instanceof p20.b)) {
            return null;
        }
        for (String str : ((p20.b) cVar).j().values()) {
            if (!".notdef".equals(str) && (!p20.k.f60131d.b(str) || !p20.g.f60125d.b(str) || !p20.h.f60127d.b(str))) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public final boolean B() {
        if (this.f55641l == null) {
            Boolean boolA = A();
            if (boolA != null) {
                this.f55641l = boolA;
            } else {
                this.f55641l = Boolean.TRUE;
            }
        }
        return this.f55641l.booleanValue();
    }

    protected void C() throws IOException {
        g20.b bVarU1 = this.f55625a.U1(g20.i.N4);
        if (bVarU1 instanceof g20.i) {
            g20.i iVar = (g20.i) bVarU1;
            p20.c cVarD = p20.c.d(iVar);
            this.f55639j = cVarD;
            if (cVarD == null) {
                Log.w("PdfBox-Android", "Unknown encoding: " + iVar.A0());
                this.f55639j = D();
            }
        } else if (bVarU1 instanceof g20.d) {
            g20.d dVar = (g20.d) bVarU1;
            Boolean boolZ = z();
            g20.i iVarD1 = dVar.d1(g20.i.f30926e2);
            p20.c cVarD2 = ((iVarD1 == null || p20.c.d(iVarD1) == null) && Boolean.TRUE.equals(boolZ)) ? D() : null;
            if (boolZ == null) {
                boolZ = Boolean.FALSE;
            }
            this.f55639j = new p20.b(dVar, !boolZ.booleanValue(), cVarD2);
        } else {
            this.f55639j = D();
        }
        w(f0.c(getName()));
    }

    protected abstract p20.c D() throws IOException;

    @Override // o20.q
    protected final float l(int i11) {
        if (k() == null) {
            throw new IllegalStateException("No AFM");
        }
        String strE = x().e(i11);
        if (".notdef".equals(strE)) {
            return 250.0f;
        }
        if ("nbspace".equals(strE)) {
            strE = "space";
        } else if ("sfthyphen".equals(strE)) {
            strE = "hyphen";
        }
        return k().l(strE);
    }

    @Override // o20.q
    public boolean o() {
        if (x() instanceof p20.b) {
            p20.b bVar = (p20.b) x();
            if (bVar.j().size() > 0) {
                p20.c cVarI = bVar.i();
                for (Map.Entry<Integer, String> entry : bVar.j().entrySet()) {
                    if (!entry.getValue().equals(cVarI.e(entry.getKey().intValue()))) {
                        return false;
                    }
                }
            }
        }
        return super.o();
    }

    @Override // o20.q
    public boolean p() {
        return false;
    }

    @Override // o20.q
    public String u(int i11) throws IOException {
        return v(i11, p20.d.a());
    }

    @Override // o20.q
    public String v(int i11, p20.d dVar) throws IOException {
        String strE;
        if (this.f55640k != p20.d.a()) {
            dVar = this.f55640k;
        }
        String strU = super.u(i11);
        if (strU != null) {
            return strU;
        }
        p20.c cVar = this.f55639j;
        if (cVar != null) {
            strE = cVar.e(i11);
            String strE2 = dVar.e(strE);
            if (strE2 != null) {
                return strE2;
            }
        } else {
            strE = null;
        }
        if (!this.f55642m.contains(Integer.valueOf(i11))) {
            this.f55642m.add(Integer.valueOf(i11));
            if (strE != null) {
                Log.w("PdfBox-Android", "No Unicode mapping for " + strE + " (" + i11 + ") in font " + getName());
            } else {
                Log.w("PdfBox-Android", "No Unicode mapping for character code " + i11 + " in font " + getName());
            }
        }
        return null;
    }

    public p20.c x() {
        return this.f55639j;
    }

    public p20.d y() {
        return this.f55640k;
    }

    protected final Boolean z() {
        if (d() != null) {
            return Boolean.valueOf(d().s());
        }
        return null;
    }

    x(g20.d dVar) throws IOException {
        super(dVar);
        this.f55642m = new HashSet();
    }
}
