package fp;

import java.io.IOException;
import java.io.Serializable;
import java.util.Set;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: UnwrappingBeanSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class t extends gp.d implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final ip.s f30619m;

    public t(gp.d dVar, ip.s sVar) {
        super(dVar, sVar);
        this.f30619m = sVar;
    }

    @Override // gp.d
    protected gp.d F(Set<String> set, Set<String> set2) {
        return new t(this, set, set2);
    }

    @Override // gp.d
    public gp.d G(Object obj) {
        return new t(this, this.f32836i, obj);
    }

    @Override // gp.d
    public gp.d H(i iVar) {
        return new t(this, iVar);
    }

    @Override // gp.d
    protected gp.d I(ep.c[] cVarArr, ep.c[] cVarArr2) {
        return new t(this, cVarArr, cVarArr2);
    }

    @Override // ro.o
    public boolean e() {
        return true;
    }

    @Override // gp.j0, ro.o
    public final void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.i0(obj);
        if (this.f32836i != null) {
            y(obj, eVar, a0Var, false);
        } else if (this.f32834g != null) {
            E(obj, eVar, a0Var);
        } else {
            D(obj, eVar, a0Var);
        }
    }

    @Override // gp.d, ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        if (a0Var.n0(z.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            a0Var.p(c(), "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`");
        }
        eVar.i0(obj);
        if (this.f32836i != null) {
            x(obj, eVar, a0Var, hVar);
        } else if (this.f32834g != null) {
            E(obj, eVar, a0Var);
        } else {
            D(obj, eVar, a0Var);
        }
    }

    @Override // ro.o
    public ro.o<Object> h(ip.s sVar) {
        return new t(this, sVar);
    }

    public String toString() {
        return "UnwrappingBeanSerializer for " + c().getName();
    }

    public t(t tVar, i iVar) {
        super(tVar, iVar);
        this.f30619m = tVar.f30619m;
    }

    public t(t tVar, i iVar, Object obj) {
        super(tVar, iVar, obj);
        this.f30619m = tVar.f30619m;
    }

    protected t(t tVar, Set<String> set, Set<String> set2) {
        super(tVar, set, set2);
        this.f30619m = tVar.f30619m;
    }

    protected t(t tVar, ep.c[] cVarArr, ep.c[] cVarArr2) {
        super(tVar, cVarArr, cVarArr2);
        this.f30619m = tVar.f30619m;
    }

    @Override // gp.d
    protected gp.d A() {
        return this;
    }
}
