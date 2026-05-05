package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: compiled from: TypeWrappedDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends ro.l<Object> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final bp.e f81393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.l<Object> f81394b;

    public b0(bp.e eVar, ro.l<?> lVar) {
        this.f81393a = eVar;
        this.f81394b = lVar;
    }

    @Override // ro.l, uo.r
    public Object d(ro.g gVar) throws JsonMappingException {
        return this.f81394b.d(gVar);
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return this.f81394b.g(gVar, gVar2, this.f81393a);
    }

    @Override // ro.l
    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        return this.f81394b.f(gVar, gVar2, obj);
    }

    @Override // ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        throw new IllegalStateException("Type-wrapped deserializer's deserializeWithType should never get called");
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return this.f81394b.k(gVar);
    }

    @Override // ro.l
    public Collection<Object> l() {
        return this.f81394b.l();
    }

    @Override // ro.l
    public Class<?> o() {
        return this.f81394b.o();
    }

    @Override // ro.l
    public hp.g q() {
        return this.f81394b.q();
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return this.f81394b.r(fVar);
    }
}
