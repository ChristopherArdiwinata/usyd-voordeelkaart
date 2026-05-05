package vo;

import java.io.IOException;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: FieldProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends uo.u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final yo.i f81439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final transient Field f81440p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final boolean f81441q;

    public i(yo.u uVar, ro.k kVar, bp.e eVar, ip.b bVar, yo.i iVar) {
        super(uVar, kVar, eVar, bVar);
        this.f81439o = iVar;
        this.f81440p = iVar.b();
        this.f81441q = q.c(this.f76454i);
    }

    @Override // uo.u
    public void E(Object obj, Object obj2) throws IOException {
        try {
            this.f81440p.set(obj, obj2);
        } catch (Exception e11) {
            h(e11, obj2);
        }
    }

    @Override // uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        try {
            this.f81440p.set(obj, obj2);
            return obj;
        } catch (Exception e11) {
            h(e11, obj2);
            return obj;
        }
    }

    @Override // uo.u
    public uo.u K(ro.w wVar) {
        return new i(this, wVar);
    }

    @Override // uo.u
    public uo.u L(uo.r rVar) {
        return new i(this, this.f76452g, rVar);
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
        return new i(this, lVar, rVar);
    }

    @Override // uo.u, ro.d
    public yo.k a() {
        return this.f81439o;
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Object objG;
        if (!gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            bp.e eVar = this.f76453h;
            if (eVar == null) {
                Object objE = this.f76452g.e(gVar, gVar2);
                if (objE != null) {
                    objG = objE;
                } else if (this.f81441q) {
                    return;
                } else {
                    objG = this.f76454i.d(gVar2);
                }
            } else {
                objG = this.f76452g.g(gVar, gVar2, eVar);
            }
        } else if (this.f81441q) {
            return;
        } else {
            objG = this.f76454i.d(gVar2);
        }
        try {
            this.f81440p.set(obj, objG);
        } catch (Exception e11) {
            g(gVar, e11, objG);
        }
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Object objG;
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            if (!this.f81441q) {
                objG = this.f76454i.d(gVar2);
                try {
                    this.f81440p.set(obj, objG);
                    return obj;
                } catch (Exception e11) {
                    g(gVar, e11, objG);
                    return obj;
                }
            }
            return obj;
        }
        bp.e eVar = this.f76453h;
        if (eVar == null) {
            Object objE = this.f76452g.e(gVar, gVar2);
            if (objE == null) {
                if (!this.f81441q) {
                    objG = this.f76454i.d(gVar2);
                }
                return obj;
            }
            objG = objE;
        } else {
            objG = this.f76452g.g(gVar, gVar2, eVar);
        }
        this.f81440p.set(obj, objG);
        return obj;
    }

    @Override // uo.u
    public void o(ro.f fVar) {
        ip.h.g(this.f81440p, fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    protected i(i iVar, ro.l<?> lVar, uo.r rVar) {
        super(iVar, lVar, rVar);
        this.f81439o = iVar.f81439o;
        this.f81440p = iVar.f81440p;
        this.f81441q = q.c(rVar);
    }

    protected i(i iVar, ro.w wVar) {
        super(iVar, wVar);
        this.f81439o = iVar.f81439o;
        this.f81440p = iVar.f81440p;
        this.f81441q = iVar.f81441q;
    }
}
