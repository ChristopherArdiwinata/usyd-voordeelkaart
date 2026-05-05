package p6;

import java.util.Arrays;
import java.util.HashMap;
import p6.i;
import w6.d;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f61023s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f61024t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f61025u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f61026v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f61027w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f61028x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f61029y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f61034e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final c f61044o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f61047r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f61030a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f61031b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f61032c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap<String, i> f61033d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61035f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61036g = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f61038i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f61039j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean[] f61040k = new boolean[32];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f61041l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f61042m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f61043n = 32;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i[] f61045p = new i[1000];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61046q = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    p6.b[] f61037h = new p6.b[32];

    /* JADX INFO: compiled from: LinearSystem.java */
    interface a {
        void a(i iVar);

        void b(a aVar);

        i c(d dVar, boolean[] zArr);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: LinearSystem.java */
    static class b extends p6.b {
        b(c cVar) {
            this.f61017e = new j(this, cVar);
        }
    }

    public d() {
        D();
        c cVar = new c();
        this.f61044o = cVar;
        this.f61034e = new h(cVar);
        if (f61027w) {
            this.f61047r = new b(cVar);
        } else {
            this.f61047r = new p6.b(cVar);
        }
    }

    private int C(a aVar, boolean z11) {
        for (int i11 = 0; i11 < this.f61041l; i11++) {
            this.f61040k[i11] = false;
        }
        boolean z12 = false;
        int i12 = 0;
        while (!z12) {
            i12++;
            if (i12 < this.f61041l * 2) {
                if (aVar.getKey() != null) {
                    this.f61040k[aVar.getKey().f61063c] = true;
                }
                i iVarC = aVar.c(this, this.f61040k);
                if (iVarC != null) {
                    boolean[] zArr = this.f61040k;
                    int i13 = iVarC.f61063c;
                    if (!zArr[i13]) {
                        zArr[i13] = true;
                    }
                }
                if (iVarC != null) {
                    float f11 = Float.MAX_VALUE;
                    int i14 = -1;
                    for (int i15 = 0; i15 < this.f61042m; i15++) {
                        p6.b bVar = this.f61037h[i15];
                        if (bVar.f61013a.f61070j != i.a.UNRESTRICTED && !bVar.f61018f && bVar.t(iVarC)) {
                            float fD = bVar.f61017e.d(iVarC);
                            if (fD < 0.0f) {
                                float f12 = (-bVar.f61014b) / fD;
                                if (f12 < f11) {
                                    i14 = i15;
                                    f11 = f12;
                                }
                            }
                        }
                    }
                    if (i14 > -1) {
                        p6.b bVar2 = this.f61037h[i14];
                        bVar2.f61013a.f61064d = -1;
                        bVar2.x(iVarC);
                        i iVar = bVar2.f61013a;
                        iVar.f61064d = i14;
                        iVar.k(this, bVar2);
                    }
                } else {
                    z12 = true;
                }
            }
            return i12;
        }
        return i12;
    }

    private void D() {
        int i11 = 0;
        if (f61027w) {
            while (i11 < this.f61042m) {
                p6.b bVar = this.f61037h[i11];
                if (bVar != null) {
                    this.f61044o.f61019a.a(bVar);
                }
                this.f61037h[i11] = null;
                i11++;
            }
            return;
        }
        while (i11 < this.f61042m) {
            p6.b bVar2 = this.f61037h[i11];
            if (bVar2 != null) {
                this.f61044o.f61020b.a(bVar2);
            }
            this.f61037h[i11] = null;
            i11++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarB = this.f61044o.f61021c.b();
        if (iVarB == null) {
            iVarB = new i(aVar, str);
            iVarB.j(aVar, str);
        } else {
            iVarB.h();
            iVarB.j(aVar, str);
        }
        int i11 = this.f61046q;
        int i12 = this.f61030a;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            this.f61030a = i13;
            this.f61045p = (i[]) Arrays.copyOf(this.f61045p, i13);
        }
        i[] iVarArr = this.f61045p;
        int i14 = this.f61046q;
        this.f61046q = i14 + 1;
        iVarArr[i14] = iVarB;
        return iVarB;
    }

    private void l(p6.b bVar) {
        int i11;
        if (f61025u && bVar.f61018f) {
            bVar.f61013a.i(this, bVar.f61014b);
        } else {
            p6.b[] bVarArr = this.f61037h;
            int i12 = this.f61042m;
            bVarArr[i12] = bVar;
            i iVar = bVar.f61013a;
            iVar.f61064d = i12;
            this.f61042m = i12 + 1;
            iVar.k(this, bVar);
        }
        if (f61025u && this.f61031b) {
            int i13 = 0;
            while (i13 < this.f61042m) {
                if (this.f61037h[i13] == null) {
                    System.out.println("WTF");
                }
                p6.b bVar2 = this.f61037h[i13];
                if (bVar2 != null && bVar2.f61018f) {
                    bVar2.f61013a.i(this, bVar2.f61014b);
                    if (f61027w) {
                        this.f61044o.f61019a.a(bVar2);
                    } else {
                        this.f61044o.f61020b.a(bVar2);
                    }
                    this.f61037h[i13] = null;
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        i11 = this.f61042m;
                        if (i14 >= i11) {
                            break;
                        }
                        p6.b[] bVarArr2 = this.f61037h;
                        int i16 = i14 - 1;
                        p6.b bVar3 = bVarArr2[i14];
                        bVarArr2[i16] = bVar3;
                        i iVar2 = bVar3.f61013a;
                        if (iVar2.f61064d == i14) {
                            iVar2.f61064d = i16;
                        }
                        i15 = i14;
                        i14++;
                    }
                    if (i15 < i11) {
                        this.f61037h[i15] = null;
                    }
                    this.f61042m = i11 - 1;
                    i13--;
                }
                i13++;
            }
            this.f61031b = false;
        }
    }

    private void n() {
        for (int i11 = 0; i11 < this.f61042m; i11++) {
            p6.b bVar = this.f61037h[i11];
            bVar.f61013a.f61066f = bVar.f61014b;
        }
    }

    public static p6.b s(d dVar, i iVar, i iVar2, float f11) {
        return dVar.r().j(iVar, iVar2, f11);
    }

    private int u(a aVar) throws Exception {
        float f11;
        float f12;
        for (int i11 = 0; i11 < this.f61042m; i11++) {
            p6.b bVar = this.f61037h[i11];
            if (bVar.f61013a.f61070j != i.a.UNRESTRICTED) {
                float f13 = 0.0f;
                if (bVar.f61014b < 0.0f) {
                    boolean z11 = false;
                    int i12 = 0;
                    while (!z11) {
                        i12++;
                        float f14 = Float.MAX_VALUE;
                        int i13 = 0;
                        int i14 = -1;
                        int i15 = -1;
                        int i16 = 0;
                        while (true) {
                            if (i13 >= this.f61042m) {
                                break;
                            }
                            p6.b bVar2 = this.f61037h[i13];
                            if (bVar2.f61013a.f61070j == i.a.UNRESTRICTED || bVar2.f61018f || bVar2.f61014b >= f13) {
                                f11 = f13;
                            } else if (f61026v) {
                                int iH = bVar2.f61017e.h();
                                int i17 = 0;
                                while (i17 < iH) {
                                    i iVarB = bVar2.f61017e.b(i17);
                                    float fD = bVar2.f61017e.d(iVarB);
                                    if (fD <= f13) {
                                        f12 = f13;
                                    } else {
                                        f12 = f13;
                                        for (int i18 = 0; i18 < 9; i18++) {
                                            float f15 = iVarB.f61068h[i18] / fD;
                                            if ((f15 < f14 && i18 == i16) || i18 > i16) {
                                                i16 = i18;
                                                i15 = iVarB.f61063c;
                                                i14 = i13;
                                                f14 = f15;
                                            }
                                        }
                                    }
                                    i17++;
                                    f13 = f12;
                                }
                                f11 = f13;
                            } else {
                                f11 = f13;
                                for (int i19 = 1; i19 < this.f61041l; i19++) {
                                    i iVar = this.f61044o.f61022d[i19];
                                    float fD2 = bVar2.f61017e.d(iVar);
                                    if (fD2 > f11) {
                                        for (int i21 = 0; i21 < 9; i21++) {
                                            float f16 = iVar.f61068h[i21] / fD2;
                                            if ((f16 < f14 && i21 == i16) || i21 > i16) {
                                                i16 = i21;
                                                i14 = i13;
                                                i15 = i19;
                                                f14 = f16;
                                            }
                                        }
                                    }
                                }
                            }
                            i13++;
                            f13 = f11;
                        }
                        float f17 = f13;
                        if (i14 != -1) {
                            p6.b bVar3 = this.f61037h[i14];
                            bVar3.f61013a.f61064d = -1;
                            bVar3.x(this.f61044o.f61022d[i15]);
                            i iVar2 = bVar3.f61013a;
                            iVar2.f61064d = i14;
                            iVar2.k(this, bVar3);
                        } else {
                            z11 = true;
                        }
                        if (i12 > this.f61041l / 2) {
                            z11 = true;
                        }
                        f13 = f17;
                    }
                    return i12;
                }
            }
        }
        return 0;
    }

    public static e x() {
        return null;
    }

    private void z() {
        int i11 = this.f61035f * 2;
        this.f61035f = i11;
        this.f61037h = (p6.b[]) Arrays.copyOf(this.f61037h, i11);
        c cVar = this.f61044o;
        cVar.f61022d = (i[]) Arrays.copyOf(cVar.f61022d, this.f61035f);
        int i12 = this.f61035f;
        this.f61040k = new boolean[i12];
        this.f61036g = i12;
        this.f61043n = i12;
    }

    public void A() throws Exception {
        if (this.f61034e.isEmpty()) {
            n();
            return;
        }
        if (!this.f61038i && !this.f61039j) {
            B(this.f61034e);
            return;
        }
        for (int i11 = 0; i11 < this.f61042m; i11++) {
            if (!this.f61037h[i11].f61018f) {
                B(this.f61034e);
                return;
            }
        }
        n();
    }

    void B(a aVar) throws Exception {
        u(aVar);
        C(aVar, false);
        n();
    }

    public void E() {
        c cVar;
        int i11 = 0;
        while (true) {
            cVar = this.f61044o;
            i[] iVarArr = cVar.f61022d;
            if (i11 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i11];
            if (iVar != null) {
                iVar.h();
            }
            i11++;
        }
        cVar.f61021c.c(this.f61045p, this.f61046q);
        this.f61046q = 0;
        Arrays.fill(this.f61044o.f61022d, (Object) null);
        HashMap<String, i> map = this.f61033d;
        if (map != null) {
            map.clear();
        }
        this.f61032c = 0;
        this.f61034e.clear();
        this.f61041l = 1;
        for (int i12 = 0; i12 < this.f61042m; i12++) {
            p6.b bVar = this.f61037h[i12];
            if (bVar != null) {
                bVar.f61015c = false;
            }
        }
        D();
        this.f61042m = 0;
        if (f61027w) {
            this.f61047r = new b(this.f61044o);
        } else {
            this.f61047r = new p6.b(this.f61044o);
        }
    }

    public void b(w6.e eVar, w6.e eVar2, float f11, int i11) {
        d.a aVar = d.a.LEFT;
        i iVarQ = q(eVar.q(aVar));
        d.a aVar2 = d.a.TOP;
        i iVarQ2 = q(eVar.q(aVar2));
        d.a aVar3 = d.a.RIGHT;
        i iVarQ3 = q(eVar.q(aVar3));
        d.a aVar4 = d.a.BOTTOM;
        i iVarQ4 = q(eVar.q(aVar4));
        i iVarQ5 = q(eVar2.q(aVar));
        i iVarQ6 = q(eVar2.q(aVar2));
        i iVarQ7 = q(eVar2.q(aVar3));
        i iVarQ8 = q(eVar2.q(aVar4));
        p6.b bVarR = r();
        double d11 = f11;
        double d12 = i11;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d11) * d12));
        d(bVarR);
        p6.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d11) * d12));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i11, float f11, i iVar3, i iVar4, int i12, int i13) {
        p6.b bVarR = r();
        bVarR.h(iVar, iVar2, i11, f11, iVar3, iVar4, i12);
        if (i13 != 8) {
            bVarR.d(this, i13);
        }
        d(bVarR);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(p6.b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L4
            goto L8a
        L4:
            int r0 = r5.f61042m
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f61043n
            if (r0 >= r2) goto L13
            int r0 = r5.f61041l
            int r0 = r0 + r1
            int r2 = r5.f61036g
            if (r0 < r2) goto L16
        L13:
            r5.z()
        L16:
            boolean r0 = r6.f61018f
            r2 = 0
            if (r0 != 0) goto L85
            r6.D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L25
            goto L8a
        L25:
            r6.r()
            boolean r0 = r6.f(r5)
            if (r0 == 0) goto L7c
            p6.i r0 = r5.p()
            r6.f61013a = r0
            int r3 = r5.f61042m
            r5.l(r6)
            int r4 = r5.f61042m
            int r3 = r3 + r1
            if (r4 != r3) goto L7c
            p6.d$a r2 = r5.f61047r
            r2.b(r6)
            p6.d$a r2 = r5.f61047r
            r5.C(r2, r1)
            int r2 = r0.f61064d
            r3 = -1
            if (r2 != r3) goto L7d
            p6.i r2 = r6.f61013a
            if (r2 != r0) goto L5a
            p6.i r0 = r6.v(r0)
            if (r0 == 0) goto L5a
            r6.x(r0)
        L5a:
            boolean r0 = r6.f61018f
            if (r0 != 0) goto L63
            p6.i r0 = r6.f61013a
            r0.k(r5, r6)
        L63:
            boolean r0 = p6.d.f61027w
            if (r0 == 0) goto L6f
            p6.c r0 = r5.f61044o
            p6.f<p6.b> r0 = r0.f61019a
            r0.a(r6)
            goto L76
        L6f:
            p6.c r0 = r5.f61044o
            p6.f<p6.b> r0 = r0.f61020b
            r0.a(r6)
        L76:
            int r0 = r5.f61042m
            int r0 = r0 - r1
            r5.f61042m = r0
            goto L7d
        L7c:
            r1 = r2
        L7d:
            boolean r0 = r6.s()
            if (r0 != 0) goto L84
            goto L8a
        L84:
            r2 = r1
        L85:
            if (r2 != 0) goto L8a
            r5.l(r6)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p6.d.d(p6.b):void");
    }

    public p6.b e(i iVar, i iVar2, int i11, int i12) {
        if (f61024t && i12 == 8 && iVar2.f61067g && iVar.f61064d == -1) {
            iVar.i(this, iVar2.f61066f + i11);
            return null;
        }
        p6.b bVarR = r();
        bVarR.n(iVar, iVar2, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i11) {
        if (f61024t && iVar.f61064d == -1) {
            float f11 = i11;
            iVar.i(this, f11);
            for (int i12 = 0; i12 < this.f61032c + 1; i12++) {
                i iVar2 = this.f61044o.f61022d[i12];
                if (iVar2 != null && iVar2.f61074n && iVar2.f61075o == iVar.f61063c) {
                    iVar2.i(this, iVar2.f61076p + f11);
                }
            }
            return;
        }
        int i13 = iVar.f61064d;
        if (i13 == -1) {
            p6.b bVarR = r();
            bVarR.i(iVar, i11);
            d(bVarR);
            return;
        }
        p6.b bVar = this.f61037h[i13];
        if (bVar.f61018f) {
            bVar.f61014b = i11;
            return;
        }
        if (bVar.f61017e.h() == 0) {
            bVar.f61018f = true;
            bVar.f61014b = i11;
        } else {
            p6.b bVarR2 = r();
            bVarR2.m(iVar, i11);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i11, boolean z11) {
        p6.b bVarR = r();
        i iVarT = t();
        iVarT.f61065e = 0;
        bVarR.o(iVar, iVar2, iVarT, i11);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i11, int i12) {
        p6.b bVarR = r();
        i iVarT = t();
        iVarT.f61065e = 0;
        bVarR.o(iVar, iVar2, iVarT, i11);
        if (i12 != 8) {
            m(bVarR, (int) (bVarR.f61017e.d(iVarT) * (-1.0f)), i12);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i11, boolean z11) {
        p6.b bVarR = r();
        i iVarT = t();
        iVarT.f61065e = 0;
        bVarR.p(iVar, iVar2, iVarT, i11);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i11, int i12) {
        p6.b bVarR = r();
        i iVarT = t();
        iVarT.f61065e = 0;
        bVarR.p(iVar, iVar2, iVarT, i11);
        if (i12 != 8) {
            m(bVarR, (int) (bVarR.f61017e.d(iVarT) * (-1.0f)), i12);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f11, int i11) {
        p6.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f11);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
    }

    void m(p6.b bVar, int i11, int i12) {
        bVar.e(o(i12, null), i11);
    }

    public i o(int i11, String str) {
        if (this.f61041l + 1 >= this.f61036g) {
            z();
        }
        i iVarA = a(i.a.ERROR, str);
        int i12 = this.f61032c + 1;
        this.f61032c = i12;
        this.f61041l++;
        iVarA.f61063c = i12;
        iVarA.f61065e = i11;
        this.f61044o.f61022d[i12] = iVarA;
        this.f61034e.a(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f61041l + 1 >= this.f61036g) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i11 = this.f61032c + 1;
        this.f61032c = i11;
        this.f61041l++;
        iVarA.f61063c = i11;
        this.f61044o.f61022d[i11] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarI = null;
        if (obj == null) {
            return null;
        }
        if (this.f61041l + 1 >= this.f61036g) {
            z();
        }
        if (obj instanceof w6.d) {
            w6.d dVar = (w6.d) obj;
            iVarI = dVar.i();
            if (iVarI == null) {
                dVar.s(this.f61044o);
                iVarI = dVar.i();
            }
            int i11 = iVarI.f61063c;
            if (i11 != -1 && i11 <= this.f61032c && this.f61044o.f61022d[i11] != null) {
                return iVarI;
            }
            if (i11 != -1) {
                iVarI.h();
            }
            int i12 = this.f61032c + 1;
            this.f61032c = i12;
            this.f61041l++;
            iVarI.f61063c = i12;
            iVarI.f61070j = i.a.UNRESTRICTED;
            this.f61044o.f61022d[i12] = iVarI;
        }
        return iVarI;
    }

    public p6.b r() {
        p6.b bVarB;
        if (f61027w) {
            bVarB = this.f61044o.f61019a.b();
            if (bVarB == null) {
                bVarB = new b(this.f61044o);
                f61029y++;
            } else {
                bVarB.y();
            }
        } else {
            bVarB = this.f61044o.f61020b.b();
            if (bVarB == null) {
                bVarB = new p6.b(this.f61044o);
                f61028x++;
            } else {
                bVarB.y();
            }
        }
        i.c();
        return bVarB;
    }

    public i t() {
        if (this.f61041l + 1 >= this.f61036g) {
            z();
        }
        i iVarA = a(i.a.SLACK, null);
        int i11 = this.f61032c + 1;
        this.f61032c = i11;
        this.f61041l++;
        iVarA.f61063c = i11;
        this.f61044o.f61022d[i11] = iVarA;
        return iVarA;
    }

    public c w() {
        return this.f61044o;
    }

    public int y(Object obj) {
        i iVarI = ((w6.d) obj).i();
        if (iVarI != null) {
            return (int) (iVarI.f61066f + 0.5f);
        }
        return 0;
    }

    public void v(e eVar) {
    }
}
