package vo;

import java.io.IOException;

/* JADX INFO: compiled from: ObjectIdValueProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends uo.u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final s f81472o;

    public u(s sVar, ro.v vVar) {
        super(sVar.f81464b, sVar.c(), vVar, sVar.b());
        this.f81472o = sVar;
    }

    @Override // uo.u
    public void E(Object obj, Object obj2) throws IOException {
        F(obj, obj2);
    }

    @Override // uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        uo.u uVar = this.f81472o.f81468f;
        if (uVar != null) {
            return uVar.F(obj, obj2);
        }
        throw new UnsupportedOperationException("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
    }

    @Override // uo.u
    public uo.u K(ro.w wVar) {
        return new u(this, wVar);
    }

    @Override // uo.u
    public uo.u L(uo.r rVar) {
        return new u(this, this.f76452g, rVar);
    }

    @Override // uo.u
    public uo.u N(ro.l<?> lVar) {
        ro.l<?> lVar2 = this.f76452g;
        if (lVar2 == lVar) {
            return this;
        }
        uo.r rVar = this.f76454i;
        if (lVar2 == rVar) {
            rVar = lVar;
        }
        return new u(this, lVar, rVar);
    }

    @Override // uo.u, ro.d
    public yo.k a() {
        return null;
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        m(gVar, gVar2, obj);
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            return null;
        }
        Object objE = this.f76452g.e(gVar, gVar2);
        s sVar = this.f81472o;
        gVar2.M(objE, sVar.f81465c, sVar.f81466d).b(obj);
        uo.u uVar = this.f81472o.f81468f;
        return uVar != null ? uVar.F(obj, objE) : obj;
    }

    protected u(u uVar, ro.l<?> lVar, uo.r rVar) {
        super(uVar, lVar, rVar);
        this.f81472o = uVar.f81472o;
    }

    protected u(u uVar, ro.w wVar) {
        super(uVar, wVar);
        this.f81472o = uVar.f81472o;
    }
}
