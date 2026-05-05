package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import fp.k;
import java.io.IOException;

/* JADX INFO: compiled from: AsArraySerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> extends ep.h<T> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.k f32819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.d f32820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f32821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Boolean f32822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final bp.h f32823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final ro.o<Object> f32824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected fp.k f32825i;

    protected b(Class<?> cls, ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        this(cls, kVar, z11, hVar, null, oVar, null);
    }

    protected abstract void A(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException;

    public abstract b<T> B(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // ep.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<?> a(ro.a0 r6, ro.d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            bp.h r0 = r5.f32823g
            if (r0 == 0) goto L8
            bp.h r0 = r0.a(r7)
        L8:
            r1 = 0
            if (r7 == 0) goto L20
            ro.b r2 = r6.X()
            yo.k r3 = r7.a()
            if (r3 == 0) goto L20
            java.lang.Object r2 = r2.g(r3)
            if (r2 == 0) goto L20
            ro.o r2 = r6.v0(r3, r2)
            goto L21
        L20:
            r2 = r1
        L21:
            java.lang.Class r3 = r5.c()
            io.k$d r3 = r5.p(r6, r7, r3)
            if (r3 == 0) goto L31
            io.k$a r1 = io.k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r1 = r3.e(r1)
        L31:
            if (r2 != 0) goto L35
            ro.o<java.lang.Object> r2 = r5.f32824h
        L35:
            ro.o r2 = r5.m(r6, r7, r2)
            if (r2 != 0) goto L4f
            ro.k r3 = r5.f32819c
            if (r3 == 0) goto L4f
            boolean r4 = r5.f32821e
            if (r4 == 0) goto L4f
            boolean r3 = r3.J()
            if (r3 != 0) goto L4f
            ro.k r2 = r5.f32819c
            ro.o r2 = r6.I(r2, r7)
        L4f:
            ro.o<java.lang.Object> r6 = r5.f32824h
            if (r2 != r6) goto L65
            ro.d r6 = r5.f32820d
            if (r7 != r6) goto L65
            bp.h r6 = r5.f32823g
            if (r6 != r0) goto L65
            java.lang.Boolean r6 = r5.f32822f
            boolean r6 = java.util.Objects.equals(r6, r1)
            if (r6 != 0) goto L64
            goto L65
        L64:
            return r5
        L65:
            gp.b r6 = r5.B(r7, r0, r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.b.a(ro.a0, ro.d):ro.o");
    }

    @Override // ro.o
    public void g(T t11, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(t11, com.fasterxml.jackson.core.i.START_ARRAY));
        eVar.i0(t11);
        A(t11, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    protected final ro.o<Object> y(fp.k kVar, Class<?> cls, ro.a0 a0Var) throws JsonMappingException {
        k.d dVarG = kVar.g(cls, a0Var, this.f32820d);
        fp.k kVar2 = dVarG.f30596b;
        if (kVar != kVar2) {
            this.f32825i = kVar2;
        }
        return dVarG.f30595a;
    }

    protected final ro.o<Object> z(fp.k kVar, ro.k kVar2, ro.a0 a0Var) throws JsonMappingException {
        k.d dVarH = kVar.h(kVar2, a0Var, this.f32820d);
        fp.k kVar3 = dVarH.f30596b;
        if (kVar != kVar3) {
            this.f32825i = kVar3;
        }
        return dVarH.f30595a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected b(Class<?> cls, ro.k kVar, boolean z11, bp.h hVar, ro.d dVar, ro.o<?> oVar, Boolean bool) {
        super(cls, false);
        boolean z12 = false;
        this.f32819c = kVar;
        if (z11 || (kVar != null && kVar.H())) {
            z12 = true;
        }
        this.f32821e = z12;
        this.f32823g = hVar;
        this.f32820d = dVar;
        this.f32824h = oVar;
        this.f32825i = fp.k.c();
        this.f32822f = bool;
    }

    protected b(b<?> bVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(bVar);
        this.f32819c = bVar.f32819c;
        this.f32821e = bVar.f32821e;
        this.f32823g = hVar;
        this.f32820d = dVar;
        this.f32824h = oVar;
        this.f32825i = fp.k.c();
        this.f32822f = bool;
    }
}
