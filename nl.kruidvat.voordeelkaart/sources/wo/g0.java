package wo;

import java.io.IOException;

/* JADX INFO: compiled from: StdScalarDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g0<T> extends c0<T> {
    protected g0(Class<?> cls) {
        super(cls);
    }

    @Override // ro.l
    public T f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, T t11) throws IOException {
        gVar2.a0(this);
        return e(gVar, gVar2);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.f(gVar, gVar2);
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.CONSTANT;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.OtherScalar;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.FALSE;
    }

    protected g0(g0<?> g0Var) {
        super(g0Var);
    }
}
