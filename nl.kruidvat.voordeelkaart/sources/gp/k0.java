package gp;

import java.io.IOException;

/* JADX INFO: compiled from: StringSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public final class k0 extends i0<Object> {
    public k0() {
        super(String.class, false);
    }

    @Override // ro.o
    public boolean d(ro.a0 a0Var, Object obj) {
        return ((String) obj).isEmpty();
    }

    @Override // gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.v2((String) obj);
    }

    @Override // gp.i0, ro.o
    public final void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        eVar.v2((String) obj);
    }
}
