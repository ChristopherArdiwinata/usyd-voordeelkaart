package p6;

import java.util.Arrays;
import p6.b;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f61078n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f61079a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61080b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61081c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f61082d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f61083e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f61084f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f61085g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f61086h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f61087i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f61088j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f61089k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f61090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f61091m;

    j(b bVar, c cVar) {
        this.f61090l = bVar;
        this.f61091m = cVar;
        clear();
    }

    private void l(i iVar, int i11) {
        int[] iArr;
        int i12 = iVar.f61063c % this.f61081c;
        int[] iArr2 = this.f61082d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            iArr2[i12] = i11;
        } else {
            while (true) {
                iArr = this.f61083e;
                int i14 = iArr[i13];
                if (i14 == -1) {
                    break;
                } else {
                    i13 = i14;
                }
            }
            iArr[i13] = i11;
        }
        this.f61083e[i11] = -1;
    }

    private void m(int i11, i iVar, float f11) {
        this.f61084f[i11] = iVar.f61063c;
        this.f61085g[i11] = f11;
        this.f61086h[i11] = -1;
        this.f61087i[i11] = -1;
        iVar.a(this.f61090l);
        iVar.f61073m++;
        this.f61088j++;
    }

    private int n() {
        for (int i11 = 0; i11 < this.f61080b; i11++) {
            if (this.f61084f[i11] == -1) {
                return i11;
            }
        }
        return -1;
    }

    private void o() {
        int i11 = this.f61080b * 2;
        this.f61084f = Arrays.copyOf(this.f61084f, i11);
        this.f61085g = Arrays.copyOf(this.f61085g, i11);
        this.f61086h = Arrays.copyOf(this.f61086h, i11);
        this.f61087i = Arrays.copyOf(this.f61087i, i11);
        this.f61083e = Arrays.copyOf(this.f61083e, i11);
        for (int i12 = this.f61080b; i12 < i11; i12++) {
            this.f61084f[i12] = -1;
            this.f61083e[i12] = -1;
        }
        this.f61080b = i11;
    }

    private void q(int i11, i iVar, float f11) {
        int iN = n();
        m(iN, iVar, f11);
        if (i11 != -1) {
            this.f61086h[iN] = i11;
            int[] iArr = this.f61087i;
            iArr[iN] = iArr[i11];
            iArr[i11] = iN;
        } else {
            this.f61086h[iN] = -1;
            if (this.f61088j > 0) {
                this.f61087i[iN] = this.f61089k;
                this.f61089k = iN;
            } else {
                this.f61087i[iN] = -1;
            }
        }
        int i12 = this.f61087i[iN];
        if (i12 != -1) {
            this.f61086h[i12] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i11;
        int i12 = iVar.f61063c;
        int i13 = i12 % this.f61081c;
        int[] iArr2 = this.f61082d;
        int i14 = iArr2[i13];
        if (i14 == -1) {
            return;
        }
        if (this.f61084f[i14] == i12) {
            int[] iArr3 = this.f61083e;
            iArr2[i13] = iArr3[i14];
            iArr3[i14] = -1;
            return;
        }
        while (true) {
            iArr = this.f61083e;
            i11 = iArr[i14];
            if (i11 == -1 || this.f61084f[i11] == i12) {
                break;
            } else {
                i14 = i11;
            }
        }
        if (i11 == -1 || this.f61084f[i11] != i12) {
            return;
        }
        iArr[i14] = iArr[i11];
        iArr[i11] = -1;
    }

    @Override // p6.b.a
    public float a(i iVar, boolean z11) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f11 = this.f61085g[iP];
        if (this.f61089k == iP) {
            this.f61089k = this.f61087i[iP];
        }
        this.f61084f[iP] = -1;
        int[] iArr = this.f61086h;
        int i11 = iArr[iP];
        if (i11 != -1) {
            int[] iArr2 = this.f61087i;
            iArr2[i11] = iArr2[iP];
        }
        int i12 = this.f61087i[iP];
        if (i12 != -1) {
            iArr[i12] = iArr[iP];
        }
        this.f61088j--;
        iVar.f61073m--;
        if (z11) {
            iVar.d(this.f61090l);
        }
        return f11;
    }

    @Override // p6.b.a
    public i b(int i11) {
        int i12 = this.f61088j;
        if (i12 == 0) {
            return null;
        }
        int i13 = this.f61089k;
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 == i11 && i13 != -1) {
                return this.f61091m.f61022d[this.f61084f[i13]];
            }
            i13 = this.f61087i[i13];
            if (i13 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p6.b.a
    public void c() {
        int i11 = this.f61088j;
        int i12 = this.f61089k;
        for (int i13 = 0; i13 < i11; i13++) {
            float[] fArr = this.f61085g;
            fArr[i12] = fArr[i12] * (-1.0f);
            i12 = this.f61087i[i12];
            if (i12 == -1) {
                return;
            }
        }
    }

    @Override // p6.b.a
    public void clear() {
        int i11 = this.f61088j;
        for (int i12 = 0; i12 < i11; i12++) {
            i iVarB = b(i12);
            if (iVarB != null) {
                iVarB.d(this.f61090l);
            }
        }
        for (int i13 = 0; i13 < this.f61080b; i13++) {
            this.f61084f[i13] = -1;
            this.f61083e[i13] = -1;
        }
        for (int i14 = 0; i14 < this.f61081c; i14++) {
            this.f61082d[i14] = -1;
        }
        this.f61088j = 0;
        this.f61089k = -1;
    }

    @Override // p6.b.a
    public float d(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f61085g[iP];
        }
        return 0.0f;
    }

    @Override // p6.b.a
    public boolean e(i iVar) {
        return p(iVar) != -1;
    }

    @Override // p6.b.a
    public void f(i iVar, float f11, boolean z11) {
        float f12 = f61078n;
        if (f11 <= (-f12) || f11 >= f12) {
            int iP = p(iVar);
            if (iP == -1) {
                i(iVar, f11);
                return;
            }
            float[] fArr = this.f61085g;
            float f13 = fArr[iP] + f11;
            fArr[iP] = f13;
            float f14 = f61078n;
            if (f13 <= (-f14) || f13 >= f14) {
                return;
            }
            fArr[iP] = 0.0f;
            a(iVar, z11);
        }
    }

    @Override // p6.b.a
    public float g(b bVar, boolean z11) {
        float fD = d(bVar.f61013a);
        a(bVar.f61013a, z11);
        j jVar = (j) bVar.f61017e;
        int iH = jVar.h();
        int i11 = 0;
        int i12 = 0;
        while (i11 < iH) {
            int i13 = jVar.f61084f[i12];
            if (i13 != -1) {
                f(this.f61091m.f61022d[i13], jVar.f61085g[i12] * fD, z11);
                i11++;
            }
            i12++;
        }
        return fD;
    }

    @Override // p6.b.a
    public int h() {
        return this.f61088j;
    }

    @Override // p6.b.a
    public void i(i iVar, float f11) {
        float f12 = f61078n;
        if (f11 > (-f12) && f11 < f12) {
            a(iVar, true);
            return;
        }
        if (this.f61088j == 0) {
            m(0, iVar, f11);
            l(iVar, 0);
            this.f61089k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f61085g[iP] = f11;
            return;
        }
        if (this.f61088j + 1 >= this.f61080b) {
            o();
        }
        int i11 = this.f61088j;
        int i12 = this.f61089k;
        int i13 = -1;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = this.f61084f[i12];
            int i16 = iVar.f61063c;
            if (i15 == i16) {
                this.f61085g[i12] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i12;
            }
            i12 = this.f61087i[i12];
            if (i12 == -1) {
                break;
            }
        }
        q(i13, iVar, f11);
    }

    @Override // p6.b.a
    public float j(int i11) {
        int i12 = this.f61088j;
        int i13 = this.f61089k;
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 == i11) {
                return this.f61085g[i13];
            }
            i13 = this.f61087i[i13];
            if (i13 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p6.b.a
    public void k(float f11) {
        int i11 = this.f61088j;
        int i12 = this.f61089k;
        for (int i13 = 0; i13 < i11; i13++) {
            float[] fArr = this.f61085g;
            fArr[i12] = fArr[i12] / f11;
            i12 = this.f61087i[i12];
            if (i12 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f61088j != 0 && iVar != null) {
            int i11 = iVar.f61063c;
            int i12 = this.f61082d[i11 % this.f61081c];
            if (i12 == -1) {
                return -1;
            }
            if (this.f61084f[i12] == i11) {
                return i12;
            }
            do {
                i12 = this.f61083e[i12];
                if (i12 == -1) {
                    break;
                }
            } while (this.f61084f[i12] != i11);
            if (i12 != -1 && this.f61084f[i12] == i11) {
                return i12;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i11 = this.f61088j;
        for (int i12 = 0; i12 < i11; i12++) {
            i iVarB = b(i12);
            if (iVarB != null) {
                String str2 = str + iVarB + " = " + j(i12) + " ";
                int iP = p(iVarB);
                String str3 = str2 + "[p: ";
                String str4 = (this.f61086h[iP] != -1 ? str3 + this.f61091m.f61022d[this.f61084f[this.f61086h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f61087i[iP] != -1 ? str4 + this.f61091m.f61022d[this.f61084f[this.f61087i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
