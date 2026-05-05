package o20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: PDFont.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q implements l20.c, t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final a30.c f55624i = new a30.c(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final g20.d f55625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u10.b f55626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s10.e f55627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r f55628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Float> f55629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f55630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f55631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Integer, Float> f55632h;

    q() {
        this.f55631g = -1.0f;
        g20.d dVar = new g20.d();
        this.f55625a = dVar;
        dVar.x2(g20.i.Oa, g20.i.f31072r5);
        this.f55626b = null;
        this.f55628d = null;
        this.f55627c = null;
        this.f55632h = new HashMap();
    }

    private r q() {
        g20.d dVarC1 = this.f55625a.c1(g20.i.f31093t5);
        if (dVarC1 != null) {
            return new r(dVarC1);
        }
        s10.e eVar = this.f55627c;
        if (eVar != null) {
            return c0.a(eVar);
        }
        return null;
    }

    private u10.b r() {
        g20.b bVarU1 = this.f55625a.U1(g20.i.Aa);
        u10.b bVarA = null;
        if (bVarU1 == null) {
            return null;
        }
        try {
            u10.b bVarS = s(bVarU1);
            if (bVarS == null || bVarS.l()) {
                return bVarS;
            }
            Log.w("PdfBox-Android", "Invalid ToUnicode CMap in font " + getName());
            String strF = bVarS.f() != null ? bVarS.f() : "";
            String strG = bVarS.g() != null ? bVarS.g() : "";
            g20.b bVarU12 = this.f55625a.U1(g20.i.N4);
            if (!strF.contains("Identity") && !strG.contains("Identity") && !g20.i.f30897b6.equals(bVarU12) && !g20.i.f30907c6.equals(bVarU12)) {
                return bVarS;
            }
            bVarA = c.a(g20.i.f30897b6.A0());
            Log.w("PdfBox-Android", "Using predefined identity CMap instead");
            return bVarA;
        } catch (IOException e11) {
            Log.e("PdfBox-Android", "Could not read ToUnicode CMap in font " + getName(), e11);
            return bVarA;
        }
    }

    public float a() {
        float f11;
        float f12;
        float f13 = this.f55630f;
        if (f13 != 0.0f) {
            return f13;
        }
        g20.a aVarB1 = this.f55625a.b1(g20.i.f31089sb);
        if (aVarB1 != null) {
            f11 = 0.0f;
            f12 = 0.0f;
            for (int i11 = 0; i11 < aVarB1.size(); i11++) {
                g20.b bVarR1 = aVarB1.R1(i11);
                if (bVarR1 instanceof g20.k) {
                    float fR0 = ((g20.k) bVarR1).r0();
                    if (fR0 > 0.0f) {
                        f11 += fR0;
                        f12 += 1.0f;
                    }
                }
            }
        } else {
            f11 = 0.0f;
            f12 = 0.0f;
        }
        float f14 = f11 > 0.0f ? f11 / f12 : 0.0f;
        this.f55630f = f14;
        return f14;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f55625a;
    }

    public a30.e c(int i11) throws IOException {
        return new a30.e(m(i11) / 1000.0f, 0.0f);
    }

    public r d() {
        return this.f55628d;
    }

    public a30.c e() {
        return f55624i;
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && ((q) obj).d0() == d0();
    }

    public int hashCode() {
        return d0().hashCode();
    }

    public a30.e i(int i11) {
        throw new UnsupportedOperationException("Horizontal fonts have no position vector");
    }

    public float j() {
        if (this.f55631g == -1.0f) {
            try {
                if (this.f55626b == null || !this.f55625a.A0(g20.i.Aa)) {
                    this.f55631g = m(32);
                } else {
                    int i11 = this.f55626b.i();
                    if (i11 > -1) {
                        this.f55631g = m(i11);
                    }
                }
                if (this.f55631g <= 0.0f) {
                    float fG = g(32);
                    this.f55631g = fG;
                    if (fG <= 0.0f) {
                        this.f55631g = a();
                    }
                }
            } catch (Exception e11) {
                Log.e("PdfBox-Android", "Can't determine the width of the space character, assuming 250", e11);
                this.f55631g = 250.0f;
            }
        }
        return this.f55631g;
    }

    protected final s10.e k() {
        return this.f55627c;
    }

    protected abstract float l(int i11);

    public float m(int i11) throws IOException {
        Float f11 = this.f55632h.get(Integer.valueOf(i11));
        if (f11 != null) {
            return f11.floatValue();
        }
        if (this.f55625a.U1(g20.i.f31089sb) != null || this.f55625a.A0(g20.i.f31041o7)) {
            int iC2 = this.f55625a.c2(g20.i.f30995k5, -1);
            int iC22 = this.f55625a.c2(g20.i.F6, -1);
            int size = n().size();
            int i12 = i11 - iC2;
            if (size > 0 && i11 >= iC2 && i11 <= iC22 && i12 < size) {
                Float fValueOf = n().get(i12);
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(0.0f);
                }
                this.f55632h.put(Integer.valueOf(i11), fValueOf);
                return fValueOf.floatValue();
            }
            r rVarD = d();
            if (rVarD != null) {
                float fM = rVarD.m();
                this.f55632h.put(Integer.valueOf(i11), Float.valueOf(fM));
                return fM;
            }
        }
        if (o()) {
            float fL = l(i11);
            this.f55632h.put(Integer.valueOf(i11), Float.valueOf(fL));
            return fL;
        }
        float fG = g(i11);
        this.f55632h.put(Integer.valueOf(i11), Float.valueOf(fG));
        return fG;
    }

    protected final List<Float> n() {
        if (this.f55629e == null) {
            g20.a aVarB1 = this.f55625a.b1(g20.i.f31089sb);
            if (aVarB1 != null) {
                this.f55629e = l20.a.a(aVarB1);
            } else {
                this.f55629e = Collections.EMPTY_LIST;
            }
        }
        return this.f55629e;
    }

    public boolean o() {
        if (h()) {
            return false;
        }
        return f0.a(getName());
    }

    public abstract boolean p();

    protected final u10.b s(g20.b bVar) throws IOException {
        if (bVar instanceof g20.i) {
            return c.a(((g20.i) bVar).A0());
        }
        if (!(bVar instanceof g20.n)) {
            throw new IOException("Expected Name or Stream");
        }
        g20.g gVarJ2 = null;
        try {
            gVarJ2 = ((g20.n) bVar).J2();
            return c.b(gVarJ2);
        } finally {
            i20.a.b(gVarJ2);
        }
    }

    public abstract int t(InputStream inputStream) throws IOException;

    public String toString() {
        return getClass().getSimpleName() + " " + getName();
    }

    public String u(int i11) throws IOException {
        u10.b bVar = this.f55626b;
        if (bVar != null) {
            return (bVar.f() == null || !this.f55626b.f().startsWith("Identity-") || (!(this.f55625a.U1(g20.i.Aa) instanceof g20.i) && this.f55626b.l())) ? this.f55626b.w(i11) : new String(new char[]{(char) i11});
        }
        return null;
    }

    public String v(int i11, p20.d dVar) throws IOException {
        return u(i11);
    }

    q(String str) {
        this.f55631g = -1.0f;
        g20.d dVar = new g20.d();
        this.f55625a = dVar;
        dVar.x2(g20.i.Oa, g20.i.f31072r5);
        this.f55626b = null;
        s10.e eVarB = f0.b(str);
        this.f55627c = eVarB;
        if (eVarB != null) {
            this.f55628d = c0.a(eVarB);
            this.f55632h = new ConcurrentHashMap();
        } else {
            throw new IllegalArgumentException("No AFM for font " + str);
        }
    }

    protected q(g20.d dVar) throws IOException {
        this.f55631g = -1.0f;
        this.f55625a = dVar;
        this.f55632h = new HashMap();
        this.f55627c = f0.b(getName());
        this.f55628d = q();
        this.f55626b = r();
    }
}
