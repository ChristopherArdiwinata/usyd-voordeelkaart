package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import fp.k;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: ObjectArraySerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class y extends a<Object[]> implements ep.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f32917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.k f32918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final bp.h f32919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.o<Object> f32920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected fp.k f32921i;

    public y(ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        super(Object[].class);
        this.f32918f = kVar;
        this.f32917e = z11;
        this.f32919g = hVar;
        this.f32921i = fp.k.c();
        this.f32920h = oVar;
    }

    protected final ro.o<Object> B(fp.k kVar, Class<?> cls, ro.a0 a0Var) throws JsonMappingException {
        k.d dVarG = kVar.g(cls, a0Var, this.f32807c);
        fp.k kVar2 = dVarG.f30596b;
        if (kVar != kVar2) {
            this.f32921i = kVar2;
        }
        return dVarG.f30595a;
    }

    protected final ro.o<Object> C(fp.k kVar, ro.k kVar2, ro.a0 a0Var) throws JsonMappingException {
        k.d dVarH = kVar.h(kVar2, a0Var, this.f32807c);
        fp.k kVar3 = dVarH.f30596b;
        if (kVar != kVar3) {
            this.f32921i = kVar3;
        }
        return dVarH.f30595a;
    }

    @Override // ro.o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, Object[] objArr) {
        return objArr.length == 0;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void f(Object[] objArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        int length = objArr.length;
        if (length == 1 && ((this.f32808d == null && a0Var.n0(ro.z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32808d == Boolean.TRUE)) {
            A(objArr, eVar, a0Var);
            return;
        }
        eVar.q2(objArr, length);
        A(objArr, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(Object[] objArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        int length = objArr.length;
        if (length == 0) {
            return;
        }
        ro.o<Object> oVar = this.f32920h;
        if (oVar != null) {
            G(objArr, eVar, a0Var, oVar);
            return;
        }
        if (this.f32919g != null) {
            H(objArr, eVar, a0Var);
            return;
        }
        int i11 = 0;
        Object obj = null;
        try {
            fp.k kVar = this.f32921i;
            while (i11 < length) {
                obj = objArr[i11];
                if (obj == null) {
                    a0Var.F(eVar);
                } else {
                    Class<?> cls = obj.getClass();
                    ro.o<Object> oVarJ = kVar.j(cls);
                    if (oVarJ == null) {
                        oVarJ = this.f32918f.x() ? C(kVar, a0Var.B(this.f32918f, cls), a0Var) : B(kVar, cls, a0Var);
                    }
                    oVarJ.f(obj, eVar, a0Var);
                }
                i11++;
            }
        } catch (Exception e11) {
            t(a0Var, e11, obj, i11);
        }
    }

    public void G(Object[] objArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, ro.o<Object> oVar) throws IOException {
        int length = objArr.length;
        bp.h hVar = this.f32919g;
        Object obj = null;
        for (int i11 = 0; i11 < length; i11++) {
            try {
                obj = objArr[i11];
                if (obj == null) {
                    a0Var.F(eVar);
                } else if (hVar == null) {
                    oVar.f(obj, eVar, a0Var);
                } else {
                    oVar.g(obj, eVar, a0Var, hVar);
                }
            } catch (Exception e11) {
                t(a0Var, e11, obj, i11);
                return;
            }
        }
    }

    public void H(Object[] objArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        int length = objArr.length;
        bp.h hVar = this.f32919g;
        int i11 = 0;
        Object obj = null;
        try {
            fp.k kVar = this.f32921i;
            while (i11 < length) {
                obj = objArr[i11];
                if (obj == null) {
                    a0Var.F(eVar);
                } else {
                    Class<?> cls = obj.getClass();
                    ro.o<Object> oVarJ = kVar.j(cls);
                    if (oVarJ == null) {
                        oVarJ = B(kVar, cls, a0Var);
                    }
                    oVarJ.g(obj, eVar, a0Var, hVar);
                }
                i11++;
            }
        } catch (Exception e11) {
            t(a0Var, e11, obj, i11);
        }
    }

    public y I(ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        return (this.f32807c == dVar && oVar == this.f32920h && this.f32919g == hVar && Objects.equals(this.f32808d, bool)) ? this : new y(this, dVar, hVar, oVar, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // gp.a, ep.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<?> a(ro.a0 r6, ro.d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            bp.h r0 = r5.f32919g
            if (r0 == 0) goto L8
            bp.h r0 = r0.a(r7)
        L8:
            r1 = 0
            if (r7 == 0) goto L20
            yo.k r2 = r7.a()
            ro.b r3 = r6.X()
            if (r2 == 0) goto L20
            java.lang.Object r3 = r3.g(r2)
            if (r3 == 0) goto L20
            ro.o r2 = r6.v0(r2, r3)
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
            ro.o<java.lang.Object> r2 = r5.f32920h
        L35:
            ro.o r2 = r5.m(r6, r7, r2)
            if (r2 != 0) goto L4f
            ro.k r3 = r5.f32918f
            if (r3 == 0) goto L4f
            boolean r4 = r5.f32917e
            if (r4 == 0) goto L4f
            boolean r3 = r3.J()
            if (r3 != 0) goto L4f
            ro.k r2 = r5.f32918f
            ro.o r2 = r6.I(r2, r7)
        L4f:
            gp.y r6 = r5.I(r7, r0, r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.y.a(ro.a0, ro.d):ro.o");
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return new y(this.f32918f, this.f32917e, hVar, this.f32920h);
    }

    @Override // gp.a
    public ro.o<?> z(ro.d dVar, Boolean bool) {
        return new y(this, dVar, this.f32919g, this.f32920h, bool);
    }

    public y(y yVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, Boolean bool) {
        super(yVar, dVar, bool);
        this.f32918f = yVar.f32918f;
        this.f32919g = hVar;
        this.f32917e = yVar.f32917e;
        this.f32921i = fp.k.c();
        this.f32920h = oVar;
    }
}
