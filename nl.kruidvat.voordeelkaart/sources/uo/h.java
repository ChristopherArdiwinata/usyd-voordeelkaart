package uo;

import ip.b0;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import vo.y;

/* JADX INFO: compiled from: BuilderBasedDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends d {
    protected final yo.l F;
    protected final ro.k H;

    /* JADX INFO: compiled from: BuilderBasedDeserializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76423a;

        static {
            int[] iArr = new int[to.b.values().length];
            f76423a = iArr;
            try {
                iArr[to.b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76423a[to.b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76423a[to.b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public h(e eVar, ro.c cVar, ro.k kVar, vo.c cVar2, Map<String, u> map, Set<String> set, boolean z11, Set<String> set2, boolean z12) {
        super(eVar, cVar, cVar2, map, set, z11, set2, z12);
        this.H = kVar;
        this.F = eVar.r();
        if (this.D == null) {
            return;
        }
        throw new IllegalArgumentException("Cannot use Object Id with Builder-based deserialization (type " + cVar.z() + ")");
    }

    private final Object O1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, com.fasterxml.jackson.core.i iVar) throws IOException {
        Object objY = this.f76393g.y(gVar2);
        while (gVar.z() == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                try {
                    objY = uVarM.m(gVar, gVar2, objY);
                } catch (Exception e11) {
                    D1(e11, objY, strU, gVar2);
                }
            } else {
                w1(gVar, gVar2, objY, strU);
            }
            gVar.p2();
        }
        return objY;
    }

    @Override // uo.d
    public d A1(Set<String> set, Set<String> set2) {
        return new h(this, set, set2);
    }

    @Override // uo.d
    public d B1(boolean z11) {
        return new h(this, z11);
    }

    @Override // uo.d
    public d C1(vo.s sVar) {
        return new h(this, sVar);
    }

    protected final Object F1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Class<?> clsO;
        if (this.f76400n != null) {
            x1(gVar2, obj);
        }
        if (this.B != null) {
            if (gVar.f2(com.fasterxml.jackson.core.i.START_OBJECT)) {
                gVar.p2();
            }
            b0 b0VarY = gVar2.y(gVar);
            b0VarY.r2();
            return L1(gVar, gVar2, obj, b0VarY);
        }
        if (this.C != null) {
            return J1(gVar, gVar2, obj);
        }
        if (this.f76405x && (clsO = gVar2.O()) != null) {
            return M1(gVar, gVar2, obj, clsO);
        }
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            iVarZ = gVar.p2();
        }
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                try {
                    obj = uVarM.m(gVar, gVar2, obj);
                } catch (Exception e11) {
                    D1(e11, obj, strU, gVar2);
                }
            } else {
                w1(gVar, gVar2, obj, strU);
            }
            iVarZ = gVar.p2();
        }
        return obj;
    }

    protected Object G1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.k kVar = this.H;
        return gVar2.q(kVar, String.format("Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", kVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object H1(com.fasterxml.jackson.core.g r10, ro.g r11) throws java.io.IOException {
        /*
            r9 = this;
            vo.v r1 = r9.f76396j
            vo.s r0 = r9.D
            vo.y r2 = r1.e(r10, r11, r0)
            ip.b0 r8 = r11.y(r10)
            r8.r2()
            com.fasterxml.jackson.core.i r0 = r10.z()
        L13:
            com.fasterxml.jackson.core.i r3 = com.fasterxml.jackson.core.i.FIELD_NAME
            if (r0 != r3) goto Lb0
            java.lang.String r3 = r10.u()
            r10.p2()
            uo.u r0 = r1.d(r3)
            boolean r4 = r2.i(r3)
            if (r4 == 0) goto L2f
            if (r0 != 0) goto L2f
        L2a:
            r4 = r10
            r5 = r11
            r11 = r9
            goto La8
        L2f:
            if (r0 == 0) goto L72
            java.lang.Object r4 = r0.k(r10, r11)
            boolean r0 = r2.b(r0, r4)
            if (r0 == 0) goto L2a
            r10.p2()
            java.lang.Object r7 = r1.a(r11, r2)     // Catch: java.lang.Exception -> L63
            java.lang.Class r0 = r7.getClass()
            ro.k r1 = r9.f76391e
            java.lang.Class r1 = r1.q()
            if (r0 == r1) goto L5b
            com.fasterxml.jackson.core.n r6 = r10.x2()
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r10 = r3.u1(r4, r5, r6, r7, r8)
            r11 = r3
            return r10
        L5b:
            r4 = r10
            r5 = r11
            r11 = r9
            java.lang.Object r10 = r9.L1(r4, r5, r7, r8)
            return r10
        L63:
            r0 = move-exception
            r4 = r10
            r5 = r11
            r11 = r9
            r10 = r0
            ro.k r0 = r11.f76391e
            java.lang.Class r0 = r0.q()
            r9.D1(r10, r0, r3, r5)
            goto La8
        L72:
            r4 = r10
            r5 = r11
            r11 = r9
            vo.c r10 = r11.f76399m
            uo.u r10 = r10.m(r3)
            if (r10 == 0) goto L85
            java.lang.Object r0 = r10.k(r4, r5)
            r2.e(r10, r0)
            goto La8
        L85:
            java.util.Set<java.lang.String> r10 = r11.f76402p
            java.util.Set<java.lang.String> r0 = r11.f76403q
            boolean r10 = ip.o.c(r3, r10, r0)
            if (r10 == 0) goto L97
            java.lang.Class r10 = r9.o()
            r9.t1(r4, r5, r10, r3)
            goto La8
        L97:
            r8.U1(r3)
            r8.R2(r4)
            uo.t r10 = r11.f76401o
            if (r10 == 0) goto La8
            java.lang.Object r0 = r10.f(r4, r5)
            r2.c(r10, r3, r0)
        La8:
            com.fasterxml.jackson.core.i r0 = r4.p2()
            r10 = r4
            r11 = r5
            goto L13
        Lb0:
            r4 = r10
            r5 = r11
            r11 = r9
            r8.R1()
            java.lang.Object r10 = r1.a(r5, r2)     // Catch: java.lang.Exception -> Lc1
            vo.d0 r0 = r11.B
            java.lang.Object r10 = r0.b(r4, r5, r10, r8)
            return r10
        Lc1:
            r0 = move-exception
            r10 = r0
            java.lang.Object r10 = r9.E1(r10, r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.h.H1(com.fasterxml.jackson.core.g, ro.g):java.lang.Object");
    }

    protected Object I1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return this.f76396j != null ? G1(gVar, gVar2) : J1(gVar, gVar2, this.f76393g.y(gVar2));
    }

    protected Object J1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        vo.g gVarJ = this.C.j();
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                if (iVarP2.h()) {
                    gVarJ.i(gVar, gVar2, strU, obj);
                }
                if (clsO == null || uVarM.J(clsO)) {
                    try {
                        obj = uVarM.m(gVar, gVar2, obj);
                    } catch (Exception e11) {
                        D1(e11, obj, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
            } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                t1(gVar, gVar2, obj, strU);
            } else if (!gVarJ.h(gVar, gVar2, strU, obj)) {
                t tVar = this.f76401o;
                if (tVar != null) {
                    try {
                        tVar.g(gVar, gVar2, obj, strU);
                    } catch (Exception e12) {
                        D1(e12, obj, strU, gVar2);
                    }
                } else {
                    Q0(gVar, gVar2, obj, strU);
                }
            }
            iVarZ = gVar.p2();
        }
        return gVarJ.f(gVar, gVar2, obj);
    }

    protected Object K1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.l<Object> lVar = this.f76394h;
        if (lVar != null) {
            return this.f76393g.A(gVar2, lVar.e(gVar, gVar2));
        }
        if (this.f76396j != null) {
            return H1(gVar, gVar2);
        }
        b0 b0VarY = gVar2.y(gVar);
        b0VarY.r2();
        Object objY = this.f76393g.y(gVar2);
        if (this.f76400n != null) {
            x1(gVar2, objY);
        }
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        while (gVar.z() == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                if (clsO == null || uVarM.J(clsO)) {
                    try {
                        objY = uVarM.m(gVar, gVar2, objY);
                    } catch (Exception e11) {
                        D1(e11, objY, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
            } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                t1(gVar, gVar2, objY, strU);
            } else {
                b0VarY.U1(strU);
                b0VarY.R2(gVar);
                t tVar = this.f76401o;
                if (tVar != null) {
                    try {
                        tVar.g(gVar, gVar2, objY, strU);
                    } catch (Exception e12) {
                        D1(e12, objY, strU, gVar2);
                    }
                }
            }
            gVar.p2();
        }
        b0VarY.R1();
        return this.B.b(gVar, gVar2, objY, b0VarY);
    }

    @Override // wo.c0
    protected Object L(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        com.fasterxml.jackson.core.g gVar3;
        ro.g gVar4;
        ro.l<Object> lVar = this.f76395i;
        if (lVar != null || (lVar = this.f76394h) != null) {
            Object objX = this.f76393g.x(gVar2, lVar.e(gVar, gVar2));
            if (this.f76400n != null) {
                x1(gVar2, objX);
            }
            return N1(gVar2, objX);
        }
        to.b bVarQ = Q(gVar2);
        boolean zT0 = gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zT0 || bVarQ != to.b.Fail) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 == iVar) {
                int i11 = a.f76423a[bVarQ.ordinal()];
                return i11 != 1 ? (i11 == 2 || i11 == 3) ? d(gVar2) : gVar2.j0(N0(gVar2), com.fasterxml.jackson.core.i.START_ARRAY, gVar, null, new Object[0]) : k(gVar2);
            }
            gVar3 = gVar;
            gVar4 = gVar2;
            if (zT0) {
                Object objE = e(gVar3, gVar4);
                if (gVar3.p2() != iVar) {
                    O0(gVar3, gVar4);
                }
                return objE;
            }
        } else {
            gVar3 = gVar;
            gVar4 = gVar2;
        }
        return gVar4.i0(N0(gVar4), gVar3);
    }

    protected Object L1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, b0 b0Var) throws IOException {
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            u uVarM = this.f76399m.m(strU);
            gVar.p2();
            if (uVarM != null) {
                if (clsO == null || uVarM.J(clsO)) {
                    try {
                        obj = uVarM.m(gVar, gVar2, obj);
                    } catch (Exception e11) {
                        D1(e11, obj, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
            } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                t1(gVar, gVar2, obj, strU);
            } else {
                b0Var.U1(strU);
                b0Var.R2(gVar);
                t tVar = this.f76401o;
                if (tVar != null) {
                    tVar.g(gVar, gVar2, obj, strU);
                }
            }
            iVarZ = gVar.p2();
        }
        b0Var.R1();
        return this.B.b(gVar, gVar2, obj, b0Var);
    }

    protected final Object M1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, Class<?> cls) throws IOException {
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM == null) {
                w1(gVar, gVar2, obj, strU);
            } else if (uVarM.J(cls)) {
                try {
                    obj = uVarM.m(gVar, gVar2, obj);
                } catch (Exception e11) {
                    D1(e11, obj, strU, gVar2);
                }
            } else {
                gVar.w2();
            }
            iVarZ = gVar.p2();
        }
        return obj;
    }

    protected Object N1(ro.g gVar, Object obj) throws IOException {
        yo.l lVar = this.F;
        if (lVar == null) {
            return obj;
        }
        try {
            return lVar.m().invoke(obj, null);
        } catch (Exception e11) {
            return E1(e11, gVar);
        }
    }

    @Override // uo.d
    protected Object V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objE1;
        com.fasterxml.jackson.core.g gVar3;
        ro.g gVar4;
        vo.v vVar = this.f76396j;
        y yVarE = vVar.e(gVar, gVar2, this.D);
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        b0 b0VarY = null;
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarD = vVar.d(strU);
            if (yVarE.i(strU) && uVarD == null) {
                gVar3 = gVar;
                gVar4 = gVar2;
            } else if (uVarD != null) {
                if (clsO != null && !uVarD.J(clsO)) {
                    gVar.w2();
                } else if (yVarE.b(uVarD, uVarD.k(gVar, gVar2))) {
                    gVar.p2();
                    try {
                        Object objA = vVar.a(gVar2, yVarE);
                        if (objA.getClass() != this.f76391e.q()) {
                            return u1(gVar, gVar2, gVar.x2(), objA, b0VarY);
                        }
                        com.fasterxml.jackson.core.g gVar5 = gVar;
                        ro.g gVar6 = gVar2;
                        if (b0VarY != null) {
                            objA = v1(gVar6, objA, b0VarY);
                        }
                        return F1(gVar5, gVar6, objA);
                    } catch (Exception e11) {
                        gVar3 = gVar;
                        gVar4 = gVar2;
                        D1(e11, this.f76391e.q(), strU, gVar4);
                    }
                }
                gVar3 = gVar;
                gVar4 = gVar2;
            } else {
                gVar3 = gVar;
                gVar4 = gVar2;
                u uVarM = this.f76399m.m(strU);
                if (uVarM != null) {
                    yVarE.e(uVarM, uVarM.k(gVar3, gVar4));
                } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                    t1(gVar3, gVar4, o(), strU);
                } else {
                    t tVar = this.f76401o;
                    if (tVar != null) {
                        yVarE.c(tVar, strU, tVar.f(gVar3, gVar4));
                    } else {
                        if (b0VarY == null) {
                            b0VarY = gVar4.y(gVar3);
                        }
                        b0VarY.U1(strU);
                        b0VarY.R2(gVar3);
                    }
                }
            }
            iVarZ = gVar3.p2();
            gVar = gVar3;
            gVar2 = gVar4;
        }
        com.fasterxml.jackson.core.g gVar7 = gVar;
        ro.g gVar8 = gVar2;
        try {
            objE1 = vVar.a(gVar8, yVarE);
        } catch (Exception e12) {
            objE1 = E1(e12, gVar8);
        }
        Object obj = objE1;
        return b0VarY != null ? obj.getClass() != this.f76391e.q() ? u1(null, gVar8, gVar7.x2(), obj, b0VarY) : v1(gVar8, obj, b0VarY) : obj;
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.l2()) {
            return this.f76398l ? N1(gVar2, O1(gVar, gVar2, gVar.p2())) : N1(gVar2, l1(gVar, gVar2));
        }
        switch (gVar.A()) {
            case 2:
            case 5:
                return N1(gVar2, l1(gVar, gVar2));
            case 3:
                return L(gVar, gVar2);
            case 4:
            case 11:
            default:
                return gVar2.i0(N0(gVar2), gVar);
            case 6:
                return N1(gVar2, o1(gVar, gVar2));
            case 7:
                return N1(gVar2, k1(gVar, gVar2));
            case 8:
                return N1(gVar2, i1(gVar, gVar2));
            case 9:
            case 10:
                return N1(gVar2, h1(gVar, gVar2));
            case 12:
                return gVar.v0();
        }
    }

    @Override // ro.l
    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        ro.k kVar = this.H;
        Class<?> clsO = o();
        Class<?> cls = obj.getClass();
        return clsO.isAssignableFrom(cls) ? gVar2.q(kVar, String.format("Deserialization of %s by passing existing Builder (%s) instance not supported", kVar, clsO.getName())) : gVar2.q(kVar, String.format("Deserialization of %s by passing existing instance (of %s) not supported", kVar, cls.getName()));
    }

    @Override // uo.d
    protected d g1() {
        return new vo.a(this, this.H, this.f76399m.o(), this.F);
    }

    @Override // uo.d
    public Object l1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Class<?> clsO;
        if (this.f76397k) {
            return this.B != null ? K1(gVar, gVar2) : this.C != null ? I1(gVar, gVar2) : n1(gVar, gVar2);
        }
        Object objY = this.f76393g.y(gVar2);
        if (this.f76400n != null) {
            x1(gVar2, objY);
        }
        if (this.f76405x && (clsO = gVar2.O()) != null) {
            return M1(gVar, gVar2, objY, clsO);
        }
        while (gVar.z() == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                try {
                    objY = uVarM.m(gVar, gVar2, objY);
                } catch (Exception e11) {
                    D1(e11, objY, strU, gVar2);
                }
            } else {
                w1(gVar, gVar2, objY, strU);
            }
            gVar.p2();
        }
        return objY;
    }

    @Override // uo.d, ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.FALSE;
    }

    @Override // uo.d, ro.l
    public ro.l<Object> s(ip.s sVar) {
        return new h(this, sVar);
    }

    @Override // uo.d
    public d z1(vo.c cVar) {
        return new h(this, cVar);
    }

    protected h(h hVar, boolean z11) {
        super(hVar, z11);
        this.F = hVar.F;
        this.H = hVar.H;
    }

    protected h(h hVar, ip.s sVar) {
        super(hVar, sVar);
        this.F = hVar.F;
        this.H = hVar.H;
    }

    public h(h hVar, vo.s sVar) {
        super(hVar, sVar);
        this.F = hVar.F;
        this.H = hVar.H;
    }

    public h(h hVar, Set<String> set, Set<String> set2) {
        super(hVar, set, set2);
        this.F = hVar.F;
        this.H = hVar.H;
    }

    public h(h hVar, vo.c cVar) {
        super(hVar, cVar);
        this.F = hVar.F;
        this.H = hVar.H;
    }
}
