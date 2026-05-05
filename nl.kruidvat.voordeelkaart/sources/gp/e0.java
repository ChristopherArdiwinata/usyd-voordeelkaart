package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;

/* JADX INFO: compiled from: StdDelegatingSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class e0 extends j0<Object> implements ep.i, ep.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ip.j<Object, ?> f32848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f32849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.o<Object> f32850e;

    public e0(ip.j<Object, ?> jVar, ro.k kVar, ro.o<?> oVar) {
        super(kVar);
        this.f32848c = jVar;
        this.f32849d = kVar;
        this.f32850e = oVar;
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<?> oVarJ0 = this.f32850e;
        ro.k kVarA = this.f32849d;
        if (oVarJ0 == null) {
            if (kVarA == null) {
                kVarA = this.f32848c.a(a0Var.l());
            }
            if (!kVarA.J()) {
                oVarJ0 = a0Var.U(kVarA);
            }
        }
        if (oVarJ0 instanceof ep.i) {
            oVarJ0 = a0Var.j0(oVarJ0, dVar);
        }
        return (oVarJ0 == this.f32850e && kVarA == this.f32849d) ? this : y(this.f32848c, kVarA, oVarJ0);
    }

    @Override // ep.o
    public void b(ro.a0 a0Var) throws JsonMappingException {
        Object obj = this.f32850e;
        if (obj == null || !(obj instanceof ep.o)) {
            return;
        }
        ((ep.o) obj).b(a0Var);
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, Object obj) {
        Object objX = x(obj);
        if (objX == null) {
            return true;
        }
        ro.o<Object> oVar = this.f32850e;
        return oVar == null ? obj == null : oVar.d(a0Var, objX);
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        Object objX = x(obj);
        if (objX == null) {
            a0Var.F(eVar);
            return;
        }
        ro.o<Object> oVarV = this.f32850e;
        if (oVarV == null) {
            oVarV = v(objX, a0Var);
        }
        oVarV.f(objX, eVar, a0Var);
    }

    @Override // ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        Object objX = x(obj);
        ro.o<Object> oVarV = this.f32850e;
        if (oVarV == null) {
            oVarV = v(obj, a0Var);
        }
        oVarV.g(objX, eVar, a0Var, hVar);
    }

    protected ro.o<Object> v(Object obj, ro.a0 a0Var) throws JsonMappingException {
        return a0Var.S(obj.getClass());
    }

    protected Object x(Object obj) {
        return this.f32848c.convert(obj);
    }

    protected e0 y(ip.j<Object, ?> jVar, ro.k kVar, ro.o<?> oVar) {
        ip.h.o0(e0.class, this, "withDelegate");
        return new e0(jVar, kVar, oVar);
    }
}
