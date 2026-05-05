package fp;

import java.io.IOException;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: StringArraySerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class n extends gp.a<String[]> implements ep.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ro.k f30611f = hp.p.J().O(String.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f30612g = new n();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.o<Object> f30613e;

    protected n() {
        super(String[].class);
        this.f30613e = null;
    }

    private void E(String[] strArr, com.fasterxml.jackson.core.e eVar, a0 a0Var, ro.o<Object> oVar) throws IOException {
        for (String str : strArr) {
            if (str == null) {
                a0Var.F(eVar);
            } else {
                oVar.f(str, eVar, a0Var);
            }
        }
    }

    @Override // ro.o
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean d(a0 a0Var, String[] strArr) {
        return strArr.length == 0;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final void f(String[] strArr, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        int length = strArr.length;
        if (length == 1 && ((this.f32808d == null && a0Var.n0(z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f32808d == Boolean.TRUE)) {
            A(strArr, eVar, a0Var);
            return;
        }
        eVar.q2(strArr, length);
        A(strArr, eVar, a0Var);
        eVar.d1();
    }

    @Override // gp.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void A(String[] strArr, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        if (strArr.length == 0) {
            return;
        }
        ro.o<Object> oVar = this.f30613e;
        if (oVar != null) {
            E(strArr, eVar, a0Var, oVar);
            return;
        }
        for (String str : strArr) {
            if (str == null) {
                eVar.V1();
            } else {
                eVar.v2(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // gp.a, ep.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<?> a(ro.a0 r5, ro.d r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r4 = this;
            r0 = 0
            if (r6 == 0) goto L18
            ro.b r1 = r5.X()
            yo.k r2 = r6.a()
            if (r2 == 0) goto L18
            java.lang.Object r1 = r1.g(r2)
            if (r1 == 0) goto L18
            ro.o r1 = r5.v0(r2, r1)
            goto L19
        L18:
            r1 = r0
        L19:
            java.lang.Class<java.lang.String[]> r2 = java.lang.String[].class
            io.k$a r3 = io.k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r4.o(r5, r6, r2, r3)
            if (r1 != 0) goto L25
            ro.o<java.lang.Object> r1 = r4.f30613e
        L25:
            ro.o r1 = r4.m(r5, r6, r1)
            if (r1 != 0) goto L31
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            ro.o r1 = r5.H(r1, r6)
        L31:
            boolean r5 = r4.s(r1)
            if (r5 == 0) goto L38
            goto L39
        L38:
            r0 = r1
        L39:
            ro.o<java.lang.Object> r5 = r4.f30613e
            if (r0 != r5) goto L46
            java.lang.Boolean r5 = r4.f32808d
            boolean r5 = java.util.Objects.equals(r2, r5)
            if (r5 == 0) goto L46
            return r4
        L46:
            fp.n r5 = new fp.n
            r5.<init>(r4, r6, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fp.n.a(ro.a0, ro.d):ro.o");
    }

    @Override // gp.a
    public ro.o<?> z(ro.d dVar, Boolean bool) {
        return new n(this, dVar, this.f30613e, bool);
    }

    public n(n nVar, ro.d dVar, ro.o<?> oVar, Boolean bool) {
        super(nVar, dVar, bool);
        this.f30613e = oVar;
    }

    @Override // ep.h
    public ep.h<?> v(bp.h hVar) {
        return this;
    }
}
