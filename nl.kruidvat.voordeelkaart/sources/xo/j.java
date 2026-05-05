package xo;

import gp.i0;
import java.io.IOException;
import java.nio.file.Path;
import ro.a0;

/* JADX INFO: compiled from: NioPathSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends i0<Path> {
    public j() {
        super(b.a());
    }

    @Override // gp.j0, ro.o
    public /* bridge */ /* synthetic */ void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        v(f.a(obj), eVar, a0Var);
    }

    @Override // gp.i0, ro.o
    public /* bridge */ /* synthetic */ void g(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        x(f.a(obj), eVar, a0Var, hVar);
    }

    public void v(Path path, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.v2(path.toUri().toString());
    }

    public void x(Path path, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.f(path, b.a(), com.fasterxml.jackson.core.i.VALUE_STRING));
        v(path, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }
}
