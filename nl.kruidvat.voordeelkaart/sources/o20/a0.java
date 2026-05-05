package o20;

import android.util.Log;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t10.k;

/* JADX INFO: compiled from: PDType1CFont.java */
/* JADX INFO: loaded from: classes5.dex */
public class a0 extends x {
    private final boolean A;
    private z10.a B;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, Float> f55536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Float f55537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a30.c f55538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AffineTransform f55539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t10.n f55540r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final r10.b f55541x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f55542y;

    /* JADX INFO: compiled from: PDType1CFont.java */
    private class b implements k.b {
        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    public a0(g20.d dVar) throws Throwable {
        byte[] bArrE;
        boolean z11;
        t10.h hVar;
        l20.h hVarJ;
        super(dVar);
        this.f55536n = new HashMap();
        a aVar = 0;
        t10.n nVar = 0;
        this.f55537o = null;
        r rVarD = d();
        if (rVarD == null || (hVarJ = rVarD.j()) == null) {
            bArrE = null;
        } else {
            bArrE = hVarJ.e();
            if (bArrE.length == 0) {
                Log.e("PdfBox-Android", "Invalid data for embedded Type1C font " + getName());
                bArrE = null;
            }
        }
        if (bArrE != null) {
            try {
                hVar = new t10.k().e(bArrE, new b()).get(0);
            } catch (IOException e11) {
                Log.e("PdfBox-Android", "Can't read the embedded Type1C font " + getName(), e11);
            }
            if (hVar instanceof t10.n) {
                aVar = (t10.n) hVar;
                z11 = false;
                nVar = aVar;
            } else {
                Log.e("PdfBox-Android", "Expected CFFType1Font, got " + hVar.getClass().getSimpleName());
                z11 = true;
            }
        } else {
            z11 = false;
            nVar = aVar;
        }
        this.A = z11;
        this.f55540r = nVar;
        if (nVar != 0) {
            this.f55541x = nVar;
            this.f55542y = true;
        } else {
            k<r10.b> kVarB = j.a().b(H(), rVarD);
            r10.b bVarA = kVarB.a();
            this.f55541x = bVarA;
            if (kVarB.b()) {
                Log.w("PdfBox-Android", "Using fallback font " + bVarA.getName() + " for " + H());
            }
            this.f55542y = false;
        }
        C();
        AffineTransform affineTransformD = e().d();
        this.f55539q = affineTransformD;
        affineTransformD.e(1000.0d, 1000.0d);
    }

    private z10.a F() throws IOException {
        l20.g gVarF;
        return (d() == null || (gVarF = d().f()) == null || (gVarF.d() == 0.0f && gVarF.e() == 0.0f && gVarF.f() == 0.0f && gVarF.g() == 0.0f)) ? this.f55541x.f() : new z10.a(gVarF.d(), gVarF.e(), gVarF.f(), gVarF.g());
    }

    private float G() {
        return 500.0f;
    }

    private String I(String str) throws IOException {
        if (h() || this.f55541x.g(str)) {
            return str;
        }
        String strE = y().e(str);
        if (strE != null && strE.length() == 1) {
            String strA = g0.a(strE.codePointAt(0));
            if (this.f55541x.g(strA)) {
                return strA;
            }
        }
        return ".notdef";
    }

    @Override // o20.x
    protected p20.c D() throws IOException {
        if (!h() && k() != null) {
            return new p20.j(k());
        }
        r10.b bVar = this.f55541x;
        return bVar instanceof r10.a ? p20.j.h(((r10.a) bVar).b()) : p20.h.f60127d;
    }

    public String E(int i11) {
        return x().e(i11);
    }

    public final String H() {
        return this.f55625a.i2(g20.i.f30937f2);
    }

    @Override // o20.q
    public float a() {
        if (this.f55537o == null) {
            this.f55537o = Float.valueOf(G());
        }
        return this.f55537o.floatValue();
    }

    @Override // o20.q, o20.t
    public final a30.c e() {
        List<Number> listE;
        if (this.f55538p == null) {
            try {
                listE = this.f55541x.e();
            } catch (IOException unused) {
                this.f55538p = q.f55624i;
                listE = null;
            }
            if (listE == null || listE.size() != 6) {
                return super.e();
            }
            this.f55538p = new a30.c(listE.get(0).floatValue(), listE.get(1).floatValue(), listE.get(2).floatValue(), listE.get(3).floatValue(), listE.get(4).floatValue(), listE.get(5).floatValue());
        }
        return this.f55538p;
    }

    @Override // o20.t
    public z10.a f() throws IOException {
        if (this.B == null) {
            this.B = F();
        }
        return this.B;
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        float[] fArr = {this.f55541x.k(I(E(i11))), 0.0f};
        this.f55539q.n(fArr, 0, fArr, 0, 1);
        return fArr[0];
    }

    @Override // o20.t
    public final String getName() {
        return H();
    }

    @Override // o20.t
    public boolean h() {
        return this.f55542y;
    }

    @Override // o20.q
    public int t(InputStream inputStream) throws IOException {
        return inputStream.read();
    }
}
