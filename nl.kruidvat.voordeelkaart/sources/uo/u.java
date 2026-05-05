package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.io.Serializable;
import yo.e0;

/* JADX INFO: compiled from: SettableBeanProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends yo.x implements Serializable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final ro.l<Object> f76447n = new vo.h("No _valueDeserializer assigned");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.w f76448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f76449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.w f76450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient ip.b f76451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.l<Object> f76452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final bp.e f76453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final r f76454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f76455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected e0 f76456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected ip.e0 f76457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f76458m;

    /* JADX INFO: compiled from: SettableBeanProperty.java */
    public static abstract class a extends u {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected final u f76459o;

        protected a(u uVar) {
            super(uVar);
            this.f76459o = uVar;
        }

        @Override // uo.u
        public boolean A() {
            return this.f76459o.A();
        }

        @Override // uo.u
        public boolean C() {
            return this.f76459o.C();
        }

        @Override // uo.u
        public void E(Object obj, Object obj2) throws IOException {
            this.f76459o.E(obj, obj2);
        }

        @Override // uo.u
        public Object F(Object obj, Object obj2) throws IOException {
            return this.f76459o.F(obj, obj2);
        }

        @Override // uo.u
        public boolean J(Class<?> cls) {
            return this.f76459o.J(cls);
        }

        @Override // uo.u
        public u K(ro.w wVar) {
            return O(this.f76459o.K(wVar));
        }

        @Override // uo.u
        public u L(r rVar) {
            return O(this.f76459o.L(rVar));
        }

        @Override // uo.u
        public u N(ro.l<?> lVar) {
            return O(this.f76459o.N(lVar));
        }

        protected u O(u uVar) {
            return uVar == this.f76459o ? this : P(uVar);
        }

        protected abstract u P(u uVar);

        @Override // uo.u, ro.d
        public yo.k a() {
            return this.f76459o.a();
        }

        @Override // uo.u
        public void j(int i11) {
            this.f76459o.j(i11);
        }

        @Override // uo.u
        public void o(ro.f fVar) {
            this.f76459o.o(fVar);
        }

        @Override // uo.u
        public int p() {
            return this.f76459o.p();
        }

        @Override // uo.u
        protected Class<?> q() {
            return this.f76459o.q();
        }

        @Override // uo.u
        public Object r() {
            return this.f76459o.r();
        }

        @Override // uo.u
        public String s() {
            return this.f76459o.s();
        }

        @Override // uo.u
        public e0 u() {
            return this.f76459o.u();
        }

        @Override // uo.u
        public ro.l<Object> v() {
            return this.f76459o.v();
        }

        @Override // uo.u
        public bp.e x() {
            return this.f76459o.x();
        }

        @Override // uo.u
        public boolean y() {
            return this.f76459o.y();
        }

        @Override // uo.u
        public boolean z() {
            return this.f76459o.z();
        }
    }

    protected u(yo.u uVar, ro.k kVar, bp.e eVar, ip.b bVar) {
        this(uVar.getFullName(), kVar, uVar.z(), eVar, bVar, uVar.i());
    }

    public boolean A() {
        return this.f76457l != null;
    }

    public boolean B() {
        return false;
    }

    public boolean C() {
        return false;
    }

    public abstract void E(Object obj, Object obj2) throws IOException;

    public abstract Object F(Object obj, Object obj2) throws IOException;

    public void G(String str) {
        this.f76455j = str;
    }

    public void H(e0 e0Var) {
        this.f76456k = e0Var;
    }

    public void I(Class<?>[] clsArr) {
        if (clsArr == null) {
            this.f76457l = null;
        } else {
            this.f76457l = ip.e0.a(clsArr);
        }
    }

    public boolean J(Class<?> cls) {
        ip.e0 e0Var = this.f76457l;
        return e0Var == null || e0Var.b(cls);
    }

    public abstract u K(ro.w wVar);

    public abstract u L(r rVar);

    public u M(String str) {
        ro.w wVar = this.f76448c;
        ro.w wVar2 = wVar == null ? new ro.w(str) : wVar.j(str);
        return wVar2 == this.f76448c ? this : K(wVar2);
    }

    public abstract u N(ro.l<?> lVar);

    @Override // ro.d
    public abstract yo.k a();

    protected IOException f(com.fasterxml.jackson.core.g gVar, Exception exc) throws IOException {
        ip.h.j0(exc);
        ip.h.k0(exc);
        Throwable thF = ip.h.F(exc);
        throw JsonMappingException.l(gVar, ip.h.o(thF), thF);
    }

    protected void g(com.fasterxml.jackson.core.g gVar, Exception exc, Object obj) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            f(gVar, exc);
            return;
        }
        String strH = ip.h.h(obj);
        StringBuilder sb2 = new StringBuilder("Problem deserializing property '");
        sb2.append(getName());
        sb2.append("' (expected type: ");
        sb2.append(getType());
        sb2.append("; actual type: ");
        sb2.append(strH);
        sb2.append(")");
        String strO = ip.h.o(exc);
        if (strO != null) {
            sb2.append(", problem: ");
            sb2.append(strO);
        } else {
            sb2.append(" (no error message provided)");
        }
        throw JsonMappingException.l(gVar, sb2.toString(), exc);
    }

    @Override // ro.d
    public ro.w getFullName() {
        return this.f76448c;
    }

    @Override // ro.d, ip.t
    public final String getName() {
        return this.f76448c.c();
    }

    @Override // ro.d
    public ro.k getType() {
        return this.f76449d;
    }

    protected void h(Exception exc, Object obj) throws IOException {
        g(null, exc, obj);
    }

    public void j(int i11) {
        if (this.f76458m == -1) {
            this.f76458m = i11;
            return;
        }
        throw new IllegalStateException("Property '" + getName() + "' already had index (" + this.f76458m + "), trying to assign " + i11);
    }

    public final Object k(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            return this.f76454i.d(gVar2);
        }
        bp.e eVar = this.f76453h;
        if (eVar != null) {
            return this.f76452g.g(gVar, gVar2, eVar);
        }
        Object objE = this.f76452g.e(gVar, gVar2);
        return objE == null ? this.f76454i.d(gVar2) : objE;
    }

    public abstract void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException;

    public abstract Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException;

    public final Object n(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            if (!vo.q.c(this.f76454i)) {
                return this.f76454i.d(gVar2);
            }
        } else {
            if (this.f76453h != null) {
                return gVar2.I(gVar2.l().I(obj.getClass()), this).f(gVar, gVar2, obj);
            }
            Object objF = this.f76452g.f(gVar, gVar2, obj);
            if (objF != null) {
                return objF;
            }
            if (!vo.q.c(this.f76454i)) {
                return this.f76454i.d(gVar2);
            }
        }
        return obj;
    }

    public int p() {
        throw new IllegalStateException(String.format("Internal error: no creator index for property '%s' (of type %s)", getName(), getClass().getName()));
    }

    protected Class<?> q() {
        return a().k();
    }

    public Object r() {
        return null;
    }

    public String s() {
        return this.f76455j;
    }

    public r t() {
        return this.f76454i;
    }

    public String toString() {
        return "[property '" + getName() + "']";
    }

    public e0 u() {
        return this.f76456k;
    }

    public ro.l<Object> v() {
        ro.l<Object> lVar = this.f76452g;
        if (lVar == f76447n) {
            return null;
        }
        return lVar;
    }

    public bp.e x() {
        return this.f76453h;
    }

    public boolean y() {
        ro.l<Object> lVar = this.f76452g;
        return (lVar == null || lVar == f76447n) ? false : true;
    }

    public boolean z() {
        return this.f76453h != null;
    }

    protected u(ro.w wVar, ro.k kVar, ro.w wVar2, bp.e eVar, ip.b bVar, ro.v vVar) {
        super(vVar);
        this.f76458m = -1;
        if (wVar == null) {
            this.f76448c = ro.w.f66184e;
        } else {
            this.f76448c = wVar.g();
        }
        this.f76449d = kVar;
        this.f76450e = wVar2;
        this.f76451f = bVar;
        this.f76457l = null;
        this.f76453h = eVar != null ? eVar.g(this) : eVar;
        ro.l<Object> lVar = f76447n;
        this.f76452g = lVar;
        this.f76454i = lVar;
    }

    protected u(ro.w wVar, ro.k kVar, ro.v vVar, ro.l<Object> lVar) {
        super(vVar);
        this.f76458m = -1;
        if (wVar == null) {
            this.f76448c = ro.w.f66184e;
        } else {
            this.f76448c = wVar.g();
        }
        this.f76449d = kVar;
        this.f76450e = null;
        this.f76451f = null;
        this.f76457l = null;
        this.f76453h = null;
        this.f76452g = lVar;
        this.f76454i = lVar;
    }

    public void D() {
    }

    public void o(ro.f fVar) {
    }

    protected u(u uVar) {
        super(uVar);
        this.f76458m = -1;
        this.f76448c = uVar.f76448c;
        this.f76449d = uVar.f76449d;
        this.f76450e = uVar.f76450e;
        this.f76451f = uVar.f76451f;
        this.f76452g = uVar.f76452g;
        this.f76453h = uVar.f76453h;
        this.f76455j = uVar.f76455j;
        this.f76458m = uVar.f76458m;
        this.f76457l = uVar.f76457l;
        this.f76456k = uVar.f76456k;
        this.f76454i = uVar.f76454i;
    }

    protected u(u uVar, ro.l<?> lVar, r rVar) {
        super(uVar);
        this.f76458m = -1;
        this.f76448c = uVar.f76448c;
        this.f76449d = uVar.f76449d;
        this.f76450e = uVar.f76450e;
        this.f76451f = uVar.f76451f;
        this.f76453h = uVar.f76453h;
        this.f76455j = uVar.f76455j;
        this.f76458m = uVar.f76458m;
        if (lVar == null) {
            this.f76452g = f76447n;
        } else {
            this.f76452g = lVar;
        }
        this.f76457l = uVar.f76457l;
        this.f76456k = uVar.f76456k;
        this.f76454i = rVar == f76447n ? this.f76452g : rVar;
    }

    protected u(u uVar, ro.w wVar) {
        super(uVar);
        this.f76458m = -1;
        this.f76448c = wVar;
        this.f76449d = uVar.f76449d;
        this.f76450e = uVar.f76450e;
        this.f76451f = uVar.f76451f;
        this.f76452g = uVar.f76452g;
        this.f76453h = uVar.f76453h;
        this.f76455j = uVar.f76455j;
        this.f76458m = uVar.f76458m;
        this.f76457l = uVar.f76457l;
        this.f76456k = uVar.f76456k;
        this.f76454i = uVar.f76454i;
    }
}
