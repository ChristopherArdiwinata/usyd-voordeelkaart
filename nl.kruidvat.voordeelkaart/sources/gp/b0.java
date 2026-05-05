package gp;

import java.io.IOException;
import ro.n;

/* JADX INFO: compiled from: SerializableSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class b0 extends j0<ro.n> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f32826c = new b0();

    protected b0() {
        super(ro.n.class);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, ro.n nVar) {
        if (nVar instanceof n.a) {
            return ((n.a) nVar).c(a0Var);
        }
        return false;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void f(ro.n nVar, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        nVar.a(eVar, a0Var);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void g(ro.n nVar, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        nVar.b(eVar, a0Var, hVar);
    }
}
