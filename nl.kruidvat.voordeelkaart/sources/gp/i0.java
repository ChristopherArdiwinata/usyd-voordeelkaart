package gp;

import java.io.IOException;

/* JADX INFO: compiled from: StdScalarSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i0<T> extends j0<T> {
    protected i0(Class<T> cls) {
        super(cls);
    }

    @Override // ro.o
    public void g(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(t11, com.fasterxml.jackson.core.i.VALUE_STRING));
        f(t11, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    protected i0(Class<?> cls, boolean z11) {
        super(cls);
    }
}
