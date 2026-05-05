package o20;

import android.util.Log;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: PDType1Font.java */
/* JADX INFO: loaded from: classes5.dex */
public class b0 extends x {
    private static final Map<String, String> B;
    public static final b0 C;
    public static final b0 D;
    public static final b0 E;
    public static final b0 F;
    public static final b0 H;
    public static final b0 L;
    public static final b0 M;
    public static final b0 N;
    public static final b0 Q;
    public static final b0 X;
    public static final b0 Y;
    public static final b0 Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final b0 f55547d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final b0 f55548s1;
    private final Map<Integer, byte[]> A;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y10.c f55549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final r10.b f55550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f55551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f55552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a30.c f55553r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AffineTransform f55554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private z10.a f55555y;

    static {
        HashMap map = new HashMap();
        B = map;
        map.put("ff", "f_f");
        map.put("ffi", "f_f_i");
        map.put("ffl", "f_f_l");
        map.put("fi", "f_i");
        map.put("fl", "f_l");
        map.put("st", "s_t");
        map.put("IJ", "I_J");
        map.put("ij", "i_j");
        map.put("ellipsis", "elipsis");
        C = new b0("Times-Roman");
        D = new b0("Times-Bold");
        E = new b0("Times-Italic");
        F = new b0("Times-BoldItalic");
        H = new b0("Helvetica");
        L = new b0("Helvetica-Bold");
        M = new b0("Helvetica-Oblique");
        N = new b0("Helvetica-BoldOblique");
        Q = new b0("Courier");
        X = new b0("Courier-Bold");
        Y = new b0("Courier-Oblique");
        Z = new b0("Courier-BoldOblique");
        f55547d1 = new b0("Symbol");
        f55548s1 = new b0("ZapfDingbats");
    }

    private b0(String str) {
        String name;
        super(str);
        this.f55625a.x2(g20.i.f30978ia, g20.i.Qa);
        this.f55625a.C2(g20.i.f30937f2, str);
        if ("ZapfDingbats".equals(str)) {
            this.f55639j = p20.l.f60133d;
        } else if ("Symbol".equals(str)) {
            this.f55639j = p20.i.f60129d;
        } else {
            this.f55639j = p20.k.f60131d;
            this.f55625a.x2(g20.i.N4, g20.i.f31099tb);
        }
        this.A = new ConcurrentHashMap();
        this.f55549n = null;
        k<r10.b> kVarB = j.a().b(H(), d());
        r10.b bVarA = kVarB.a();
        this.f55550o = bVarA;
        if (kVarB.b()) {
            try {
                name = bVarA.getName();
            } catch (IOException unused) {
                name = "?";
            }
            Log.w("PdfBox-Android", "Using fallback font " + name + " for base font " + H());
        }
        this.f55551p = false;
        this.f55552q = false;
        this.f55554x = new AffineTransform();
    }

    private static int F(byte[] bArr, int i11) {
        byte b11;
        while (i11 > 0) {
            if (bArr[i11] == 101 && bArr[i11 + 1] == 120 && bArr[i11 + 2] == 101 && bArr[i11 + 3] == 99) {
                int i12 = i11 + 4;
                while (i12 < bArr.length && ((b11 = bArr[i12]) == 13 || b11 == 10 || b11 == 32 || b11 == 9)) {
                    i12++;
                }
                return i12;
            }
            i11--;
        }
        return i11;
    }

    private z10.a G() throws IOException {
        l20.g gVarF;
        return (d() == null || (gVarF = d().f()) == null || (gVarF.d() == 0.0f && gVarF.e() == 0.0f && gVarF.f() == 0.0f && gVarF.g() == 0.0f)) ? this.f55550o.f() : new z10.a(gVarF.d(), gVarF.e(), gVarF.f(), gVarF.g());
    }

    private String I(String str) throws IOException {
        Integer num;
        if (h() || this.f55550o.g(str)) {
            return str;
        }
        String str2 = B.get(str);
        if (str2 != null && !str.equals(".notdef") && this.f55550o.g(str2)) {
            return str2;
        }
        String strE = y().e(str);
        if (strE != null && strE.length() == 1) {
            String strA = g0.a(strE.codePointAt(0));
            if (this.f55550o.g(strA)) {
                return strA;
            }
            if ("SymbolMT".equals(this.f55550o.getName()) && (num = p20.i.f60129d.f().get(str)) != null) {
                String strA2 = g0.a(num.intValue() + 61440);
                if (this.f55550o.g(strA2)) {
                    return strA2;
                }
            }
        }
        return ".notdef";
    }

    private int J(byte[] bArr, int i11) {
        int iMax = Math.max(0, i11 - 4);
        if (iMax <= 0 || iMax > bArr.length - 4) {
            iMax = bArr.length - 4;
        }
        int iF = F(bArr, iMax);
        if (iF == 0 && i11 > 0) {
            iF = F(bArr, bArr.length - 4);
        }
        if (i11 - iF == 0 || iF <= 0) {
            return i11;
        }
        Log.w("PdfBox-Android", "Ignored invalid Length1 " + i11 + " for Type 1 font " + getName());
        return iF;
    }

    private int K(byte[] bArr, int i11, int i12) {
        if (i12 >= 0 && i12 <= bArr.length - i11) {
            return i12;
        }
        Log.w("PdfBox-Android", "Ignored invalid Length2 " + i12 + " for Type 1 font " + getName());
        return bArr.length - i11;
    }

    @Override // o20.x
    protected p20.c D() throws IOException {
        if (!h() && k() != null) {
            return new p20.j(k());
        }
        r10.b bVar = this.f55550o;
        return bVar instanceof r10.a ? p20.j.h(((r10.a) bVar).b()) : p20.h.f60127d;
    }

    public String E(int i11) throws IOException {
        return I(x() != null ? x().e(i11) : ".notdef");
    }

    public final String H() {
        return this.f55625a.i2(g20.i.f30937f2);
    }

    @Override // o20.q
    public float a() {
        return k() != null ? k().h() : super.a();
    }

    @Override // o20.q, o20.t
    public final a30.c e() {
        List<Number> listE;
        if (this.f55553r == null) {
            try {
                listE = this.f55550o.e();
            } catch (IOException unused) {
                this.f55553r = q.f55624i;
                listE = null;
            }
            if (listE == null || listE.size() != 6) {
                return super.e();
            }
            this.f55553r = new a30.c(listE.get(0).floatValue(), listE.get(1).floatValue(), listE.get(2).floatValue(), listE.get(3).floatValue(), listE.get(4).floatValue(), listE.get(5).floatValue());
        }
        return this.f55553r;
    }

    @Override // o20.t
    public z10.a f() throws IOException {
        if (this.f55555y == null) {
            this.f55555y = G();
        }
        return this.f55555y;
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        String strE = E(i11);
        if (!this.f55551p && ".notdef".equals(strE)) {
            return 250.0f;
        }
        float[] fArr = {this.f55550o.k(strE), 0.0f};
        this.f55554x.n(fArr, 0, fArr, 0, 1);
        return fArr[0];
    }

    @Override // o20.t
    public String getName() {
        return H();
    }

    @Override // o20.t
    public boolean h() {
        return this.f55551p;
    }

    @Override // o20.q
    public int t(InputStream inputStream) throws IOException {
        return inputStream.read();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[PHI: r2
      0x006a: PHI (r2v1 y10.c) = (r2v0 y10.c), (r2v0 y10.c), (r2v0 y10.c), (r2v0 y10.c), (r2v5 y10.c), (r2v6 y10.c) binds: [B:3:0x0013, B:8:0x0024, B:20:0x0062, B:21:0x0064, B:22:0x0066, B:13:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b0(g20.d r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o20.b0.<init>(g20.d):void");
    }
}
