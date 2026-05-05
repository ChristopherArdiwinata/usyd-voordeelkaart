package vo;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: SetterlessProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends uo.u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final yo.l f81391o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final Method f81392p;

    public a0(yo.u uVar, ro.k kVar, bp.e eVar, ip.b bVar, yo.l lVar) {
        super(uVar, kVar, eVar, bVar);
        this.f81391o = lVar;
        this.f81392p = lVar.b();
    }

    @Override // uo.u
    public final void E(Object obj, Object obj2) throws IOException {
        throw new UnsupportedOperationException("Should never call `set()` on setterless property ('" + getName() + "')");
    }

    @Override // uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        E(obj, obj2);
        return obj;
    }

    @Override // uo.u
    public uo.u K(ro.w wVar) {
        return new a0(this, wVar);
    }

    @Override // uo.u
    public uo.u L(uo.r rVar) {
        return new a0(this, this.f76452g, rVar);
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
        return new a0(this, lVar, rVar);
    }

    @Override // uo.u, ro.d
    public yo.k a() {
        return this.f81391o;
    }

    @Override // uo.u
    public final void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            return;
        }
        if (this.f76453h != null) {
            gVar2.q(getType(), String.format("Problem deserializing 'setterless' property (\"%s\"): no way to handle typed deser with setterless yet", getName()));
        }
        try {
            Object objInvoke = this.f81392p.invoke(obj, null);
            if (objInvoke == null) {
                gVar2.q(getType(), String.format("Problem deserializing 'setterless' property '%s': get method returned null", getName()));
            }
            this.f76452g.f(gVar, gVar2, objInvoke);
        } catch (Exception e11) {
            f(gVar, e11);
        }
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        l(gVar, gVar2, obj);
        return obj;
    }

    @Override // uo.u
    public void o(ro.f fVar) {
        this.f81391o.i(fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    protected a0(a0 a0Var, ro.l<?> lVar, uo.r rVar) {
        super(a0Var, lVar, rVar);
        this.f81391o = a0Var.f81391o;
        this.f81392p = a0Var.f81392p;
    }

    protected a0(a0 a0Var, ro.w wVar) {
        super(a0Var, wVar);
        this.f81391o = a0Var.f81391o;
        this.f81392p = a0Var.f81392p;
    }
}
