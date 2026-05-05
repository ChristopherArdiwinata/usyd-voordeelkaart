package uo;

import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import io.k0;
import io.n0;
import io.o0;
import ip.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ro.b;
import ro.d;
import so.f;
import vo.a0;
import vo.c0;
import wo.l0;
import yo.e0;

/* JADX INFO: compiled from: BeanDeserializerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends b implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Class<?>[] f76421j = {Throwable.class};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f76422k = new f(new to.m());

    public f(to.m mVar) {
        super(mVar);
    }

    private boolean h0(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    @Override // uo.o
    public ro.l<Object> b(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        ro.k kVarY0;
        ro.f fVarK = gVar.k();
        ro.l<?> lVarB = B(kVar, fVarK, cVar);
        if (lVarB != null) {
            if (this.f76372b.e()) {
                Iterator<g> it = this.f76372b.b().iterator();
                while (it.hasNext()) {
                    lVarB = it.next().d(gVar.k(), cVar, lVarB);
                }
            }
            return lVarB;
        }
        if (kVar.N()) {
            return p0(gVar, kVar, cVar);
        }
        if (kVar.A() && !kVar.L() && !kVar.G() && (kVarY0 = y0(gVar, kVar, cVar)) != null) {
            return n0(gVar, kVarY0, fVarK.i0(kVarY0));
        }
        ro.l<?> lVarV0 = v0(gVar, kVar, cVar);
        if (lVarV0 != null) {
            return lVarV0;
        }
        if (!x0(kVar.q())) {
            return null;
        }
        i0(gVar, kVar, cVar);
        ro.l<Object> lVarG0 = g0(gVar, kVar, cVar);
        return lVarG0 != null ? lVarG0 : n0(gVar, kVar, cVar);
    }

    @Override // uo.o
    public ro.l<Object> c(ro.g gVar, ro.k kVar, ro.c cVar, Class<?> cls) throws JsonMappingException {
        return o0(gVar, kVar, gVar.k().j0(gVar.u0(ro.q.INFER_BUILDER_TYPE_BINDINGS) ? gVar.l().F(cls, kVar.j()) : gVar.C(cls), cVar));
    }

    protected ro.l<Object> g0(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        String strA = ip.e.a(kVar);
        if (strA == null || gVar.k().a(kVar.q()) != null) {
            return null;
        }
        return new c0(kVar, strA);
    }

    protected void i0(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        cp.q.a().b(gVar, kVar, cVar);
    }

    protected void j0(ro.g gVar, ro.c cVar, e eVar) throws DatabindException {
        List<yo.u> listC = cVar.c();
        if (listC != null) {
            for (yo.u uVar : listC) {
                eVar.e(uVar.l(), s0(gVar, cVar, uVar, uVar.w()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void k0(ro.g r17, ro.c r18, uo.e r19) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.f.k0(ro.g, ro.c, uo.e):void");
    }

    protected void l0(ro.g gVar, ro.c cVar, e eVar) throws DatabindException {
        Map<Object, yo.k> mapH = cVar.h();
        if (mapH != null) {
            for (Map.Entry<Object, yo.k> entry : mapH.entrySet()) {
                yo.k value = entry.getValue();
                eVar.i(ro.w.a(value.d()), value.f(), cVar.r(), value, entry.getKey());
            }
        }
    }

    protected void m0(ro.g gVar, ro.c cVar, e eVar) throws JsonMappingException {
        u uVarP;
        k0<?> k0VarN;
        ro.k kVar;
        e0 e0VarY = cVar.y();
        if (e0VarY == null) {
            return;
        }
        Class<? extends k0<?>> clsC = e0VarY.c();
        o0 o0VarO = gVar.o(cVar.s(), e0VarY);
        if (clsC == n0.class) {
            ro.w wVarD = e0VarY.d();
            uVarP = eVar.p(wVarD);
            if (uVarP == null) {
                throw new IllegalArgumentException(String.format("Invalid Object Id definition for %s: cannot find property with name %s", ip.h.G(cVar.z()), ip.h.W(wVarD)));
            }
            ro.k type = uVarP.getType();
            kVar = type;
            k0VarN = new vo.w(e0VarY.f());
        } else {
            ro.k kVar2 = gVar.l().L(gVar.C(clsC), k0.class)[0];
            uVarP = null;
            k0VarN = gVar.n(cVar.s(), e0VarY);
            kVar = kVar2;
        }
        u uVar = uVarP;
        eVar.z(vo.s.a(kVar, e0VarY.d(), k0VarN, gVar.N(kVar), uVar, o0VarO));
    }

    public ro.l<Object> n0(ro.g gVar, ro.k kVar, ro.c cVar) throws DatabindException {
        try {
            w wVarE0 = e0(gVar, cVar);
            e eVarR0 = r0(gVar, cVar);
            eVarR0.B(wVarE0);
            k0(gVar, cVar, eVarR0);
            m0(gVar, cVar, eVarR0);
            j0(gVar, cVar, eVarR0);
            l0(gVar, cVar, eVarR0);
            ro.f fVarK = gVar.k();
            if (this.f76372b.e()) {
                Iterator<g> it = this.f76372b.b().iterator();
                while (it.hasNext()) {
                    eVarR0 = it.next().j(fVarK, cVar, eVarR0);
                }
            }
            ro.l<?> lVarL = (!kVar.A() || wVarE0.l()) ? eVarR0.l() : eVarR0.m();
            if (this.f76372b.e()) {
                Iterator<g> it2 = this.f76372b.b().iterator();
                while (it2.hasNext()) {
                    lVarL = it2.next().d(fVarK, cVar, lVarL);
                }
            }
            return lVarL;
        } catch (IllegalArgumentException e11) {
            throw InvalidDefinitionException.x(gVar.Y(), ip.h.o(e11), cVar, null).q(e11);
        } catch (NoClassDefFoundError e12) {
            return new vo.f(e12);
        }
    }

    protected ro.l<Object> o0(ro.g gVar, ro.k kVar, ro.c cVar) throws DatabindException {
        try {
            w wVarE0 = e0(gVar, cVar);
            ro.f fVarK = gVar.k();
            e eVarR0 = r0(gVar, cVar);
            eVarR0.B(wVarE0);
            k0(gVar, cVar, eVarR0);
            m0(gVar, cVar, eVarR0);
            j0(gVar, cVar, eVarR0);
            l0(gVar, cVar, eVarR0);
            f.a aVarM = cVar.m();
            String str = aVarM == null ? "build" : aVarM.f69266a;
            yo.l lVarK = cVar.k(str, null);
            if (lVarK != null && fVarK.b()) {
                ip.h.g(lVarK.m(), fVarK.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            eVarR0.A(lVarK, aVarM);
            if (this.f76372b.e()) {
                Iterator<g> it = this.f76372b.b().iterator();
                while (it.hasNext()) {
                    eVarR0 = it.next().j(fVarK, cVar, eVarR0);
                }
            }
            ro.l<?> lVarN = eVarR0.n(kVar, str);
            if (this.f76372b.e()) {
                Iterator<g> it2 = this.f76372b.b().iterator();
                while (it2.hasNext()) {
                    lVarN = it2.next().d(fVarK, cVar, lVarN);
                }
            }
            return lVarN;
        } catch (IllegalArgumentException e11) {
            throw InvalidDefinitionException.x(gVar.Y(), ip.h.o(e11), cVar, null);
        } catch (NoClassDefFoundError e12) {
            return new vo.f(e12);
        }
    }

    public ro.l<Object> p0(ro.g gVar, ro.k kVar, ro.c cVar) throws DatabindException {
        ro.f fVarK = gVar.k();
        e eVarR0 = r0(gVar, cVar);
        eVarR0.B(e0(gVar, cVar));
        k0(gVar, cVar, eVarR0);
        Iterator<u> itU = eVarR0.u();
        while (true) {
            if (!itU.hasNext()) {
                break;
            }
            if ("setCause".equals(itU.next().a().d())) {
                itU.remove();
                break;
            }
        }
        yo.l lVarK = cVar.k("initCause", f76421j);
        if (lVarK != null) {
            ro.x xVarY = fVarK.y();
            u uVarS0 = s0(gVar, cVar, z.J(gVar.k(), lVarK, new ro.w(xVarY != null ? xVarY.d(fVarK, lVarK, "cause") : "cause")), lVarK.x(0));
            if (uVarS0 != null) {
                eVarR0.j(uVarS0, true);
            }
        }
        if (this.f76372b.e()) {
            Iterator<g> it = this.f76372b.b().iterator();
            while (it.hasNext()) {
                eVarR0 = it.next().j(fVarK, cVar, eVarR0);
            }
        }
        ro.l<?> lVarL = eVarR0.l();
        if (lVarL instanceof c) {
            lVarL = l0.V1(gVar, (c) lVarL);
        }
        if (this.f76372b.e()) {
            Iterator<g> it2 = this.f76372b.b().iterator();
            while (it2.hasNext()) {
                lVarL = it2.next().d(fVarK, cVar, lVarL);
            }
        }
        return lVarL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [uo.b, uo.f] */
    /* JADX WARN: Type inference failed for: r9v2, types: [ro.p] */
    protected t q0(ro.g gVar, ro.c cVar, yo.k kVar) throws JsonMappingException {
        ro.k kVarP;
        ro.k kVarK;
        yo.k kVar2;
        d.b bVar;
        boolean z11 = kVar instanceof yo.i;
        if (kVar instanceof yo.l) {
            yo.l lVar = (yo.l) kVar;
            kVarP = lVar.x(0);
            kVarK = f0(gVar, kVar, lVar.x(1));
            kVar2 = kVar;
            bVar = new d.b(ro.w.a(kVar.d()), kVarK, null, kVar, ro.v.f66172i);
        } else {
            if (!z11) {
                return (t) gVar.q(cVar.z(), String.format("Unrecognized mutator type for any-setter: %s", ip.h.Y(kVar.getClass())));
            }
            ro.k kVarF = ((yo.i) kVar).f();
            if (!kVarF.K()) {
                if (!kVarF.z(ro.m.class) && !kVarF.z(dp.q.class)) {
                    return (t) gVar.q(cVar.z(), String.format("Unsupported type for any-setter: %s -- only support `Map`s, `JsonNode` and `ObjectNode` ", ip.h.G(kVarF)));
                }
                ro.k kVarF0 = f0(gVar, kVar, kVarF);
                ro.k kVarC = gVar.C(ro.m.class);
                return t.c(gVar, new d.b(ro.w.a(kVar.d()), kVarF0, null, kVar, ro.v.f66172i), kVar, kVarC, gVar.N(kVarC));
            }
            ro.k kVarF02 = f0(gVar, kVar, kVarF);
            kVarP = kVarF02.p();
            kVarK = kVarF02.k();
            d.b bVar2 = new d.b(ro.w.a(kVar.d()), kVarF02, null, kVar, ro.v.f66172i);
            kVar2 = kVar;
            bVar = bVar2;
        }
        ro.k kVar3 = kVarK;
        Object objA0 = a0(gVar, kVar2);
        if (objA0 == null) {
            objA0 = (ro.p) kVarP.u();
        }
        if (objA0 == null) {
            objA0 = gVar.K(kVarP, bVar);
        } else if (objA0 instanceof j) {
            objA0 = ((j) objA0).a(gVar, bVar);
        }
        ?? r92 = objA0;
        ro.l<?> lVarX = X(gVar, kVar2);
        if (lVarX == null) {
            lVarX = (ro.l) kVar3.u();
        }
        if (lVarX != null) {
            lVarX = gVar.e0(lVarX, bVar, kVar3);
        }
        ro.l<?> lVar2 = lVarX;
        bp.e eVar = (bp.e) kVar3.t();
        return z11 ? t.d(gVar, bVar, kVar2, kVar3, r92, lVar2, eVar) : t.e(gVar, bVar, kVar2, kVar3, r92, lVar2, eVar);
    }

    protected e r0(ro.g gVar, ro.c cVar) {
        return new e(cVar, gVar);
    }

    protected u s0(ro.g gVar, ro.c cVar, yo.u uVar, ro.k kVar) throws JsonMappingException {
        yo.u uVar2;
        u iVar;
        yo.k kVarU = uVar.u();
        if (kVarU == null) {
            gVar.D0(cVar, uVar, "No non-constructor mutator available", new Object[0]);
        }
        ro.k kVarF0 = f0(gVar, kVarU, kVar);
        bp.e eVar = (bp.e) kVarF0.t();
        if (kVarU instanceof yo.l) {
            uVar2 = uVar;
            iVar = new vo.o(uVar2, kVarF0, eVar, cVar.r(), (yo.l) kVarU);
        } else {
            uVar2 = uVar;
            iVar = new vo.i(uVar2, kVarF0, eVar, cVar.r(), (yo.i) kVarU);
        }
        ro.l<?> lVarZ = Z(gVar, kVarU);
        if (lVarZ == null) {
            lVarZ = (ro.l) kVarF0.u();
        }
        if (lVarZ != null) {
            iVar = iVar.N(gVar.e0(lVarZ, iVar, kVarF0));
        }
        b.a aVarM = uVar2.m();
        if (aVarM != null && aVarM.d()) {
            iVar.G(aVarM.b());
        }
        e0 e0VarK = uVar2.k();
        if (e0VarK != null) {
            iVar.H(e0VarK);
        }
        return iVar;
    }

    protected u t0(ro.g gVar, ro.c cVar, yo.u uVar) throws JsonMappingException {
        yo.l lVarS = uVar.s();
        ro.k kVarF0 = f0(gVar, lVarS, lVarS.f());
        a0 a0Var = new a0(uVar, kVarF0, (bp.e) kVarF0.t(), cVar.r(), lVarS);
        ro.l<?> lVarZ = Z(gVar, lVarS);
        if (lVarZ == null) {
            lVarZ = (ro.l) kVarF0.u();
        }
        return lVarZ != null ? a0Var.N(gVar.e0(lVarZ, a0Var, kVarF0)) : a0Var;
    }

    protected List<yo.u> u0(ro.g gVar, ro.c cVar, e eVar, List<yo.u> list, Set<String> set, Set<String> set2) {
        Class<?> clsX;
        ArrayList arrayList = new ArrayList(Math.max(4, list.size()));
        HashMap map = new HashMap();
        for (yo.u uVar : list) {
            String name = uVar.getName();
            if (!ip.o.c(name, set, set2)) {
                if (uVar.B() || (clsX = uVar.x()) == null || !w0(gVar.k(), uVar, clsX, map)) {
                    arrayList.add(uVar);
                } else {
                    eVar.g(name);
                }
            }
        }
        return arrayList;
    }

    protected ro.l<?> v0(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        ro.l<?> lVarY = Y(gVar, kVar, cVar);
        if (lVarY != null && this.f76372b.e()) {
            Iterator<g> it = this.f76372b.b().iterator();
            while (it.hasNext()) {
                lVarY = it.next().d(gVar.k(), cVar, lVarY);
            }
        }
        return lVarY;
    }

    protected boolean w0(ro.f fVar, yo.u uVar, Class<?> cls, Map<Class<?>, Boolean> map) {
        Boolean boolF;
        Boolean bool = map.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        if (cls == String.class || cls.isPrimitive()) {
            boolF = Boolean.FALSE;
        } else {
            boolF = fVar.j(cls).f();
            if (boolF == null) {
                boolF = fVar.g().t0(fVar.B(cls).s());
                if (boolF == null) {
                    boolF = Boolean.FALSE;
                }
            }
        }
        map.put(cls, boolF);
        return boolF.booleanValue();
    }

    protected boolean x0(Class<?> cls) {
        String strF = ip.h.f(cls);
        if (strF != null) {
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + strF + ") as a Bean");
        }
        if (ip.h.T(cls)) {
            throw new IllegalArgumentException("Cannot deserialize Proxy class " + cls.getName() + " as a Bean");
        }
        String strQ = ip.h.Q(cls, true);
        if (strQ == null) {
            return true;
        }
        throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + strQ + ") as a Bean");
    }

    protected ro.k y0(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        Iterator<ro.a> it = this.f76372b.a().iterator();
        while (it.hasNext()) {
            ro.k kVarB = it.next().b(gVar.k(), cVar);
            if (kVarB != null) {
                return kVarB;
            }
        }
        return null;
    }
}
