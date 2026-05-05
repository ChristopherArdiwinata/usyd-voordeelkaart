package gp;

import java.io.IOException;

/* JADX INFO: compiled from: TokenBufferSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class p0 extends j0<ip.b0> {
    public p0() {
        super(ip.b0.class);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void f(ip.b0 b0Var, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        b0Var.V2(eVar);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void g(ip.b0 b0Var, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(b0Var, com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT));
        f(b0Var, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }
}
