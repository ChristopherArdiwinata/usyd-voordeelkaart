package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import io.e0;
import java.io.IOException;

/* JADX INFO: compiled from: JsonValueSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class s extends j0<Object> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final yo.k f32871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final bp.h f32872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.o<Object> f32873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.d f32874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.k f32875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f32876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient fp.k f32877i;

    /* JADX INFO: compiled from: JsonValueSerializer.java */
    static class a extends bp.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final bp.h f32878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Object f32879b;

        public a(bp.h hVar, Object obj) {
            this.f32878a = hVar;
            this.f32879b = obj;
        }

        @Override // bp.h
        public bp.h a(ro.d dVar) {
            throw new UnsupportedOperationException();
        }

        @Override // bp.h
        public String b() {
            return this.f32878a.b();
        }

        @Override // bp.h
        public e0.a c() {
            return this.f32878a.c();
        }

        @Override // bp.h
        public po.b g(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException {
            bVar.f61771a = this.f32879b;
            return this.f32878a.g(eVar, bVar);
        }

        @Override // bp.h
        public po.b h(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException {
            return this.f32878a.h(eVar, bVar);
        }
    }

    public s(yo.k kVar, bp.h hVar, ro.o<?> oVar) {
        super(kVar.f());
        this.f32871c = kVar;
        this.f32875g = kVar.f();
        this.f32872d = hVar;
        this.f32873e = oVar;
        this.f32874f = null;
        this.f32876h = true;
        this.f32877i = fp.k.c();
    }

    private static final Class<Object> x(Class<?> cls) {
        return cls == null ? Object.class : cls;
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        bp.h hVarA = this.f32872d;
        if (hVarA != null) {
            hVarA = hVarA.a(dVar);
        }
        ro.o<?> oVar = this.f32873e;
        if (oVar != null) {
            return z(dVar, hVarA, a0Var.i0(oVar, dVar), this.f32876h);
        }
        if (!a0Var.m0(ro.q.USE_STATIC_TYPING) && !this.f32875g.H()) {
            return dVar != this.f32874f ? z(dVar, hVarA, oVar, this.f32876h) : this;
        }
        ro.o<Object> oVarP = a0Var.P(this.f32875g, dVar);
        return z(dVar, hVarA, oVarP, y(this.f32875g.q(), oVarP));
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, Object obj) {
        Object objN = this.f32871c.n(obj);
        if (objN == null) {
            return true;
        }
        ro.o<Object> oVarV = this.f32873e;
        if (oVarV == null) {
            try {
                oVarV = v(a0Var, objN.getClass());
            } catch (JsonMappingException e11) {
                throw new RuntimeJsonMappingException(e11);
            }
        }
        return oVarV.d(a0Var, objN);
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        Object objN;
        try {
            objN = this.f32871c.n(obj);
        } catch (Exception e11) {
            u(a0Var, e11, obj, this.f32871c.d() + "()");
            objN = null;
        }
        if (objN == null) {
            a0Var.F(eVar);
            return;
        }
        ro.o<Object> oVarV = this.f32873e;
        if (oVarV == null) {
            oVarV = v(a0Var, objN.getClass());
        }
        bp.h hVar = this.f32872d;
        if (hVar != null) {
            oVarV.g(objN, eVar, a0Var, hVar);
        } else {
            oVarV.f(objN, eVar, a0Var);
        }
    }

    @Override // ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        Object objN;
        try {
            objN = this.f32871c.n(obj);
        } catch (Exception e11) {
            u(a0Var, e11, obj, this.f32871c.d() + "()");
            objN = null;
        }
        if (objN == null) {
            a0Var.F(eVar);
            return;
        }
        ro.o<Object> oVarV = this.f32873e;
        if (oVarV == null) {
            oVarV = v(a0Var, objN.getClass());
        } else if (this.f32876h) {
            po.b bVarG = hVar.g(eVar, hVar.d(obj, com.fasterxml.jackson.core.i.VALUE_STRING));
            oVarV.f(objN, eVar, a0Var);
            hVar.h(eVar, bVarG);
            return;
        }
        oVarV.g(objN, eVar, a0Var, new a(hVar, obj));
    }

    public String toString() {
        return "(@JsonValue serializer for method " + this.f32871c.k() + "#" + this.f32871c.d() + ")";
    }

    protected ro.o<Object> v(ro.a0 a0Var, Class<?> cls) throws JsonMappingException {
        ro.o<Object> oVarJ = this.f32877i.j(cls);
        if (oVarJ != null) {
            return oVarJ;
        }
        if (!this.f32875g.x()) {
            ro.o<Object> oVarO = a0Var.O(cls, this.f32874f);
            this.f32877i = this.f32877i.a(cls, oVarO).f30596b;
            return oVarO;
        }
        ro.k kVarB = a0Var.B(this.f32875g, cls);
        ro.o<Object> oVarP = a0Var.P(kVarB, this.f32874f);
        this.f32877i = this.f32877i.b(kVarB, oVarP).f30596b;
        return oVarP;
    }

    protected boolean y(Class<?> cls, ro.o<?> oVar) {
        if (cls.isPrimitive()) {
            if (cls != Integer.TYPE && cls != Boolean.TYPE && cls != Double.TYPE) {
                return false;
            }
        } else if (cls != String.class && cls != Integer.class && cls != Boolean.class && cls != Double.class) {
            return false;
        }
        return s(oVar);
    }

    protected s z(ro.d dVar, bp.h hVar, ro.o<?> oVar, boolean z11) {
        return (this.f32874f == dVar && this.f32872d == hVar && this.f32873e == oVar && z11 == this.f32876h) ? this : new s(this, dVar, hVar, oVar, z11);
    }

    public s(s sVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, boolean z11) {
        super(x(sVar.c()));
        this.f32871c = sVar.f32871c;
        this.f32875g = sVar.f32875g;
        this.f32872d = hVar;
        this.f32873e = oVar;
        this.f32874f = dVar;
        this.f32876h = z11;
        this.f32877i = fp.k.c();
    }
}
