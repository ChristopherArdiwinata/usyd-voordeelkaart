package fp;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.Set;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: BeanAsArraySerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends gp.d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final gp.d f30565m;

    public b(gp.d dVar) {
        super(dVar, (i) null);
        this.f30565m = dVar;
    }

    private boolean J(a0 a0Var) {
        return ((this.f32832e == null || a0Var.W() == null) ? this.f32831d : this.f32832e).length == 1;
    }

    @Override // gp.d
    public gp.d G(Object obj) {
        return new b(this, this.f32836i, obj);
    }

    @Override // gp.d
    public gp.d H(i iVar) {
        return this.f30565m.H(iVar);
    }

    protected final void K(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        ep.c[] cVarArr = (this.f32832e == null || a0Var.W() == null) ? this.f32831d : this.f32832e;
        int i11 = 0;
        try {
            int length = cVarArr.length;
            while (i11 < length) {
                ep.c cVar = cVarArr[i11];
                if (cVar == null) {
                    eVar.V1();
                } else {
                    cVar.u(obj, eVar, a0Var);
                }
                i11++;
            }
        } catch (Exception e11) {
            u(a0Var, e11, obj, cVarArr[i11].getName());
        } catch (StackOverflowError e12) {
            JsonMappingException jsonMappingExceptionJ = JsonMappingException.j(eVar, "Infinite recursion (StackOverflowError)", e12);
            jsonMappingExceptionJ.e(obj, cVarArr[i11].getName());
            throw jsonMappingExceptionJ;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gp.d
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b F(Set<String> set, Set<String> set2) {
        return new b(this, set, set2);
    }

    @Override // ro.o
    public boolean e() {
        return false;
    }

    @Override // gp.j0, ro.o
    public final void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        if (a0Var.n0(z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && J(a0Var)) {
            K(obj, eVar, a0Var);
            return;
        }
        eVar.p2(obj);
        K(obj, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.d, ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        if (this.f32836i != null) {
            x(obj, eVar, a0Var, hVar);
            return;
        }
        po.b bVarZ = z(hVar, obj, com.fasterxml.jackson.core.i.START_ARRAY);
        hVar.g(eVar, bVarZ);
        eVar.i0(obj);
        K(obj, eVar, a0Var);
        hVar.h(eVar, bVarZ);
    }

    @Override // ro.o
    public ro.o<Object> h(ip.s sVar) {
        return this.f30565m.h(sVar);
    }

    public String toString() {
        return "BeanAsArraySerializer for " + c().getName();
    }

    protected b(gp.d dVar, Set<String> set, Set<String> set2) {
        super(dVar, set, set2);
        this.f30565m = dVar;
    }

    protected b(gp.d dVar, i iVar, Object obj) {
        super(dVar, iVar, obj);
        this.f30565m = dVar;
    }

    @Override // gp.d
    protected gp.d A() {
        return this;
    }

    @Override // gp.d
    protected gp.d I(ep.c[] cVarArr, ep.c[] cVarArr2) {
        return this;
    }
}
