package x6;

import w6.d;
import w6.e;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    w6.e f86102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f86103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e.b f86104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f86105e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86106f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f86107g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f86108h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f86109i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f86110j = b.NONE;

    /* JADX INFO: compiled from: WidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86111a;

        static {
            int[] iArr = new int[d.a.values().length];
            f86111a = iArr;
            try {
                iArr[d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86111a[d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86111a[d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86111a[d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86111a[d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WidgetRun.java */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(w6.e eVar) {
        this.f86102b = eVar;
    }

    private void l(int i11, int i12) {
        int i13 = this.f86101a;
        if (i13 == 0) {
            this.f86105e.d(g(i12, i11));
            return;
        }
        if (i13 == 1) {
            this.f86105e.d(Math.min(g(this.f86105e.f86070m, i11), i12));
            return;
        }
        if (i13 == 2) {
            w6.e eVarN = this.f86102b.N();
            if (eVarN != null) {
                if ((i11 == 0 ? eVarN.f83083e : eVarN.f83085f).f86105e.f86067j) {
                    this.f86105e.d(g((int) ((r9.f86064g * (i11 == 0 ? this.f86102b.B : this.f86102b.E)) + 0.5f), i11));
                    return;
                }
                return;
            }
            return;
        }
        if (i13 != 3) {
            return;
        }
        w6.e eVar = this.f86102b;
        p pVar = eVar.f83083e;
        e.b bVar = pVar.f86104d;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f86101a == 3) {
            n nVar = eVar.f83085f;
            if (nVar.f86104d == bVar2 && nVar.f86101a == 3) {
                return;
            }
        }
        if (i11 == 0) {
            pVar = eVar.f83085f;
        }
        if (pVar.f86105e.f86067j) {
            float fX = eVar.x();
            this.f86105e.d(i11 == 1 ? (int) ((pVar.f86105e.f86064g / fX) + 0.5f) : (int) ((fX * pVar.f86105e.f86064g) + 0.5f));
        }
    }

    protected final void b(f fVar, f fVar2, int i11) {
        fVar.f86069l.add(fVar2);
        fVar.f86063f = i11;
        fVar2.f86068k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i11, g gVar) {
        fVar.f86069l.add(fVar2);
        fVar.f86069l.add(this.f86105e);
        fVar.f86065h = i11;
        fVar.f86066i = gVar;
        fVar2.f86068k.add(fVar);
        gVar.f86068k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i11, int i12) {
        if (i12 == 0) {
            w6.e eVar = this.f86102b;
            int i13 = eVar.A;
            int iMax = Math.max(eVar.f83125z, i11);
            if (i13 > 0) {
                iMax = Math.min(i13, i11);
            }
            if (iMax != i11) {
                return iMax;
            }
        } else {
            w6.e eVar2 = this.f86102b;
            int i14 = eVar2.D;
            int iMax2 = Math.max(eVar2.C, i11);
            if (i14 > 0) {
                iMax2 = Math.min(i14, i11);
            }
            if (iMax2 != i11) {
                return iMax2;
            }
        }
        return i11;
    }

    protected final f h(w6.d dVar) {
        w6.d dVar2 = dVar.f83071f;
        if (dVar2 == null) {
            return null;
        }
        w6.e eVar = dVar2.f83069d;
        int i11 = a.f86111a[dVar2.f83070e.ordinal()];
        if (i11 == 1) {
            return eVar.f83083e.f86108h;
        }
        if (i11 == 2) {
            return eVar.f83083e.f86109i;
        }
        if (i11 == 3) {
            return eVar.f83085f.f86108h;
        }
        if (i11 == 4) {
            return eVar.f83085f.f86084k;
        }
        if (i11 != 5) {
            return null;
        }
        return eVar.f83085f.f86109i;
    }

    protected final f i(w6.d dVar, int i11) {
        w6.d dVar2 = dVar.f83071f;
        if (dVar2 == null) {
            return null;
        }
        w6.e eVar = dVar2.f83069d;
        p pVar = i11 == 0 ? eVar.f83083e : eVar.f83085f;
        int i12 = a.f86111a[dVar2.f83070e.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f86109i;
        }
        return pVar.f86108h;
    }

    public long j() {
        if (this.f86105e.f86067j) {
            return r0.f86064g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f86107g;
    }

    abstract boolean m();

    protected void n(d dVar, w6.d dVar2, w6.d dVar3, int i11) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f86067j && fVarH2.f86067j) {
            int iF = fVarH.f86064g + dVar2.f();
            int iF2 = fVarH2.f86064g - dVar3.f();
            int i12 = iF2 - iF;
            if (!this.f86105e.f86067j && this.f86104d == e.b.MATCH_CONSTRAINT) {
                l(i11, i12);
            }
            g gVar = this.f86105e;
            if (gVar.f86067j) {
                if (gVar.f86064g == i12) {
                    this.f86108h.d(iF);
                    this.f86109i.d(iF2);
                    return;
                }
                float fA = i11 == 0 ? this.f86102b.A() : this.f86102b.V();
                if (fVarH == fVarH2) {
                    iF = fVarH.f86064g;
                    iF2 = fVarH2.f86064g;
                    fA = 0.5f;
                }
                this.f86108h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f86105e.f86064g) * fA)));
                this.f86109i.d(this.f86108h.f86064g + this.f86105e.f86064g);
            }
        }
    }

    @Override // x6.d
    public void a(d dVar) {
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
