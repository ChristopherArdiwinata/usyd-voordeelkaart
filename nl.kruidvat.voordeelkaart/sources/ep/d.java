package ep;

import fp.t;
import java.io.IOException;
import java.util.Set;
import ro.a0;

/* JADX INFO: compiled from: BeanSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends gp.d {
    public d(ro.k kVar, e eVar, c[] cVarArr, c[] cVarArr2) {
        super(kVar, eVar, cVarArr, cVarArr2);
    }

    public static d J(ro.k kVar, e eVar) {
        return new d(kVar, eVar, gp.d.f32829l, null);
    }

    @Override // gp.d
    protected gp.d A() {
        return (this.f32836i == null && this.f32833f == null && this.f32834g == null) ? new fp.b(this) : this;
    }

    @Override // gp.d
    protected gp.d F(Set<String> set, Set<String> set2) {
        return new d(this, set, set2);
    }

    @Override // gp.d
    public gp.d G(Object obj) {
        return new d(this, this.f32836i, obj);
    }

    @Override // gp.d
    public gp.d H(fp.i iVar) {
        return new d(this, iVar, this.f32834g);
    }

    @Override // gp.d
    protected gp.d I(c[] cVarArr, c[] cVarArr2) {
        return new d(this, cVarArr, cVarArr2);
    }

    @Override // gp.j0, ro.o
    public final void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        if (this.f32836i != null) {
            eVar.i0(obj);
            y(obj, eVar, a0Var, true);
            return;
        }
        eVar.s2(obj);
        if (this.f32834g != null) {
            E(obj, eVar, a0Var);
        } else {
            D(obj, eVar, a0Var);
        }
        eVar.R1();
    }

    @Override // ro.o
    public ro.o<Object> h(ip.s sVar) {
        return new t(this, sVar);
    }

    public String toString() {
        return "BeanSerializer for " + c().getName();
    }

    protected d(gp.d dVar, fp.i iVar, Object obj) {
        super(dVar, iVar, obj);
    }

    protected d(gp.d dVar, Set<String> set, Set<String> set2) {
        super(dVar, set, set2);
    }

    protected d(gp.d dVar, c[] cVarArr, c[] cVarArr2) {
        super(dVar, cVarArr, cVarArr2);
    }
}
