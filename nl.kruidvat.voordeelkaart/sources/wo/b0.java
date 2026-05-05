package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: StdDelegatingDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b0<T> extends c0<T> implements uo.i, uo.s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ip.j<Object, T> f84365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.k f84366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.l<Object> f84367g;

    public b0(ip.j<?, T> jVar) {
        super((Class<?>) Object.class);
        this.f84365e = jVar;
        this.f84366f = null;
        this.f84367g = null;
    }

    protected T T0(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f84365e.convert(obj);
    }

    protected Object U0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        throw new UnsupportedOperationException(String.format("Cannot update object of type %s (using deserializer for type %s)" + obj.getClass().getName(), this.f84366f));
    }

    protected T V0(Object obj) {
        return this.f84365e.convert(obj);
    }

    public ro.l<T> W0(ro.l<?> lVar) {
        ip.h.o0(b0.class, this, "replaceDelegatee");
        return lVar == this.f84367g ? this : new b0(this.f84365e, this.f84366f, lVar);
    }

    protected b0<T> X0(ip.j<Object, T> jVar, ro.k kVar, ro.l<?> lVar) {
        ip.h.o0(b0.class, this, "withDelegate");
        return new b0<>(jVar, kVar, lVar);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.l<?> lVar = this.f84367g;
        if (lVar != null) {
            ro.l<?> lVarF0 = gVar.f0(lVar, dVar, this.f84366f);
            return lVarF0 != this.f84367g ? X0(this.f84365e, this.f84366f, lVarF0) : this;
        }
        ro.k kVarB = this.f84365e.b(gVar.l());
        return X0(this.f84365e, kVarB, gVar.I(kVarB, dVar));
    }

    @Override // ro.l, uo.r
    public Object b(ro.g gVar) throws JsonMappingException {
        return T0(this.f84367g.b(gVar));
    }

    @Override // uo.s
    public void c(ro.g gVar) throws JsonMappingException {
        uo.r rVar = this.f84367g;
        if (rVar == null || !(rVar instanceof uo.s)) {
            return;
        }
        ((uo.s) rVar).c(gVar);
    }

    @Override // ro.l, uo.r
    public T d(ro.g gVar) throws JsonMappingException {
        return T0(this.f84367g.d(gVar));
    }

    @Override // ro.l
    public T e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objE = this.f84367g.e(gVar, gVar2);
        if (objE == null) {
            return null;
        }
        return V0(objE);
    }

    @Override // ro.l
    public T f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        return this.f84366f.q().isAssignableFrom(obj.getClass()) ? (T) this.f84367g.f(gVar, gVar2, obj) : (T) U0(gVar, gVar2, obj);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        Object objE = this.f84367g.e(gVar, gVar2);
        if (objE == null) {
            return null;
        }
        return V0(objE);
    }

    @Override // ro.l
    public Object h(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar, T t11) throws IOException {
        return !this.f84366f.q().isAssignableFrom(t11.getClass()) ? U0(gVar, gVar2, t11) : this.f84367g.f(gVar, gVar2, t11);
    }

    @Override // ro.l
    public ip.a j() {
        return this.f84367g.j();
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return T0(this.f84367g.k(gVar));
    }

    @Override // ro.l
    public Collection<Object> l() {
        return this.f84367g.l();
    }

    @Override // wo.c0, ro.l
    public Class<?> o() {
        return this.f84367g.o();
    }

    @Override // ro.l
    public boolean p() {
        ro.l<Object> lVar = this.f84367g;
        return lVar != null && lVar.p();
    }

    @Override // ro.l
    public hp.g q() {
        return this.f84367g.q();
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return this.f84367g.r(fVar);
    }

    @Override // ro.l
    public ro.l<T> s(ip.s sVar) {
        ip.h.o0(b0.class, this, "unwrappingDeserializer");
        return W0(this.f84367g.s(sVar));
    }

    public b0(ip.j<Object, T> jVar, ro.k kVar, ro.l<?> lVar) {
        super(kVar);
        this.f84365e = jVar;
        this.f84366f = kVar;
        this.f84367g = lVar;
    }
}
