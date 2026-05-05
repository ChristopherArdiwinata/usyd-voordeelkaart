package x6;

import w6.d;
import w6.e;
import x6.f;
import x6.p;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f86084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f86085l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86086a;

        static {
            int[] iArr = new int[p.b.values().length];
            f86086a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86086a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86086a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(w6.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f86084k = fVar;
        this.f86085l = null;
        this.f86108h.f86062e = f.a.TOP;
        this.f86109i.f86062e = f.a.BOTTOM;
        fVar.f86062e = f.a.BASELINE;
        this.f86106f = 1;
    }

    @Override // x6.p, x6.d
    public void a(d dVar) {
        float f11;
        float fX;
        float fX2;
        int i11;
        int i12 = a.f86086a[this.f86110j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            w6.e eVar = this.f86102b;
            n(dVar, eVar.R, eVar.T, 1);
            return;
        }
        g gVar = this.f86105e;
        if (gVar.f86060c && !gVar.f86067j && this.f86104d == e.b.MATCH_CONSTRAINT) {
            w6.e eVar2 = this.f86102b;
            int i13 = eVar2.f83121x;
            if (i13 == 2) {
                w6.e eVarN = eVar2.N();
                if (eVarN != null) {
                    if (eVarN.f83085f.f86105e.f86067j) {
                        this.f86105e.d((int) ((r7.f86064g * this.f86102b.E) + 0.5f));
                    }
                }
            } else if (i13 == 3 && eVar2.f83083e.f86105e.f86067j) {
                int iY = eVar2.y();
                if (iY == -1) {
                    w6.e eVar3 = this.f86102b;
                    f11 = eVar3.f83083e.f86105e.f86064g;
                    fX = eVar3.x();
                } else if (iY == 0) {
                    fX2 = r7.f83083e.f86105e.f86064g * this.f86102b.x();
                    i11 = (int) (fX2 + 0.5f);
                    this.f86105e.d(i11);
                } else if (iY != 1) {
                    i11 = 0;
                    this.f86105e.d(i11);
                } else {
                    w6.e eVar4 = this.f86102b;
                    f11 = eVar4.f83083e.f86105e.f86064g;
                    fX = eVar4.x();
                }
                fX2 = f11 / fX;
                i11 = (int) (fX2 + 0.5f);
                this.f86105e.d(i11);
            }
        }
        f fVar = this.f86108h;
        if (fVar.f86060c) {
            f fVar2 = this.f86109i;
            if (fVar2.f86060c) {
                if (fVar.f86067j && fVar2.f86067j && this.f86105e.f86067j) {
                    return;
                }
                if (!this.f86105e.f86067j && this.f86104d == e.b.MATCH_CONSTRAINT) {
                    w6.e eVar5 = this.f86102b;
                    if (eVar5.f83119w == 0 && !eVar5.o0()) {
                        f fVar3 = this.f86108h.f86069l.get(0);
                        f fVar4 = this.f86109i.f86069l.get(0);
                        int i14 = fVar3.f86064g;
                        f fVar5 = this.f86108h;
                        int i15 = i14 + fVar5.f86063f;
                        int i16 = fVar4.f86064g + this.f86109i.f86063f;
                        fVar5.d(i15);
                        this.f86109i.d(i16);
                        this.f86105e.d(i16 - i15);
                        return;
                    }
                }
                if (!this.f86105e.f86067j && this.f86104d == e.b.MATCH_CONSTRAINT && this.f86101a == 1 && this.f86108h.f86069l.size() > 0 && this.f86109i.f86069l.size() > 0) {
                    f fVar6 = this.f86108h.f86069l.get(0);
                    int i17 = (this.f86109i.f86069l.get(0).f86064g + this.f86109i.f86063f) - (fVar6.f86064g + this.f86108h.f86063f);
                    g gVar2 = this.f86105e;
                    int i18 = gVar2.f86070m;
                    if (i17 < i18) {
                        gVar2.d(i17);
                    } else {
                        gVar2.d(i18);
                    }
                }
                if (this.f86105e.f86067j && this.f86108h.f86069l.size() > 0 && this.f86109i.f86069l.size() > 0) {
                    f fVar7 = this.f86108h.f86069l.get(0);
                    f fVar8 = this.f86109i.f86069l.get(0);
                    int i19 = fVar7.f86064g + this.f86108h.f86063f;
                    int i21 = fVar8.f86064g + this.f86109i.f86063f;
                    float fV = this.f86102b.V();
                    if (fVar7 == fVar8) {
                        i19 = fVar7.f86064g;
                        i21 = fVar8.f86064g;
                        fV = 0.5f;
                    }
                    this.f86108h.d((int) (i19 + 0.5f + (((i21 - i19) - this.f86105e.f86064g) * fV)));
                    this.f86109i.d(this.f86108h.f86064g + this.f86105e.f86064g);
                }
            }
        }
    }

    @Override // x6.p
    void d() {
        w6.e eVarN;
        w6.e eVarN2;
        w6.e eVar = this.f86102b;
        if (eVar.f83075a) {
            this.f86105e.d(eVar.z());
        }
        if (!this.f86105e.f86067j) {
            this.f86104d = this.f86102b.X();
            if (this.f86102b.d0()) {
                this.f86085l = new x6.a(this);
            }
            e.b bVar = this.f86104d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (eVarN2 = this.f86102b.N()) != null && eVarN2.X() == e.b.FIXED) {
                    int iZ = (eVarN2.z() - this.f86102b.R.f()) - this.f86102b.T.f();
                    b(this.f86108h, eVarN2.f83085f.f86108h, this.f86102b.R.f());
                    b(this.f86109i, eVarN2.f83085f.f86109i, -this.f86102b.T.f());
                    this.f86105e.d(iZ);
                    return;
                }
                if (this.f86104d == e.b.FIXED) {
                    this.f86105e.d(this.f86102b.z());
                }
            }
        } else if (this.f86104d == e.b.MATCH_PARENT && (eVarN = this.f86102b.N()) != null && eVarN.X() == e.b.FIXED) {
            b(this.f86108h, eVarN.f83085f.f86108h, this.f86102b.R.f());
            b(this.f86109i, eVarN.f83085f.f86109i, -this.f86102b.T.f());
            return;
        }
        g gVar = this.f86105e;
        boolean z11 = gVar.f86067j;
        if (z11) {
            w6.e eVar2 = this.f86102b;
            if (eVar2.f83075a) {
                w6.d[] dVarArr = eVar2.Y;
                w6.d dVar = dVarArr[2];
                w6.d dVar2 = dVar.f83071f;
                if (dVar2 != null && dVarArr[3].f83071f != null) {
                    if (eVar2.o0()) {
                        this.f86108h.f86063f = this.f86102b.Y[2].f();
                        this.f86109i.f86063f = -this.f86102b.Y[3].f();
                    } else {
                        f fVarH = h(this.f86102b.Y[2]);
                        if (fVarH != null) {
                            b(this.f86108h, fVarH, this.f86102b.Y[2].f());
                        }
                        f fVarH2 = h(this.f86102b.Y[3]);
                        if (fVarH2 != null) {
                            b(this.f86109i, fVarH2, -this.f86102b.Y[3].f());
                        }
                        this.f86108h.f86059b = true;
                        this.f86109i.f86059b = true;
                    }
                    if (this.f86102b.d0()) {
                        b(this.f86084k, this.f86108h, this.f86102b.r());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f86108h, fVarH3, this.f86102b.Y[2].f());
                        b(this.f86109i, this.f86108h, this.f86105e.f86064g);
                        if (this.f86102b.d0()) {
                            b(this.f86084k, this.f86108h, this.f86102b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                w6.d dVar3 = dVarArr[3];
                if (dVar3.f83071f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f86109i, fVarH4, -this.f86102b.Y[3].f());
                        b(this.f86108h, this.f86109i, -this.f86105e.f86064g);
                    }
                    if (this.f86102b.d0()) {
                        b(this.f86084k, this.f86108h, this.f86102b.r());
                        return;
                    }
                    return;
                }
                w6.d dVar4 = dVarArr[4];
                if (dVar4.f83071f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f86084k, fVarH5, 0);
                        b(this.f86108h, this.f86084k, -this.f86102b.r());
                        b(this.f86109i, this.f86108h, this.f86105e.f86064g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof w6.i) || eVar2.N() == null || this.f86102b.q(d.a.CENTER).f83071f != null) {
                    return;
                }
                b(this.f86108h, this.f86102b.N().f83085f.f86108h, this.f86102b.c0());
                b(this.f86109i, this.f86108h, this.f86105e.f86064g);
                if (this.f86102b.d0()) {
                    b(this.f86084k, this.f86108h, this.f86102b.r());
                    return;
                }
                return;
            }
        }
        if (z11 || this.f86104d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            w6.e eVar3 = this.f86102b;
            int i11 = eVar3.f83121x;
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
            } else if (i11 == 3 && !eVar3.o0()) {
                w6.e eVar4 = this.f86102b;
                if (eVar4.f83119w != 3) {
                    g gVar4 = eVar4.f83083e.f86105e;
                    this.f86105e.f86069l.add(gVar4);
                    gVar4.f86068k.add(this.f86105e);
                    g gVar5 = this.f86105e;
                    gVar5.f86059b = true;
                    gVar5.f86068k.add(this.f86108h);
                    this.f86105e.f86068k.add(this.f86109i);
                }
            }
        }
        w6.e eVar5 = this.f86102b;
        w6.d[] dVarArr2 = eVar5.Y;
        w6.d dVar5 = dVarArr2[2];
        w6.d dVar6 = dVar5.f83071f;
        if (dVar6 != null && dVarArr2[3].f83071f != null) {
            if (eVar5.o0()) {
                this.f86108h.f86063f = this.f86102b.Y[2].f();
                this.f86109i.f86063f = -this.f86102b.Y[3].f();
            } else {
                f fVarH6 = h(this.f86102b.Y[2]);
                f fVarH7 = h(this.f86102b.Y[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f86110j = p.b.CENTER;
            }
            if (this.f86102b.d0()) {
                c(this.f86084k, this.f86108h, 1, this.f86085l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f86108h, fVarH8, this.f86102b.Y[2].f());
                c(this.f86109i, this.f86108h, 1, this.f86105e);
                if (this.f86102b.d0()) {
                    c(this.f86084k, this.f86108h, 1, this.f86085l);
                }
                e.b bVar2 = this.f86104d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f86102b.x() > 0.0f) {
                    l lVar = this.f86102b.f83083e;
                    if (lVar.f86104d == bVar3) {
                        lVar.f86105e.f86068k.add(this.f86105e);
                        this.f86105e.f86069l.add(this.f86102b.f83083e.f86105e);
                        this.f86105e.f86058a = this;
                    }
                }
            }
        } else {
            w6.d dVar7 = dVarArr2[3];
            if (dVar7.f83071f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f86109i, fVarH9, -this.f86102b.Y[3].f());
                    c(this.f86108h, this.f86109i, -1, this.f86105e);
                    if (this.f86102b.d0()) {
                        c(this.f86084k, this.f86108h, 1, this.f86085l);
                    }
                }
            } else {
                w6.d dVar8 = dVarArr2[4];
                if (dVar8.f83071f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f86084k, fVarH10, 0);
                        c(this.f86108h, this.f86084k, -1, this.f86085l);
                        c(this.f86109i, this.f86108h, 1, this.f86105e);
                    }
                } else if (!(eVar5 instanceof w6.i) && eVar5.N() != null) {
                    b(this.f86108h, this.f86102b.N().f83085f.f86108h, this.f86102b.c0());
                    c(this.f86109i, this.f86108h, 1, this.f86105e);
                    if (this.f86102b.d0()) {
                        c(this.f86084k, this.f86108h, 1, this.f86085l);
                    }
                    e.b bVar4 = this.f86104d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f86102b.x() > 0.0f) {
                        l lVar2 = this.f86102b.f83083e;
                        if (lVar2.f86104d == bVar5) {
                            lVar2.f86105e.f86068k.add(this.f86105e);
                            this.f86105e.f86069l.add(this.f86102b.f83083e.f86105e);
                            this.f86105e.f86058a = this;
                        }
                    }
                }
            }
        }
        if (this.f86105e.f86069l.size() == 0) {
            this.f86105e.f86060c = true;
        }
    }

    @Override // x6.p
    public void e() {
        f fVar = this.f86108h;
        if (fVar.f86067j) {
            this.f86102b.u1(fVar.f86064g);
        }
    }

    @Override // x6.p
    void f() {
        this.f86103c = null;
        this.f86108h.c();
        this.f86109i.c();
        this.f86084k.c();
        this.f86105e.c();
        this.f86107g = false;
    }

    @Override // x6.p
    boolean m() {
        return this.f86104d != e.b.MATCH_CONSTRAINT || this.f86102b.f83121x == 0;
    }

    void q() {
        this.f86107g = false;
        this.f86108h.c();
        this.f86108h.f86067j = false;
        this.f86109i.c();
        this.f86109i.f86067j = false;
        this.f86084k.c();
        this.f86084k.f86067j = false;
        this.f86105e.f86067j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f86102b.v();
    }
}
