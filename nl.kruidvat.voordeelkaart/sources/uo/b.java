package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import io.b;
import io.b0;
import io.h;
import io.j0;
import ip.z;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicReference;
import ro.d;
import to.i;
import wo.f0;
import wo.i0;
import wo.k0;
import wo.m0;
import wo.o0;
import wo.y;
import yo.h0;
import yo.l0;

/* JADX INFO: compiled from: BasicDeserializerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends o implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f76365c = Object.class;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<?> f76366d = String.class;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Class<?> f76367e = CharSequence.class;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class<?> f76368f = Iterable.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Class<?> f76369g = Map.Entry.class;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Class<?> f76370h = Serializable.class;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final ro.w f76371i = new ro.w("@JsonUnwrapped");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final to.m f76372b;

    /* JADX INFO: compiled from: BasicDeserializerFactory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f76374b;

        static {
            int[] iArr = new int[i.a.values().length];
            f76374b = iArr;
            try {
                iArr[i.a.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76374b[i.a.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76374b[i.a.REQUIRE_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76374b[i.a.HEURISTIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[h.a.values().length];
            f76373a = iArr2;
            try {
                iArr2[h.a.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76373a[h.a.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76373a[h.a.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: uo.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicDeserializerFactory.java */
    protected static class C1152b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HashMap<String, Class<? extends Collection>> f76375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final HashMap<String, Class<? extends Map>> f76376b;

        static {
            HashMap<String, Class<? extends Collection>> map = new HashMap<>();
            map.put(Collection.class.getName(), ArrayList.class);
            map.put(List.class.getName(), ArrayList.class);
            map.put(Set.class.getName(), HashSet.class);
            map.put(SortedSet.class.getName(), TreeSet.class);
            map.put(Queue.class.getName(), LinkedList.class);
            map.put(AbstractList.class.getName(), ArrayList.class);
            map.put(AbstractSet.class.getName(), HashSet.class);
            map.put(Deque.class.getName(), LinkedList.class);
            map.put(NavigableSet.class.getName(), TreeSet.class);
            f76375a = map;
            HashMap<String, Class<? extends Map>> map2 = new HashMap<>();
            map2.put(Map.class.getName(), LinkedHashMap.class);
            map2.put(AbstractMap.class.getName(), LinkedHashMap.class);
            map2.put(ConcurrentMap.class.getName(), ConcurrentHashMap.class);
            map2.put(SortedMap.class.getName(), TreeMap.class);
            map2.put(NavigableMap.class.getName(), TreeMap.class);
            map2.put(ConcurrentNavigableMap.class.getName(), ConcurrentSkipListMap.class);
            f76376b = map2;
        }

        public static Class<?> a(ro.k kVar) {
            return f76375a.get(kVar.q().getName());
        }

        public static Class<?> b(ro.k kVar) {
            return f76376b.get(kVar.q().getName());
        }
    }

    /* JADX INFO: compiled from: BasicDeserializerFactory.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ro.g f76377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ro.c f76378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final l0<?> f76379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final vo.e f76380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map<yo.p, yo.u[]> f76381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<vo.d> f76382f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f76383g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<vo.d> f76384h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f76385i;

        public c(ro.g gVar, ro.c cVar, l0<?> l0Var, vo.e eVar, Map<yo.p, yo.u[]> map) {
            this.f76377a = gVar;
            this.f76378b = cVar;
            this.f76379c = l0Var;
            this.f76380d = eVar;
            this.f76381e = map;
        }

        public void a(vo.d dVar) {
            if (this.f76384h == null) {
                this.f76384h = new LinkedList();
            }
            this.f76384h.add(dVar);
        }

        public void b(vo.d dVar) {
            if (this.f76382f == null) {
                this.f76382f = new LinkedList();
            }
            this.f76382f.add(dVar);
        }

        public ro.b c() {
            return this.f76377a.P();
        }

        public boolean d() {
            return this.f76385i > 0;
        }

        public boolean e() {
            return this.f76383g > 0;
        }

        public boolean f() {
            return this.f76384h != null;
        }

        public boolean g() {
            return this.f76382f != null;
        }

        public List<vo.d> h() {
            return this.f76384h;
        }

        public List<vo.d> i() {
            return this.f76382f;
        }

        public void j() {
            this.f76385i++;
        }

        public void k() {
            this.f76383g++;
        }
    }

    protected b(to.m mVar) {
        this.f76372b = mVar;
    }

    private ro.w J(yo.o oVar, ro.b bVar) {
        if (bVar == null) {
            return null;
        }
        ro.w wVarZ = bVar.z(oVar);
        if (wVarZ != null && !wVarZ.h()) {
            return wVarZ;
        }
        String strS = bVar.s(oVar);
        if (strS == null || strS.isEmpty()) {
            return null;
        }
        return ro.w.a(strS);
    }

    private ro.k Q(ro.f fVar, ro.k kVar) throws JsonMappingException {
        Class<?> clsQ = kVar.q();
        if (!this.f76372b.d()) {
            return null;
        }
        Iterator<ro.a> it = this.f76372b.a().iterator();
        while (it.hasNext()) {
            ro.k kVarA = it.next().a(fVar, kVar);
            if (kVarA != null && !kVarA.z(clsQ)) {
                return kVarA;
            }
        }
        return null;
    }

    private boolean u(ro.c cVar, ro.b bVar, yo.p pVar, yo.u uVar) {
        if (uVar != null && uVar.G()) {
            return true;
        }
        if (cVar.j() != null) {
            return false;
        }
        if (bVar.t(pVar.t(0)) != null) {
            return true;
        }
        if (uVar != null) {
            String name = uVar.getName();
            if (name != null && !name.isEmpty() && uVar.h()) {
                return true;
            }
            if (!uVar.G() && cVar.D()) {
                return true;
            }
        }
        return false;
    }

    private void v(ro.g gVar, ro.c cVar, l0<?> l0Var, ro.b bVar, vo.e eVar, List<yo.p> list) throws JsonMappingException {
        int i11;
        Iterator<yo.p> it = list.iterator();
        yo.p pVar = null;
        yo.p pVar2 = null;
        u[] uVarArr = null;
        while (true) {
            if (!it.hasNext()) {
                pVar = pVar2;
                break;
            }
            yo.p next = it.next();
            if (l0Var.d(next)) {
                int iV = next.v();
                u[] uVarArr2 = new u[iV];
                int i12 = 0;
                while (true) {
                    if (i12 < iV) {
                        yo.o oVarT = next.t(i12);
                        ro.w wVarJ = J(oVarT, bVar);
                        if (wVarJ == null || wVarJ.h()) {
                            break;
                        }
                        uVarArr2[i12] = U(gVar, cVar, wVarJ, oVarT.q(), oVarT, null);
                        i12++;
                    } else {
                        if (pVar2 != null) {
                            break;
                        }
                        pVar2 = next;
                        uVarArr = uVarArr2;
                    }
                }
            }
        }
        if (pVar != null) {
            eVar.l(pVar, false, uVarArr);
            yo.s sVar = (yo.s) cVar;
            for (u uVar : uVarArr) {
                ro.w fullName = uVar.getFullName();
                if (!sVar.M(fullName)) {
                    sVar.G(z.J(gVar.k(), uVar.a(), fullName));
                }
            }
        }
    }

    private ro.p y(ro.g gVar, ro.k kVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        Class<?> clsQ = kVar.q();
        ro.c cVarI0 = fVarK.i0(kVar);
        ro.p pVarA0 = a0(gVar, cVarI0.s());
        if (pVarA0 != null) {
            return pVarA0;
        }
        ro.l<?> lVarE = E(clsQ, fVarK, cVarI0);
        if (lVarE != null) {
            return f0.f(fVarK, kVar, lVarE);
        }
        ro.l<Object> lVarZ = Z(gVar, cVarI0.s());
        if (lVarZ != null) {
            return f0.f(fVarK, kVar, lVarZ);
        }
        ip.k kVarW = W(clsQ, fVarK, cVarI0);
        ip.k kVarV = V(fVarK, clsQ, cVarI0.s());
        for (yo.l lVar : cVarI0.v()) {
            if (N(gVar, lVar)) {
                if (lVar.v() != 1 || !lVar.E().isAssignableFrom(clsQ)) {
                    throw new IllegalArgumentException("Unsuitable method (" + lVar + ") decorated with @JsonCreator (for Enum type " + clsQ.getName() + ")");
                }
                if (lVar.y(0) == String.class) {
                    if (fVarK.b()) {
                        ip.h.g(lVar.m(), gVar.u0(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return f0.h(kVarW, lVar, kVarV);
                }
            }
        }
        return f0.g(kVarW, kVarV);
    }

    protected ro.l<?> A(hp.a aVar, ro.f fVar, ro.c cVar, bp.e eVar, ro.l<?> lVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            hp.a aVar2 = aVar;
            ro.f fVar2 = fVar;
            ro.c cVar2 = cVar;
            bp.e eVar2 = eVar;
            ro.l<?> lVar2 = lVar;
            ro.l<?> lVarA = it.next().a(aVar2, fVar2, cVar2, eVar2, lVar2);
            if (lVarA != null) {
                return lVarA;
            }
            aVar = aVar2;
            fVar = fVar2;
            cVar = cVar2;
            eVar = eVar2;
            lVar = lVar2;
        }
        return null;
    }

    protected ro.l<Object> B(ro.k kVar, ro.f fVar, ro.c cVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            ro.l<?> lVarC = it.next().c(kVar, fVar, cVar);
            if (lVarC != null) {
                return lVarC;
            }
        }
        return null;
    }

    protected ro.l<?> C(hp.e eVar, ro.f fVar, ro.c cVar, bp.e eVar2, ro.l<?> lVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            hp.e eVar3 = eVar;
            ro.f fVar2 = fVar;
            ro.c cVar2 = cVar;
            bp.e eVar4 = eVar2;
            ro.l<?> lVar2 = lVar;
            ro.l<?> lVarH = it.next().h(eVar3, fVar2, cVar2, eVar4, lVar2);
            if (lVarH != null) {
                return lVarH;
            }
            eVar = eVar3;
            fVar = fVar2;
            cVar = cVar2;
            eVar2 = eVar4;
            lVar = lVar2;
        }
        return null;
    }

    protected ro.l<?> D(hp.d dVar, ro.f fVar, ro.c cVar, bp.e eVar, ro.l<?> lVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            hp.d dVar2 = dVar;
            ro.f fVar2 = fVar;
            ro.c cVar2 = cVar;
            bp.e eVar2 = eVar;
            ro.l<?> lVar2 = lVar;
            ro.l<?> lVarB = it.next().b(dVar2, fVar2, cVar2, eVar2, lVar2);
            if (lVarB != null) {
                return lVarB;
            }
            dVar = dVar2;
            fVar = fVar2;
            cVar = cVar2;
            eVar = eVar2;
            lVar = lVar2;
        }
        return null;
    }

    protected ro.l<?> E(Class<?> cls, ro.f fVar, ro.c cVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            ro.l<?> lVarG = it.next().g(cls, fVar, cVar);
            if (lVarG != null) {
                return lVarG;
            }
        }
        return null;
    }

    protected ro.l<?> F(hp.i iVar, ro.f fVar, ro.c cVar, ro.p pVar, bp.e eVar, ro.l<?> lVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            hp.i iVar2 = iVar;
            ro.f fVar2 = fVar;
            ro.c cVar2 = cVar;
            ro.p pVar2 = pVar;
            bp.e eVar2 = eVar;
            ro.l<?> lVar2 = lVar;
            ro.l<?> lVarD = it.next().d(iVar2, fVar2, cVar2, pVar2, eVar2, lVar2);
            if (lVarD != null) {
                return lVarD;
            }
            iVar = iVar2;
            fVar = fVar2;
            cVar = cVar2;
            pVar = pVar2;
            eVar = eVar2;
            lVar = lVar2;
        }
        return null;
    }

    protected ro.l<?> G(hp.h hVar, ro.f fVar, ro.c cVar, ro.p pVar, bp.e eVar, ro.l<?> lVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            hp.h hVar2 = hVar;
            ro.f fVar2 = fVar;
            ro.c cVar2 = cVar;
            ro.p pVar2 = pVar;
            bp.e eVar2 = eVar;
            ro.l<?> lVar2 = lVar;
            ro.l<?> lVarI = it.next().i(hVar2, fVar2, cVar2, pVar2, eVar2, lVar2);
            if (lVarI != null) {
                return lVarI;
            }
            hVar = hVar2;
            fVar = fVar2;
            cVar = cVar2;
            pVar = pVar2;
            eVar = eVar2;
            lVar = lVar2;
        }
        return null;
    }

    protected ro.l<?> H(hp.k kVar, ro.f fVar, ro.c cVar, bp.e eVar, ro.l<?> lVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            hp.k kVar2 = kVar;
            ro.f fVar2 = fVar;
            ro.c cVar2 = cVar;
            bp.e eVar2 = eVar;
            ro.l<?> lVar2 = lVar;
            ro.l<?> lVarF = it.next().f(kVar2, fVar2, cVar2, eVar2, lVar2);
            if (lVarF != null) {
                return lVarF;
            }
            kVar = kVar2;
            fVar = fVar2;
            cVar = cVar2;
            eVar = eVar2;
            lVar = lVar2;
        }
        return null;
    }

    protected ro.l<?> I(Class<? extends ro.m> cls, ro.f fVar, ro.c cVar) throws JsonMappingException {
        Iterator<p> it = this.f76372b.c().iterator();
        while (it.hasNext()) {
            ro.l<?> lVarE = it.next().e(cls, fVar, cVar);
            if (lVarE != null) {
                return lVarE;
            }
        }
        return null;
    }

    protected ro.k K(ro.f fVar, Class<?> cls) throws JsonMappingException {
        ro.k kVarM = m(fVar, fVar.e(cls));
        if (kVarM == null || kVarM.z(cls)) {
            return null;
        }
        return kVarM;
    }

    protected ro.v L(ro.g gVar, ro.d dVar, ro.v vVar) {
        j0 j0VarF;
        b0.a aVarB0;
        ro.b bVarP = gVar.P();
        ro.f fVarK = gVar.k();
        yo.k kVarA = dVar.a();
        j0 j0VarG = null;
        if (kVarA != null) {
            if (bVarP == null || (aVarB0 = bVarP.b0(kVarA)) == null) {
                j0VarF = null;
            } else {
                j0VarG = aVarB0.g();
                j0VarF = aVarB0.f();
            }
            b0.a aVarH = fVarK.j(dVar.getType().q()).h();
            if (aVarH != null) {
                if (j0VarG == null) {
                    j0VarG = aVarH.g();
                }
                if (j0VarF == null) {
                    j0VarF = aVarH.f();
                }
            }
        } else {
            j0VarF = null;
        }
        b0.a aVarR = fVarK.r();
        if (j0VarG == null) {
            j0VarG = aVarR.g();
        }
        if (j0VarF == null) {
            j0VarF = aVarR.f();
        }
        return (j0VarG == null && j0VarF == null) ? vVar : vVar.j(j0VarG, j0VarF);
    }

    protected boolean M(vo.e eVar, yo.p pVar, boolean z11, boolean z12) {
        Class<?> clsY = pVar.y(0);
        if (clsY == String.class || clsY == f76367e) {
            if (z11 || z12) {
                eVar.m(pVar, z11);
            }
            return true;
        }
        if (clsY == Integer.TYPE || clsY == Integer.class) {
            if (z11 || z12) {
                eVar.j(pVar, z11);
            }
            return true;
        }
        if (clsY == Long.TYPE || clsY == Long.class) {
            if (z11 || z12) {
                eVar.k(pVar, z11);
            }
            return true;
        }
        if (clsY == Double.TYPE || clsY == Double.class) {
            if (z11 || z12) {
                eVar.i(pVar, z11);
            }
            return true;
        }
        if (clsY == Boolean.TYPE || clsY == Boolean.class) {
            if (z11 || z12) {
                eVar.g(pVar, z11);
            }
            return true;
        }
        if (clsY == BigInteger.class && (z11 || z12)) {
            eVar.f(pVar, z11);
        }
        if (clsY == BigDecimal.class && (z11 || z12)) {
            eVar.e(pVar, z11);
        }
        if (!z11) {
            return false;
        }
        eVar.h(pVar, z11, null, 0);
        return true;
    }

    protected boolean N(ro.g gVar, yo.b bVar) {
        h.a aVarH;
        ro.b bVarP = gVar.P();
        return (bVarP == null || (aVarH = bVarP.h(gVar.k(), bVar)) == null || aVarH == h.a.DISABLED) ? false : true;
    }

    protected hp.e O(ro.k kVar, ro.f fVar) {
        Class<?> clsA = C1152b.a(kVar);
        if (clsA != null) {
            return (hp.e) fVar.A().H(kVar, clsA, true);
        }
        return null;
    }

    protected hp.i P(ro.k kVar, ro.f fVar) {
        Class<?> clsB = C1152b.b(kVar);
        if (clsB != null) {
            return (hp.i) fVar.A().H(kVar, clsB, true);
        }
        return null;
    }

    protected void R(ro.g gVar, ro.c cVar, yo.o oVar) throws JsonMappingException {
        gVar.E0(cVar, "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported", Integer.valueOf(oVar.q()));
    }

    protected void S(ro.g gVar, ro.c cVar, vo.d dVar, int i11, ro.w wVar, b.a aVar) throws JsonMappingException {
        if (wVar == null && aVar == null) {
            gVar.E0(cVar, "Argument #%d of constructor %s has no property name (and is not Injectable): can not use as property-based Creator", Integer.valueOf(i11), dVar);
        }
    }

    public w T(ro.f fVar, yo.b bVar, Object obj) throws JsonMappingException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof w) {
            return (w) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
        }
        Class cls = (Class) obj;
        if (ip.h.J(cls)) {
            return null;
        }
        if (w.class.isAssignableFrom(cls)) {
            fVar.u();
            return (w) ip.h.l(cls, fVar.b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<ValueInstantiator>");
    }

    protected u U(ro.g gVar, ro.c cVar, ro.w wVar, int i11, yo.o oVar, b.a aVar) throws JsonMappingException {
        ro.w wVarI0;
        ro.v vVar;
        ro.f fVarK = gVar.k();
        ro.b bVarP = gVar.P();
        if (bVarP == null) {
            vVar = ro.v.f66173j;
            wVarI0 = null;
        } else {
            ro.v vVarA = ro.v.a(bVarP.r0(oVar), bVarP.L(oVar), bVarP.Q(oVar), bVarP.K(oVar));
            wVarI0 = bVarP.i0(oVar);
            vVar = vVarA;
        }
        ro.k kVarF0 = f0(gVar, oVar, oVar.f());
        d.b bVar = new d.b(wVar, kVarF0, wVarI0, oVar, vVar);
        bp.e eVarL = (bp.e) kVarF0.t();
        if (eVarL == null) {
            eVarL = l(fVarK, kVarF0);
        }
        k kVarQ = k.Q(wVar, kVarF0, bVar.d(), eVarL, cVar.r(), oVar, i11, aVar, L(gVar, bVar, vVar));
        ro.l<?> lVarZ = Z(gVar, oVar);
        if (lVarZ == null) {
            lVarZ = (ro.l) kVarF0.u();
        }
        return lVarZ != null ? kVarQ.N(gVar.e0(lVarZ, kVarQ, kVarF0)) : kVarQ;
    }

    protected ip.k V(ro.f fVar, Class<?> cls, yo.d dVar) {
        ro.i iVarA = yo.z.a(fVar.g().o(fVar, dVar), fVar.b());
        if (iVarA == null) {
            return null;
        }
        return ip.k.m(fVar, cls, iVarA);
    }

    protected ip.k W(Class<?> cls, ro.f fVar, ro.c cVar) {
        yo.k kVarJ = cVar.j();
        if (kVarJ == null) {
            return ip.k.k(fVar, cls);
        }
        if (fVar.b()) {
            ip.h.g(kVarJ.m(), fVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return ip.k.o(fVar, cls, kVarJ);
    }

    protected ro.l<Object> X(ro.g gVar, yo.b bVar) throws JsonMappingException {
        Object objF;
        ro.b bVarP = gVar.P();
        if (bVarP == null || (objF = bVarP.f(bVar)) == null) {
            return null;
        }
        return gVar.D(bVar, objF);
    }

    public ro.l<?> Y(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        ro.k kVarK;
        ro.k kVarK2;
        Class<?> clsQ = kVar.q();
        if (clsQ == f76365c || clsQ == f76370h) {
            ro.f fVarK = gVar.k();
            if (this.f76372b.d()) {
                kVarK = K(fVarK, List.class);
                kVarK2 = K(fVarK, Map.class);
            } else {
                kVarK = null;
                kVarK2 = null;
            }
            return new o0(kVarK, kVarK2);
        }
        if (clsQ == f76366d || clsQ == f76367e) {
            return k0.f84440e;
        }
        Class<?> cls = f76368f;
        if (clsQ == cls) {
            hp.p pVarL = gVar.l();
            ro.k[] kVarArrL = pVarL.L(kVar, cls);
            return d(gVar, pVarL.A(Collection.class, (kVarArrL == null || kVarArrL.length != 1) ? hp.p.P() : kVarArrL[0]), cVar);
        }
        if (clsQ == f76369g) {
            ro.k kVarH = kVar.h(0);
            ro.k kVarH2 = kVar.h(1);
            bp.e eVarL = (bp.e) kVarH2.t();
            if (eVarL == null) {
                eVarL = l(gVar.k(), kVarH2);
            }
            return new wo.u(kVar, (ro.p) kVarH.u(), (ro.l<Object>) kVarH2.u(), eVarL);
        }
        String name = clsQ.getName();
        if (clsQ.isPrimitive() || name.startsWith("java.")) {
            ro.l<?> lVarA = wo.w.a(clsQ, name);
            if (lVarA == null) {
                lVarA = wo.k.a(clsQ, name);
            }
            if (lVarA != null) {
                return lVarA;
            }
        }
        if (clsQ == ip.b0.class) {
            return new m0();
        }
        ro.l<?> lVarB0 = b0(gVar, kVar, cVar);
        return lVarB0 != null ? lVarB0 : wo.q.a(gVar, clsQ, name);
    }

    protected ro.l<Object> Z(ro.g gVar, yo.b bVar) throws JsonMappingException {
        Object objM;
        ro.b bVarP = gVar.P();
        if (bVarP == null || (objM = bVarP.m(bVar)) == null) {
            return null;
        }
        return gVar.D(bVar, objM);
    }

    @Override // uo.o
    public ro.l<?> a(ro.g gVar, hp.a aVar, ro.c cVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        ro.k kVarK = aVar.k();
        ro.l<?> lVar = (ro.l) kVarK.u();
        bp.e eVarL = (bp.e) kVarK.t();
        if (eVarL == null) {
            eVarL = l(fVarK, kVarK);
        }
        bp.e eVar = eVarL;
        ro.l<?> lVarA = A(aVar, fVarK, cVar, eVar, lVar);
        if (lVarA == null) {
            if (lVar == null) {
                Class<?> clsQ = kVarK.q();
                if (kVarK.L()) {
                    return y.V0(clsQ);
                }
                if (clsQ == String.class) {
                    return i0.f84422j;
                }
            }
            lVarA = new wo.x(aVar, lVar, eVar);
        }
        if (this.f76372b.e()) {
            Iterator<g> it = this.f76372b.b().iterator();
            while (it.hasNext()) {
                lVarA = it.next().a(fVarK, aVar, cVar, lVarA);
            }
        }
        return lVarA;
    }

    protected ro.p a0(ro.g gVar, yo.b bVar) throws JsonMappingException {
        Object objV;
        ro.b bVarP = gVar.P();
        if (bVarP == null || (objV = bVarP.v(bVar)) == null) {
            return null;
        }
        return gVar.w0(bVar, objV);
    }

    protected ro.l<?> b0(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        return xo.k.f87710f.b(kVar, gVar.k(), cVar);
    }

    public bp.e c0(ro.f fVar, ro.k kVar, yo.k kVar2) throws JsonMappingException {
        bp.g<?> gVarJ = fVar.g().J(fVar, kVar2, kVar);
        ro.k kVarK = kVar.k();
        return gVarJ == null ? l(fVar, kVarK) : gVarJ.e(fVar, kVarK, fVar.W().d(fVar, kVar2, kVarK));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    @Override // uo.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.l<?> d(ro.g r10, hp.e r11, ro.c r12) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.b.d(ro.g, hp.e, ro.c):ro.l");
    }

    public bp.e d0(ro.f fVar, ro.k kVar, yo.k kVar2) throws JsonMappingException {
        bp.g<?> gVarR = fVar.g().R(fVar, kVar2, kVar);
        if (gVarR == null) {
            return l(fVar, kVar);
        }
        try {
            return gVarR.e(fVar, kVar, fVar.W().d(fVar, kVar2, kVar));
        } catch (IllegalArgumentException | IllegalStateException e11) {
            throw InvalidDefinitionException.y(null, ip.h.o(e11), kVar).q(e11);
        }
    }

    @Override // uo.o
    public ro.l<?> e(ro.g gVar, hp.d dVar, ro.c cVar) throws JsonMappingException {
        ro.k kVarK = dVar.k();
        ro.l<?> lVar = (ro.l) kVarK.u();
        ro.f fVarK = gVar.k();
        bp.e eVarL = (bp.e) kVarK.t();
        if (eVarL == null) {
            eVarL = l(fVarK, kVarK);
        }
        ro.l<?> lVarD = D(dVar, fVarK, cVar, eVarL, lVar);
        if (lVarD != null && this.f76372b.e()) {
            Iterator<g> it = this.f76372b.b().iterator();
            while (it.hasNext()) {
                lVarD = it.next().c(fVarK, dVar, cVar, lVarD);
            }
        }
        return lVarD;
    }

    public w e0(ro.g gVar, ro.c cVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        yo.d dVarS = cVar.s();
        Object objG0 = gVar.P().g0(dVarS);
        w wVarT = objG0 != null ? T(fVarK, dVarS, objG0) : null;
        if (wVarT == null && (wVarT = vo.k.a(fVarK, cVar.q())) == null) {
            wVarT = x(gVar, cVar);
        }
        if (this.f76372b.g()) {
            for (x xVar : this.f76372b.i()) {
                wVarT = xVar.a(fVarK, cVar, wVarT);
                if (wVarT == null) {
                    gVar.E0(cVar, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", xVar.getClass().getName());
                }
            }
        }
        return wVarT != null ? wVarT.m(gVar, cVar) : wVarT;
    }

    @Override // uo.o
    public ro.l<?> f(ro.g gVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        Class<?> clsQ = kVar.q();
        ro.l<?> lVarE = E(clsQ, fVarK, cVar);
        if (lVarE == null) {
            if (clsQ == Enum.class) {
                return uo.a.v(cVar);
            }
            w wVarX = x(gVar, cVar);
            u[] uVarArrG = wVarX == null ? null : wVarX.G(gVar.k());
            Iterator<yo.l> it = cVar.v().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                yo.l next = it.next();
                if (N(gVar, next)) {
                    if (next.v() == 0) {
                        lVarE = wo.l.b1(fVarK, clsQ, next);
                    } else {
                        if (!next.E().isAssignableFrom(clsQ)) {
                            gVar.q(kVar, String.format("Invalid `@JsonCreator` annotated Enum factory method [%s]: needs to return compatible type", next.toString()));
                        }
                        lVarE = wo.l.a1(fVarK, clsQ, next, wVarX, uVarArrG);
                    }
                }
            }
            if (lVarE == null) {
                lVarE = new wo.l(W(clsQ, fVarK, cVar), fVarK.E(ro.q.ACCEPT_CASE_INSENSITIVE_ENUMS), V(fVarK, clsQ, cVar.s()));
            }
        }
        if (this.f76372b.e()) {
            Iterator<g> it2 = this.f76372b.b().iterator();
            while (it2.hasNext()) {
                lVarE = it2.next().e(fVarK, kVar, cVar, lVarE);
            }
        }
        return lVarE;
    }

    protected ro.k f0(ro.g gVar, yo.k kVar, ro.k kVar2) throws JsonMappingException {
        ro.p pVarW0;
        ro.b bVarP = gVar.P();
        if (bVarP == null) {
            return kVar2;
        }
        if (kVar2.K() && kVar2.p() != null && (pVarW0 = gVar.w0(kVar, bVarP.v(kVar))) != null) {
            kVar2 = ((hp.h) kVar2).f0(pVarW0);
            kVar2.p();
        }
        if (kVar2.v()) {
            ro.l<Object> lVarD = gVar.D(kVar, bVarP.f(kVar));
            if (lVarD != null) {
                kVar2 = kVar2.U(lVarD);
            }
            bp.e eVarC0 = c0(gVar.k(), kVar2, kVar);
            if (eVarC0 != null) {
                kVar2 = kVar2.T(eVarC0);
            }
        }
        bp.e eVarD0 = d0(gVar.k(), kVar2, kVar);
        if (eVarD0 != null) {
            kVar2 = kVar2.X(eVarD0);
        }
        return bVarP.w0(gVar.k(), kVar, kVar2);
    }

    @Override // uo.o
    public ro.p g(ro.g gVar, ro.k kVar) throws JsonMappingException {
        ro.c cVarB;
        ro.f fVarK = gVar.k();
        ro.p pVarF = null;
        if (this.f76372b.f()) {
            cVarB = fVarK.C(kVar);
            Iterator<q> it = this.f76372b.h().iterator();
            while (it.hasNext() && (pVarF = it.next().a(kVar, fVarK, cVarB)) == null) {
            }
        } else {
            cVarB = null;
        }
        if (pVarF == null) {
            if (cVarB == null) {
                cVarB = fVarK.B(kVar.q());
            }
            pVarF = a0(gVar, cVarB.s());
            if (pVarF == null) {
                pVarF = kVar.G() ? y(gVar, kVar) : f0.i(fVarK, kVar);
            }
        }
        if (pVarF != null && this.f76372b.e()) {
            Iterator<g> it2 = this.f76372b.b().iterator();
            while (it2.hasNext()) {
                pVarF = it2.next().f(fVarK, kVar, pVarF);
            }
        }
        return pVarF;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    @Override // uo.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.l<?> h(ro.g r18, hp.i r19, ro.c r20) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.b.h(ro.g, hp.i, ro.c):ro.l");
    }

    @Override // uo.o
    public ro.l<?> i(ro.g gVar, hp.h hVar, ro.c cVar) throws JsonMappingException {
        ro.k kVarP = hVar.p();
        ro.k kVarK = hVar.k();
        ro.f fVarK = gVar.k();
        ro.l<?> lVar = (ro.l) kVarK.u();
        ro.p pVar = (ro.p) kVarP.u();
        bp.e eVarL = (bp.e) kVarK.t();
        if (eVarL == null) {
            eVarL = l(fVarK, kVarK);
        }
        ro.l<?> lVarG = G(hVar, fVarK, cVar, pVar, eVarL, lVar);
        if (lVarG != null && this.f76372b.e()) {
            Iterator<g> it = this.f76372b.b().iterator();
            while (it.hasNext()) {
                lVarG = it.next().h(fVarK, hVar, cVar, lVarG);
            }
        }
        return lVarG;
    }

    @Override // uo.o
    public ro.l<?> j(ro.g gVar, hp.k kVar, ro.c cVar) throws JsonMappingException {
        ro.k kVarK = kVar.k();
        ro.l<?> lVar = (ro.l) kVarK.u();
        ro.f fVarK = gVar.k();
        bp.e eVarL = (bp.e) kVarK.t();
        if (eVarL == null) {
            eVarL = l(fVarK, kVarK);
        }
        bp.e eVar = eVarL;
        ro.l<?> lVarH = H(kVar, fVarK, cVar, eVar, lVar);
        if (lVarH == null && kVar.O(AtomicReference.class)) {
            return new wo.e(kVar, kVar.q() == AtomicReference.class ? null : e0(gVar, cVar), eVar, lVar);
        }
        if (lVarH != null && this.f76372b.e()) {
            Iterator<g> it = this.f76372b.b().iterator();
            while (it.hasNext()) {
                lVarH = it.next().i(fVarK, kVar, cVar, lVarH);
            }
        }
        return lVarH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uo.o
    public ro.l<?> k(ro.f fVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        Class<?> clsQ = kVar.q();
        ro.l<?> lVarI = I(clsQ, fVar, cVar);
        return lVarI != null ? lVarI : wo.s.h1(clsQ);
    }

    @Override // uo.o
    public bp.e l(ro.f fVar, ro.k kVar) throws JsonMappingException {
        ro.k kVarM;
        yo.d dVarS = fVar.B(kVar.q()).s();
        bp.g<?> gVarE0 = fVar.g().e0(fVar, dVarS, kVar);
        if (gVarE0 == null && (gVarE0 = fVar.s(kVar)) == null) {
            return null;
        }
        Collection<bp.b> collectionC = fVar.W().c(fVar, dVarS);
        if (gVarE0.i() == null && kVar.A() && (kVarM = m(fVar, kVar)) != null && !kVarM.z(kVar.q())) {
            gVarE0 = gVarE0.g(kVarM.q());
        }
        try {
            return gVarE0.e(fVar, kVar, collectionC);
        } catch (IllegalArgumentException | IllegalStateException e11) {
            throw InvalidDefinitionException.y(null, ip.h.o(e11), kVar).q(e11);
        }
    }

    @Override // uo.o
    public ro.k m(ro.f fVar, ro.k kVar) throws JsonMappingException {
        ro.k kVarQ;
        while (true) {
            kVarQ = Q(fVar, kVar);
            if (kVarQ == null) {
                return kVar;
            }
            Class<?> clsQ = kVar.q();
            Class<?> clsQ2 = kVarQ.q();
            if (clsQ == clsQ2 || !clsQ.isAssignableFrom(clsQ2)) {
                break;
            }
            kVar = kVarQ;
        }
        throw new IllegalArgumentException("Invalid abstract type resolution from " + kVar + " to " + kVarQ + ": latter is not a subtype of former");
    }

    protected void n(ro.g gVar, ro.c cVar, vo.e eVar, vo.d dVar, to.i iVar) throws JsonMappingException {
        ro.w wVar;
        boolean z11;
        int iE;
        if (1 != dVar.g()) {
            if (iVar.d() || (iE = dVar.e()) < 0 || !(iVar.c() || dVar.h(iE) == null)) {
                r(gVar, cVar, eVar, dVar);
                return;
            } else {
                p(gVar, cVar, eVar, dVar);
                return;
            }
        }
        yo.o oVarI = dVar.i(0);
        b.a aVarF = dVar.f(0);
        int i11 = a.f76374b[iVar.e().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                ro.w wVarH = dVar.h(0);
                if (wVarH == null) {
                    S(gVar, cVar, dVar, 0, wVarH, aVarF);
                }
                wVar = wVarH;
            } else {
                if (i11 == 3) {
                    gVar.E0(cVar, "Single-argument constructor (%s) is annotated but no 'mode' defined; `CreatorDetector`configured with `SingleArgConstructor.REQUIRE_MODE`", dVar.b());
                    return;
                }
                yo.u uVarJ = dVar.j(0);
                ro.w wVarC = dVar.c(0);
                z11 = wVarC != null;
                if (!z11 && cVar.j() == null) {
                    if (aVarF != null) {
                        wVar = wVarC;
                    } else if (uVarJ != null) {
                        wVarC = dVar.h(0);
                        z11 = wVarC != null && uVarJ.h();
                    }
                }
                wVar = wVarC;
            }
            z11 = true;
        } else {
            wVar = null;
            z11 = false;
        }
        if (z11) {
            eVar.l(dVar.b(), true, new u[]{U(gVar, cVar, wVar, 0, oVarI, aVarF)});
            return;
        }
        M(eVar, dVar.b(), true, true);
        yo.u uVarJ2 = dVar.j(0);
        if (uVarJ2 != null) {
            ((h0) uVarJ2).C0();
        }
    }

    protected void o(ro.g gVar, c cVar, boolean z11) throws JsonMappingException {
        ro.g gVar2;
        ro.c cVar2 = cVar.f76378b;
        vo.e eVar = cVar.f76380d;
        ro.b bVarC = cVar.c();
        l0<?> l0Var = cVar.f76379c;
        Map<yo.p, yo.u[]> map = cVar.f76381e;
        yo.f fVarD = cVar2.d();
        if (fVarD != null && (!eVar.o() || N(gVar, fVarD))) {
            eVar.r(fVarD);
        }
        for (yo.f fVar : cVar2.t()) {
            h.a aVarH = bVarC.h(gVar.k(), fVar);
            if (h.a.DISABLED != aVarH) {
                if (aVarH != null) {
                    int i11 = a.f76373a[aVarH.ordinal()];
                    if (i11 == 1) {
                        gVar2 = gVar;
                        p(gVar2, cVar2, eVar, vo.d.a(bVarC, fVar, null));
                    } else if (i11 != 2) {
                        gVar2 = gVar;
                        n(gVar2, cVar2, eVar, vo.d.a(bVarC, fVar, map.get(fVar)), gVar.k().d0());
                    } else {
                        gVar2 = gVar;
                        r(gVar2, cVar2, eVar, vo.d.a(bVarC, fVar, map.get(fVar)));
                    }
                    cVar.j();
                    gVar = gVar2;
                } else if (z11 && l0Var.d(fVar)) {
                    cVar.a(vo.d.a(bVarC, fVar, map.get(fVar)));
                }
            }
        }
    }

    protected void p(ro.g gVar, ro.c cVar, vo.e eVar, vo.d dVar) throws JsonMappingException {
        ro.g gVar2;
        ro.c cVar2;
        int iG = dVar.g();
        u[] uVarArr = new u[iG];
        int i11 = -1;
        int i12 = 0;
        while (i12 < iG) {
            yo.o oVarI = dVar.i(i12);
            b.a aVarF = dVar.f(i12);
            if (aVarF != null) {
                gVar2 = gVar;
                cVar2 = cVar;
                uVarArr[i12] = U(gVar2, cVar2, null, i12, oVarI, aVarF);
            } else {
                gVar2 = gVar;
                cVar2 = cVar;
                if (i11 < 0) {
                    i11 = i12;
                } else {
                    gVar2.E0(cVar2, "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed", Integer.valueOf(i11), Integer.valueOf(i12), dVar);
                }
            }
            i12++;
            gVar = gVar2;
            cVar = cVar2;
        }
        ro.g gVar3 = gVar;
        ro.c cVar3 = cVar;
        if (i11 < 0) {
            gVar3.E0(cVar3, "No argument left as delegating for Creator %s: exactly one required", dVar);
        }
        if (iG != 1) {
            eVar.h(dVar.b(), true, uVarArr, i11);
            return;
        }
        M(eVar, dVar.b(), true, true);
        yo.u uVarJ = dVar.j(0);
        if (uVarJ != null) {
            ((h0) uVarJ).C0();
        }
    }

    protected void q(ro.g gVar, c cVar, boolean z11) throws JsonMappingException {
        ro.g gVar2;
        ro.c cVar2 = cVar.f76378b;
        vo.e eVar = cVar.f76380d;
        ro.b bVarC = cVar.c();
        l0<?> l0Var = cVar.f76379c;
        Map<yo.p, yo.u[]> map = cVar.f76381e;
        for (yo.l lVar : cVar2.v()) {
            h.a aVarH = bVarC.h(gVar.k(), lVar);
            int iV = lVar.v();
            if (aVarH == null) {
                if (z11 && iV == 1 && l0Var.d(lVar)) {
                    cVar.b(vo.d.a(bVarC, lVar, null));
                }
            } else if (aVarH != h.a.DISABLED) {
                if (iV == 0) {
                    eVar.r(lVar);
                } else {
                    int i11 = a.f76373a[aVarH.ordinal()];
                    if (i11 == 1) {
                        gVar2 = gVar;
                        p(gVar2, cVar2, eVar, vo.d.a(bVarC, lVar, null));
                    } else if (i11 != 2) {
                        gVar2 = gVar;
                        n(gVar2, cVar2, eVar, vo.d.a(bVarC, lVar, map.get(lVar)), to.i.f74006d);
                    } else {
                        gVar2 = gVar;
                        r(gVar2, cVar2, eVar, vo.d.a(bVarC, lVar, map.get(lVar)));
                    }
                    cVar.k();
                    gVar = gVar2;
                }
            }
        }
    }

    protected void r(ro.g gVar, ro.c cVar, vo.e eVar, vo.d dVar) throws JsonMappingException {
        ro.g gVar2;
        vo.d dVar2;
        ro.c cVar2;
        ro.w wVar;
        yo.o oVar;
        b bVar;
        int iG = dVar.g();
        u[] uVarArr = new u[iG];
        int i11 = 0;
        while (i11 < iG) {
            b.a aVarF = dVar.f(i11);
            yo.o oVarI = dVar.i(i11);
            ro.w wVarH = dVar.h(i11);
            if (wVarH == null) {
                if (gVar.P().f0(oVarI) != null) {
                    R(gVar, cVar, oVarI);
                }
                ro.w wVarD = dVar.d(i11);
                bVar = this;
                gVar2 = gVar;
                cVar2 = cVar;
                vo.d dVar3 = dVar;
                bVar.S(gVar2, cVar2, dVar3, i11, wVarD, aVarF);
                dVar2 = dVar3;
                wVar = wVarD;
                oVar = oVarI;
            } else {
                gVar2 = gVar;
                dVar2 = dVar;
                cVar2 = cVar;
                wVar = wVarH;
                oVar = oVarI;
                bVar = this;
            }
            uVarArr[i11] = bVar.U(gVar2, cVar2, wVar, i11, oVar, aVarF);
            i11++;
            dVar = dVar2;
            gVar = gVar2;
            cVar = cVar2;
        }
        eVar.l(dVar.b(), true, uVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void s(ro.g r22, uo.b.c r23, java.util.List<vo.d> r24) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uo.b.s(ro.g, uo.b$c, java.util.List):void");
    }

    protected void t(ro.g gVar, c cVar, List<vo.d> list) throws JsonMappingException {
        u[] uVarArr;
        b bVar = this;
        ro.c cVar2 = cVar.f76378b;
        vo.e eVar = cVar.f76380d;
        ro.b bVarC = cVar.c();
        l0<?> l0Var = cVar.f76379c;
        Map<yo.p, yo.u[]> map = cVar.f76381e;
        for (vo.d dVar : list) {
            int iG = dVar.g();
            yo.p pVarB = dVar.b();
            yo.u[] uVarArr2 = map.get(pVarB);
            if (iG == 1) {
                yo.u uVarJ = dVar.j(0);
                if (bVar.u(cVar2, bVarC, pVarB, uVarJ)) {
                    u[] uVarArr3 = new u[iG];
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    yo.o oVar = null;
                    while (i11 < iG) {
                        yo.o oVarT = pVarB.t(i11);
                        yo.u uVar = uVarArr2 == null ? null : uVarArr2[i11];
                        b.a aVarT = bVarC.t(oVarT);
                        ro.w fullName = uVar == null ? null : uVar.getFullName();
                        if (uVar == null || !uVar.G()) {
                            uVarArr = uVarArr3;
                            ro.w wVar = fullName;
                            if (aVarT != null) {
                                i13++;
                                bVar = this;
                                uVarArr[i11] = bVar.U(gVar, cVar2, wVar, i11, oVarT, aVarT);
                            } else {
                                bVar = this;
                                if (bVarC.f0(oVarT) != null) {
                                    bVar.R(gVar, cVar2, oVarT);
                                } else if (oVar == null) {
                                    oVar = oVarT;
                                }
                            }
                        } else {
                            i12++;
                            uVarArr = uVarArr3;
                            uVarArr[i11] = bVar.U(gVar, cVar2, fullName, i11, oVarT, aVarT);
                            bVar = this;
                        }
                        i11++;
                        uVarArr3 = uVarArr;
                    }
                    u[] uVarArr4 = uVarArr3;
                    if (i12 > 0 || i13 > 0) {
                        if (i12 + i13 == iG) {
                            eVar.l(pVarB, false, uVarArr4);
                        } else if (i12 == 0 && i13 + 1 == iG) {
                            eVar.h(pVarB, false, uVarArr4, 0);
                        } else {
                            gVar.E0(cVar2, "Argument #%d of factory method %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator", Integer.valueOf(oVar == null ? -1 : oVar.q()), pVarB);
                        }
                    }
                } else {
                    bVar.M(eVar, pVarB, false, l0Var.d(pVarB));
                    if (uVarJ != null) {
                        ((h0) uVarJ).C0();
                    }
                }
            }
        }
    }

    protected w x(ro.g gVar, ro.c cVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        l0<?> l0VarT = fVarK.t(cVar.q(), cVar.s());
        to.i iVarD0 = fVarK.d0();
        c cVar2 = new c(gVar, cVar, l0VarT, new vo.e(cVar, fVarK), z(gVar, cVar));
        q(gVar, cVar2, !iVarD0.a());
        if (cVar.z().D() && !cVar.C()) {
            o(gVar, cVar2, iVarD0.b(cVar.q()));
            if (cVar2.f() && !cVar2.d()) {
                s(gVar, cVar2, cVar2.h());
            }
        }
        if (cVar2.g() && !cVar2.e() && !cVar2.d()) {
            t(gVar, cVar2, cVar2.i());
        }
        return cVar2.f76380d.n(gVar);
    }

    protected Map<yo.p, yo.u[]> z(ro.g gVar, ro.c cVar) throws JsonMappingException {
        Map<yo.p, yo.u[]> linkedHashMap = Collections.EMPTY_MAP;
        for (yo.u uVar : cVar.n()) {
            Iterator<yo.o> itQ = uVar.q();
            while (itQ.hasNext()) {
                yo.o next = itQ.next();
                yo.p pVarR = next.r();
                yo.u[] uVarArr = linkedHashMap.get(pVarR);
                int iQ = next.q();
                if (uVarArr == null) {
                    if (linkedHashMap.isEmpty()) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    uVarArr = new yo.u[pVarR.v()];
                    linkedHashMap.put(pVarR, uVarArr);
                } else if (uVarArr[iQ] != null) {
                    gVar.E0(cVar, "Conflict: parameter #%d of %s bound to more than one property; %s vs %s", Integer.valueOf(iQ), pVarR, uVarArr[iQ], uVar);
                }
                uVarArr[iQ] = uVar;
            }
        }
        return linkedHashMap;
    }
}
