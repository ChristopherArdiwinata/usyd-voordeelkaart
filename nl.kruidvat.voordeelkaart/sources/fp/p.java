package fp;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: TypeWrappedSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends ro.o<Object> implements ep.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final bp.h f30615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.o<Object> f30616b;

    public p(bp.h hVar, ro.o<?> oVar) {
        this.f30615a = hVar;
        this.f30616b = oVar;
    }

    @Override // ep.i
    public ro.o<?> a(a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<?> oVarJ0 = this.f30616b;
        if (oVarJ0 instanceof ep.i) {
            oVarJ0 = a0Var.j0(oVarJ0, dVar);
        }
        return oVarJ0 == this.f30616b ? this : new p(this.f30615a, oVarJ0);
    }

    @Override // ro.o
    public Class<Object> c() {
        return Object.class;
    }

    @Override // ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        this.f30616b.g(obj, eVar, a0Var, this.f30615a);
    }

    @Override // ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        this.f30616b.g(obj, eVar, a0Var, hVar);
    }
}
