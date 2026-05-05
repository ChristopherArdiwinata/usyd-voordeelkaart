package fp;

import com.fasterxml.jackson.databind.JsonMappingException;
import fp.k;
import io.r;
import java.io.IOException;
import java.util.Map;
import ro.a0;

/* JADX INFO: compiled from: MapEntrySerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class h extends ep.h<Map.Entry<?, ?>> implements ep.i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f30568n = r.a.NON_EMPTY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.d f30569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f30570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f30571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.k f30572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.k f30573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.o<Object> f30574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ro.o<Object> f30575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final bp.h f30576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected k f30577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final Object f30578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final boolean f30579m;

    /* JADX INFO: compiled from: MapEntrySerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30580a;

        static {
            int[] iArr = new int[r.a.values().length];
            f30580a = iArr;
            try {
                iArr[r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30580a[r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30580a[r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30580a[r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30580a[r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30580a[r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public h(ro.k kVar, ro.k kVar2, ro.k kVar3, boolean z11, bp.h hVar, ro.d dVar) {
        super(kVar);
        this.f30571e = kVar;
        this.f30572f = kVar2;
        this.f30573g = kVar3;
        this.f30570d = z11;
        this.f30576j = hVar;
        this.f30569c = dVar;
        this.f30577k = k.c();
        this.f30578l = null;
        this.f30579m = false;
    }

    public ro.k A() {
        return this.f30573g;
    }

    @Override // ro.o
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean d(a0 a0Var, Map.Entry<?, ?> entry) {
        Object value = entry.getValue();
        if (value == null) {
            return this.f30579m;
        }
        if (this.f30578l == null) {
            return false;
        }
        ro.o<Object> oVarY = this.f30575i;
        if (oVarY == null) {
            Class<?> cls = value.getClass();
            ro.o<Object> oVarJ = this.f30577k.j(cls);
            if (oVarJ == null) {
                try {
                    oVarY = y(this.f30577k, cls, a0Var);
                } catch (JsonMappingException unused) {
                    return false;
                }
            } else {
                oVarY = oVarJ;
            }
        }
        Object obj = this.f30578l;
        return obj == f30568n ? oVarY.d(a0Var, value) : obj.equals(value);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void f(Map.Entry<?, ?> entry, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.s2(entry);
        D(entry, eVar, a0Var);
        eVar.R1();
    }

    protected void D(Map.Entry<?, ?> entry, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        ro.o<Object> oVarZ;
        bp.h hVar = this.f30576j;
        Object key = entry.getKey();
        ro.o<Object> oVarL = key == null ? a0Var.L(this.f30572f, this.f30569c) : this.f30574h;
        Object value = entry.getValue();
        if (value != null) {
            oVarZ = this.f30575i;
            if (oVarZ == null) {
                Class<?> cls = value.getClass();
                ro.o<Object> oVarJ = this.f30577k.j(cls);
                oVarZ = oVarJ == null ? this.f30573g.x() ? z(this.f30577k, a0Var.B(this.f30573g, cls), a0Var) : y(this.f30577k, cls, a0Var) : oVarJ;
            }
            Object obj = this.f30578l;
            if (obj != null && ((obj == f30568n && oVarZ.d(a0Var, value)) || this.f30578l.equals(value))) {
                return;
            }
        } else if (this.f30579m) {
            return;
        } else {
            oVarZ = a0Var.a0();
        }
        oVarL.f(key, eVar, a0Var);
        try {
            if (hVar == null) {
                oVarZ.f(value, eVar, a0Var);
            } else {
                oVarZ.g(value, eVar, a0Var, hVar);
            }
        } catch (Exception e11) {
            u(a0Var, e11, entry, "" + key);
        }
    }

    @Override // ro.o
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void g(Map.Entry<?, ?> entry, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        eVar.i0(entry);
        po.b bVarG = hVar.g(eVar, hVar.d(entry, com.fasterxml.jackson.core.i.START_OBJECT));
        D(entry, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    public h F(Object obj, boolean z11) {
        return (this.f30578l == obj && this.f30579m == z11) ? this : new h(this, this.f30569c, this.f30576j, this.f30574h, this.f30575i, obj, z11);
    }

    public h G(ro.d dVar, ro.o<?> oVar, ro.o<?> oVar2, Object obj, boolean z11) {
        return new h(this, dVar, this.f30576j, oVar, oVar2, obj, z11);
    }

    @Override // ep.i
    public ro.o<?> a(a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<Object> oVarV0;
        ro.o<?> oVarV02;
        h hVar;
        ro.d dVar2;
        Object obj;
        r.b bVarB;
        r.a aVarF;
        ro.b bVarX = a0Var.X();
        Object objB = null;
        yo.k kVarA = dVar == null ? null : dVar.a();
        if (kVarA == null || bVarX == null) {
            oVarV0 = null;
            oVarV02 = null;
        } else {
            Object objX = bVarX.x(kVarA);
            oVarV02 = objX != null ? a0Var.v0(kVarA, objX) : null;
            Object objG = bVarX.g(kVarA);
            oVarV0 = objG != null ? a0Var.v0(kVarA, objG) : null;
        }
        if (oVarV0 == null) {
            oVarV0 = this.f30575i;
        }
        ro.o<?> oVarM = m(a0Var, dVar, oVarV0);
        if (oVarM == null && this.f30570d && !this.f30573g.J()) {
            oVarM = a0Var.I(this.f30573g, dVar);
        }
        ro.o<?> oVar = oVarM;
        if (oVarV02 == null) {
            oVarV02 = this.f30574h;
        }
        ro.o<?> oVarK = oVarV02 == null ? a0Var.K(this.f30572f, dVar) : a0Var.j0(oVarV02, dVar);
        Object obj2 = this.f30578l;
        boolean zL0 = this.f30579m;
        if (dVar == null || (bVarB = dVar.b(a0Var.k(), null)) == null || (aVarF = bVarB.f()) == r.a.USE_DEFAULTS) {
            hVar = this;
            dVar2 = dVar;
            obj = obj2;
        } else {
            int i11 = a.f30580a[aVarF.ordinal()];
            zL0 = true;
            if (i11 == 1) {
                objB = ip.e.b(this.f30573g);
                if (objB != null && objB.getClass().isArray()) {
                    objB = ip.c.a(objB);
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    objB = f30568n;
                } else if (i11 == 4) {
                    objB = a0Var.k0(null, bVarB.e());
                    if (objB != null) {
                        zL0 = a0Var.l0(objB);
                    }
                } else if (i11 != 5) {
                    zL0 = false;
                }
            } else if (this.f30573g.d()) {
                objB = f30568n;
            }
            hVar = this;
            dVar2 = dVar;
            obj = objB;
        }
        return hVar.G(dVar2, oVarK, oVar, obj, zL0);
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return new h(this, this.f30569c, hVar, this.f30574h, this.f30575i, this.f30578l, this.f30579m);
    }

    protected final ro.o<Object> y(k kVar, Class<?> cls, a0 a0Var) throws JsonMappingException {
        k.d dVarG = kVar.g(cls, a0Var, this.f30569c);
        k kVar2 = dVarG.f30596b;
        if (kVar != kVar2) {
            this.f30577k = kVar2;
        }
        return dVarG.f30595a;
    }

    protected final ro.o<Object> z(k kVar, ro.k kVar2, a0 a0Var) throws JsonMappingException {
        k.d dVarH = kVar.h(kVar2, a0Var, this.f30569c);
        k kVar3 = dVarH.f30596b;
        if (kVar != kVar3) {
            this.f30577k = kVar3;
        }
        return dVarH.f30595a;
    }

    protected h(h hVar, ro.d dVar, bp.h hVar2, ro.o<?> oVar, ro.o<?> oVar2, Object obj, boolean z11) {
        super(Map.class, false);
        this.f30571e = hVar.f30571e;
        this.f30572f = hVar.f30572f;
        this.f30573g = hVar.f30573g;
        this.f30570d = hVar.f30570d;
        this.f30576j = hVar.f30576j;
        this.f30574h = oVar;
        this.f30575i = oVar2;
        this.f30577k = k.c();
        this.f30569c = hVar.f30569c;
        this.f30578l = obj;
        this.f30579m = z11;
    }
}
