package ep;

import io.r;
import java.io.Serializable;
import ro.a0;
import yo.u;

/* JADX INFO: compiled from: VirtualBeanPropertyWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s extends c implements Serializable {
    protected s() {
    }

    protected static boolean D(r.b bVar) {
        r.a aVarH;
        return (bVar == null || (aVarH = bVar.h()) == r.a.ALWAYS || aVarH == r.a.USE_DEFAULTS) ? false : true;
    }

    protected static Object E(r.b bVar) {
        if (bVar == null) {
            return Boolean.FALSE;
        }
        r.a aVarH = bVar.h();
        if (aVarH == r.a.ALWAYS || aVarH == r.a.NON_NULL || aVarH == r.a.USE_DEFAULTS) {
            return null;
        }
        return c.f26656y;
    }

    protected abstract Object F(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception;

    public abstract s G(to.q<?> qVar, yo.d dVar, u uVar, ro.k kVar);

    @Override // ep.c
    public void u(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        Object objF = F(obj, eVar, a0Var);
        if (objF == null) {
            ro.o<Object> oVar = this.f26667m;
            if (oVar != null) {
                oVar.f(null, eVar, a0Var);
                return;
            } else {
                eVar.V1();
                return;
            }
        }
        ro.o<?> oVarF = this.f26666l;
        if (oVarF == null) {
            Class<?> cls = objF.getClass();
            fp.k kVar = this.f26669o;
            ro.o<?> oVarJ = kVar.j(cls);
            oVarF = oVarJ == null ? f(kVar, cls, a0Var) : oVarJ;
        }
        Object obj2 = this.f26671q;
        if (obj2 != null) {
            if (c.f26656y == obj2) {
                if (oVarF.d(a0Var, objF)) {
                    y(obj, eVar, a0Var);
                    return;
                }
            } else if (obj2.equals(objF)) {
                y(obj, eVar, a0Var);
                return;
            }
        }
        if (objF == obj && g(obj, eVar, a0Var, oVarF)) {
            return;
        }
        bp.h hVar = this.f26668n;
        if (hVar == null) {
            oVarF.f(objF, eVar, a0Var);
        } else {
            oVarF.g(objF, eVar, a0Var, hVar);
        }
    }

    @Override // ep.c
    public void v(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        Object objF = F(obj, eVar, a0Var);
        if (objF == null) {
            if (this.f26667m != null) {
                eVar.T1(this.f26657c);
                this.f26667m.f(null, eVar, a0Var);
                return;
            }
            return;
        }
        ro.o<?> oVarF = this.f26666l;
        if (oVarF == null) {
            Class<?> cls = objF.getClass();
            fp.k kVar = this.f26669o;
            ro.o<?> oVarJ = kVar.j(cls);
            oVarF = oVarJ == null ? f(kVar, cls, a0Var) : oVarJ;
        }
        Object obj2 = this.f26671q;
        if (obj2 != null) {
            if (c.f26656y == obj2) {
                if (oVarF.d(a0Var, objF)) {
                    return;
                }
            } else if (obj2.equals(objF)) {
                return;
            }
        }
        if (objF == obj && g(obj, eVar, a0Var, oVarF)) {
            return;
        }
        eVar.T1(this.f26657c);
        bp.h hVar = this.f26668n;
        if (hVar == null) {
            oVarF.f(objF, eVar, a0Var);
        } else {
            oVarF.g(objF, eVar, a0Var, hVar);
        }
    }

    protected s(u uVar, ip.b bVar, ro.k kVar, ro.o<?> oVar, bp.h hVar, ro.k kVar2, r.b bVar2, Class<?>[] clsArr) {
        super(uVar, uVar.v(), bVar, kVar, oVar, hVar, kVar2, D(bVar2), E(bVar2), clsArr);
    }
}
