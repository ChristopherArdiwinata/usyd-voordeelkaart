package vo;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MethodProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends uo.u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final yo.l f81453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final transient Method f81454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final boolean f81455q;

    public o(yo.u uVar, ro.k kVar, bp.e eVar, ip.b bVar, yo.l lVar) {
        super(uVar, kVar, eVar, bVar);
        this.f81453o = lVar;
        this.f81454p = lVar.b();
        this.f81455q = q.c(this.f76454i);
    }

    @Override // uo.u
    public final void E(Object obj, Object obj2) throws IOException {
        try {
            this.f81454p.invoke(obj, obj2);
        } catch (Exception e11) {
            h(e11, obj2);
        }
    }

    @Override // uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        try {
            Object objInvoke = this.f81454p.invoke(obj, obj2);
            return objInvoke == null ? obj : objInvoke;
        } catch (Exception e11) {
            h(e11, obj2);
            return null;
        }
    }

    @Override // uo.u
    public uo.u K(ro.w wVar) {
        return new o(this, wVar);
    }

    @Override // uo.u
    public uo.u L(uo.r rVar) {
        return new o(this, this.f76452g, rVar);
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
        return new o(this, lVar, rVar);
    }

    @Override // uo.u, ro.d
    public yo.k a() {
        return this.f81453o;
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
                } else if (this.f81455q) {
                    return;
                } else {
                    objG = this.f76454i.d(gVar2);
                }
            } else {
                objG = this.f76452g.g(gVar, gVar2, eVar);
            }
        } else if (this.f81455q) {
            return;
        } else {
            objG = this.f76454i.d(gVar2);
        }
        try {
            this.f81454p.invoke(obj, objG);
        } catch (Exception e11) {
            g(gVar, e11, objG);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[RETURN] */
    @Override // uo.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(com.fasterxml.jackson.core.g r3, ro.g r4, java.lang.Object r5) throws java.io.IOException {
        /*
            r2 = this;
            com.fasterxml.jackson.core.i r0 = com.fasterxml.jackson.core.i.VALUE_NULL
            boolean r0 = r3.f2(r0)
            if (r0 == 0) goto L14
            boolean r0 = r2.f81455q
            if (r0 == 0) goto Ld
            goto L40
        Ld:
            uo.r r0 = r2.f76454i
            java.lang.Object r4 = r0.d(r4)
            goto L34
        L14:
            bp.e r0 = r2.f76453h
            if (r0 != 0) goto L2e
            ro.l<java.lang.Object> r0 = r2.f76452g
            java.lang.Object r0 = r0.e(r3, r4)
            if (r0 != 0) goto L2c
            boolean r0 = r2.f81455q
            if (r0 == 0) goto L25
            goto L40
        L25:
            uo.r r0 = r2.f76454i
            java.lang.Object r4 = r0.d(r4)
            goto L34
        L2c:
            r4 = r0
            goto L34
        L2e:
            ro.l<java.lang.Object> r1 = r2.f76452g
            java.lang.Object r4 = r1.g(r3, r4, r0)
        L34:
            java.lang.reflect.Method r0 = r2.f81454p     // Catch: java.lang.Exception -> L42
            java.lang.Object[] r1 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L42
            java.lang.Object r3 = r0.invoke(r5, r1)     // Catch: java.lang.Exception -> L42
            if (r3 != 0) goto L41
        L40:
            return r5
        L41:
            return r3
        L42:
            r5 = move-exception
            r2.g(r3, r5, r4)
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.o.m(com.fasterxml.jackson.core.g, ro.g, java.lang.Object):java.lang.Object");
    }

    @Override // uo.u
    public void o(ro.f fVar) {
        this.f81453o.i(fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    protected o(o oVar, ro.l<?> lVar, uo.r rVar) {
        super(oVar, lVar, rVar);
        this.f81453o = oVar.f81453o;
        this.f81454p = oVar.f81454p;
        this.f81455q = q.c(rVar);
    }

    protected o(o oVar, ro.w wVar) {
        super(oVar, wVar);
        this.f81453o = oVar.f81453o;
        this.f81454p = oVar.f81454p;
        this.f81455q = oVar.f81455q;
    }
}
