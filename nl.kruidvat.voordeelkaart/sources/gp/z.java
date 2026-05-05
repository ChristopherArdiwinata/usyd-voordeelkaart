package gp;

import java.io.IOException;

/* JADX INFO: compiled from: RawSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class z<T> extends j0<T> {
    public z(Class<?> cls) {
        super(cls, false);
    }

    @Override // gp.j0, ro.o
    public void f(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.m2(t11.toString());
    }

    @Override // ro.o
    public void g(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(t11, com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT));
        f(t11, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }
}
