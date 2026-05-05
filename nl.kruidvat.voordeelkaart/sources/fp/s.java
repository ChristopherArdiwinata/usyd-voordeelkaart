package fp;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Serializable;
import ro.a0;

/* JADX INFO: compiled from: UnwrappingBeanPropertyWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class s extends ep.c implements Serializable {
    protected final ip.s A;

    public s(ep.c cVar, ip.s sVar) {
        super(cVar);
        this.A = sVar;
    }

    protected s D(ip.s sVar, ko.k kVar) {
        return new s(this, sVar, kVar);
    }

    @Override // ep.c
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public s t(ip.s sVar) {
        return D(ip.s.a(sVar, this.A), new ko.k(sVar.c(this.f26657c.getValue())));
    }

    @Override // ep.c
    protected ro.o<Object> f(k kVar, Class<?> cls, a0 a0Var) throws JsonMappingException {
        ro.k kVar2 = this.f26661g;
        ro.o<Object> oVarV = kVar2 != null ? a0Var.V(a0Var.B(kVar2, cls), this) : a0Var.T(cls, this);
        ip.s sVarA = this.A;
        if (oVarV.e() && (oVarV instanceof t)) {
            sVarA = ip.s.a(sVarA, ((t) oVarV).f30619m);
        }
        ro.o<Object> oVarH = oVarV.h(sVarA);
        this.f26669o = this.f26669o.i(cls, oVarH);
        return oVarH;
    }

    @Override // ep.c
    public void k(ro.o<Object> oVar) {
        if (oVar != null) {
            ip.s sVarA = this.A;
            if (oVar.e() && (oVar instanceof t)) {
                sVarA = ip.s.a(sVarA, ((t) oVar).f30619m);
            }
            oVar = oVar.h(sVarA);
        }
        super.k(oVar);
    }

    @Override // ep.c
    public void v(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        Object objN = n(obj);
        if (objN == null) {
            return;
        }
        ro.o<?> oVarF = this.f26666l;
        if (oVarF == null) {
            Class<?> cls = objN.getClass();
            k kVar = this.f26669o;
            ro.o<?> oVarJ = kVar.j(cls);
            oVarF = oVarJ == null ? f(kVar, cls, a0Var) : oVarJ;
        }
        Object obj2 = this.f26671q;
        if (obj2 != null) {
            if (ep.c.f26656y == obj2) {
                if (oVarF.d(a0Var, objN)) {
                    return;
                }
            } else if (obj2.equals(objN)) {
                return;
            }
        }
        if (objN == obj && g(obj, eVar, a0Var, oVarF)) {
            return;
        }
        if (!oVarF.e()) {
            eVar.T1(this.f26657c);
        }
        bp.h hVar = this.f26668n;
        if (hVar == null) {
            oVarF.f(objN, eVar, a0Var);
        } else {
            oVarF.g(objN, eVar, a0Var, hVar);
        }
    }

    protected s(s sVar, ip.s sVar2, ko.k kVar) {
        super(sVar, kVar);
        this.A = sVar2;
    }
}
