package vo;

import java.io.IOException;
import java.lang.reflect.Constructor;
import uo.u;

/* JADX INFO: compiled from: InnerClassProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends u.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final transient Constructor<?> f81442p;

    public j(uo.u uVar, Constructor<?> constructor) {
        super(uVar);
        this.f81442p = constructor;
    }

    @Override // uo.u.a
    protected uo.u P(uo.u uVar) {
        return uVar == this.f76459o ? this : new j(uVar, this.f81442p);
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Object objNewInstance;
        Object objG;
        if (gVar.z() == com.fasterxml.jackson.core.i.VALUE_NULL) {
            objG = this.f76452g.d(gVar2);
        } else {
            bp.e eVar = this.f76453h;
            if (eVar != null) {
                objG = this.f76452g.g(gVar, gVar2, eVar);
            } else {
                try {
                    objNewInstance = this.f81442p.newInstance(obj);
                } catch (Exception e11) {
                    ip.h.n0(e11, String.format("Failed to instantiate class %s, problem: %s", this.f81442p.getDeclaringClass().getName(), e11.getMessage()));
                    objNewInstance = null;
                }
                this.f76452g.f(gVar, gVar2, objNewInstance);
                objG = objNewInstance;
            }
        }
        E(obj, objG);
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        return F(obj, k(gVar, gVar2));
    }
}
