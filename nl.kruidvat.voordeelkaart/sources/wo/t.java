package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import io.p;
import io.s;
import ip.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import vo.z;

/* JADX INFO: compiled from: MapDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class t extends j<Map<Object, Object>> implements uo.i, uo.s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final ro.p f84494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f84495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final ro.l<Object> f84496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final bp.e f84497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final uo.w f84498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected ro.l<Object> f84499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected vo.v f84500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final boolean f84501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Set<String> f84502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Set<String> f84503r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected o.a f84504x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f84505y;

    /* JADX INFO: compiled from: MapDeserializer.java */
    static class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f84506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map<Object, Object> f84507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f84508e;

        a(b bVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f84507d = new LinkedHashMap();
            this.f84506c = bVar;
            this.f84508e = obj;
        }

        @Override // vo.z.a
        public void c(Object obj, Object obj2) throws IOException {
            this.f84506c.c(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: MapDeserializer.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f84509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Object, Object> f84510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<a> f84511c = new ArrayList();

        public b(Class<?> cls, Map<Object, Object> map) {
            this.f84509a = cls;
            this.f84510b = map;
        }

        public z.a a(UnresolvedForwardReference unresolvedForwardReference, Object obj) {
            a aVar = new a(this, unresolvedForwardReference, this.f84509a, obj);
            this.f84511c.add(aVar);
            return aVar;
        }

        public void b(Object obj, Object obj2) {
            if (this.f84511c.isEmpty()) {
                this.f84510b.put(obj, obj2);
            } else {
                this.f84511c.get(r0.size() - 1).f84507d.put(obj, obj2);
            }
        }

        public void c(Object obj, Object obj2) throws IOException {
            Iterator<a> it = this.f84511c.iterator();
            Map<Object, Object> map = this.f84510b;
            while (it.hasNext()) {
                a next = it.next();
                if (next.d(obj)) {
                    it.remove();
                    map.put(next.f84508e, obj2);
                    map.putAll(next.f84507d);
                    return;
                }
                map = next.f84507d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public t(ro.k kVar, uo.w wVar, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
        super(kVar, (uo.r) null, (Boolean) null);
        this.f84494i = pVar;
        this.f84496k = lVar;
        this.f84497l = eVar;
        this.f84498m = wVar;
        this.f84501p = wVar.j();
        this.f84499n = null;
        this.f84500o = null;
        this.f84495j = W0(kVar, pVar);
        this.f84504x = null;
        this.f84505y = kVar.k().z(Object.class);
    }

    private void f1(ro.g gVar, b bVar, Object obj, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        if (bVar == null) {
            gVar.I0(this, "Unresolved forward reference but no identity info: " + unresolvedForwardReference, new Object[0]);
        }
        unresolvedForwardReference.x().a(bVar.a(unresolvedForwardReference, obj));
    }

    @Override // wo.c0
    public uo.w L0() {
        return this.f84498m;
    }

    @Override // wo.j, wo.c0
    public ro.k M0() {
        return this.f84427e;
    }

    @Override // wo.j
    public ro.l<Object> T0() {
        return this.f84496k;
    }

    public Map<Object, Object> V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objE;
        vo.v vVar = this.f84500o;
        vo.y yVarE = vVar.e(gVar, gVar2, null);
        ro.l<Object> lVar = this.f84496k;
        bp.e eVar = this.f84497l;
        String strN2 = gVar.l2() ? gVar.n2() : gVar.f2(com.fasterxml.jackson.core.i.FIELD_NAME) ? gVar.u() : null;
        while (strN2 != null) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            o.a aVar = this.f84504x;
            if (aVar == null || !aVar.b(strN2)) {
                uo.u uVarD = vVar.d(strN2);
                if (uVarD == null) {
                    Object objA = this.f84494i.a(strN2, gVar2);
                    try {
                        if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                            objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                        } else if (!this.f84429g) {
                            objE = this.f84428f.d(gVar2);
                        }
                        yVarE.d(objA, objE);
                    } catch (Exception e11) {
                        U0(gVar2, e11, this.f84427e.q(), strN2);
                        return null;
                    }
                } else if (yVarE.b(uVarD, uVarD.k(gVar, gVar2))) {
                    gVar.p2();
                    try {
                        return X0(gVar, gVar2, (Map) vVar.a(gVar2, yVarE));
                    } catch (Exception e12) {
                        return (Map) U0(gVar2, e12, this.f84427e.q(), strN2);
                    }
                }
            } else {
                gVar.w2();
            }
            strN2 = gVar.n2();
        }
        try {
            return (Map) vVar.a(gVar2, yVarE);
        } catch (Exception e13) {
            U0(gVar2, e13, this.f84427e.q(), strN2);
            return null;
        }
    }

    protected final boolean W0(ro.k kVar, ro.p pVar) {
        ro.k kVarP;
        if (pVar == null || (kVarP = kVar.p()) == null) {
            return true;
        }
        Class<?> clsQ = kVarP.q();
        return (clsQ == String.class || clsQ == Object.class) && S0(pVar);
    }

    protected final Map<Object, Object> X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<Object, Object> map) throws IOException {
        String strU;
        Object objE;
        ro.p pVar = this.f84494i;
        ro.l<Object> lVar = this.f84496k;
        bp.e eVar = this.f84497l;
        boolean z11 = lVar.n() != null;
        b bVar = z11 ? new b(this.f84427e.k().q(), map) : null;
        if (gVar.l2()) {
            strU = gVar.n2();
        } else {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.FIELD_NAME;
            if (iVarZ != iVar) {
                if (iVarZ != com.fasterxml.jackson.core.i.END_OBJECT) {
                    gVar2.P0(this, iVar, null, new Object[0]);
                }
                return map;
            }
            strU = gVar.u();
        }
        String strN2 = strU;
        while (strN2 != null) {
            Object objA = pVar.a(strN2, gVar2);
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            o.a aVar = this.f84504x;
            if (aVar == null || !aVar.b(strN2)) {
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                    } else if (!this.f84429g) {
                        objE = this.f84428f.d(gVar2);
                    }
                    Object obj = objE;
                    if (z11) {
                        bVar.b(objA, obj);
                    } else {
                        Object objPut = map.put(objA, obj);
                        if (objPut != null) {
                            b1(gVar2, map, objA, objPut, obj);
                        }
                    }
                } catch (UnresolvedForwardReference e11) {
                    f1(gVar2, bVar, objA, e11);
                } catch (Exception e12) {
                    U0(gVar2, e12, map, strN2);
                }
            } else {
                gVar.w2();
            }
            strN2 = gVar.n2();
        }
        return map;
    }

    protected final Map<Object, Object> Y0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<Object, Object> map) throws IOException {
        String strU;
        ro.g gVar3;
        Map<Object, Object> map2;
        Object objE;
        Object obj;
        ro.l<Object> lVar = this.f84496k;
        bp.e eVar = this.f84497l;
        boolean z11 = lVar.n() != null;
        b bVar = z11 ? new b(this.f84427e.k().q(), map) : null;
        if (!gVar.l2()) {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ != com.fasterxml.jackson.core.i.END_OBJECT) {
                com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.FIELD_NAME;
                if (iVarZ != iVar) {
                    gVar2.P0(this, iVar, null, new Object[0]);
                }
                strU = gVar.u();
            }
            return map;
        }
        strU = gVar.n2();
        String strN2 = strU;
        while (strN2 != null) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            o.a aVar = this.f84504x;
            if (aVar == null || !aVar.b(strN2)) {
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                    } else if (!this.f84429g) {
                        objE = this.f84428f.d(gVar2);
                    }
                    obj = objE;
                } catch (UnresolvedForwardReference e11) {
                    e = e11;
                    gVar3 = gVar2;
                    map2 = map;
                } catch (Exception e12) {
                    e = e12;
                    gVar3 = gVar2;
                    map2 = map;
                }
                if (z11) {
                    bVar.b(strN2, obj);
                } else {
                    Object objPut = map.put(strN2, obj);
                    if (objPut != null) {
                        gVar3 = gVar2;
                        map2 = map;
                        try {
                            b1(gVar3, map2, strN2, objPut, obj);
                        } catch (UnresolvedForwardReference e13) {
                            e = e13;
                            f1(gVar3, bVar, strN2, e);
                        } catch (Exception e14) {
                            e = e14;
                            U0(gVar3, e, map2, strN2);
                        }
                    }
                    strN2 = gVar.n2();
                    gVar2 = gVar3;
                    map = map2;
                }
            } else {
                gVar.w2();
            }
            gVar3 = gVar2;
            map2 = map;
            strN2 = gVar.n2();
            gVar2 = gVar3;
            map = map2;
        }
        return map;
    }

    protected final void Z0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<Object, Object> map) throws IOException {
        String strU;
        ro.p pVar = this.f84494i;
        ro.l<Object> lVar = this.f84496k;
        bp.e eVar = this.f84497l;
        if (gVar.l2()) {
            strU = gVar.n2();
        } else {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ == com.fasterxml.jackson.core.i.END_OBJECT) {
                return;
            }
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.FIELD_NAME;
            if (iVarZ != iVar) {
                gVar2.P0(this, iVar, null, new Object[0]);
            }
            strU = gVar.u();
        }
        while (strU != null) {
            Object objA = pVar.a(strU, gVar2);
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            o.a aVar = this.f84504x;
            if (aVar == null || !aVar.b(strU)) {
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        Object obj = map.get(objA);
                        Object objF = obj != null ? eVar == null ? lVar.f(gVar, gVar2, obj) : lVar.h(gVar, gVar2, eVar, obj) : eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                        if (objF != obj) {
                            map.put(objA, objF);
                        }
                    } else if (!this.f84429g) {
                        map.put(objA, this.f84428f.d(gVar2));
                    }
                } catch (Exception e11) {
                    U0(gVar2, e11, map, strU);
                }
            } else {
                gVar.w2();
            }
            strU = gVar.n2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [wo.c0, wo.j, wo.t] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ro.p] */
    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        yo.k kVarA;
        Set<String> setE;
        Object objA = this.f84494i;
        if (objA == null) {
            objA = gVar.K(this.f84427e.p(), dVar);
        } else if (objA instanceof uo.j) {
            objA = ((uo.j) objA).a(gVar, dVar);
        }
        ?? r22 = objA;
        ro.l<?> lVarG0 = this.f84496k;
        if (dVar != null) {
            lVarG0 = G0(gVar, dVar, lVarG0);
        }
        ro.k kVarK = this.f84427e.k();
        ro.l<?> lVarI = lVarG0 == null ? gVar.I(kVarK, dVar) : gVar.f0(lVarG0, dVar, kVarK);
        bp.e eVarG = this.f84497l;
        if (eVarG != null) {
            eVarG = eVarG.g(dVar);
        }
        bp.e eVar = eVarG;
        Set<String> hashSet = this.f84502q;
        Set hashSet2 = this.f84503r;
        ro.b bVarP = gVar.P();
        if (c0.c0(bVarP, dVar) && (kVarA = dVar.a()) != null) {
            ro.f fVarK = gVar.k();
            p.a aVarM = bVarP.M(fVarK, kVarA);
            if (aVarM != null) {
                Set<String> setG = aVarM.g();
                if (!setG.isEmpty()) {
                    hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                    Iterator<String> it = setG.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
            }
            s.a aVarP = bVarP.P(fVarK, kVarA);
            if (aVarP != null && (setE = aVarP.e()) != null) {
                HashSet hashSet3 = new HashSet();
                if (hashSet2 == null) {
                    hashSet2 = new HashSet(setE);
                } else {
                    for (String str : setE) {
                        if (hashSet2.contains(str)) {
                            hashSet3.add(str);
                        }
                    }
                    hashSet2 = hashSet3;
                }
            }
        }
        return i1(r22, eVar, lVarI, E0(gVar, dVar, lVarI), hashSet, hashSet2);
    }

    protected final void a1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<Object, Object> map) throws IOException {
        String strU;
        ro.l<Object> lVar = this.f84496k;
        bp.e eVar = this.f84497l;
        if (gVar.l2()) {
            strU = gVar.n2();
        } else {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ == com.fasterxml.jackson.core.i.END_OBJECT) {
                return;
            }
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.FIELD_NAME;
            if (iVarZ != iVar) {
                gVar2.P0(this, iVar, null, new Object[0]);
            }
            strU = gVar.u();
        }
        while (strU != null) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            o.a aVar = this.f84504x;
            if (aVar == null || !aVar.b(strU)) {
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        Object obj = map.get(strU);
                        Object objF = obj != null ? eVar == null ? lVar.f(gVar, gVar2, obj) : lVar.h(gVar, gVar2, eVar, obj) : eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                        if (objF != obj) {
                            map.put(strU, objF);
                        }
                    } else if (!this.f84429g) {
                        map.put(strU, this.f84428f.d(gVar2));
                    }
                } catch (Exception e11) {
                    U0(gVar2, e11, map, strU);
                }
            } else {
                gVar.w2();
            }
            strU = gVar.n2();
        }
    }

    protected void b1(ro.g gVar, Map<Object, Object> map, Object obj, Object obj2, Object obj3) {
        if (this.f84505y && gVar.s0(com.fasterxml.jackson.core.m.DUPLICATE_PROPERTIES)) {
            if (obj2 instanceof List) {
                ((List) obj2).add(obj3);
                map.put(obj, obj2);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj2);
                arrayList.add(obj3);
                map.put(obj, arrayList);
            }
        }
    }

    @Override // uo.s
    public void c(ro.g gVar) throws JsonMappingException {
        if (this.f84498m.k()) {
            ro.k kVarF = this.f84498m.F(gVar.k());
            if (kVarF == null) {
                ro.k kVar = this.f84427e;
                gVar.q(kVar, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", kVar, this.f84498m.getClass().getName()));
            }
            this.f84499n = H0(gVar, kVarF, null);
        } else if (this.f84498m.i()) {
            ro.k kVarC = this.f84498m.C(gVar.k());
            if (kVarC == null) {
                ro.k kVar2 = this.f84427e;
                gVar.q(kVar2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", kVar2, this.f84498m.getClass().getName()));
            }
            this.f84499n = H0(gVar, kVarC, null);
        }
        if (this.f84498m.g()) {
            this.f84500o = vo.v.c(gVar, this.f84498m, this.f84498m.G(gVar.k()), gVar.u0(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
        this.f84495j = W0(this.f84427e, this.f84494i);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public Map<Object, Object> e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.f84500o != null) {
            return V0(gVar, gVar2);
        }
        ro.l<Object> lVar = this.f84499n;
        if (lVar != null) {
            return (Map) this.f84498m.A(gVar2, lVar.e(gVar, gVar2));
        }
        if (!this.f84501p) {
            return (Map) gVar2.c0(e1(), L0(), gVar, "no default constructor found", new Object[0]);
        }
        int iA = gVar.A();
        if (iA != 1 && iA != 2) {
            if (iA == 3) {
                return L(gVar, gVar2);
            }
            if (iA != 5) {
                return iA != 6 ? (Map) gVar2.i0(N0(gVar2), gVar) : N(gVar, gVar2);
            }
        }
        Map<Object, Object> map = (Map) this.f84498m.y(gVar2);
        return this.f84495j ? Y0(gVar, gVar2, map) : X0(gVar, gVar2, map);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public Map<Object, Object> f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map<Object, Object> map) throws IOException {
        gVar.u2(map);
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ != com.fasterxml.jackson.core.i.START_OBJECT && iVarZ != com.fasterxml.jackson.core.i.FIELD_NAME) {
            return (Map) gVar2.g0(e1(), gVar);
        }
        if (this.f84495j) {
            a1(gVar, gVar2, map);
            return map;
        }
        Z0(gVar, gVar2, map);
        return map;
    }

    public final Class<?> e1() {
        return this.f84427e.q();
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.e(gVar, gVar2);
    }

    public void g1(Set<String> set) {
        if (set == null || set.isEmpty()) {
            set = null;
        }
        this.f84502q = set;
        this.f84504x = ip.o.a(set, this.f84503r);
    }

    public void h1(Set<String> set) {
        this.f84503r = set;
        this.f84504x = ip.o.a(this.f84502q, set);
    }

    protected t i1(ro.p pVar, bp.e eVar, ro.l<?> lVar, uo.r rVar, Set<String> set, Set<String> set2) {
        return (this.f84494i == pVar && this.f84496k == lVar && this.f84497l == eVar && this.f84428f == rVar && this.f84502q == set && this.f84503r == set2) ? this : new t(this, pVar, lVar, eVar, rVar, set, set2);
    }

    @Override // ro.l
    public boolean p() {
        return this.f84496k == null && this.f84494i == null && this.f84497l == null && this.f84502q == null && this.f84503r == null;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Map;
    }

    protected t(t tVar, ro.p pVar, ro.l<Object> lVar, bp.e eVar, uo.r rVar, Set<String> set, Set<String> set2) {
        super(tVar, rVar, tVar.f84430h);
        this.f84494i = pVar;
        this.f84496k = lVar;
        this.f84497l = eVar;
        this.f84498m = tVar.f84498m;
        this.f84500o = tVar.f84500o;
        this.f84499n = tVar.f84499n;
        this.f84501p = tVar.f84501p;
        this.f84502q = set;
        this.f84503r = set2;
        this.f84504x = ip.o.a(set, set2);
        this.f84495j = W0(this.f84427e, pVar);
        this.f84505y = tVar.f84505y;
    }
}
