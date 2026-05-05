package x10;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: PostScriptTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class y extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f85290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f85291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private short f85292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short f85293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f85294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f85295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f85296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f85297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f85298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String[] f85299p;

    y(g0 g0Var) {
        super(g0Var);
        this.f85299p = null;
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        String[] strArr;
        this.f85290g = c0Var.k();
        this.f85291h = c0Var.k();
        this.f85292i = c0Var.A();
        this.f85293j = c0Var.A();
        this.f85294k = c0Var.b0();
        this.f85295l = c0Var.b0();
        this.f85296m = c0Var.b0();
        this.f85297n = c0Var.b0();
        this.f85298o = c0Var.b0();
        float f11 = this.f85290g;
        int i11 = 0;
        if (f11 == 1.0f) {
            String[] strArr2 = new String[258];
            this.f85299p = strArr2;
            System.arraycopy(k0.f85223a, 0, strArr2, 0, 258);
        } else if (f11 == 2.0f) {
            int iD0 = c0Var.d0();
            int[] iArr = new int[iD0];
            this.f85299p = new String[iD0];
            int iMax = Integer.MIN_VALUE;
            for (int i12 = 0; i12 < iD0; i12++) {
                int iD02 = c0Var.d0();
                iArr[i12] = iD02;
                if (iD02 <= 32767) {
                    iMax = Math.max(iMax, iD02);
                }
            }
            if (iMax >= 258) {
                int i13 = iMax - 257;
                strArr = new String[i13];
                int i14 = 0;
                while (i14 < i13) {
                    try {
                        strArr[i14] = c0Var.E(c0Var.readUnsignedByte());
                        i14++;
                    } catch (IOException e11) {
                        Log.w("PdfBox-Android", "Error reading names in PostScript table at entry " + i14 + " of " + i13 + ", setting remaining entries to .notdef", e11);
                        while (i14 < i13) {
                            strArr[i14] = ".notdef";
                            i14++;
                        }
                    }
                }
            } else {
                strArr = null;
            }
            while (i11 < iD0) {
                int i15 = iArr[i11];
                if (i15 >= 0 && i15 < 258) {
                    this.f85299p[i11] = k0.f85223a[i15];
                } else if (i15 < 258 || i15 > 32767) {
                    this.f85299p[i11] = ".undefined";
                } else {
                    this.f85299p[i11] = strArr[i15 - 258];
                }
                i11++;
            }
        } else if (f11 == 2.5f) {
            int iI0 = g0Var.i0();
            int[] iArr2 = new int[iI0];
            int i16 = 0;
            while (i16 < iI0) {
                int i17 = i16 + 1;
                iArr2[i16] = c0Var.z() + i17;
                i16 = i17;
            }
            this.f85299p = new String[iI0];
            while (true) {
                String[] strArr3 = this.f85299p;
                if (i11 >= strArr3.length) {
                    break;
                }
                int i18 = iArr2[i11];
                if (i18 < 0 || i18 >= 258) {
                    Log.d("PdfBox-Android", "incorrect glyph name index " + i18 + ", valid numbers 0..258");
                } else {
                    String str = k0.f85223a[i18];
                    if (str != null) {
                        strArr3[i11] = str;
                    }
                }
                i11++;
            }
        } else if (f11 == 3.0f) {
            Log.d("PdfBox-Android", "No PostScript name information is provided for the font " + this.f85115f.getName());
        }
        this.f85114e = true;
    }

    public String[] j() {
        return this.f85299p;
    }

    public String k(int i11) {
        String[] strArr;
        if (i11 < 0 || (strArr = this.f85299p) == null || i11 >= strArr.length) {
            return null;
        }
        return strArr[i11];
    }
}
