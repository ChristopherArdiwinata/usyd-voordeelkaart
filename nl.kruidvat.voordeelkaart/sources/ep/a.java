package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import gp.u;
import java.util.Map;
import ro.a0;
import ro.y;

/* JADX INFO: compiled from: AnyGetterWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.d f26647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final yo.k f26648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ro.o<Object> f26649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected u f26650d;

    public a(ro.d dVar, yo.k kVar, ro.o<?> oVar) {
        this.f26648b = kVar;
        this.f26647a = dVar;
        this.f26649c = oVar;
        if (oVar instanceof u) {
            this.f26650d = (u) oVar;
        }
    }

    public void a(y yVar) {
        this.f26648b.i(yVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public void b(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, m mVar) throws Exception {
        Object objN = this.f26648b.n(obj);
        if (objN == null) {
            return;
        }
        if (!(objN instanceof Map)) {
            a0Var.q(this.f26647a.getType(), String.format("Value returned by 'any-getter' (%s()) not java.util.Map but %s", this.f26648b.d(), objN.getClass().getName()));
        }
        u uVar = this.f26650d;
        if (uVar != null) {
            uVar.N(a0Var, eVar, obj, (Map) objN, mVar, null);
        } else {
            this.f26649c.f(objN, eVar, a0Var);
        }
    }

    public void c(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws Exception {
        Object objN = this.f26648b.n(obj);
        if (objN == null) {
            return;
        }
        if (!(objN instanceof Map)) {
            a0Var.q(this.f26647a.getType(), String.format("Value returned by 'any-getter' %s() not java.util.Map but %s", this.f26648b.d(), objN.getClass().getName()));
        }
        u uVar = this.f26650d;
        if (uVar != null) {
            uVar.S((Map) objN, eVar, a0Var);
        } else {
            this.f26649c.f(objN, eVar, a0Var);
        }
    }

    public void d(a0 a0Var) throws JsonMappingException {
        ro.o<?> oVar = this.f26649c;
        if (oVar instanceof i) {
            ro.o<?> oVarI0 = a0Var.i0(oVar, this.f26647a);
            this.f26649c = oVarI0;
            if (oVarI0 instanceof u) {
                this.f26650d = (u) oVarI0;
            }
        }
    }
}
