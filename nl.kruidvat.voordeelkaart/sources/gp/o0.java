package gp;

import java.io.IOException;

/* JADX INFO: compiled from: ToStringSerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o0 extends j0<Object> {
    public o0(Class<?> cls) {
        super(cls, false);
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, Object obj) {
        return v(obj).isEmpty();
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.v2(v(obj));
    }

    @Override // ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(obj, com.fasterxml.jackson.core.i.VALUE_STRING));
        f(obj, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    public abstract String v(Object obj);
}
