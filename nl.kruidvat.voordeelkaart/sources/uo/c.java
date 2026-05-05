package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ip.b0;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import vo.y;
import vo.z;

/* JADX INFO: compiled from: BeanDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends d implements Serializable {
    protected transient Exception F;
    private volatile transient ip.s H;

    /* JADX INFO: compiled from: BeanDeserializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f76387b;

        static {
            int[] iArr = new int[to.b.values().length];
            f76387b = iArr;
            try {
                iArr[to.b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76387b[to.b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76387b[to.b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[com.fasterxml.jackson.core.i.values().length];
            f76386a = iArr2;
            try {
                iArr2[com.fasterxml.jackson.core.i.VALUE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.VALUE_TRUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.VALUE_NULL.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.START_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.FIELD_NAME.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f76386a[com.fasterxml.jackson.core.i.END_OBJECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: compiled from: BeanDeserializer.java */
    static class b extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ro.g f76388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u f76389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f76390e;

        b(ro.g gVar, UnresolvedForwardReference unresolvedForwardReference, ro.k kVar, y yVar, u uVar) {
            super(unresolvedForwardReference, kVar);
            this.f76388c = gVar;
            this.f76389d = uVar;
        }

        @Override // vo.z.a
        public void c(Object obj, Object obj2) throws IOException {
            if (this.f76390e == null) {
                ro.g gVar = this.f76388c;
                u uVar = this.f76389d;
                gVar.G0(uVar, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", uVar.getName(), this.f76389d.q().getName());
            }
            this.f76389d.E(this.f76390e, obj2);
        }

        public void e(Object obj) {
            this.f76390e = obj;
        }
    }

    public c(e eVar, ro.c cVar, vo.c cVar2, Map<String, u> map, HashSet<String> hashSet, boolean z11, Set<String> set, boolean z12) {
        super(eVar, cVar, cVar2, map, hashSet, z11, set, z12);
    }

    private b R1(ro.g gVar, u uVar, y yVar, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        b bVar = new b(gVar, unresolvedForwardReference, uVar.getType(), yVar, uVar);
        unresolvedForwardReference.x().a(bVar);
        return bVar;
    }

    private final Object S1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, com.fasterxml.jackson.core.i iVar) throws IOException {
        Object objY = this.f76393g.y(gVar2);
        gVar.u2(objY);
        if (gVar.g2(5)) {
            String strU = gVar.u();
            do {
                gVar.p2();
                u uVarM = this.f76399m.m(strU);
                if (uVarM != null) {
                    try {
                        uVarM.l(gVar, gVar2, objY);
                    } catch (Exception e11) {
                        D1(e11, objY, strU, gVar2);
                    }
                } else {
                    w1(gVar, gVar2, objY, strU);
                }
                strU = gVar.n2();
            } while (strU != null);
        }
        return objY;
    }

    @Override // uo.d
    public d B1(boolean z11) {
        return new c(this, z11);
    }

    protected Exception F1() {
        if (this.F == null) {
            this.F = new NullPointerException("JSON Creator returned null");
        }
        return this.F;
    }

    protected final Object G1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, com.fasterxml.jackson.core.i iVar) throws IOException {
        if (iVar != null) {
            switch (a.f76386a[iVar.ordinal()]) {
                case 1:
                    return o1(gVar, gVar2);
                case 2:
                    return k1(gVar, gVar2);
                case 3:
                    return i1(gVar, gVar2);
                case 4:
                    return j1(gVar, gVar2);
                case 5:
                case 6:
                    return h1(gVar, gVar2);
                case 7:
                    return J1(gVar, gVar2);
                case 8:
                    return L(gVar, gVar2);
                case 9:
                case 10:
                    return this.f76398l ? S1(gVar, gVar2, iVar) : this.D != null ? p1(gVar, gVar2) : l1(gVar, gVar2);
            }
        }
        return gVar2.i0(N0(gVar2), gVar);
    }

    protected final Object H1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, u uVar) throws IOException {
        try {
            return uVar.k(gVar, gVar2);
        } catch (Exception e11) {
            D1(e11, this.f76391e.q(), uVar.getName(), gVar2);
            return null;
        }
    }

    protected Object I1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, vo.g gVar3) throws IOException {
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                if (iVarP2.h()) {
                    gVar3.i(gVar, gVar2, strU, obj);
                }
                if (clsO == null || uVarM.J(clsO)) {
                    try {
                        uVarM.l(gVar, gVar2, obj);
                    } catch (Exception e11) {
                        D1(e11, obj, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
            } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                t1(gVar, gVar2, obj, strU);
            } else if (!gVar3.h(gVar, gVar2, strU, obj)) {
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
        return gVar3.f(gVar, gVar2, obj);
    }

    protected Object J1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (!gVar.t2()) {
            return gVar2.i0(N0(gVar2), gVar);
        }
        b0 b0VarY = gVar2.y(gVar);
        b0VarY.R1();
        com.fasterxml.jackson.core.g gVarN2 = b0VarY.N2(gVar);
        gVarN2.p2();
        Object objS1 = this.f76398l ? S1(gVarN2, gVar2, com.fasterxml.jackson.core.i.END_OBJECT) : l1(gVarN2, gVar2);
        gVarN2.close();
        return objS1;
    }

    protected Object K1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        vo.g gVarJ = this.C.j();
        vo.v vVar = this.f76396j;
        y yVarE = vVar.e(gVar, gVar2, this.D);
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            u uVarD = vVar.d(strU);
            if (!yVarE.i(strU) || uVarD != null) {
                if (uVarD == null) {
                    u uVarM = this.f76399m.m(strU);
                    if (uVarM != null) {
                        if (iVarP2.h()) {
                            gVarJ.i(gVar, gVar2, strU, null);
                        }
                        if (clsO == null || uVarM.J(clsO)) {
                            yVarE.e(uVarM, uVarM.k(gVar, gVar2));
                        } else {
                            gVar.w2();
                        }
                    } else if (!gVarJ.h(gVar, gVar2, strU, null)) {
                        if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                            t1(gVar, gVar2, o(), strU);
                        } else {
                            t tVar = this.f76401o;
                            if (tVar != null) {
                                yVarE.c(tVar, strU, tVar.f(gVar, gVar2));
                            } else {
                                Q0(gVar, gVar2, this.f84370a, strU);
                            }
                        }
                    }
                } else if (!gVarJ.h(gVar, gVar2, strU, null) && yVarE.b(uVarD, H1(gVar, gVar2, uVarD))) {
                    gVar.p2();
                    try {
                        Object objA = vVar.a(gVar2, yVarE);
                        if (objA.getClass() == this.f76391e.q()) {
                            return I1(gVar, gVar2, objA, gVarJ);
                        }
                        ro.k kVar = this.f76391e;
                        return gVar2.q(kVar, String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", kVar, objA.getClass()));
                    } catch (Exception e11) {
                        D1(e11, this.f76391e.q(), strU, gVar2);
                    }
                }
            }
            iVarZ = gVar.p2();
        }
        try {
            return gVarJ.g(gVar, gVar2, yVarE, vVar);
        } catch (Exception e12) {
            return E1(e12, gVar2);
        }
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
            return objX;
        }
        to.b bVarQ = Q(gVar2);
        boolean zT0 = gVar2.t0(ro.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zT0 || bVarQ != to.b.Fail) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 == iVar) {
                int i11 = a.f76387b[bVarQ.ordinal()];
                return i11 != 1 ? (i11 == 2 || i11 == 3) ? d(gVar2) : gVar2.j0(N0(gVar2), com.fasterxml.jackson.core.i.START_ARRAY, gVar, null, new Object[0]) : k(gVar2);
            }
            gVar3 = gVar;
            if (zT0) {
                com.fasterxml.jackson.core.i iVar2 = com.fasterxml.jackson.core.i.START_ARRAY;
                if (iVarP2 == iVar2) {
                    ro.k kVarN0 = N0(gVar2);
                    return gVar2.j0(kVarN0, iVar2, gVar3, "Cannot deserialize value of type %s from deeply-nested Array: only single wrapper allowed with `%s`", ip.h.G(kVarN0), "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS");
                }
                Object objE = e(gVar3, gVar2);
                if (gVar3.p2() != iVar) {
                    O0(gVar3, gVar2);
                }
                return objE;
            }
            gVar4 = gVar2;
        } else {
            gVar3 = gVar;
            gVar4 = gVar2;
        }
        return gVar4.i0(N0(gVar4), gVar3);
    }

    protected Object L1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objE1;
        vo.v vVar = this.f76396j;
        y yVarE = vVar.e(gVar, gVar2, this.D);
        b0 b0VarY = gVar2.y(gVar);
        b0VarY.r2();
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            u uVarD = vVar.d(strU);
            if (!yVarE.i(strU) || uVarD != null) {
                if (uVarD == null) {
                    u uVarM = this.f76399m.m(strU);
                    if (uVarM != null) {
                        yVarE.e(uVarM, H1(gVar, gVar2, uVarM));
                    } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                        t1(gVar, gVar2, o(), strU);
                    } else if (this.f76401o == null) {
                        b0VarY.U1(strU);
                        b0VarY.R2(gVar);
                    } else {
                        b0 b0VarV = gVar2.v(gVar);
                        b0VarY.U1(strU);
                        b0VarY.L2(b0VarV);
                        try {
                            t tVar = this.f76401o;
                            yVarE.c(tVar, strU, tVar.f(b0VarV.Q2(), gVar2));
                        } catch (Exception e11) {
                            D1(e11, this.f76391e.q(), strU, gVar2);
                        }
                    }
                } else if (yVarE.b(uVarD, H1(gVar, gVar2, uVarD))) {
                    com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                    try {
                        objE1 = vVar.a(gVar2, yVarE);
                    } catch (Exception e12) {
                        objE1 = E1(e12, gVar2);
                    }
                    gVar.u2(objE1);
                    while (iVarP2 == com.fasterxml.jackson.core.i.FIELD_NAME) {
                        b0VarY.R2(gVar);
                        iVarP2 = gVar.p2();
                    }
                    com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_OBJECT;
                    if (iVarP2 != iVar) {
                        gVar2.P0(this, iVar, "Attempted to unwrap '%s' value", o().getName());
                    }
                    b0VarY.R1();
                    if (objE1.getClass() == this.f76391e.q()) {
                        return this.B.b(gVar, gVar2, objE1, b0VarY);
                    }
                    gVar2.G0(uVarD, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                    return null;
                }
            }
            iVarZ = gVar.p2();
        }
        try {
            return this.B.b(gVar, gVar2, vVar.a(gVar2, yVarE), b0VarY);
        } catch (Exception e13) {
            E1(e13, gVar2);
            return null;
        }
    }

    protected Object M1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.f76396j != null) {
            return K1(gVar, gVar2);
        }
        ro.l<Object> lVar = this.f76394h;
        return lVar != null ? this.f76393g.A(gVar2, lVar.e(gVar, gVar2)) : N1(gVar, gVar2, this.f76393g.y(gVar2));
    }

    protected Object N1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        return I1(gVar, gVar2, obj, this.C.j());
    }

    protected Object O1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.l<Object> lVar = this.f76394h;
        if (lVar != null) {
            return this.f76393g.A(gVar2, lVar.e(gVar, gVar2));
        }
        if (this.f76396j != null) {
            return L1(gVar, gVar2);
        }
        b0 b0VarY = gVar2.y(gVar);
        b0VarY.r2();
        Object objY = this.f76393g.y(gVar2);
        gVar.u2(objY);
        if (this.f76400n != null) {
            x1(gVar2, objY);
        }
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        String strU = gVar.g2(5) ? gVar.u() : null;
        while (strU != null) {
            gVar.p2();
            u uVarM = this.f76399m.m(strU);
            if (uVarM != null) {
                if (clsO == null || uVarM.J(clsO)) {
                    try {
                        uVarM.l(gVar, gVar2, objY);
                    } catch (Exception e11) {
                        D1(e11, objY, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
            } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                t1(gVar, gVar2, objY, strU);
            } else if (this.f76401o == null) {
                b0VarY.U1(strU);
                b0VarY.R2(gVar);
            } else {
                b0 b0VarV = gVar2.v(gVar);
                b0VarY.U1(strU);
                b0VarY.L2(b0VarV);
                try {
                    this.f76401o.g(b0VarV.Q2(), gVar2, objY, strU);
                } catch (Exception e12) {
                    D1(e12, objY, strU, gVar2);
                }
            }
            strU = gVar.n2();
        }
        b0VarY.R1();
        this.B.b(gVar, gVar2, objY, b0VarY);
        return objY;
    }

    protected Object P1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            iVarZ = gVar.p2();
        }
        b0 b0VarY = gVar2.y(gVar);
        b0VarY.r2();
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            u uVarM = this.f76399m.m(strU);
            gVar.p2();
            if (uVarM != null) {
                if (clsO == null || uVarM.J(clsO)) {
                    try {
                        uVarM.l(gVar, gVar2, obj);
                    } catch (Exception e11) {
                        D1(e11, obj, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
            } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                t1(gVar, gVar2, obj, strU);
            } else if (this.f76401o == null) {
                b0VarY.U1(strU);
                b0VarY.R2(gVar);
            } else {
                b0 b0VarV = gVar2.v(gVar);
                b0VarY.U1(strU);
                b0VarY.L2(b0VarV);
                try {
                    this.f76401o.g(b0VarV.Q2(), gVar2, obj, strU);
                } catch (Exception e12) {
                    D1(e12, obj, strU, gVar2);
                }
            }
            iVarZ = gVar.p2();
        }
        b0VarY.R1();
        this.B.b(gVar, gVar2, obj, b0VarY);
        return obj;
    }

    protected final Object Q1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, Class<?> cls) throws IOException {
        if (gVar.g2(5)) {
            String strU = gVar.u();
            do {
                gVar.p2();
                u uVarM = this.f76399m.m(strU);
                if (uVarM == null) {
                    w1(gVar, gVar2, obj, strU);
                } else if (uVarM.J(cls)) {
                    try {
                        uVarM.l(gVar, gVar2, obj);
                    } catch (Exception e11) {
                        D1(e11, obj, strU, gVar2);
                    }
                } else {
                    gVar.w2();
                }
                strU = gVar.n2();
            } while (strU != null);
        }
        return obj;
    }

    @Override // uo.d
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public c A1(Set<String> set, Set<String> set2) {
        return new c(this, set, set2);
    }

    @Override // uo.d
    /* JADX INFO: renamed from: U1, reason: merged with bridge method [inline-methods] */
    public c C1(vo.s sVar) {
        return new c(this, sVar);
    }

    @Override // uo.d
    protected Object V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        com.fasterxml.jackson.core.g gVar3;
        ro.g gVar4;
        Object objE1;
        vo.v vVar = this.f76396j;
        y yVarE = vVar.e(gVar, gVar2, this.D);
        Object objA = null;
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        ArrayList arrayList = null;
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
                } else if (yVarE.b(uVarD, H1(gVar, gVar2, uVarD))) {
                    gVar.p2();
                    try {
                        objE1 = vVar.a(gVar2, yVarE);
                    } catch (Exception e11) {
                        objE1 = E1(e11, gVar2);
                    }
                    Object objV1 = objE1;
                    if (objV1 == null) {
                        return gVar2.b0(o(), null, F1());
                    }
                    gVar.u2(objV1);
                    if (objV1.getClass() != this.f76391e.q()) {
                        return u1(gVar, gVar2, gVar.x2(), objV1, b0VarY);
                    }
                    com.fasterxml.jackson.core.g gVar5 = gVar;
                    ro.g gVar6 = gVar2;
                    if (b0VarY != null) {
                        objV1 = v1(gVar6, objV1, b0VarY);
                    }
                    return f(gVar5, gVar6, objV1);
                }
                gVar3 = gVar;
                gVar4 = gVar2;
            } else {
                gVar3 = gVar;
                gVar4 = gVar2;
                u uVarM = this.f76399m.m(strU);
                if (uVarM != null && (!this.f76391e.M() || (uVarM instanceof vo.o))) {
                    try {
                        yVarE.e(uVarM, H1(gVar3, gVar4, uVarM));
                    } catch (UnresolvedForwardReference e12) {
                        b bVarR1 = R1(gVar4, uVarM, yVarE, e12);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(bVarR1);
                    }
                } else if (ip.o.c(strU, this.f76402p, this.f76403q)) {
                    t1(gVar3, gVar4, o(), strU);
                } else {
                    t tVar = this.f76401o;
                    if (tVar != null) {
                        try {
                            yVarE.c(tVar, strU, tVar.f(gVar3, gVar4));
                        } catch (Exception e13) {
                            D1(e13, this.f76391e.q(), strU, gVar4);
                        }
                    } else if (this.f76404r) {
                        gVar3.w2();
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
            objA = vVar.a(gVar8, yVarE);
        } catch (Exception e14) {
            E1(e14, gVar8);
        }
        Object obj = objA;
        if (this.f76400n != null) {
            x1(gVar8, obj);
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).e(obj);
            }
        }
        return b0VarY != null ? obj.getClass() != this.f76391e.q() ? u1(null, gVar8, gVar7.x2(), obj, b0VarY) : v1(gVar8, obj, b0VarY) : obj;
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (!gVar.l2()) {
            return G1(gVar, gVar2, gVar.z());
        }
        if (this.f76398l) {
            return S1(gVar, gVar2, gVar.p2());
        }
        gVar.p2();
        return this.D != null ? p1(gVar, gVar2) : l1(gVar, gVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ro.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(com.fasterxml.jackson.core.g r3, ro.g r4, java.lang.Object r5) throws java.io.IOException {
        /*
            r2 = this;
            r3.u2(r5)
            vo.e0[] r0 = r2.f76400n
            if (r0 == 0) goto La
            r2.x1(r4, r5)
        La:
            vo.d0 r0 = r2.B
            if (r0 == 0) goto L13
            java.lang.Object r3 = r2.P1(r3, r4, r5)
            return r3
        L13:
            vo.g r0 = r2.C
            if (r0 == 0) goto L1c
            java.lang.Object r3 = r2.N1(r3, r4, r5)
            return r3
        L1c:
            boolean r0 = r3.l2()
            if (r0 == 0) goto L29
            java.lang.String r0 = r3.n2()
            if (r0 != 0) goto L34
            goto L60
        L29:
            r0 = 5
            boolean r0 = r3.g2(r0)
            if (r0 == 0) goto L60
            java.lang.String r0 = r3.u()
        L34:
            boolean r1 = r2.f76405x
            if (r1 == 0) goto L43
            java.lang.Class r1 = r4.O()
            if (r1 == 0) goto L43
            java.lang.Object r3 = r2.Q1(r3, r4, r5, r1)
            return r3
        L43:
            r3.p2()
            vo.c r1 = r2.f76399m
            uo.u r1 = r1.m(r0)
            if (r1 == 0) goto L57
            r1.l(r3, r4, r5)     // Catch: java.lang.Exception -> L52
            goto L5a
        L52:
            r1 = move-exception
            r2.D1(r1, r5, r0, r4)
            goto L5a
        L57:
            r2.w1(r3, r4, r5, r0)
        L5a:
            java.lang.String r0 = r3.n2()
            if (r0 != 0) goto L43
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.c.f(com.fasterxml.jackson.core.g, ro.g, java.lang.Object):java.lang.Object");
    }

    @Override // uo.d
    protected d g1() {
        return new vo.b(this, this.f76399m.o());
    }

    @Override // uo.d
    public Object l1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Class<?> clsO;
        Object objX0;
        vo.s sVar = this.D;
        if (sVar != null && sVar.e() && gVar.g2(5) && this.D.d(gVar.u(), gVar)) {
            return m1(gVar, gVar2);
        }
        if (this.f76397k) {
            return this.B != null ? O1(gVar, gVar2) : this.C != null ? M1(gVar, gVar2) : n1(gVar, gVar2);
        }
        Object objY = this.f76393g.y(gVar2);
        gVar.u2(objY);
        if (gVar.g() && (objX0 = gVar.X0()) != null) {
            a1(gVar, gVar2, objY, objX0);
        }
        if (this.f76400n != null) {
            x1(gVar2, objY);
        }
        if (this.f76405x && (clsO = gVar2.O()) != null) {
            return Q1(gVar, gVar2, objY, clsO);
        }
        if (gVar.g2(5)) {
            String strU = gVar.u();
            do {
                gVar.p2();
                u uVarM = this.f76399m.m(strU);
                if (uVarM != null) {
                    try {
                        uVarM.l(gVar, gVar2, objY);
                    } catch (Exception e11) {
                        D1(e11, objY, strU, gVar2);
                    }
                } else {
                    w1(gVar, gVar2, objY, strU);
                }
                strU = gVar.n2();
            } while (strU != null);
        }
        return objY;
    }

    @Override // uo.d, ro.l
    public ro.l<Object> s(ip.s sVar) {
        if (getClass() != c.class || this.H == sVar) {
            return this;
        }
        this.H = sVar;
        try {
            return new c(this, sVar);
        } finally {
            this.H = null;
        }
    }

    @Override // uo.d
    public d z1(vo.c cVar) {
        return new c(this, cVar);
    }

    protected c(d dVar) {
        super(dVar, dVar.f76404r);
    }

    protected c(d dVar, boolean z11) {
        super(dVar, z11);
    }

    protected c(d dVar, ip.s sVar) {
        super(dVar, sVar);
    }

    public c(d dVar, vo.s sVar) {
        super(dVar, sVar);
    }

    public c(d dVar, Set<String> set, Set<String> set2) {
        super(dVar, set, set2);
    }

    public c(d dVar, vo.c cVar) {
        super(dVar, cVar);
    }
}
