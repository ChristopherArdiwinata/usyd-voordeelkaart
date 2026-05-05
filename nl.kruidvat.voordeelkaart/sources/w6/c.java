package w6;

import java.util.ArrayList;
import w6.e;

/* JADX INFO: compiled from: ChainHead.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f83044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f83045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f83046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f83047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f83048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f83049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f83050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f83051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f83052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f83053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f83054k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f83055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f83056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f83057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f83058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f83059p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f83060q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f83061r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f83062s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f83063t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f83064u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f83065v;

    public c(e eVar, int i11, boolean z11) {
        this.f83044a = eVar;
        this.f83059p = i11;
        this.f83060q = z11;
    }

    private void b() {
        int i11 = this.f83059p * 2;
        e eVar = this.f83044a;
        this.f83058o = true;
        e eVar2 = eVar;
        boolean z11 = false;
        while (!z11) {
            this.f83052i++;
            e[] eVarArr = eVar.P0;
            int i12 = this.f83059p;
            e eVar3 = null;
            eVarArr[i12] = null;
            eVar.O0[i12] = null;
            if (eVar.Z() != 8) {
                this.f83055l++;
                e.b bVarW = eVar.w(this.f83059p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar) {
                    this.f83056m += eVar.H(this.f83059p);
                }
                int iF = this.f83056m + eVar.Y[i11].f();
                this.f83056m = iF;
                int i13 = i11 + 1;
                this.f83056m = iF + eVar.Y[i13].f();
                int iF2 = this.f83057n + eVar.Y[i11].f();
                this.f83057n = iF2;
                this.f83057n = iF2 + eVar.Y[i13].f();
                if (this.f83045b == null) {
                    this.f83045b = eVar;
                }
                this.f83047d = eVar;
                e.b[] bVarArr = eVar.f83078b0;
                int i14 = this.f83059p;
                if (bVarArr[i14] == bVar) {
                    int i15 = eVar.f83123y[i14];
                    if (i15 == 0 || i15 == 3 || i15 == 2) {
                        this.f83053j++;
                        float f11 = eVar.N0[i14];
                        if (f11 > 0.0f) {
                            this.f83054k += f11;
                        }
                        if (c(eVar, i14)) {
                            if (f11 < 0.0f) {
                                this.f83061r = true;
                            } else {
                                this.f83062s = true;
                            }
                            if (this.f83051h == null) {
                                this.f83051h = new ArrayList<>();
                            }
                            this.f83051h.add(eVar);
                        }
                        if (this.f83049f == null) {
                            this.f83049f = eVar;
                        }
                        e eVar4 = this.f83050g;
                        if (eVar4 != null) {
                            eVar4.O0[this.f83059p] = eVar;
                        }
                        this.f83050g = eVar;
                    }
                    if (this.f83059p == 0) {
                        if (eVar.f83119w != 0 || eVar.f83125z != 0 || eVar.A != 0) {
                            this.f83058o = false;
                        }
                    } else if (eVar.f83121x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f83058o = false;
                    }
                    if (eVar.f83086f0 != 0.0f) {
                        this.f83058o = false;
                        this.f83064u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.P0[this.f83059p] = eVar;
            }
            d dVar = eVar.Y[i11 + 1].f83071f;
            if (dVar != null) {
                e eVar5 = dVar.f83069d;
                d dVar2 = eVar5.Y[i11].f83071f;
                if (dVar2 != null && dVar2.f83069d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z11 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f83045b;
        if (eVar6 != null) {
            this.f83056m -= eVar6.Y[i11].f();
        }
        e eVar7 = this.f83047d;
        if (eVar7 != null) {
            this.f83056m -= eVar7.Y[i11 + 1].f();
        }
        this.f83046c = eVar;
        if (this.f83059p == 0 && this.f83060q) {
            this.f83048e = eVar;
        } else {
            this.f83048e = this.f83044a;
        }
        this.f83063t = this.f83062s && this.f83061r;
    }

    private static boolean c(e eVar, int i11) {
        if (eVar.Z() == 8 || eVar.f83078b0[i11] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i12 = eVar.f83123y[i11];
        return i12 == 0 || i12 == 3;
    }

    public void a() {
        if (!this.f83065v) {
            b();
        }
        this.f83065v = true;
    }
}
