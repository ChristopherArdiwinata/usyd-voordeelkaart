package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import io.r;
import java.io.IOException;
import so.g;

/* JADX INFO: compiled from: ReferenceTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0<T> extends j0<T> implements ep.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f32809k = r.a.NON_EMPTY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.k f32810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.d f32811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final bp.h f32812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.o<Object> f32813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ip.s f32814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected transient fp.k f32815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Object f32816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final boolean f32817j;

    /* JADX INFO: compiled from: ReferenceTypeSerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32818a;

        static {
            int[] iArr = new int[r.a.values().length];
            f32818a = iArr;
            try {
                iArr[r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32818a[r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32818a[r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32818a[r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32818a[r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32818a[r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public a0(hp.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        super(kVar);
        this.f32810c = kVar.c();
        this.f32811d = null;
        this.f32812e = hVar;
        this.f32813f = oVar;
        this.f32814g = null;
        this.f32816i = null;
        this.f32817j = false;
        this.f32815h = fp.k.c();
    }

    private final ro.o<Object> v(ro.a0 a0Var, Class<?> cls) throws JsonMappingException {
        ro.o<Object> oVarJ = this.f32815h.j(cls);
        if (oVarJ != null) {
            return oVarJ;
        }
        ro.o<Object> oVarP = this.f32810c.x() ? a0Var.P(a0Var.B(this.f32810c, cls), this.f32811d) : a0Var.O(cls, this.f32811d);
        ip.s sVar = this.f32814g;
        if (sVar != null) {
            oVarP = oVarP.h(sVar);
        }
        this.f32815h = this.f32815h.i(cls, oVarP);
        return oVarP;
    }

    private final ro.o<Object> x(ro.a0 a0Var, ro.k kVar, ro.d dVar) throws JsonMappingException {
        return a0Var.P(kVar, dVar);
    }

    protected abstract boolean A(T t11);

    protected boolean B(ro.a0 a0Var, ro.d dVar, ro.k kVar) {
        if (kVar.J()) {
            return false;
        }
        if (kVar.H() || kVar.R()) {
            return true;
        }
        ro.b bVarX = a0Var.X();
        if (bVarX != null && dVar != null && dVar.a() != null) {
            g.b bVarZ = bVarX.Z(dVar.a());
            if (bVarZ == g.b.STATIC) {
                return true;
            }
            if (bVarZ == g.b.DYNAMIC) {
                return false;
            }
        }
        return a0Var.m0(ro.q.USE_STATIC_TYPING);
    }

    public abstract a0<T> C(Object obj, boolean z11);

    protected abstract a0<T> D(ro.d dVar, bp.h hVar, ro.o<?> oVar, ip.s sVar);

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        r.b bVarB;
        r.a aVarF;
        Object objB;
        bp.h hVarA = this.f32812e;
        if (hVarA != null) {
            hVarA = hVarA.a(dVar);
        }
        ro.o<?> oVarL = l(a0Var, dVar);
        if (oVarL == null) {
            oVarL = this.f32813f;
            if (oVarL != null) {
                oVarL = a0Var.i0(oVarL, dVar);
            } else if (B(a0Var, dVar, this.f32810c)) {
                oVarL = x(a0Var, this.f32810c, dVar);
            }
        }
        a0<T> a0VarD = (this.f32811d == dVar && this.f32812e == hVarA && this.f32813f == oVarL) ? this : D(dVar, hVarA, oVarL, this.f32814g);
        if (dVar != null && (bVarB = dVar.b(a0Var.k(), c())) != null && (aVarF = bVarB.f()) != r.a.USE_DEFAULTS) {
            int i11 = a.f32818a[aVarF.ordinal()];
            boolean zL0 = true;
            if (i11 != 1) {
                objB = null;
                if (i11 != 2) {
                    if (i11 == 3) {
                        objB = f32809k;
                    } else if (i11 == 4) {
                        objB = a0Var.k0(null, bVarB.e());
                        if (objB != null) {
                            zL0 = a0Var.l0(objB);
                        }
                    } else if (i11 != 5) {
                        zL0 = false;
                    }
                } else if (this.f32810c.d()) {
                    objB = f32809k;
                }
            } else {
                objB = ip.e.b(this.f32810c);
                if (objB != null && objB.getClass().isArray()) {
                    objB = ip.c.a(objB);
                }
            }
            if (this.f32816i != objB || this.f32817j != zL0) {
                return a0VarD.C(objB, zL0);
            }
        }
        return a0VarD;
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, T t11) {
        if (!A(t11)) {
            return true;
        }
        Object objY = y(t11);
        if (objY == null) {
            return this.f32817j;
        }
        if (this.f32816i == null) {
            return false;
        }
        ro.o<Object> oVarV = this.f32813f;
        if (oVarV == null) {
            try {
                oVarV = v(a0Var, objY.getClass());
            } catch (JsonMappingException e11) {
                throw new RuntimeJsonMappingException(e11);
            }
        }
        Object obj = this.f32816i;
        return obj == f32809k ? oVarV.d(a0Var, objY) : obj.equals(objY);
    }

    @Override // ro.o
    public boolean e() {
        return this.f32814g != null;
    }

    @Override // gp.j0, ro.o
    public void f(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        Object objZ = z(t11);
        if (objZ == null) {
            if (this.f32814g == null) {
                a0Var.F(eVar);
                return;
            }
            return;
        }
        ro.o<Object> oVarV = this.f32813f;
        if (oVarV == null) {
            oVarV = v(a0Var, objZ.getClass());
        }
        bp.h hVar = this.f32812e;
        if (hVar != null) {
            oVarV.g(objZ, eVar, a0Var, hVar);
        } else {
            oVarV.f(objZ, eVar, a0Var);
        }
    }

    @Override // ro.o
    public void g(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        Object objZ = z(t11);
        if (objZ == null) {
            if (this.f32814g == null) {
                a0Var.F(eVar);
            }
        } else {
            ro.o<Object> oVarV = this.f32813f;
            if (oVarV == null) {
                oVarV = v(a0Var, objZ.getClass());
            }
            oVarV.g(objZ, eVar, a0Var, hVar);
        }
    }

    @Override // ro.o
    public ro.o<T> h(ip.s sVar) {
        ro.o<?> oVarH = this.f32813f;
        if (oVarH == null || (oVarH = oVarH.h(sVar)) != this.f32813f) {
            ip.s sVar2 = this.f32814g;
            if (sVar2 != null) {
                sVar = ip.s.a(sVar, sVar2);
            }
            if (this.f32813f != oVarH || this.f32814g != sVar) {
                return D(this.f32811d, this.f32812e, oVarH, sVar);
            }
        }
        return this;
    }

    protected abstract Object y(T t11);

    protected abstract Object z(T t11);

    protected a0(a0<?> a0Var, ro.d dVar, bp.h hVar, ro.o<?> oVar, ip.s sVar, Object obj, boolean z11) {
        super(a0Var);
        this.f32810c = a0Var.f32810c;
        this.f32815h = fp.k.c();
        this.f32811d = dVar;
        this.f32812e = hVar;
        this.f32813f = oVar;
        this.f32814g = sVar;
        this.f32816i = obj;
        this.f32817j = z11;
    }
}
