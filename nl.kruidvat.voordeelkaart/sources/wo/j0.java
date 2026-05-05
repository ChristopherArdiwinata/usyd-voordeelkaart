package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: compiled from: StringCollectionDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public final class j0 extends j<Collection<String>> implements uo.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final ro.l<String> f84431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final uo.w f84432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final ro.l<Object> f84433k;

    public j0(ro.k kVar, ro.l<?> lVar, uo.w wVar) {
        this(kVar, wVar, null, lVar, lVar, null);
    }

    private Collection<String> X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<String> collection, ro.l<String> lVar) throws IOException {
        String strE;
        while (true) {
            try {
                if (gVar.o2() == null) {
                    com.fasterxml.jackson.core.i iVarZ = gVar.z();
                    if (iVarZ == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return collection;
                    }
                    if (iVarZ != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        strE = lVar.e(gVar, gVar2);
                    } else if (!this.f84429g) {
                        strE = (String) this.f84428f.d(gVar2);
                    }
                } else {
                    strE = lVar.e(gVar, gVar2);
                }
                collection.add(strE);
            } catch (Exception e11) {
                throw JsonMappingException.s(e11, collection, collection.size());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4 A[Catch: Exception -> 0x00ab, TRY_ENTER, TryCatch #0 {Exception -> 0x00ab, blocks: (B:37:0x00a4, B:40:0x00ae), top: B:46:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae A[Catch: Exception -> 0x00ab, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ab, blocks: (B:37:0x00a4, B:40:0x00ae), top: B:46:0x00a2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Collection<java.lang.String> Y0(com.fasterxml.jackson.core.g r11, ro.g r12, java.util.Collection<java.lang.String> r13) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.Boolean r0 = r10.f84430h
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 == r1) goto L29
            if (r0 != 0) goto L11
            ro.h r0 = ro.h.ACCEPT_SINGLE_VALUE_AS_ARRAY
            boolean r0 = r12.t0(r0)
            if (r0 == 0) goto L11
            goto L29
        L11:
            com.fasterxml.jackson.core.i r13 = com.fasterxml.jackson.core.i.VALUE_STRING
            boolean r13 = r11.f2(r13)
            if (r13 == 0) goto L20
            java.lang.Object r11 = r10.N(r11, r12)
            java.util.Collection r11 = (java.util.Collection) r11
            return r11
        L20:
            ro.k r13 = r10.f84427e
            java.lang.Object r11 = r12.i0(r13, r11)
            java.util.Collection r11 = (java.util.Collection) r11
            return r11
        L29:
            ro.l<java.lang.String> r0 = r10.f84431i
            com.fasterxml.jackson.core.i r1 = r11.z()
            com.fasterxml.jackson.core.i r2 = com.fasterxml.jackson.core.i.VALUE_NULL
            if (r1 != r2) goto L43
            boolean r11 = r10.f84429g
            if (r11 == 0) goto L38
            return r13
        L38:
            uo.r r11 = r10.f84428f
            java.lang.Object r11 = r11.d(r12)
            java.lang.String r11 = (java.lang.String) r11
            r1 = r10
            goto Lb4
        L43:
            com.fasterxml.jackson.core.i r1 = com.fasterxml.jackson.core.i.VALUE_STRING
            boolean r1 = r11.f2(r1)
            if (r1 == 0) goto L77
            java.lang.String r1 = r11.R1()
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L7b
            hp.g r1 = r10.q()
            java.lang.Class r2 = r10.o()
            to.e r3 = to.e.EmptyString
            to.b r7 = r12.G(r1, r2, r3)
            to.b r1 = to.b.Fail
            if (r7 == r1) goto L77
            java.lang.Class r8 = r10.o()
            java.lang.String r9 = "empty String (\"\")"
            r4 = r10
            r5 = r11
            r6 = r12
            java.lang.Object r11 = r4.M(r5, r6, r7, r8, r9)
            java.util.Collection r11 = (java.util.Collection) r11
            return r11
        L77:
            r1 = r10
            r2 = r11
            r3 = r12
            goto La2
        L7b:
            r2 = r11
            r3 = r12
            boolean r11 = wo.c0.V(r1)
            if (r11 == 0) goto La1
            hp.g r11 = r10.q()
            java.lang.Class r12 = r10.o()
            to.b r1 = to.b.Fail
            to.b r4 = r3.H(r11, r12, r1)
            if (r4 == r1) goto La1
            java.lang.Class r5 = r10.o()
            java.lang.String r6 = "blank String (all whitespace)"
            r1 = r10
            java.lang.Object r11 = r1.M(r2, r3, r4, r5, r6)
            java.util.Collection r11 = (java.util.Collection) r11
            return r11
        La1:
            r1 = r10
        La2:
            if (r0 != 0) goto Lae
            uo.r r11 = r1.f84428f     // Catch: java.lang.Exception -> Lab
            java.lang.String r11 = r10.y0(r2, r3, r11)     // Catch: java.lang.Exception -> Lab
            goto Lb4
        Lab:
            r0 = move-exception
            r11 = r0
            goto Lb8
        Lae:
            java.lang.Object r11 = r0.e(r2, r3)     // Catch: java.lang.Exception -> Lab
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> Lab
        Lb4:
            r13.add(r11)
            return r13
        Lb8:
            int r12 = r13.size()
            com.fasterxml.jackson.databind.JsonMappingException r11 = com.fasterxml.jackson.databind.JsonMappingException.s(r11, r13, r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.j0.Y0(com.fasterxml.jackson.core.g, ro.g, java.util.Collection):java.util.Collection");
    }

    @Override // wo.c0
    public uo.w L0() {
        return this.f84432j;
    }

    @Override // wo.j
    public ro.l<Object> T0() {
        return this.f84431i;
    }

    @Override // ro.l
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public Collection<String> e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.l<Object> lVar = this.f84433k;
        return lVar != null ? (Collection) this.f84432j.A(gVar2, lVar.e(gVar, gVar2)) : f(gVar, gVar2, (Collection) this.f84432j.y(gVar2));
    }

    @Override // ro.l
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public Collection<String> f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<String> collection) throws IOException {
        String strY0;
        if (!gVar.k2()) {
            return Y0(gVar, gVar2, collection);
        }
        ro.l<String> lVar = this.f84431i;
        if (lVar != null) {
            return X0(gVar, gVar2, collection, lVar);
        }
        while (true) {
            try {
                String strO2 = gVar.o2();
                if (strO2 != null) {
                    collection.add(strO2);
                } else {
                    com.fasterxml.jackson.core.i iVarZ = gVar.z();
                    if (iVarZ == com.fasterxml.jackson.core.i.END_ARRAY) {
                        return collection;
                    }
                    if (iVarZ != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        strY0 = y0(gVar, gVar2, this.f84428f);
                    } else if (!this.f84429g) {
                        strY0 = (String) this.f84428f.d(gVar2);
                    }
                    collection.add(strY0);
                }
            } catch (Exception e11) {
                throw JsonMappingException.s(e11, collection, collection.size());
            }
        }
    }

    protected j0 Z0(ro.l<?> lVar, ro.l<?> lVar2, uo.r rVar, Boolean bool) {
        return (Objects.equals(this.f84430h, bool) && this.f84428f == rVar && this.f84431i == lVar2 && this.f84433k == lVar) ? this : new j0(this.f84427e, this.f84432j, lVar, lVar2, rVar, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // uo.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.l<?> a(ro.g r6, ro.d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            uo.w r0 = r5.f84432j
            r1 = 0
            if (r0 == 0) goto L31
            yo.p r0 = r0.B()
            if (r0 == 0) goto L1a
            uo.w r0 = r5.f84432j
            ro.f r2 = r6.k()
            ro.k r0 = r0.C(r2)
            ro.l r0 = r5.H0(r6, r0, r7)
            goto L32
        L1a:
            uo.w r0 = r5.f84432j
            yo.p r0 = r0.E()
            if (r0 == 0) goto L31
            uo.w r0 = r5.f84432j
            ro.f r2 = r6.k()
            ro.k r0 = r0.F(r2)
            ro.l r0 = r5.H0(r6, r0, r7)
            goto L32
        L31:
            r0 = r1
        L32:
            ro.l<java.lang.String> r2 = r5.f84431i
            ro.k r3 = r5.f84427e
            ro.k r3 = r3.k()
            if (r2 != 0) goto L47
            ro.l r2 = r5.G0(r6, r7, r2)
            if (r2 != 0) goto L4b
            ro.l r2 = r6.I(r3, r7)
            goto L4b
        L47:
            ro.l r2 = r6.f0(r2, r7, r3)
        L4b:
            java.lang.Class<java.util.Collection> r3 = java.util.Collection.class
            io.k$a r4 = io.k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY
            java.lang.Boolean r3 = r5.I0(r6, r7, r3, r4)
            uo.r r6 = r5.E0(r6, r7, r2)
            boolean r7 = r5.R0(r2)
            if (r7 == 0) goto L5e
            goto L5f
        L5e:
            r1 = r2
        L5f:
            wo.j0 r6 = r5.Z0(r0, r1, r6, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.j0.a(ro.g, ro.d):ro.l");
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.d(gVar, gVar2);
    }

    @Override // ro.l
    public boolean p() {
        return this.f84431i == null && this.f84433k == null;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Collection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected j0(ro.k kVar, uo.w wVar, ro.l<?> lVar, ro.l<?> lVar2, uo.r rVar, Boolean bool) {
        super(kVar, rVar, bool);
        this.f84431i = lVar2;
        this.f84432j = wVar;
        this.f84433k = lVar;
    }
}
