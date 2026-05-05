package uo;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.exc.IgnoredPropertyException;
import io.e0;
import io.k;
import io.k0;
import io.n0;
import io.o0;
import io.p;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ro.d;
import vo.b0;
import vo.d0;
import vo.e0;
import vo.g;
import vo.z;
import wo.c0;

/* JADX INFO: compiled from: BeanDeserializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends c0<Object> implements i, s, Serializable {
    protected static final ro.w E = new ro.w("#temporary-name");
    protected transient HashMap<hp.b, ro.l<Object>> A;
    protected d0 B;
    protected vo.g C;
    protected final vo.s D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f76391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final k.c f76392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final w f76393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.l<Object> f76394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ro.l<Object> f76395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected vo.v f76396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f76397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f76398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final vo.c f76399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final e0[] f76400n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected t f76401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final Set<String> f76402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Set<String> f76403q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final boolean f76404r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final boolean f76405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected final Map<String, u> f76406y;

    protected d(e eVar, ro.c cVar, vo.c cVar2, Map<String, u> map, Set<String> set, boolean z11, Set<String> set2, boolean z12) {
        super(cVar.z());
        this.f76391e = cVar.z();
        w wVarV = eVar.v();
        this.f76393g = wVarV;
        this.f76394h = null;
        this.f76395i = null;
        this.f76396j = null;
        this.f76399m = cVar2;
        this.f76406y = map;
        this.f76402p = set;
        this.f76404r = z11;
        this.f76403q = set2;
        this.f76401o = eVar.q();
        List<e0> listS = eVar.s();
        e0[] e0VarArr = (listS == null || listS.isEmpty()) ? null : (e0[]) listS.toArray(new e0[listS.size()]);
        this.f76400n = e0VarArr;
        vo.s sVarT = eVar.t();
        this.D = sVarT;
        this.f76397k = this.B != null || wVarV.k() || wVarV.g() || !wVarV.j();
        this.f76392f = cVar.g(null).i();
        this.f76405x = z12;
        this.f76398l = !this.f76397k && e0VarArr == null && !z12 && sVarT == null;
    }

    private ro.l<Object> W0(ro.g gVar, ro.k kVar, yo.p pVar) throws JsonMappingException {
        d.b bVar = new d.b(E, kVar, null, pVar, ro.v.f66172i);
        bp.e eVarC0 = (bp.e) kVar.t();
        if (eVarC0 == null) {
            eVarC0 = gVar.k().c0(kVar);
        }
        ro.l<?> lVar = (ro.l) kVar.u();
        ro.l<?> lVarH0 = lVar == null ? H0(gVar, kVar, bVar) : gVar.f0(lVar, bVar, kVar);
        return eVarC0 != null ? new b0(eVarC0.g(bVar), lVarH0) : lVarH0;
    }

    private Throwable y1(Throwable th2, ro.g gVar) throws IOException {
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ip.h.i0(th2);
        boolean z11 = gVar == null || gVar.t0(ro.h.WRAP_EXCEPTIONS);
        if (th2 instanceof IOException) {
            if (!z11 || !(th2 instanceof JacksonException)) {
                throw ((IOException) th2);
            }
        } else if (!z11) {
            ip.h.k0(th2);
        }
        return th2;
    }

    public abstract d A1(Set<String> set, Set<String> set2);

    public abstract d B1(boolean z11);

    public abstract d C1(vo.s sVar);

    public void D1(Throwable th2, Object obj, String str, ro.g gVar) throws IOException {
        throw JsonMappingException.t(y1(th2, gVar), obj, str);
    }

    protected Object E1(Throwable th2, ro.g gVar) throws IOException {
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ip.h.i0(th2);
        if (th2 instanceof IOException) {
            throw ((IOException) th2);
        }
        if (gVar == null) {
            throw new IllegalArgumentException(th2.getMessage(), th2);
        }
        if (!gVar.t0(ro.h.WRAP_EXCEPTIONS)) {
            ip.h.k0(th2);
        }
        return gVar.b0(this.f76391e.q(), null, th2);
    }

    @Override // wo.c0
    public w L0() {
        return this.f76393g;
    }

    @Override // wo.c0
    public ro.k M0() {
        return this.f76391e;
    }

    @Override // wo.c0
    protected void Q0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, String str) throws IOException {
        if (this.f76404r) {
            gVar.w2();
            return;
        }
        if (ip.o.c(str, this.f76402p, this.f76403q)) {
            t1(gVar, gVar2, obj, str);
        }
        super.Q0(gVar, gVar2, obj, str);
    }

    protected Object T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, ro.l<Object> lVar) throws IOException {
        ip.b0 b0VarY = gVar2.y(gVar);
        if (obj instanceof String) {
            b0VarY.v2((String) obj);
        } else if (obj instanceof Long) {
            b0VarY.Z1(((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            b0VarY.Y1(((Integer) obj).intValue());
        } else {
            b0VarY.writeObject(obj);
        }
        com.fasterxml.jackson.core.g gVarP2 = b0VarY.P2(gVar.x2());
        gVarP2.p2();
        return lVar.e(gVarP2, gVar2);
    }

    protected final ro.l<Object> U0() {
        ro.l<Object> lVar = this.f76394h;
        return lVar == null ? this.f76395i : lVar;
    }

    protected abstract Object V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    protected ip.s X0(ro.g gVar, u uVar) throws JsonMappingException {
        ip.s sVarF0;
        yo.k kVarA = uVar.a();
        if (kVarA == null || (sVarF0 = gVar.P().f0(kVarA)) == null) {
            return null;
        }
        if (uVar instanceof k) {
            gVar.q(M0(), String.format("Cannot define Creator property \"%s\" as `@JsonUnwrapped`: combination not yet supported", uVar.getName()));
        }
        return sVarF0;
    }

    protected ro.l<Object> Y0(ro.g gVar, Object obj, ip.b0 b0Var) throws IOException {
        ro.l<Object> lVar;
        synchronized (this) {
            HashMap<hp.b, ro.l<Object>> map = this.A;
            lVar = map == null ? null : map.get(new hp.b(obj.getClass()));
        }
        if (lVar != null) {
            return lVar;
        }
        ro.l<Object> lVarN = gVar.N(gVar.C(obj.getClass()));
        if (lVarN == null) {
            return lVarN;
        }
        synchronized (this) {
            try {
                if (this.A == null) {
                    this.A = new HashMap<>();
                }
                this.A.put(new hp.b(obj.getClass()), lVarN);
            } finally {
            }
        }
        return lVarN;
    }

    protected d Z0(ro.g gVar, ro.b bVar, d dVar, yo.k kVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        p.a aVarM = bVar.M(fVarK, kVar);
        if (aVarM.j() && !this.f76404r) {
            dVar = dVar.B1(true);
        }
        Set<String> setG = aVarM.g();
        Set<String> set = dVar.f76402p;
        if (setG.isEmpty()) {
            setG = set;
        } else if (set != null && !set.isEmpty()) {
            HashSet hashSet = new HashSet(set);
            hashSet.addAll(setG);
            setG = hashSet;
        }
        Set<String> set2 = dVar.f76403q;
        Set<String> setB = ip.o.b(set2, bVar.P(fVarK, kVar).e());
        return (setG == set && setB == set2) ? dVar : dVar.A1(setG, setB);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        vo.c cVar;
        vo.c cVarY;
        yo.e0 e0VarD;
        u uVar;
        ro.k kVar;
        k0<?> k0VarN;
        vo.s sVarA = this.D;
        ro.b bVarP = gVar.P();
        yo.k kVarA = c0.c0(dVar, bVarP) ? dVar.a() : null;
        if (kVarA != null && (e0VarD = bVarP.D(kVarA)) != null) {
            yo.e0 e0VarE = bVarP.E(kVarA, e0VarD);
            Class<? extends k0<?>> clsC = e0VarE.c();
            o0 o0VarO = gVar.o(kVarA, e0VarE);
            if (clsC == n0.class) {
                ro.w wVarD = e0VarE.d();
                u uVarS1 = s1(wVarD);
                if (uVarS1 == null) {
                    return (ro.l) gVar.q(this.f76391e, String.format("Invalid Object Id definition for %s: cannot find property with name %s", ip.h.Y(o()), ip.h.W(wVarD)));
                }
                ro.k type = uVarS1.getType();
                uVar = uVarS1;
                k0VarN = new vo.w(e0VarE.f());
                kVar = type;
            } else {
                uVar = null;
                kVar = gVar.l().L(gVar.C(clsC), k0.class)[0];
                k0VarN = gVar.n(kVarA, e0VarE);
            }
            sVarA = vo.s.a(kVar, e0VarE.d(), k0VarN, gVar.N(kVar), uVar, o0VarO);
        }
        d dVarC1 = (sVarA == null || sVarA == this.D) ? this : C1(sVarA);
        if (kVarA != null) {
            dVarC1 = Z0(gVar, bVarP, dVarC1, kVarA);
        }
        k.d dVarJ0 = J0(gVar, dVar, o());
        if (dVarJ0 != null) {
            cVarI = dVarJ0.n() ? dVarJ0.i() : null;
            Boolean boolE = dVarJ0.e(k.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
            if (boolE != null && (cVarY = (cVar = this.f76399m).y(boolE.booleanValue())) != cVar) {
                dVarC1 = dVarC1.z1(cVarY);
            }
        }
        if (cVarI == null) {
            cVarI = this.f76392f;
        }
        return cVarI == k.c.ARRAY ? dVarC1.g1() : dVarC1;
    }

    protected Object a1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, Object obj2) throws IOException {
        ro.l<Object> lVarB = this.D.b();
        if (lVarB.o() != obj2.getClass()) {
            obj2 = T0(gVar, gVar2, obj2, lVarB);
        }
        vo.s sVar = this.D;
        gVar2.M(obj2, sVar.f81465c, sVar.f81466d).b(obj);
        u uVar = this.D.f81468f;
        return uVar != null ? uVar.F(obj, obj2) : obj;
    }

    protected void b1(vo.c cVar, u[] uVarArr, u uVar, u uVar2) {
        cVar.x(uVar, uVar2);
        if (uVarArr != null) {
            int length = uVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (uVarArr[i11] == uVar) {
                    uVarArr[i11] = uVar2;
                    return;
                }
            }
        }
    }

    @Override // uo.s
    public void c(ro.g gVar) throws JsonMappingException {
        u[] uVarArrG;
        ro.l<Object> lVarV;
        ro.l<Object> lVarS;
        boolean z11 = false;
        g.a aVarE = null;
        if (this.f76393g.g()) {
            uVarArrG = this.f76393g.G(gVar.k());
            if (this.f76402p != null || this.f76403q != null) {
                int length = uVarArrG.length;
                for (int i11 = 0; i11 < length; i11++) {
                    if (ip.o.c(uVarArrG[i11].getName(), this.f76402p, this.f76403q)) {
                        uVarArrG[i11].D();
                    }
                }
            }
        } else {
            uVarArrG = null;
        }
        for (u uVar : this.f76399m) {
            if (!uVar.y()) {
                ro.l<Object> lVarQ1 = q1(gVar, uVar);
                if (lVarQ1 == null) {
                    lVarQ1 = gVar.L(uVar.getType());
                }
                b1(this.f76399m, uVarArrG, uVar, uVar.N(lVarQ1));
            }
        }
        d0 d0Var = null;
        for (u uVar2 : this.f76399m) {
            u uVarD1 = d1(gVar, uVar2.N(gVar.e0(uVar2.v(), uVar2, uVar2.getType())));
            if (!(uVarD1 instanceof vo.m)) {
                uVarD1 = f1(gVar, uVarD1);
            }
            ip.s sVarX0 = X0(gVar, uVarD1);
            if (sVarX0 == null || (lVarS = (lVarV = uVarD1.v()).s(sVarX0)) == lVarV || lVarS == null) {
                u uVarC1 = c1(gVar, e1(gVar, uVarD1, uVarD1.i()));
                if (uVarC1 != uVar2) {
                    b1(this.f76399m, uVarArrG, uVar2, uVarC1);
                }
                if (uVarC1.z()) {
                    bp.e eVarX = uVarC1.x();
                    if (eVarX.k() == e0.a.EXTERNAL_PROPERTY) {
                        if (aVarE == null) {
                            aVarE = vo.g.e(this.f76391e);
                        }
                        aVarE.b(uVarC1, eVarX);
                        this.f76399m.t(uVarC1);
                    }
                }
            } else {
                u uVarN = uVarD1.N(lVarS);
                if (d0Var == null) {
                    d0Var = new d0();
                }
                d0Var.a(uVarN);
                this.f76399m.t(uVarN);
            }
        }
        t tVar = this.f76401o;
        if (tVar != null && !tVar.m()) {
            t tVar2 = this.f76401o;
            this.f76401o = tVar2.o(H0(gVar, tVar2.l(), this.f76401o.j()));
        }
        if (this.f76393g.k()) {
            ro.k kVarF = this.f76393g.F(gVar.k());
            if (kVarF == null) {
                ro.k kVar = this.f76391e;
                gVar.q(kVar, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", ip.h.G(kVar), ip.h.h(this.f76393g)));
            }
            this.f76394h = W0(gVar, kVarF, this.f76393g.E());
        }
        if (this.f76393g.i()) {
            ro.k kVarC = this.f76393g.C(gVar.k());
            if (kVarC == null) {
                ro.k kVar2 = this.f76391e;
                gVar.q(kVar2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", ip.h.G(kVar2), ip.h.h(this.f76393g)));
            }
            this.f76395i = W0(gVar, kVarC, this.f76393g.B());
        }
        if (uVarArrG != null) {
            this.f76396j = vo.v.b(gVar, this.f76393g, uVarArrG, this.f76399m);
        }
        if (aVarE != null) {
            this.C = aVarE.c(this.f76399m);
            this.f76397k = true;
        }
        this.B = d0Var;
        if (d0Var != null) {
            this.f76397k = true;
        }
        if (this.f76398l && !this.f76397k) {
            z11 = true;
        }
        this.f76398l = z11;
    }

    protected u c1(ro.g gVar, u uVar) {
        Class<?> clsQ;
        Class<?> clsE;
        ro.l<Object> lVarV = uVar.v();
        if ((lVarV instanceof d) && !((d) lVarV).L0().j() && (clsE = ip.h.E((clsQ = uVar.getType().q()))) != null && clsE == this.f76391e.q()) {
            for (Constructor<?> constructor : clsQ.getConstructors()) {
                if (constructor.getParameterCount() == 1 && clsE.equals(constructor.getParameterTypes()[0])) {
                    if (gVar.z()) {
                        ip.h.g(constructor, gVar.u0(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return new vo.j(uVar, constructor);
                }
            }
        }
        return uVar;
    }

    protected u d1(ro.g gVar, u uVar) throws JsonMappingException {
        String strS = uVar.s();
        if (strS == null) {
            return uVar;
        }
        u uVarI = uVar.v().i(strS);
        if (uVarI == null) {
            return (u) gVar.q(this.f76391e, String.format("Cannot handle managed/back reference %s: no back reference property found from type %s", ip.h.V(strS), ip.h.G(uVar.getType())));
        }
        ro.k kVar = this.f76391e;
        ro.k type = uVarI.getType();
        boolean zE = uVar.getType().E();
        if (!type.q().isAssignableFrom(kVar.q())) {
            gVar.q(this.f76391e, String.format("Cannot handle managed/back reference %s: back reference type (%s) not compatible with managed type (%s)", ip.h.V(strS), ip.h.G(type), kVar.q().getName()));
        }
        return new vo.m(uVar, strS, uVarI, zE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r0.f66182b != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected uo.u e1(ro.g r4, uo.u r5, ro.v r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r3 = this;
            ro.v$a r0 = r6.d()
            if (r0 == 0) goto L3a
            ro.l r1 = r5.v()
            ro.f r2 = r4.k()
            java.lang.Boolean r2 = r1.r(r2)
            if (r2 != 0) goto L19
            boolean r1 = r0.f66182b
            if (r1 == 0) goto L27
            goto L26
        L19:
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L27
            boolean r6 = r0.f66182b
            if (r6 != 0) goto L26
            r4.a0(r1)
        L26:
            return r5
        L27:
            yo.k r0 = r0.f66181a
            ro.q r1 = ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r1 = r4.u0(r1)
            r0.i(r1)
            boolean r1 = r5 instanceof vo.a0
            if (r1 != 0) goto L3a
            vo.n r5 = vo.n.Q(r5, r0)
        L3a:
            uo.r r4 = r3.K0(r4, r5, r6)
            if (r4 == 0) goto L45
            uo.u r4 = r5.L(r4)
            return r4
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.d.e1(ro.g, uo.u, ro.v):uo.u");
    }

    protected u f1(ro.g gVar, u uVar) throws JsonMappingException {
        yo.e0 e0VarU = uVar.u();
        ro.l<Object> lVarV = uVar.v();
        return (e0VarU == null && (lVarV == null ? null : lVarV.n()) == null) ? uVar : new vo.t(uVar, e0VarU);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        Object objX0;
        if (this.D != null) {
            if (gVar.g() && (objX0 = gVar.X0()) != null) {
                return a1(gVar, gVar2, eVar.e(gVar, gVar2), objX0);
            }
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ != null) {
                if (iVarZ.h()) {
                    return m1(gVar, gVar2);
                }
                if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
                    iVarZ = gVar.p2();
                }
                if (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME && this.D.e() && this.D.d(gVar.u(), gVar)) {
                    return m1(gVar, gVar2);
                }
            }
        }
        return eVar.e(gVar, gVar2);
    }

    protected abstract d g1();

    public Object h1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.l<Object> lVarU0 = U0();
        if (lVarU0 == null || this.f76393g.c()) {
            return this.f76393g.p(gVar2, gVar.z() == com.fasterxml.jackson.core.i.VALUE_TRUE);
        }
        Object objA = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
        if (this.f76400n != null) {
            x1(gVar2, objA);
        }
        return objA;
    }

    @Override // ro.l
    public u i(String str) {
        Map<String, u> map = this.f76406y;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public Object i1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        g.b bVarP0 = gVar.P0();
        if (bVarP0 == g.b.DOUBLE || bVarP0 == g.b.FLOAT) {
            ro.l<Object> lVarU0 = U0();
            if (lVarU0 == null || this.f76393g.d()) {
                return this.f76393g.q(gVar2, gVar.r0());
            }
            Object objA = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
            if (this.f76400n != null) {
                x1(gVar2, objA);
            }
            return objA;
        }
        if (bVarP0 != g.b.BIG_DECIMAL) {
            return gVar2.c0(o(), L0(), gVar, "no suitable creator method found to deserialize from Number value (%s)", gVar.T0());
        }
        ro.l<Object> lVarU02 = U0();
        if (lVarU02 == null || this.f76393g.a()) {
            return this.f76393g.n(gVar2, gVar.p0());
        }
        Object objA2 = this.f76393g.A(gVar2, lVarU02.e(gVar, gVar2));
        if (this.f76400n != null) {
            x1(gVar2, objA2);
        }
        return objA2;
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.DYNAMIC;
    }

    public Object j1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.D != null) {
            return m1(gVar, gVar2);
        }
        ro.l<Object> lVarU0 = U0();
        if (lVarU0 == null || this.f76393g.h()) {
            Object objV0 = gVar.v0();
            return (objV0 == null || this.f76391e.P(objV0.getClass())) ? objV0 : gVar2.n0(this.f76391e, objV0, gVar);
        }
        Object objA = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
        if (this.f76400n != null) {
            x1(gVar2, objA);
        }
        return objA;
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        try {
            return this.f76393g.z(gVar);
        } catch (IOException e11) {
            return ip.h.h0(gVar, e11);
        }
    }

    public Object k1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.D != null) {
            return m1(gVar, gVar2);
        }
        ro.l<Object> lVarU0 = U0();
        g.b bVarP0 = gVar.P0();
        if (bVarP0 == g.b.INT) {
            if (lVarU0 == null || this.f76393g.e()) {
                return this.f76393g.r(gVar2, gVar.C0());
            }
            Object objA = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
            if (this.f76400n != null) {
                x1(gVar2, objA);
            }
            return objA;
        }
        if (bVarP0 == g.b.LONG) {
            if (lVarU0 == null || this.f76393g.e()) {
                return this.f76393g.s(gVar2, gVar.D0());
            }
            Object objA2 = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
            if (this.f76400n != null) {
                x1(gVar2, objA2);
            }
            return objA2;
        }
        if (bVarP0 != g.b.BIG_INTEGER) {
            return gVar2.c0(o(), L0(), gVar, "no suitable creator method found to deserialize from Number value (%s)", gVar.T0());
        }
        if (lVarU0 == null || this.f76393g.b()) {
            return this.f76393g.o(gVar2, gVar.E());
        }
        Object objA3 = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
        if (this.f76400n != null) {
            x1(gVar2, objA3);
        }
        return objA3;
    }

    @Override // ro.l
    public Collection<Object> l() {
        ArrayList arrayList = new ArrayList();
        Iterator<u> it = this.f76399m.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        return arrayList;
    }

    public abstract Object l1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    protected Object m1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objF = this.D.f(gVar, gVar2);
        vo.s sVar = this.D;
        z zVarM = gVar2.M(objF, sVar.f81465c, sVar.f81466d);
        Object objF2 = zVarM.f();
        if (objF2 != null) {
            return objF2;
        }
        throw new UnresolvedForwardReference(gVar, "Could not resolve Object Id [" + objF + "] (for " + this.f76391e + ").", gVar.h0(), zVarM);
    }

    @Override // ro.l
    public vo.s n() {
        return this.D;
    }

    protected Object n1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.l<Object> lVarU0 = U0();
        if (lVarU0 != null) {
            Object objA = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
            if (this.f76400n != null) {
                x1(gVar2, objA);
            }
            return objA;
        }
        if (this.f76396j != null) {
            return V0(gVar, gVar2);
        }
        Class<?> clsQ = this.f76391e.q();
        return ip.h.R(clsQ) ? gVar2.c0(clsQ, null, gVar, "non-static inner classes like this can only by instantiated using default, no-argument constructor", new Object[0]) : ip.u.c(clsQ) ? gVar2.c0(clsQ, null, gVar, "cannot deserialize from Object value (no delegate- or property-based Creator): this appears to be a native image, in which case you may need to configure reflection for the class that is to be deserialized", new Object[0]) : gVar2.c0(clsQ, L0(), gVar, "cannot deserialize from Object value (no delegate- or property-based Creator)", new Object[0]);
    }

    @Override // wo.c0, ro.l
    public Class<?> o() {
        return this.f76391e.q();
    }

    public Object o1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.D != null) {
            return m1(gVar, gVar2);
        }
        ro.l<Object> lVarU0 = U0();
        if (lVarU0 == null || this.f76393g.h()) {
            return N(gVar, gVar2);
        }
        Object objA = this.f76393g.A(gVar2, lVarU0.e(gVar, gVar2));
        if (this.f76400n != null) {
            x1(gVar2, objA);
        }
        return objA;
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    protected Object p1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return l1(gVar, gVar2);
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.POJO;
    }

    protected ro.l<Object> q1(ro.g gVar, u uVar) throws JsonMappingException {
        Object objL;
        ro.b bVarP = gVar.P();
        if (bVarP == null || (objL = bVarP.l(uVar.a())) == null) {
            return null;
        }
        ip.j<Object, Object> jVarJ = gVar.j(uVar.a(), objL);
        ro.k kVarB = jVarJ.b(gVar.l());
        return new wo.b0(jVarJ, kVarB, gVar.L(kVarB));
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.TRUE;
    }

    public u r1(String str) {
        vo.v vVar;
        vo.c cVar = this.f76399m;
        u uVarM = cVar == null ? null : cVar.m(str);
        return (uVarM != null || (vVar = this.f76396j) == null) ? uVarM : vVar.d(str);
    }

    @Override // ro.l
    public abstract ro.l<Object> s(ip.s sVar);

    public u s1(ro.w wVar) {
        return r1(wVar.c());
    }

    protected void t1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, String str) throws IOException {
        if (gVar2.t0(ro.h.FAIL_ON_IGNORED_PROPERTIES)) {
            throw IgnoredPropertyException.y(gVar, obj, str, l());
        }
        gVar.w2();
    }

    protected Object u1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, com.fasterxml.jackson.core.n nVar, Object obj, ip.b0 b0Var) throws IOException {
        ro.l<Object> lVarY0 = Y0(gVar2, obj, b0Var);
        if (lVarY0 == null) {
            if (b0Var != null) {
                obj = v1(gVar2, obj, b0Var);
            }
            return gVar != null ? f(gVar, gVar2, obj) : obj;
        }
        if (b0Var != null) {
            b0Var.R1();
            com.fasterxml.jackson.core.g gVarP2 = b0Var.P2(nVar);
            gVarP2.p2();
            obj = lVarY0.f(gVarP2, gVar2, obj);
        }
        return gVar != null ? lVarY0.f(gVar, gVar2, obj) : obj;
    }

    protected Object v1(ro.g gVar, Object obj, ip.b0 b0Var) throws IOException {
        b0Var.R1();
        com.fasterxml.jackson.core.g gVarM2 = b0Var.M2();
        while (gVarM2.p2() != com.fasterxml.jackson.core.i.END_OBJECT) {
            String strU = gVarM2.u();
            gVarM2.p2();
            Q0(gVarM2, gVar, obj, strU);
        }
        return obj;
    }

    protected void w1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, String str) throws IOException {
        if (ip.o.c(str, this.f76402p, this.f76403q)) {
            t1(gVar, gVar2, obj, str);
            return;
        }
        t tVar = this.f76401o;
        if (tVar == null) {
            Q0(gVar, gVar2, obj, str);
            return;
        }
        try {
            tVar.g(gVar, gVar2, obj, str);
        } catch (Exception e11) {
            D1(e11, obj, str, gVar2);
        }
    }

    protected void x1(ro.g gVar, Object obj) throws IOException {
        for (vo.e0 e0Var : this.f76400n) {
            e0Var.f(gVar, obj);
        }
    }

    public d z1(vo.c cVar) {
        throw new UnsupportedOperationException("Class " + getClass().getName() + " does not override `withBeanProperties()`, needs to");
    }

    protected d(d dVar) {
        this(dVar, dVar.f76404r);
    }

    protected d(d dVar, boolean z11) {
        super(dVar.f76391e);
        this.f76391e = dVar.f76391e;
        this.f76393g = dVar.f76393g;
        this.f76394h = dVar.f76394h;
        this.f76395i = dVar.f76395i;
        this.f76396j = dVar.f76396j;
        this.f76399m = dVar.f76399m;
        this.f76406y = dVar.f76406y;
        this.f76402p = dVar.f76402p;
        this.f76404r = z11;
        this.f76403q = dVar.f76403q;
        this.f76401o = dVar.f76401o;
        this.f76400n = dVar.f76400n;
        this.D = dVar.D;
        this.f76397k = dVar.f76397k;
        this.B = dVar.B;
        this.f76405x = dVar.f76405x;
        this.f76392f = dVar.f76392f;
        this.f76398l = dVar.f76398l;
    }

    protected d(d dVar, ip.s sVar) {
        super(dVar.f76391e);
        this.f76391e = dVar.f76391e;
        this.f76393g = dVar.f76393g;
        this.f76394h = dVar.f76394h;
        this.f76395i = dVar.f76395i;
        this.f76396j = dVar.f76396j;
        this.f76406y = dVar.f76406y;
        this.f76402p = dVar.f76402p;
        this.f76404r = sVar != null || dVar.f76404r;
        this.f76403q = dVar.f76403q;
        this.f76401o = dVar.f76401o;
        this.f76400n = dVar.f76400n;
        this.D = dVar.D;
        this.f76397k = dVar.f76397k;
        d0 d0VarC = dVar.B;
        if (sVar != null) {
            d0VarC = d0VarC != null ? d0VarC.c(sVar) : d0VarC;
            this.f76399m = dVar.f76399m.v(sVar);
        } else {
            this.f76399m = dVar.f76399m;
        }
        this.B = d0VarC;
        this.f76405x = dVar.f76405x;
        this.f76392f = dVar.f76392f;
        this.f76398l = false;
    }

    public d(d dVar, vo.s sVar) {
        super(dVar.f76391e);
        this.f76391e = dVar.f76391e;
        this.f76393g = dVar.f76393g;
        this.f76394h = dVar.f76394h;
        this.f76395i = dVar.f76395i;
        this.f76396j = dVar.f76396j;
        this.f76406y = dVar.f76406y;
        this.f76402p = dVar.f76402p;
        this.f76404r = dVar.f76404r;
        this.f76403q = dVar.f76403q;
        this.f76401o = dVar.f76401o;
        this.f76400n = dVar.f76400n;
        this.f76397k = dVar.f76397k;
        this.B = dVar.B;
        this.f76405x = dVar.f76405x;
        this.f76392f = dVar.f76392f;
        this.D = sVar;
        if (sVar == null) {
            this.f76399m = dVar.f76399m;
            this.f76398l = dVar.f76398l;
        } else {
            this.f76399m = dVar.f76399m.A(new vo.u(sVar, ro.v.f66171h));
            this.f76398l = false;
        }
    }

    public d(d dVar, Set<String> set, Set<String> set2) {
        super(dVar.f76391e);
        this.f76391e = dVar.f76391e;
        this.f76393g = dVar.f76393g;
        this.f76394h = dVar.f76394h;
        this.f76395i = dVar.f76395i;
        this.f76396j = dVar.f76396j;
        this.f76406y = dVar.f76406y;
        this.f76402p = set;
        this.f76404r = dVar.f76404r;
        this.f76403q = set2;
        this.f76401o = dVar.f76401o;
        this.f76400n = dVar.f76400n;
        this.f76397k = dVar.f76397k;
        this.B = dVar.B;
        this.f76405x = dVar.f76405x;
        this.f76392f = dVar.f76392f;
        this.f76398l = dVar.f76398l;
        this.D = dVar.D;
        this.f76399m = dVar.f76399m.B(set, set2);
    }

    protected d(d dVar, vo.c cVar) {
        super(dVar.f76391e);
        this.f76391e = dVar.f76391e;
        this.f76393g = dVar.f76393g;
        this.f76394h = dVar.f76394h;
        this.f76395i = dVar.f76395i;
        this.f76396j = dVar.f76396j;
        this.f76399m = cVar;
        this.f76406y = dVar.f76406y;
        this.f76402p = dVar.f76402p;
        this.f76404r = dVar.f76404r;
        this.f76403q = dVar.f76403q;
        this.f76401o = dVar.f76401o;
        this.f76400n = dVar.f76400n;
        this.D = dVar.D;
        this.f76397k = dVar.f76397k;
        this.B = dVar.B;
        this.f76405x = dVar.f76405x;
        this.f76392f = dVar.f76392f;
        this.f76398l = dVar.f76398l;
    }
}
