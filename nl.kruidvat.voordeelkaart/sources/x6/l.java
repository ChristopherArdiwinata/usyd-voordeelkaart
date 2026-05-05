package x6;

import w6.d;
import w6.e;
import x6.f;
import x6.p;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f86074k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86075a;

        static {
            int[] iArr = new int[p.b.values().length];
            f86075a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86075a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86075a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(w6.e eVar) {
        super(eVar);
        this.f86108h.f86062e = f.a.LEFT;
        this.f86109i.f86062e = f.a.RIGHT;
        this.f86106f = 0;
    }

    private void q(int[] iArr, int i11, int i12, int i13, int i14, float f11, int i15) {
        int i16 = i12 - i11;
        int i17 = i14 - i13;
        if (i15 != -1) {
            if (i15 == 0) {
                iArr[0] = (int) ((i17 * f11) + 0.5f);
                iArr[1] = i17;
                return;
            } else {
                if (i15 != 1) {
                    return;
                }
                iArr[0] = i16;
                iArr[1] = (int) ((i16 * f11) + 0.5f);
                return;
            }
        }
        int i18 = (int) ((i17 * f11) + 0.5f);
        int i19 = (int) ((i16 / f11) + 0.5f);
        if (i18 <= i16) {
            iArr[0] = i18;
            iArr[1] = i17;
        } else if (i19 <= i17) {
            iArr[0] = i16;
            iArr[1] = i19;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02ca  */
    @Override // x6.p, x6.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(x6.d r14) {
        /*
            Method dump skipped, instruction units count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.l.a(x6.d):void");
    }

    @Override // x6.p
    void d() {
        w6.e eVarN;
        w6.e eVarN2;
        w6.e eVar = this.f86102b;
        if (eVar.f83075a) {
            this.f86105e.d(eVar.a0());
        }
        if (this.f86105e.f86067j) {
            e.b bVar = this.f86104d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarN = this.f86102b.N()) != null && (eVarN.C() == e.b.FIXED || eVarN.C() == bVar2)) {
                b(this.f86108h, eVarN.f83083e.f86108h, this.f86102b.Q.f());
                b(this.f86109i, eVarN.f83083e.f86109i, -this.f86102b.S.f());
                return;
            }
        } else {
            e.b bVarC = this.f86102b.C();
            this.f86104d = bVarC;
            if (bVarC != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (bVarC == bVar3 && (eVarN2 = this.f86102b.N()) != null && (eVarN2.C() == e.b.FIXED || eVarN2.C() == bVar3)) {
                    int iA0 = (eVarN2.a0() - this.f86102b.Q.f()) - this.f86102b.S.f();
                    b(this.f86108h, eVarN2.f83083e.f86108h, this.f86102b.Q.f());
                    b(this.f86109i, eVarN2.f83083e.f86109i, -this.f86102b.S.f());
                    this.f86105e.d(iA0);
                    return;
                }
                if (this.f86104d == e.b.FIXED) {
                    this.f86105e.d(this.f86102b.a0());
                }
            }
        }
        g gVar = this.f86105e;
        if (gVar.f86067j) {
            w6.e eVar2 = this.f86102b;
            if (eVar2.f83075a) {
                w6.d[] dVarArr = eVar2.Y;
                w6.d dVar = dVarArr[0];
                w6.d dVar2 = dVar.f83071f;
                if (dVar2 != null && dVarArr[1].f83071f != null) {
                    if (eVar2.m0()) {
                        this.f86108h.f86063f = this.f86102b.Y[0].f();
                        this.f86109i.f86063f = -this.f86102b.Y[1].f();
                        return;
                    }
                    f fVarH = h(this.f86102b.Y[0]);
                    if (fVarH != null) {
                        b(this.f86108h, fVarH, this.f86102b.Y[0].f());
                    }
                    f fVarH2 = h(this.f86102b.Y[1]);
                    if (fVarH2 != null) {
                        b(this.f86109i, fVarH2, -this.f86102b.Y[1].f());
                    }
                    this.f86108h.f86059b = true;
                    this.f86109i.f86059b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f86108h, fVarH3, this.f86102b.Y[0].f());
                        b(this.f86109i, this.f86108h, this.f86105e.f86064g);
                        return;
                    }
                    return;
                }
                w6.d dVar3 = dVarArr[1];
                if (dVar3.f83071f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f86109i, fVarH4, -this.f86102b.Y[1].f());
                        b(this.f86108h, this.f86109i, -this.f86105e.f86064g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof w6.i) || eVar2.N() == null || this.f86102b.q(d.a.CENTER).f83071f != null) {
                    return;
                }
                b(this.f86108h, this.f86102b.N().f83083e.f86108h, this.f86102b.b0());
                b(this.f86109i, this.f86108h, this.f86105e.f86064g);
                return;
            }
        }
        if (this.f86104d == e.b.MATCH_CONSTRAINT) {
            w6.e eVar3 = this.f86102b;
            int i11 = eVar3.f83119w;
            if (i11 == 2) {
                w6.e eVarN3 = eVar3.N();
                if (eVarN3 != null) {
                    g gVar2 = eVarN3.f83085f.f86105e;
                    this.f86105e.f86069l.add(gVar2);
                    gVar2.f86068k.add(this.f86105e);
                    g gVar3 = this.f86105e;
                    gVar3.f86059b = true;
                    gVar3.f86068k.add(this.f86108h);
                    this.f86105e.f86068k.add(this.f86109i);
                }
            } else if (i11 == 3) {
                if (eVar3.f83121x == 3) {
                    this.f86108h.f86058a = this;
                    this.f86109i.f86058a = this;
                    n nVar = eVar3.f83085f;
                    nVar.f86108h.f86058a = this;
                    nVar.f86109i.f86058a = this;
                    gVar.f86058a = this;
                    if (eVar3.o0()) {
                        this.f86105e.f86069l.add(this.f86102b.f83085f.f86105e);
                        this.f86102b.f83085f.f86105e.f86068k.add(this.f86105e);
                        n nVar2 = this.f86102b.f83085f;
                        nVar2.f86105e.f86058a = this;
                        this.f86105e.f86069l.add(nVar2.f86108h);
                        this.f86105e.f86069l.add(this.f86102b.f83085f.f86109i);
                        this.f86102b.f83085f.f86108h.f86068k.add(this.f86105e);
                        this.f86102b.f83085f.f86109i.f86068k.add(this.f86105e);
                    } else if (this.f86102b.m0()) {
                        this.f86102b.f83085f.f86105e.f86069l.add(this.f86105e);
                        this.f86105e.f86068k.add(this.f86102b.f83085f.f86105e);
                    } else {
                        this.f86102b.f83085f.f86105e.f86069l.add(this.f86105e);
                    }
                } else {
                    g gVar4 = eVar3.f83085f.f86105e;
                    gVar.f86069l.add(gVar4);
                    gVar4.f86068k.add(this.f86105e);
                    this.f86102b.f83085f.f86108h.f86068k.add(this.f86105e);
                    this.f86102b.f83085f.f86109i.f86068k.add(this.f86105e);
                    g gVar5 = this.f86105e;
                    gVar5.f86059b = true;
                    gVar5.f86068k.add(this.f86108h);
                    this.f86105e.f86068k.add(this.f86109i);
                    this.f86108h.f86069l.add(this.f86105e);
                    this.f86109i.f86069l.add(this.f86105e);
                }
            }
        }
        w6.e eVar4 = this.f86102b;
        w6.d[] dVarArr2 = eVar4.Y;
        w6.d dVar4 = dVarArr2[0];
        w6.d dVar5 = dVar4.f83071f;
        if (dVar5 != null && dVarArr2[1].f83071f != null) {
            if (eVar4.m0()) {
                this.f86108h.f86063f = this.f86102b.Y[0].f();
                this.f86109i.f86063f = -this.f86102b.Y[1].f();
                return;
            }
            f fVarH5 = h(this.f86102b.Y[0]);
            f fVarH6 = h(this.f86102b.Y[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f86110j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f86108h, fVarH7, this.f86102b.Y[0].f());
                c(this.f86109i, this.f86108h, 1, this.f86105e);
                return;
            }
            return;
        }
        w6.d dVar6 = dVarArr2[1];
        if (dVar6.f83071f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f86109i, fVarH8, -this.f86102b.Y[1].f());
                c(this.f86108h, this.f86109i, -1, this.f86105e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof w6.i) || eVar4.N() == null) {
            return;
        }
        b(this.f86108h, this.f86102b.N().f83083e.f86108h, this.f86102b.b0());
        c(this.f86109i, this.f86108h, 1, this.f86105e);
    }

    @Override // x6.p
    public void e() {
        f fVar = this.f86108h;
        if (fVar.f86067j) {
            this.f86102b.t1(fVar.f86064g);
        }
    }

    @Override // x6.p
    void f() {
        this.f86103c = null;
        this.f86108h.c();
        this.f86109i.c();
        this.f86105e.c();
        this.f86107g = false;
    }

    @Override // x6.p
    boolean m() {
        return this.f86104d != e.b.MATCH_CONSTRAINT || this.f86102b.f83119w == 0;
    }

    void r() {
        this.f86107g = false;
        this.f86108h.c();
        this.f86108h.f86067j = false;
        this.f86109i.c();
        this.f86109i.f86067j = false;
        this.f86105e.f86067j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f86102b.v();
    }
}
