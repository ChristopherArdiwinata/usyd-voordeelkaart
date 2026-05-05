package p6;

import java.util.Arrays;
import p6.b;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f61001l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f61003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f61004c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f61002a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61005d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f61006e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f61007f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f61008g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f61009h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f61010i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f61011j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f61012k = false;

    a(b bVar, c cVar) {
        this.f61003b = bVar;
        this.f61004c = cVar;
    }

    @Override // p6.b.a
    public final float a(i iVar, boolean z11) {
        if (this.f61006e == iVar) {
            this.f61006e = null;
        }
        int i11 = this.f61010i;
        if (i11 == -1) {
            return 0.0f;
        }
        int i12 = 0;
        int i13 = -1;
        while (i11 != -1 && i12 < this.f61002a) {
            if (this.f61007f[i11] == iVar.f61063c) {
                if (i11 == this.f61010i) {
                    this.f61010i = this.f61008g[i11];
                } else {
                    int[] iArr = this.f61008g;
                    iArr[i13] = iArr[i11];
                }
                if (z11) {
                    iVar.d(this.f61003b);
                }
                iVar.f61073m--;
                this.f61002a--;
                this.f61007f[i11] = -1;
                if (this.f61012k) {
                    this.f61011j = i11;
                }
                return this.f61009h[i11];
            }
            i12++;
            i13 = i11;
            i11 = this.f61008g[i11];
        }
        return 0.0f;
    }

    @Override // p6.b.a
    public i b(int i11) {
        int i12 = this.f61010i;
        for (int i13 = 0; i12 != -1 && i13 < this.f61002a; i13++) {
            if (i13 == i11) {
                return this.f61004c.f61022d[this.f61007f[i12]];
            }
            i12 = this.f61008g[i12];
        }
        return null;
    }

    @Override // p6.b.a
    public void c() {
        int i11 = this.f61010i;
        for (int i12 = 0; i11 != -1 && i12 < this.f61002a; i12++) {
            float[] fArr = this.f61009h;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f61008g[i11];
        }
    }

    @Override // p6.b.a
    public final void clear() {
        int i11 = this.f61010i;
        for (int i12 = 0; i11 != -1 && i12 < this.f61002a; i12++) {
            i iVar = this.f61004c.f61022d[this.f61007f[i11]];
            if (iVar != null) {
                iVar.d(this.f61003b);
            }
            i11 = this.f61008g[i11];
        }
        this.f61010i = -1;
        this.f61011j = -1;
        this.f61012k = false;
        this.f61002a = 0;
    }

    @Override // p6.b.a
    public final float d(i iVar) {
        int i11 = this.f61010i;
        for (int i12 = 0; i11 != -1 && i12 < this.f61002a; i12++) {
            if (this.f61007f[i11] == iVar.f61063c) {
                return this.f61009h[i11];
            }
            i11 = this.f61008g[i11];
        }
        return 0.0f;
    }

    @Override // p6.b.a
    public boolean e(i iVar) {
        int i11 = this.f61010i;
        if (i11 == -1) {
            return false;
        }
        for (int i12 = 0; i11 != -1 && i12 < this.f61002a; i12++) {
            if (this.f61007f[i11] == iVar.f61063c) {
                return true;
            }
            i11 = this.f61008g[i11];
        }
        return false;
    }

    @Override // p6.b.a
    public void f(i iVar, float f11, boolean z11) {
        float f12 = f61001l;
        if (f11 <= (-f12) || f11 >= f12) {
            int i11 = this.f61010i;
            if (i11 == -1) {
                this.f61010i = 0;
                this.f61009h[0] = f11;
                this.f61007f[0] = iVar.f61063c;
                this.f61008g[0] = -1;
                iVar.f61073m++;
                iVar.a(this.f61003b);
                this.f61002a++;
                if (this.f61012k) {
                    return;
                }
                int i12 = this.f61011j + 1;
                this.f61011j = i12;
                int[] iArr = this.f61007f;
                if (i12 >= iArr.length) {
                    this.f61012k = true;
                    this.f61011j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i13 = -1;
            for (int i14 = 0; i11 != -1 && i14 < this.f61002a; i14++) {
                int i15 = this.f61007f[i11];
                int i16 = iVar.f61063c;
                if (i15 == i16) {
                    float[] fArr = this.f61009h;
                    float f13 = fArr[i11] + f11;
                    float f14 = f61001l;
                    if (f13 > (-f14) && f13 < f14) {
                        f13 = 0.0f;
                    }
                    fArr[i11] = f13;
                    if (f13 == 0.0f) {
                        if (i11 == this.f61010i) {
                            this.f61010i = this.f61008g[i11];
                        } else {
                            int[] iArr2 = this.f61008g;
                            iArr2[i13] = iArr2[i11];
                        }
                        if (z11) {
                            iVar.d(this.f61003b);
                        }
                        if (this.f61012k) {
                            this.f61011j = i11;
                        }
                        iVar.f61073m--;
                        this.f61002a--;
                        return;
                    }
                    return;
                }
                if (i15 < i16) {
                    i13 = i11;
                }
                i11 = this.f61008g[i11];
            }
            int length = this.f61011j;
            int i17 = length + 1;
            if (this.f61012k) {
                int[] iArr3 = this.f61007f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i17;
            }
            int[] iArr4 = this.f61007f;
            if (length >= iArr4.length && this.f61002a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f61007f;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        length = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.f61007f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i19 = this.f61005d * 2;
                this.f61005d = i19;
                this.f61012k = false;
                this.f61011j = length - 1;
                this.f61009h = Arrays.copyOf(this.f61009h, i19);
                this.f61007f = Arrays.copyOf(this.f61007f, this.f61005d);
                this.f61008g = Arrays.copyOf(this.f61008g, this.f61005d);
            }
            this.f61007f[length] = iVar.f61063c;
            this.f61009h[length] = f11;
            if (i13 != -1) {
                int[] iArr7 = this.f61008g;
                iArr7[length] = iArr7[i13];
                iArr7[i13] = length;
            } else {
                this.f61008g[length] = this.f61010i;
                this.f61010i = length;
            }
            iVar.f61073m++;
            iVar.a(this.f61003b);
            this.f61002a++;
            if (!this.f61012k) {
                this.f61011j++;
            }
            int i21 = this.f61011j;
            int[] iArr8 = this.f61007f;
            if (i21 >= iArr8.length) {
                this.f61012k = true;
                this.f61011j = iArr8.length - 1;
            }
        }
    }

    @Override // p6.b.a
    public float g(b bVar, boolean z11) {
        float fD = d(bVar.f61013a);
        a(bVar.f61013a, z11);
        b.a aVar = bVar.f61017e;
        int iH = aVar.h();
        for (int i11 = 0; i11 < iH; i11++) {
            i iVarB = aVar.b(i11);
            f(iVarB, aVar.d(iVarB) * fD, z11);
        }
        return fD;
    }

    @Override // p6.b.a
    public int h() {
        return this.f61002a;
    }

    @Override // p6.b.a
    public final void i(i iVar, float f11) {
        if (f11 == 0.0f) {
            a(iVar, true);
            return;
        }
        int i11 = this.f61010i;
        if (i11 == -1) {
            this.f61010i = 0;
            this.f61009h[0] = f11;
            this.f61007f[0] = iVar.f61063c;
            this.f61008g[0] = -1;
            iVar.f61073m++;
            iVar.a(this.f61003b);
            this.f61002a++;
            if (this.f61012k) {
                return;
            }
            int i12 = this.f61011j + 1;
            this.f61011j = i12;
            int[] iArr = this.f61007f;
            if (i12 >= iArr.length) {
                this.f61012k = true;
                this.f61011j = iArr.length - 1;
                return;
            }
            return;
        }
        int i13 = -1;
        for (int i14 = 0; i11 != -1 && i14 < this.f61002a; i14++) {
            int i15 = this.f61007f[i11];
            int i16 = iVar.f61063c;
            if (i15 == i16) {
                this.f61009h[i11] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i11;
            }
            i11 = this.f61008g[i11];
        }
        int length = this.f61011j;
        int i17 = length + 1;
        if (this.f61012k) {
            int[] iArr2 = this.f61007f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i17;
        }
        int[] iArr3 = this.f61007f;
        if (length >= iArr3.length && this.f61002a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f61007f;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    length = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.f61007f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i19 = this.f61005d * 2;
            this.f61005d = i19;
            this.f61012k = false;
            this.f61011j = length - 1;
            this.f61009h = Arrays.copyOf(this.f61009h, i19);
            this.f61007f = Arrays.copyOf(this.f61007f, this.f61005d);
            this.f61008g = Arrays.copyOf(this.f61008g, this.f61005d);
        }
        this.f61007f[length] = iVar.f61063c;
        this.f61009h[length] = f11;
        if (i13 != -1) {
            int[] iArr6 = this.f61008g;
            iArr6[length] = iArr6[i13];
            iArr6[i13] = length;
        } else {
            this.f61008g[length] = this.f61010i;
            this.f61010i = length;
        }
        iVar.f61073m++;
        iVar.a(this.f61003b);
        int i21 = this.f61002a + 1;
        this.f61002a = i21;
        if (!this.f61012k) {
            this.f61011j++;
        }
        int[] iArr7 = this.f61007f;
        if (i21 >= iArr7.length) {
            this.f61012k = true;
        }
        if (this.f61011j >= iArr7.length) {
            this.f61012k = true;
            this.f61011j = iArr7.length - 1;
        }
    }

    @Override // p6.b.a
    public float j(int i11) {
        int i12 = this.f61010i;
        for (int i13 = 0; i12 != -1 && i13 < this.f61002a; i13++) {
            if (i13 == i11) {
                return this.f61009h[i12];
            }
            i12 = this.f61008g[i12];
        }
        return 0.0f;
    }

    @Override // p6.b.a
    public void k(float f11) {
        int i11 = this.f61010i;
        for (int i12 = 0; i11 != -1 && i12 < this.f61002a; i12++) {
            float[] fArr = this.f61009h;
            fArr[i11] = fArr[i11] / f11;
            i11 = this.f61008g[i11];
        }
    }

    public String toString() {
        int i11 = this.f61010i;
        String str = "";
        for (int i12 = 0; i11 != -1 && i12 < this.f61002a; i12++) {
            str = ((str + " -> ") + this.f61009h[i11] + " : ") + this.f61004c.f61022d[this.f61007f[i11]];
            i11 = this.f61008g[i11];
        }
        return str;
    }
}
