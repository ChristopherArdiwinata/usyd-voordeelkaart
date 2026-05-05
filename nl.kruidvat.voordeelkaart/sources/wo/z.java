package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;

/* JADX INFO: compiled from: ReferenceTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z<T> extends c0<T> implements uo.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f84551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final uo.w f84552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final bp.e f84553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final ro.l<Object> f84554h;

    public z(ro.k kVar, uo.w wVar, bp.e eVar, ro.l<?> lVar) {
        super(kVar);
        this.f84552f = wVar;
        this.f84551e = kVar;
        this.f84554h = lVar;
        this.f84553g = eVar;
    }

    @Override // wo.c0
    public uo.w L0() {
        return this.f84552f;
    }

    @Override // wo.c0
    public ro.k M0() {
        return this.f84551e;
    }

    public abstract Object T0(T t11);

    public abstract T U0(Object obj);

    public abstract T V0(T t11, Object obj);

    protected abstract z<T> W0(bp.e eVar, ro.l<?> lVar);

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.l<?> lVar = this.f84554h;
        ro.l<?> lVarI = lVar == null ? gVar.I(this.f84551e.c(), dVar) : gVar.f0(lVar, dVar, this.f84551e.c());
        bp.e eVarG = this.f84553g;
        if (eVarG != null) {
            eVarG = eVarG.g(dVar);
        }
        return (lVarI == this.f84554h && eVarG == this.f84553g) ? this : W0(eVarG, lVarI);
    }

    @Override // ro.l, uo.r
    public abstract T d(ro.g gVar) throws JsonMappingException;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ro.l
    public T e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        uo.w wVar = this.f84552f;
        if (wVar != null) {
            return (T) f(gVar, gVar2, wVar.y(gVar2));
        }
        bp.e eVar = this.f84553g;
        return (T) U0(eVar == null ? this.f84554h.e(gVar, gVar2) : this.f84554h.g(gVar, gVar2, eVar));
    }

    @Override // ro.l
    public T f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, T t11) throws IOException {
        Object objE;
        if (this.f84554h.r(gVar2.k()).equals(Boolean.FALSE) || this.f84553g != null) {
            bp.e eVar = this.f84553g;
            objE = eVar == null ? this.f84554h.e(gVar, gVar2) : this.f84554h.g(gVar, gVar2, eVar);
        } else {
            Object objT0 = T0(t11);
            if (objT0 == null) {
                bp.e eVar2 = this.f84553g;
                return U0(eVar2 == null ? this.f84554h.e(gVar, gVar2) : this.f84554h.g(gVar, gVar2, eVar2));
            }
            objE = this.f84554h.f(gVar, gVar2, objT0);
        }
        return V0(t11, objE);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            return d(gVar2);
        }
        bp.e eVar2 = this.f84553g;
        return eVar2 == null ? e(gVar, gVar2) : U0(eVar2.c(gVar, gVar2));
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.DYNAMIC;
    }

    @Override // ro.l
    public hp.g q() {
        ro.l<Object> lVar = this.f84554h;
        return lVar != null ? lVar.q() : super.q();
    }
}
