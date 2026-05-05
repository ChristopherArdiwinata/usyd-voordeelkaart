package p6;

import java.util.Arrays;
import java.util.Comparator;
import p6.b;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends p6.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f61051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f61052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f61053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f61054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f61055l;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f61063c - iVar2.f61063c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f61057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f61058b;

        b(h hVar) {
            this.f61058b = hVar;
        }

        public boolean a(i iVar, float f11) {
            boolean z11 = true;
            if (!this.f61057a.f61061a) {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f12 = iVar.f61069i[i11];
                    if (f12 != 0.0f) {
                        float f13 = f12 * f11;
                        if (Math.abs(f13) < 1.0E-4f) {
                            f13 = 0.0f;
                        }
                        this.f61057a.f61069i[i11] = f13;
                    } else {
                        this.f61057a.f61069i[i11] = 0.0f;
                    }
                }
                return true;
            }
            for (int i12 = 0; i12 < 9; i12++) {
                float[] fArr = this.f61057a.f61069i;
                float f14 = fArr[i12] + (iVar.f61069i[i12] * f11);
                fArr[i12] = f14;
                if (Math.abs(f14) < 1.0E-4f) {
                    this.f61057a.f61069i[i12] = 0.0f;
                } else {
                    z11 = false;
                }
            }
            if (z11) {
                h.this.G(this.f61057a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f61057a = iVar;
        }

        public final boolean c() {
            for (int i11 = 8; i11 >= 0; i11--) {
                float f11 = this.f61057a.f61069i[i11];
                if (f11 > 0.0f) {
                    return false;
                }
                if (f11 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            int i11 = 8;
            while (true) {
                if (i11 < 0) {
                    break;
                }
                float f11 = iVar.f61069i[i11];
                float f12 = this.f61057a.f61069i[i11];
                if (f12 == f11) {
                    i11--;
                } else if (f12 < f11) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f61057a.f61069i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f61057a != null) {
                for (int i11 = 0; i11 < 9; i11++) {
                    str = str + this.f61057a.f61069i[i11] + " ";
                }
            }
            return str + "] " + this.f61057a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f61050g = 128;
        this.f61051h = new i[128];
        this.f61052i = new i[128];
        this.f61053j = 0;
        this.f61054k = new b(this);
        this.f61055l = cVar;
    }

    private void F(i iVar) {
        int i11;
        int i12 = this.f61053j + 1;
        i[] iVarArr = this.f61051h;
        if (i12 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f61051h = iVarArr2;
            this.f61052i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f61051h;
        int i13 = this.f61053j;
        iVarArr3[i13] = iVar;
        int i14 = i13 + 1;
        this.f61053j = i14;
        if (i14 > 1 && iVarArr3[i13].f61063c > iVar.f61063c) {
            int i15 = 0;
            while (true) {
                i11 = this.f61053j;
                if (i15 >= i11) {
                    break;
                }
                this.f61052i[i15] = this.f61051h[i15];
                i15++;
            }
            Arrays.sort(this.f61052i, 0, i11, new a());
            for (int i16 = 0; i16 < this.f61053j; i16++) {
                this.f61051h[i16] = this.f61052i[i16];
            }
        }
        iVar.f61061a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(i iVar) {
        int i11 = 0;
        while (i11 < this.f61053j) {
            if (this.f61051h[i11] == iVar) {
                while (true) {
                    int i12 = this.f61053j;
                    if (i11 >= i12 - 1) {
                        this.f61053j = i12 - 1;
                        iVar.f61061a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f61051h;
                        int i13 = i11 + 1;
                        iVarArr[i11] = iVarArr[i13];
                        i11 = i13;
                    }
                }
            } else {
                i11++;
            }
        }
    }

    @Override // p6.b
    public void B(d dVar, p6.b bVar, boolean z11) {
        i iVar = bVar.f61013a;
        if (iVar == null) {
            return;
        }
        b.a aVar = bVar.f61017e;
        int iH = aVar.h();
        for (int i11 = 0; i11 < iH; i11++) {
            i iVarB = aVar.b(i11);
            float fJ = aVar.j(i11);
            this.f61054k.b(iVarB);
            if (this.f61054k.a(iVar, fJ)) {
                F(iVarB);
            }
            this.f61014b += bVar.f61014b * fJ;
        }
        G(iVar);
    }

    @Override // p6.b, p6.d.a
    public void a(i iVar) {
        this.f61054k.b(iVar);
        this.f61054k.e();
        iVar.f61069i[iVar.f61065e] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // p6.b, p6.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p6.i c(p6.d r5, boolean[] r6) {
        /*
            r4 = this;
            r5 = -1
            r0 = 0
            r1 = r5
        L3:
            int r2 = r4.f61053j
            if (r0 >= r2) goto L32
            p6.i[] r2 = r4.f61051h
            r2 = r2[r0]
            int r3 = r2.f61063c
            boolean r3 = r6[r3]
            if (r3 == 0) goto L12
            goto L2f
        L12:
            p6.h$b r3 = r4.f61054k
            r3.b(r2)
            if (r1 != r5) goto L22
            p6.h$b r2 = r4.f61054k
            boolean r2 = r2.c()
            if (r2 == 0) goto L2f
            goto L2e
        L22:
            p6.h$b r2 = r4.f61054k
            p6.i[] r3 = r4.f61051h
            r3 = r3[r1]
            boolean r2 = r2.d(r3)
            if (r2 == 0) goto L2f
        L2e:
            r1 = r0
        L2f:
            int r0 = r0 + 1
            goto L3
        L32:
            if (r1 != r5) goto L36
            r5 = 0
            return r5
        L36:
            p6.i[] r5 = r4.f61051h
            r5 = r5[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p6.h.c(p6.d, boolean[]):p6.i");
    }

    @Override // p6.b, p6.d.a
    public void clear() {
        this.f61053j = 0;
        this.f61014b = 0.0f;
    }

    @Override // p6.b, p6.d.a
    public boolean isEmpty() {
        return this.f61053j == 0;
    }

    @Override // p6.b
    public String toString() {
        String str = " goal -> (" + this.f61014b + ") : ";
        for (int i11 = 0; i11 < this.f61053j; i11++) {
            this.f61054k.b(this.f61051h[i11]);
            str = str + this.f61054k + " ";
        }
        return str;
    }
}
