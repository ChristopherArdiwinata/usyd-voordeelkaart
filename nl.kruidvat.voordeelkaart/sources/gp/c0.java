package gp;

import java.util.Collection;

/* JADX INFO: compiled from: StaticListSerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0<T extends Collection<?>> extends j0<T> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Boolean f32827c;

    protected c0(Class<?> cls) {
        super(cls, false);
        this.f32827c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // ep.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<?> a(ro.a0 r6, ro.d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L18
            ro.b r1 = r6.X()
            yo.k r2 = r7.a()
            if (r2 == 0) goto L18
            java.lang.Object r1 = r1.g(r2)
            if (r1 == 0) goto L18
            ro.o r1 = r6.v0(r2, r1)
            goto L19
        L18:
            r1 = r0
        L19:
            java.lang.Class r2 = r5.c()
            io.k$d r2 = r5.p(r6, r7, r2)
            if (r2 == 0) goto L2a
            io.k$a r3 = io.k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r2.e(r3)
            goto L2b
        L2a:
            r2 = r0
        L2b:
            ro.o r1 = r5.m(r6, r7, r1)
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            if (r1 != 0) goto L37
            ro.o r1 = r6.H(r3, r7)
        L37:
            boolean r4 = r5.s(r1)
            if (r4 == 0) goto L4b
            java.lang.Boolean r6 = r5.f32827c
            boolean r6 = java.util.Objects.equals(r2, r6)
            if (r6 == 0) goto L46
            return r5
        L46:
            ro.o r6 = r5.v(r7, r2)
            return r6
        L4b:
            gp.j r7 = new gp.j
            ro.k r6 = r6.i(r3)
            r2 = 1
            r7.<init>(r6, r2, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.c0.a(ro.a0, ro.d):ro.o");
    }

    public abstract ro.o<?> v(ro.d dVar, Boolean bool);

    @Override // ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, T t11) {
        return t11 == null || t11.isEmpty();
    }

    protected c0(c0<?> c0Var, Boolean bool) {
        super(c0Var);
        this.f32827c = bool;
    }
}
