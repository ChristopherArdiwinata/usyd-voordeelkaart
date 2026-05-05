package gp;

import java.io.IOException;

/* JADX INFO: compiled from: ToEmptyObjectSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class m0 extends j0<Object> {
    protected m0(Class<?> cls) {
        super(cls, false);
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, Object obj) {
        return true;
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.t2(obj, 0);
        eVar.R1();
    }

    @Override // ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        hVar.h(eVar, hVar.g(eVar, hVar.d(obj, com.fasterxml.jackson.core.i.START_OBJECT)));
    }

    public m0(ro.k kVar) {
        super(kVar);
    }
}
