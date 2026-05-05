package t6;

import w6.e;

/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f71238i = new String("FIXED_DIMENSION");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f71239j = new String("WRAP_DIMENSION");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f71240k = new String("SPREAD_DIMENSION");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f71241l = new String("PARENT_DIMENSION");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f71242m = new String("PERCENT_DIMENSION");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f71243n = new String("RATIO_DIMENSION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f71244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f71245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f71246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f71247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f71248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f71249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Object f71250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f71251h;

    private d() {
        this.f71244a = -2;
        this.f71245b = 0;
        this.f71246c = Integer.MAX_VALUE;
        this.f71247d = 1.0f;
        this.f71248e = 0;
        this.f71249f = null;
        this.f71250g = f71239j;
        this.f71251h = false;
    }

    public static d b(int i11) {
        d dVar = new d(f71238i);
        dVar.i(i11);
        return dVar;
    }

    public static d c(Object obj) {
        d dVar = new d(f71238i);
        dVar.j(obj);
        return dVar;
    }

    public static d d() {
        return new d(f71241l);
    }

    public static d e(Object obj, float f11) {
        d dVar = new d(f71242m);
        dVar.p(obj, f11);
        return dVar;
    }

    public static d f(String str) {
        d dVar = new d(f71243n);
        dVar.q(str);
        return dVar;
    }

    public static d g(Object obj) {
        d dVar = new d();
        dVar.s(obj);
        return dVar;
    }

    public static d h() {
        return new d(f71239j);
    }

    public void a(g gVar, w6.e eVar, int i11) {
        String str = this.f71249f;
        if (str != null) {
            eVar.K0(str);
        }
        int i12 = 2;
        if (i11 == 0) {
            if (this.f71251h) {
                eVar.W0(e.b.MATCH_CONSTRAINT);
                Object obj = this.f71250g;
                if (obj == f71239j) {
                    i12 = 1;
                } else if (obj != f71242m) {
                    i12 = 0;
                }
                eVar.X0(i12, this.f71245b, this.f71246c, this.f71247d);
                return;
            }
            int i13 = this.f71245b;
            if (i13 > 0) {
                eVar.h1(i13);
            }
            int i14 = this.f71246c;
            if (i14 < Integer.MAX_VALUE) {
                eVar.e1(i14);
            }
            Object obj2 = this.f71250g;
            if (obj2 == f71239j) {
                eVar.W0(e.b.WRAP_CONTENT);
                return;
            }
            if (obj2 == f71241l) {
                eVar.W0(e.b.MATCH_PARENT);
                return;
            } else {
                if (obj2 == null) {
                    eVar.W0(e.b.FIXED);
                    eVar.r1(this.f71248e);
                    return;
                }
                return;
            }
        }
        if (this.f71251h) {
            eVar.n1(e.b.MATCH_CONSTRAINT);
            Object obj3 = this.f71250g;
            if (obj3 == f71239j) {
                i12 = 1;
            } else if (obj3 != f71242m) {
                i12 = 0;
            }
            eVar.o1(i12, this.f71245b, this.f71246c, this.f71247d);
            return;
        }
        int i15 = this.f71245b;
        if (i15 > 0) {
            eVar.g1(i15);
        }
        int i16 = this.f71246c;
        if (i16 < Integer.MAX_VALUE) {
            eVar.d1(i16);
        }
        Object obj4 = this.f71250g;
        if (obj4 == f71239j) {
            eVar.n1(e.b.WRAP_CONTENT);
            return;
        }
        if (obj4 == f71241l) {
            eVar.n1(e.b.MATCH_PARENT);
        } else if (obj4 == null) {
            eVar.n1(e.b.FIXED);
            eVar.S0(this.f71248e);
        }
    }

    public d i(int i11) {
        this.f71250g = null;
        this.f71248e = i11;
        return this;
    }

    public d j(Object obj) {
        this.f71250g = obj;
        if (obj instanceof Integer) {
            this.f71248e = ((Integer) obj).intValue();
            this.f71250g = null;
        }
        return this;
    }

    int k() {
        return this.f71248e;
    }

    public d l(int i11) {
        if (this.f71246c >= 0) {
            this.f71246c = i11;
        }
        return this;
    }

    public d m(Object obj) {
        Object obj2 = f71239j;
        if (obj == obj2 && this.f71251h) {
            this.f71250g = obj2;
            this.f71246c = Integer.MAX_VALUE;
        }
        return this;
    }

    public d n(int i11) {
        if (i11 >= 0) {
            this.f71245b = i11;
        }
        return this;
    }

    public d o(Object obj) {
        if (obj == f71239j) {
            this.f71245b = -2;
        }
        return this;
    }

    public d p(Object obj, float f11) {
        this.f71247d = f11;
        return this;
    }

    public d q(String str) {
        this.f71249f = str;
        return this;
    }

    public d r(int i11) {
        this.f71251h = true;
        if (i11 >= 0) {
            this.f71246c = i11;
        }
        return this;
    }

    public d s(Object obj) {
        this.f71250g = obj;
        this.f71251h = true;
        return this;
    }

    private d(Object obj) {
        this.f71244a = -2;
        this.f71245b = 0;
        this.f71246c = Integer.MAX_VALUE;
        this.f71247d = 1.0f;
        this.f71248e = 0;
        this.f71249f = null;
        this.f71251h = false;
        this.f71250g = obj;
    }
}
