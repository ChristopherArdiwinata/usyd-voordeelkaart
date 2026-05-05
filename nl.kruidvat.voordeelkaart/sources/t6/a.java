package t6;

import java.util.HashMap;
import r6.p;
import t6.g;
import w6.d;

/* JADX INFO: compiled from: ConstraintReference.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f71183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final g f71185b;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f71188c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f71190d0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    d f71194f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    d f71196g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Object f71198h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private w6.e f71200i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private HashMap<String, Integer> f71202j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private HashMap<String, Float> f71204k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    p f71206l0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f71187c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    u6.e f71189d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f71191e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f71193f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f71195g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f71197h = -1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f71199i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f71201j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f71203k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f71205l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f71207m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f71208n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f71209o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f71210p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f71211q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f71212r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f71213s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f71214t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f71215u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f71216v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f71217w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f71218x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f71219y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f71220z = Float.NaN;
    float A = Float.NaN;
    float B = Float.NaN;
    float C = Float.NaN;
    float D = Float.NaN;
    float E = Float.NaN;
    float F = Float.NaN;
    float G = Float.NaN;
    float H = Float.NaN;
    float I = Float.NaN;
    int J = 0;
    protected Object K = null;
    protected Object L = null;
    protected Object M = null;
    protected Object N = null;
    protected Object O = null;
    protected Object P = null;
    protected Object Q = null;
    protected Object R = null;
    protected Object S = null;
    protected Object T = null;
    Object U = null;
    protected Object V = null;
    protected Object W = null;
    Object X = null;
    Object Y = null;
    Object Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    Object f71184a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    Object f71186b0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    g.b f71192e0 = null;

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintReference.java */
    static /* synthetic */ class C1084a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71221a;

        static {
            int[] iArr = new int[g.b.values().length];
            f71221a = iArr;
            try {
                iArr[g.b.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71221a[g.b.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71221a[g.b.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71221a[g.b.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71221a[g.b.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71221a[g.b.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f71221a[g.b.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f71221a[g.b.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f71221a[g.b.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f71221a[g.b.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f71221a[g.b.TOP_TO_BASELINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f71221a[g.b.BOTTOM_TO_TOP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f71221a[g.b.BOTTOM_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f71221a[g.b.BOTTOM_TO_BASELINE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f71221a[g.b.BASELINE_TO_BOTTOM.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f71221a[g.b.BASELINE_TO_TOP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f71221a[g.b.BASELINE_TO_BASELINE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f71221a[g.b.CIRCULAR_CONSTRAINT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f71221a[g.b.CENTER_HORIZONTALLY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f71221a[g.b.CENTER_VERTICALLY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public a(g gVar) {
        Object obj = d.f71239j;
        this.f71194f0 = d.c(obj);
        this.f71196g0 = d.c(obj);
        this.f71202j0 = new HashMap<>();
        this.f71204k0 = new HashMap<>();
        this.f71206l0 = null;
        this.f71185b = gVar;
    }

    private Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof a) ? this.f71185b.t(obj) : obj;
    }

    private w6.e D(Object obj) {
        if (obj instanceof f) {
            return ((f) obj).a();
        }
        return null;
    }

    private void h(w6.e eVar, Object obj, g.b bVar) {
        w6.e eVarD = D(obj);
        if (eVarD == null) {
            return;
        }
        int[] iArr = C1084a.f71221a;
        int i11 = iArr[bVar.ordinal()];
        switch (iArr[bVar.ordinal()]) {
            case 1:
                d.a aVar = d.a.LEFT;
                eVar.q(aVar).b(eVarD.q(aVar), this.f71203k, this.f71211q, false);
                break;
            case 2:
                eVar.q(d.a.LEFT).b(eVarD.q(d.a.RIGHT), this.f71203k, this.f71211q, false);
                break;
            case 3:
                eVar.q(d.a.RIGHT).b(eVarD.q(d.a.LEFT), this.f71205l, this.f71212r, false);
                break;
            case 4:
                d.a aVar2 = d.a.RIGHT;
                eVar.q(aVar2).b(eVarD.q(aVar2), this.f71205l, this.f71212r, false);
                break;
            case 5:
                d.a aVar3 = d.a.LEFT;
                eVar.q(aVar3).b(eVarD.q(aVar3), this.f71207m, this.f71213s, false);
                break;
            case 6:
                eVar.q(d.a.LEFT).b(eVarD.q(d.a.RIGHT), this.f71207m, this.f71213s, false);
                break;
            case 7:
                eVar.q(d.a.RIGHT).b(eVarD.q(d.a.LEFT), this.f71208n, this.f71214t, false);
                break;
            case 8:
                d.a aVar4 = d.a.RIGHT;
                eVar.q(aVar4).b(eVarD.q(aVar4), this.f71208n, this.f71214t, false);
                break;
            case 9:
                d.a aVar5 = d.a.TOP;
                eVar.q(aVar5).b(eVarD.q(aVar5), this.f71209o, this.f71215u, false);
                break;
            case 10:
                eVar.q(d.a.TOP).b(eVarD.q(d.a.BOTTOM), this.f71209o, this.f71215u, false);
                break;
            case 11:
                eVar.i0(d.a.TOP, eVarD, d.a.BASELINE, this.f71209o, this.f71215u);
                break;
            case 12:
                eVar.q(d.a.BOTTOM).b(eVarD.q(d.a.TOP), this.f71210p, this.f71216v, false);
                break;
            case 13:
                d.a aVar6 = d.a.BOTTOM;
                eVar.q(aVar6).b(eVarD.q(aVar6), this.f71210p, this.f71216v, false);
                break;
            case 14:
                eVar.i0(d.a.BOTTOM, eVarD, d.a.BASELINE, this.f71210p, this.f71216v);
                break;
            case 15:
                eVar.i0(d.a.BASELINE, eVarD, d.a.BOTTOM, this.f71217w, this.f71218x);
                break;
            case 16:
                eVar.i0(d.a.BASELINE, eVarD, d.a.TOP, this.f71217w, this.f71218x);
                break;
            case 17:
                d.a aVar7 = d.a.BASELINE;
                eVar.i0(aVar7, eVarD, aVar7, this.f71217w, this.f71218x);
                break;
            case 18:
                eVar.m(eVarD, this.f71188c0, (int) this.f71190d0);
                break;
        }
    }

    private void x() {
        this.K = B(this.K);
        this.L = B(this.L);
        this.M = B(this.M);
        this.N = B(this.N);
        this.O = B(this.O);
        this.P = B(this.P);
        this.Q = B(this.Q);
        this.R = B(this.R);
        this.S = B(this.S);
        this.T = B(this.T);
        this.V = B(this.V);
        this.W = B(this.W);
        this.Y = B(this.Y);
        this.Z = B(this.Z);
        this.f71184a0 = B(this.f71184a0);
    }

    public a A(Object obj) {
        this.f71192e0 = g.b.END_TO_START;
        this.Q = obj;
        return this;
    }

    public d C() {
        return this.f71196g0;
    }

    public d E() {
        return this.f71194f0;
    }

    public a F(float f11) {
        this.f71199i = f11;
        return this;
    }

    public a G() {
        if (this.K != null) {
            this.f71192e0 = g.b.LEFT_TO_LEFT;
            return this;
        }
        this.f71192e0 = g.b.LEFT_TO_RIGHT;
        return this;
    }

    public a H(Object obj) {
        this.f71192e0 = g.b.LEFT_TO_LEFT;
        this.K = obj;
        return this;
    }

    public a I(Object obj) {
        this.f71192e0 = g.b.LEFT_TO_RIGHT;
        this.L = obj;
        return this;
    }

    public a J(int i11) {
        g.b bVar = this.f71192e0;
        if (bVar == null) {
            this.f71203k = i11;
            this.f71205l = i11;
            this.f71207m = i11;
            this.f71208n = i11;
            this.f71209o = i11;
            this.f71210p = i11;
            return this;
        }
        switch (C1084a.f71221a[bVar.ordinal()]) {
            case 1:
            case 2:
                this.f71203k = i11;
                break;
            case 3:
            case 4:
                this.f71205l = i11;
                break;
            case 5:
            case 6:
                this.f71207m = i11;
                break;
            case 7:
            case 8:
                this.f71208n = i11;
                break;
            case 9:
            case 10:
            case 11:
                this.f71209o = i11;
                break;
            case 12:
            case 13:
            case 14:
                this.f71210p = i11;
                break;
            case 15:
            case 16:
            case 17:
                this.f71217w = i11;
                break;
            case 18:
                this.f71190d0 = i11;
                break;
        }
        return this;
    }

    public a K(Object obj) {
        return J(this.f71185b.e(obj));
    }

    public a L(int i11) {
        g.b bVar = this.f71192e0;
        if (bVar == null) {
            this.f71211q = i11;
            this.f71212r = i11;
            this.f71213s = i11;
            this.f71214t = i11;
            this.f71215u = i11;
            this.f71216v = i11;
            return this;
        }
        switch (C1084a.f71221a[bVar.ordinal()]) {
            case 1:
            case 2:
                this.f71211q = i11;
                break;
            case 3:
            case 4:
                this.f71212r = i11;
                break;
            case 5:
            case 6:
                this.f71213s = i11;
                break;
            case 7:
            case 8:
                this.f71214t = i11;
                break;
            case 9:
            case 10:
            case 11:
                this.f71215u = i11;
                break;
            case 12:
            case 13:
            case 14:
                this.f71216v = i11;
                break;
            case 15:
            case 16:
            case 17:
                this.f71218x = i11;
                break;
        }
        return this;
    }

    public a M(Object obj) {
        return L(this.f71185b.e(obj));
    }

    public a N(float f11) {
        this.f71219y = f11;
        return this;
    }

    public a O(float f11) {
        this.f71220z = f11;
        return this;
    }

    public a P() {
        if (this.M != null) {
            this.f71192e0 = g.b.RIGHT_TO_LEFT;
            return this;
        }
        this.f71192e0 = g.b.RIGHT_TO_RIGHT;
        return this;
    }

    public a Q(Object obj) {
        this.f71192e0 = g.b.RIGHT_TO_LEFT;
        this.M = obj;
        return this;
    }

    public a R(Object obj) {
        this.f71192e0 = g.b.RIGHT_TO_RIGHT;
        this.N = obj;
        return this;
    }

    public a S(float f11) {
        this.A = f11;
        return this;
    }

    public a T(float f11) {
        this.B = f11;
        return this;
    }

    public a U(float f11) {
        this.C = f11;
        return this;
    }

    public a V(float f11) {
        this.H = f11;
        return this;
    }

    public a W(float f11) {
        this.I = f11;
        return this;
    }

    public void X(u6.e eVar) {
        this.f71189d = eVar;
        if (eVar != null) {
            c(eVar.a());
        }
    }

    public a Y(d dVar) {
        this.f71196g0 = dVar;
        return this;
    }

    public void Z(int i11) {
        this.f71191e = i11;
    }

    @Override // t6.f
    public w6.e a() {
        if (this.f71200i0 == null) {
            w6.e eVarW = w();
            this.f71200i0 = eVarW;
            eVarW.I0(this.f71198h0);
        }
        return this.f71200i0;
    }

    public void a0(float f11) {
        this.f71195g = f11;
    }

    @Override // t6.f
    public void apply() {
        if (this.f71200i0 == null) {
            return;
        }
        u6.e eVar = this.f71189d;
        if (eVar != null) {
            eVar.apply();
        }
        this.f71194f0.a(this.f71185b, this.f71200i0, 0);
        this.f71196g0.a(this.f71185b, this.f71200i0, 1);
        x();
        i();
        int i11 = this.f71191e;
        if (i11 != 0) {
            this.f71200i0.U0(i11);
        }
        int i12 = this.f71193f;
        if (i12 != 0) {
            this.f71200i0.l1(i12);
        }
        float f11 = this.f71195g;
        if (f11 != -1.0f) {
            this.f71200i0.Y0(f11);
        }
        float f12 = this.f71197h;
        if (f12 != -1.0f) {
            this.f71200i0.p1(f12);
        }
        this.f71200i0.T0(this.f71199i);
        this.f71200i0.k1(this.f71201j);
        w6.e eVar2 = this.f71200i0;
        h hVar = eVar2.f83101n;
        hVar.f71273f = this.f71219y;
        hVar.f71274g = this.f71220z;
        hVar.f71275h = this.A;
        hVar.f71276i = this.B;
        hVar.f71277j = this.C;
        hVar.f71278k = this.D;
        hVar.f71279l = this.E;
        hVar.f71280m = this.F;
        hVar.f71281n = this.H;
        hVar.f71282o = this.I;
        hVar.f71283p = this.G;
        int i13 = this.J;
        hVar.f71285r = i13;
        eVar2.q1(i13);
        this.f71200i0.f83101n.h(this.f71206l0);
        HashMap<String, Integer> map = this.f71202j0;
        if (map != null) {
            for (String str : map.keySet()) {
                this.f71200i0.f83101n.g(str, 902, this.f71202j0.get(str).intValue());
            }
        }
        HashMap<String, Float> map2 = this.f71204k0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.f71200i0.f83101n.f(str2, 901, this.f71204k0.get(str2).floatValue());
            }
        }
    }

    @Override // t6.f
    public void b(Object obj) {
        this.f71183a = obj;
    }

    public void b0(String str) {
        this.f71187c = str;
    }

    @Override // t6.f
    public void c(w6.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f71200i0 = eVar;
        eVar.I0(this.f71198h0);
    }

    public void c0(int i11) {
        this.f71193f = i11;
    }

    @Override // t6.f
    public u6.e d() {
        return this.f71189d;
    }

    public void d0(float f11) {
        this.f71197h = f11;
    }

    public void e(String str, int i11) {
        this.f71202j0.put(str, Integer.valueOf(i11));
    }

    public void e0(Object obj) {
        this.f71198h0 = obj;
        w6.e eVar = this.f71200i0;
        if (eVar != null) {
            eVar.I0(obj);
        }
    }

    public void f(String str, float f11) {
        if (this.f71204k0 == null) {
            this.f71204k0 = new HashMap<>();
        }
        this.f71204k0.put(str, Float.valueOf(f11));
    }

    public a f0(d dVar) {
        this.f71194f0 = dVar;
        return this;
    }

    public a g(float f11) {
        this.G = f11;
        return this;
    }

    public a g0() {
        if (this.O != null) {
            this.f71192e0 = g.b.START_TO_START;
            return this;
        }
        this.f71192e0 = g.b.START_TO_END;
        return this;
    }

    @Override // t6.f
    public Object getKey() {
        return this.f71183a;
    }

    public a h0(Object obj) {
        this.f71192e0 = g.b.START_TO_END;
        this.P = obj;
        return this;
    }

    public void i() {
        h(this.f71200i0, this.K, g.b.LEFT_TO_LEFT);
        h(this.f71200i0, this.L, g.b.LEFT_TO_RIGHT);
        h(this.f71200i0, this.M, g.b.RIGHT_TO_LEFT);
        h(this.f71200i0, this.N, g.b.RIGHT_TO_RIGHT);
        h(this.f71200i0, this.O, g.b.START_TO_START);
        h(this.f71200i0, this.P, g.b.START_TO_END);
        h(this.f71200i0, this.Q, g.b.END_TO_START);
        h(this.f71200i0, this.R, g.b.END_TO_END);
        h(this.f71200i0, this.S, g.b.TOP_TO_TOP);
        h(this.f71200i0, this.T, g.b.TOP_TO_BOTTOM);
        h(this.f71200i0, this.U, g.b.TOP_TO_BASELINE);
        h(this.f71200i0, this.V, g.b.BOTTOM_TO_TOP);
        h(this.f71200i0, this.W, g.b.BOTTOM_TO_BOTTOM);
        h(this.f71200i0, this.X, g.b.BOTTOM_TO_BASELINE);
        h(this.f71200i0, this.Y, g.b.BASELINE_TO_BASELINE);
        h(this.f71200i0, this.Z, g.b.BASELINE_TO_TOP);
        h(this.f71200i0, this.f71184a0, g.b.BASELINE_TO_BOTTOM);
        h(this.f71200i0, this.f71186b0, g.b.CIRCULAR_CONSTRAINT);
    }

    public a i0(Object obj) {
        this.f71192e0 = g.b.START_TO_START;
        this.O = obj;
        return this;
    }

    public a j() {
        this.f71192e0 = g.b.BASELINE_TO_BASELINE;
        return this;
    }

    public a j0() {
        if (this.S != null) {
            this.f71192e0 = g.b.TOP_TO_TOP;
            return this;
        }
        this.f71192e0 = g.b.TOP_TO_BOTTOM;
        return this;
    }

    public a k(Object obj) {
        this.f71192e0 = g.b.BASELINE_TO_BASELINE;
        this.Y = obj;
        return this;
    }

    a k0(Object obj) {
        this.f71192e0 = g.b.TOP_TO_BASELINE;
        this.U = obj;
        return this;
    }

    public a l(Object obj) {
        this.f71192e0 = g.b.BASELINE_TO_BOTTOM;
        this.f71184a0 = obj;
        return this;
    }

    public a l0(Object obj) {
        this.f71192e0 = g.b.TOP_TO_BOTTOM;
        this.T = obj;
        return this;
    }

    public a m(Object obj) {
        this.f71192e0 = g.b.BASELINE_TO_TOP;
        this.Z = obj;
        return this;
    }

    public a m0(Object obj) {
        this.f71192e0 = g.b.TOP_TO_TOP;
        this.S = obj;
        return this;
    }

    public a n() {
        if (this.V != null) {
            this.f71192e0 = g.b.BOTTOM_TO_TOP;
            return this;
        }
        this.f71192e0 = g.b.BOTTOM_TO_BOTTOM;
        return this;
    }

    public a n0(float f11) {
        this.D = f11;
        return this;
    }

    a o(Object obj) {
        this.f71192e0 = g.b.BOTTOM_TO_BASELINE;
        this.X = obj;
        return this;
    }

    public a o0(float f11) {
        this.E = f11;
        return this;
    }

    public a p(Object obj) {
        this.f71192e0 = g.b.BOTTOM_TO_BOTTOM;
        this.W = obj;
        return this;
    }

    public a p0(float f11) {
        this.F = f11;
        return this;
    }

    public a q(Object obj) {
        this.f71192e0 = g.b.BOTTOM_TO_TOP;
        this.V = obj;
        return this;
    }

    public a q0(float f11) {
        this.f71201j = f11;
        return this;
    }

    public a r(Object obj, float f11, float f12) {
        this.f71186b0 = B(obj);
        this.f71188c0 = f11;
        this.f71190d0 = f12;
        this.f71192e0 = g.b.CIRCULAR_CONSTRAINT;
        return this;
    }

    public a r0(int i11) {
        this.J = i11;
        return this;
    }

    public a s() {
        g.b bVar = this.f71192e0;
        if (bVar == null) {
            t();
            return this;
        }
        switch (C1084a.f71221a[bVar.ordinal()]) {
            case 1:
            case 2:
                this.K = null;
                this.L = null;
                this.f71203k = 0;
                this.f71211q = 0;
                break;
            case 3:
            case 4:
                this.M = null;
                this.N = null;
                this.f71205l = 0;
                this.f71212r = 0;
                break;
            case 5:
            case 6:
                this.O = null;
                this.P = null;
                this.f71207m = 0;
                this.f71213s = 0;
                break;
            case 7:
            case 8:
                this.Q = null;
                this.R = null;
                this.f71208n = 0;
                this.f71214t = 0;
                break;
            case 9:
            case 10:
            case 11:
                this.S = null;
                this.T = null;
                this.U = null;
                this.f71209o = 0;
                this.f71215u = 0;
                break;
            case 12:
            case 13:
            case 14:
                this.V = null;
                this.W = null;
                this.X = null;
                this.f71210p = 0;
                this.f71216v = 0;
                break;
            case 17:
                this.Y = null;
                break;
            case 18:
                this.f71186b0 = null;
                break;
        }
        return this;
    }

    public a t() {
        this.K = null;
        this.L = null;
        this.f71203k = 0;
        this.M = null;
        this.N = null;
        this.f71205l = 0;
        this.O = null;
        this.P = null;
        this.f71207m = 0;
        this.Q = null;
        this.R = null;
        this.f71208n = 0;
        this.S = null;
        this.T = null;
        this.f71209o = 0;
        this.V = null;
        this.W = null;
        this.f71210p = 0;
        this.Y = null;
        this.f71186b0 = null;
        this.f71199i = 0.5f;
        this.f71201j = 0.5f;
        this.f71211q = 0;
        this.f71212r = 0;
        this.f71213s = 0;
        this.f71214t = 0;
        this.f71215u = 0;
        this.f71216v = 0;
        return this;
    }

    public a u() {
        g0().s();
        y().s();
        G().s();
        P().s();
        return this;
    }

    public a v() {
        j0().s();
        j().s();
        n().s();
        return this;
    }

    public w6.e w() {
        return new w6.e(E().k(), C().k());
    }

    public a y() {
        if (this.Q != null) {
            this.f71192e0 = g.b.END_TO_START;
            return this;
        }
        this.f71192e0 = g.b.END_TO_END;
        return this;
    }

    public a z(Object obj) {
        this.f71192e0 = g.b.END_TO_END;
        this.R = obj;
        return this;
    }
}
