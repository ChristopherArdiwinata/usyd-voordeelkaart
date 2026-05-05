package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: ValueNode.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t extends b {
    protected t() {
    }

    @Override // ro.n
    public void b(com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(this, j()));
        a(eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    public abstract com.fasterxml.jackson.core.i j();
}
