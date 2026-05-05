package yo;

import io.b;
import io.h;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: POJOPropertiesCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final to.q<?> f90953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a f90954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f90955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f90956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final d f90957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final l0<?> f90958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final ro.b f90959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f90960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f90961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f90962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected LinkedHashMap<String, h0> f90963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected LinkedList<h0> f90964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected Map<ro.w, ro.w> f90965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected LinkedList<k> f90966n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected LinkedList<k> f90967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected LinkedList<l> f90968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected LinkedList<k> f90969q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected LinkedList<k> f90970r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected LinkedList<k> f90971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected HashSet<String> f90972t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected LinkedHashMap<Object, k> f90973u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    protected final boolean f90974v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Deprecated
    protected String f90975w = "set";

    protected f0(to.q<?> qVar, boolean z11, ro.k kVar, d dVar, a aVar) {
        this.f90953a = qVar;
        this.f90955c = z11;
        this.f90956d = kVar;
        this.f90957e = dVar;
        this.f90961i = kVar.M();
        if (qVar.D()) {
            this.f90960h = true;
            this.f90959g = qVar.g();
        } else {
            this.f90960h = false;
            this.f90959g = ro.b.v0();
        }
        this.f90958f = qVar.t(kVar.q(), dVar);
        this.f90954b = aVar;
        this.f90974v = qVar.E(ro.q.USE_STD_BEAN_NAMING);
    }

    private void b(Map<String, h0> map, o oVar, String str) {
        String strS;
        if (str != null) {
            strS = str;
        } else {
            strS = this.f90959g.s(oVar);
            if (strS == null) {
                strS = "";
            }
        }
        ro.w wVarZ = this.f90959g.z(oVar);
        boolean z11 = (wVarZ == null || wVarZ.h()) ? false : true;
        if (!z11) {
            if (strS.isEmpty()) {
                return;
            }
            h.a aVarH = this.f90959g.h(this.f90953a, oVar.r());
            boolean z12 = str != null;
            if ((aVarH == null || aVarH == h.a.DISABLED) && !z12) {
                return;
            } else {
                wVarZ = ro.w.a(strS);
            }
        }
        ro.w wVar = wVarZ;
        String strJ = j(strS);
        h0 h0VarP = (z11 && strJ.isEmpty()) ? p(map, wVar) : o(map, strJ);
        h0VarP.g0(oVar, wVar, z11, true, false);
        this.f90964l.add(h0VarP);
    }

    private boolean i(Collection<h0> collection) {
        Iterator<h0> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next().i().f()) {
                return true;
            }
        }
        return false;
    }

    private String j(String str) {
        ro.w wVar;
        Map<ro.w, ro.w> map = this.f90965m;
        return (map == null || (wVar = map.get(n(str))) == null) ? str : wVar.c();
    }

    private ro.x m() {
        Object objB = this.f90959g.B(this.f90957e);
        if (objB == null) {
            return this.f90953a.y();
        }
        if (objB instanceof ro.x) {
            return (ro.x) objB;
        }
        if (!(objB instanceof Class)) {
            O("AnnotationIntrospector returned PropertyNamingStrategy definition of type %s; expected type `PropertyNamingStrategy` or `Class<PropertyNamingStrategy>` instead", ip.h.h(objB));
        }
        Class cls = (Class) objB;
        if (cls == ro.x.class) {
            return null;
        }
        if (!ro.x.class.isAssignableFrom(cls)) {
            O("AnnotationIntrospector returned Class %s; expected `Class<PropertyNamingStrategy>`", ip.h.h(cls));
        }
        this.f90953a.u();
        return (ro.x) ip.h.l(cls, this.f90953a.b());
    }

    private ro.w n(String str) {
        return ro.w.b(str, null);
    }

    public k A() {
        if (!this.f90962j) {
            y();
        }
        LinkedList<k> linkedList = this.f90966n;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            O("Multiple 'any-getter' methods defined (%s vs %s)", this.f90966n.get(0), this.f90966n.get(1));
        }
        return this.f90966n.getFirst();
    }

    public k B() {
        if (!this.f90962j) {
            y();
        }
        LinkedList<k> linkedList = this.f90969q;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            O("Multiple 'any-setter' fields defined (%s vs %s)", this.f90969q.get(0), this.f90969q.get(1));
        }
        return this.f90969q.getFirst();
    }

    public l C() {
        if (!this.f90962j) {
            y();
        }
        LinkedList<l> linkedList = this.f90968p;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            O("Multiple 'any-setter' methods defined (%s vs %s)", this.f90968p.get(0), this.f90968p.get(1));
        }
        return this.f90968p.getFirst();
    }

    public d D() {
        return this.f90957e;
    }

    public to.q<?> E() {
        return this.f90953a;
    }

    public Set<String> F() {
        return this.f90972t;
    }

    public Map<Object, k> G() {
        if (!this.f90962j) {
            y();
        }
        return this.f90973u;
    }

    public k H() {
        if (!this.f90962j) {
            y();
        }
        LinkedList<k> linkedList = this.f90970r;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1 && !w(this.f90970r)) {
            O("Multiple 'as-key' properties defined (%s vs %s)", this.f90970r.get(0), this.f90970r.get(1));
        }
        return this.f90970r.get(0);
    }

    public k I() {
        if (!this.f90962j) {
            y();
        }
        LinkedList<k> linkedList = this.f90971s;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1 && !w(this.f90971s)) {
            O("Multiple 'as-value' properties defined (%s vs %s)", this.f90971s.get(0), this.f90971s.get(1));
        }
        return this.f90971s.get(0);
    }

    public e0 J() {
        e0 e0VarD = this.f90959g.D(this.f90957e);
        return e0VarD != null ? this.f90959g.E(this.f90957e, e0VarD) : e0VarD;
    }

    public List<u> K() {
        return new ArrayList(L().values());
    }

    protected Map<String, h0> L() {
        if (!this.f90962j) {
            y();
        }
        return this.f90963k;
    }

    public ro.k M() {
        return this.f90956d;
    }

    public boolean N() {
        return this.f90961i;
    }

    protected void O(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f90957e + ": " + str);
    }

    protected void a(Map<String, h0> map, o oVar) {
        b(map, oVar, null);
    }

    protected void c(Map<String, h0> map) {
        ArrayList arrayList;
        f fVarA;
        if (this.f90960h) {
            for (f fVar : this.f90957e.p()) {
                if (this.f90964l == null) {
                    this.f90964l = new LinkedList<>();
                }
                int iV = fVar.v();
                for (int i11 = 0; i11 < iV; i11++) {
                    a(map, fVar.t(i11));
                }
            }
            for (l lVar : this.f90957e.r()) {
                if (this.f90964l == null) {
                    this.f90964l = new LinkedList<>();
                }
                int iV2 = lVar.v();
                for (int i12 = 0; i12 < iV2; i12++) {
                    a(map, lVar.t(i12));
                }
            }
        }
        if (!N() || (fVarA = zo.a.a(this.f90957e, this.f90959g, this.f90953a, (arrayList = new ArrayList()))) == null) {
            return;
        }
        if (this.f90964l == null) {
            this.f90964l = new LinkedList<>();
        }
        HashSet hashSet = new HashSet();
        Iterator<h0> it = this.f90964l.iterator();
        while (it.hasNext()) {
            Iterator<o> itQ = it.next().q();
            while (itQ.hasNext()) {
                o next = itQ.next();
                if (next.r().equals(fVarA)) {
                    hashSet.add(next);
                }
            }
        }
        if (this.f90964l.isEmpty() || !hashSet.isEmpty()) {
            for (int i13 = 0; i13 < fVarA.v(); i13++) {
                o oVarT = fVarA.t(i13);
                if (!hashSet.contains(oVarT)) {
                    b(map, oVarT, (String) arrayList.get(i13));
                }
            }
        }
    }

    protected void d(Map<String, h0> map) {
        boolean z11;
        ro.b bVar = this.f90959g;
        boolean z12 = (this.f90955c || this.f90953a.E(ro.q.ALLOW_FINAL_FIELDS_AS_MUTATORS)) ? false : true;
        boolean zE = this.f90953a.E(ro.q.PROPAGATE_TRANSIENT_MARKER);
        for (i iVar : this.f90957e.l()) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(bVar.m0(this.f90953a, iVar))) {
                if (this.f90970r == null) {
                    this.f90970r = new LinkedList<>();
                }
                this.f90970r.add(iVar);
            }
            if (bool.equals(bVar.n0(iVar))) {
                if (this.f90971s == null) {
                    this.f90971s = new LinkedList<>();
                }
                this.f90971s.add(iVar);
            } else {
                boolean zEquals = bool.equals(bVar.j0(iVar));
                boolean zEquals2 = bool.equals(bVar.l0(iVar));
                if (zEquals || zEquals2) {
                    if (zEquals) {
                        if (this.f90967o == null) {
                            this.f90967o = new LinkedList<>();
                        }
                        this.f90967o.add(iVar);
                    }
                    if (zEquals2) {
                        if (this.f90969q == null) {
                            this.f90969q = new LinkedList<>();
                        }
                        this.f90969q.add(iVar);
                    }
                } else {
                    String strS = bVar.s(iVar);
                    if (strS == null) {
                        strS = iVar.d();
                    }
                    String strD = this.f90954b.d(iVar, strS);
                    if (strD != null) {
                        ro.w wVarN = n(strD);
                        ro.w wVarT = bVar.T(this.f90953a, iVar, wVarN);
                        if (wVarT != null && !wVarT.equals(wVarN)) {
                            if (this.f90965m == null) {
                                this.f90965m = new HashMap();
                            }
                            this.f90965m.put(wVarT, wVarN);
                        }
                        ro.w wVarA = this.f90955c ? bVar.A(iVar) : bVar.z(iVar);
                        boolean z13 = wVarA != null;
                        if (z13 && wVarA.h()) {
                            wVarA = n(strD);
                            z11 = false;
                        } else {
                            z11 = z13;
                        }
                        boolean zB = wVarA != null;
                        if (!zB) {
                            zB = this.f90958f.b(iVar);
                        }
                        boolean zQ0 = bVar.q0(iVar);
                        if (iVar.s() && !z13) {
                            if (zE) {
                                zQ0 = true;
                            }
                        }
                        if (!z12 || wVarA != null || zQ0 || !Modifier.isFinal(iVar.r())) {
                            o(map, strD).h0(iVar, wVarA, z11, zB, zQ0);
                        }
                    }
                }
            }
        }
    }

    protected void e(Map<String, h0> map, l lVar, ro.b bVar) {
        ro.w wVar;
        boolean z11;
        boolean z12;
        String strS;
        boolean zL;
        Class<?> clsE = lVar.E();
        if (clsE != Void.TYPE) {
            if (clsE != Void.class || this.f90953a.E(ro.q.ALLOW_VOID_VALUED_PROPERTIES)) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(bVar.j0(lVar))) {
                    if (this.f90966n == null) {
                        this.f90966n = new LinkedList<>();
                    }
                    this.f90966n.add(lVar);
                    return;
                }
                if (bool.equals(bVar.m0(this.f90953a, lVar))) {
                    if (this.f90970r == null) {
                        this.f90970r = new LinkedList<>();
                    }
                    this.f90970r.add(lVar);
                    return;
                }
                if (bool.equals(bVar.n0(lVar))) {
                    if (this.f90971s == null) {
                        this.f90971s = new LinkedList<>();
                    }
                    this.f90971s.add(lVar);
                    return;
                }
                ro.w wVarA = bVar.A(lVar);
                boolean z13 = false;
                boolean z14 = wVarA != null;
                if (z14) {
                    String strS2 = bVar.s(lVar);
                    if (strS2 == null && (strS2 = this.f90954b.c(lVar, lVar.d())) == null) {
                        strS2 = this.f90954b.a(lVar, lVar.d());
                    }
                    if (strS2 == null) {
                        strS2 = lVar.d();
                    }
                    if (wVarA.h()) {
                        wVarA = n(strS2);
                    } else {
                        z13 = z14;
                    }
                    wVar = wVarA;
                    z11 = z13;
                    z12 = true;
                    strS = strS2;
                } else {
                    strS = bVar.s(lVar);
                    if (strS == null) {
                        strS = this.f90954b.c(lVar, lVar.d());
                    }
                    if (strS == null) {
                        strS = this.f90954b.a(lVar, lVar.d());
                        if (strS == null) {
                            return;
                        } else {
                            zL = this.f90958f.f(lVar);
                        }
                    } else {
                        zL = this.f90958f.l(lVar);
                    }
                    wVar = wVarA;
                    z12 = zL;
                    z11 = z14;
                }
                o(map, j(strS)).i0(lVar, wVar, z11, z12, bVar.q0(lVar));
            }
        }
    }

    protected void f(Map<String, h0> map) {
        for (k kVar : this.f90957e.l()) {
            l(this.f90959g.t(kVar), kVar);
        }
        for (l lVar : this.f90957e.u()) {
            if (lVar.v() == 1) {
                l(this.f90959g.t(lVar), lVar);
            }
        }
    }

    protected void g(Map<String, h0> map) {
        for (l lVar : this.f90957e.u()) {
            int iV = lVar.v();
            if (iV == 0) {
                e(map, lVar, this.f90959g);
            } else if (iV == 1) {
                h(map, lVar, this.f90959g);
            } else if (iV == 2 && Boolean.TRUE.equals(this.f90959g.l0(lVar))) {
                if (this.f90968p == null) {
                    this.f90968p = new LinkedList<>();
                }
                this.f90968p.add(lVar);
            }
        }
    }

    protected void h(Map<String, h0> map, l lVar, ro.b bVar) {
        boolean z11;
        String strS;
        ro.w wVarZ = bVar.z(lVar);
        boolean z12 = false;
        boolean zI = true;
        boolean z13 = wVarZ != null;
        if (z13) {
            String strS2 = bVar.s(lVar);
            if (strS2 == null) {
                strS2 = this.f90954b.b(lVar, lVar.d());
            }
            if (strS2 == null) {
                strS2 = lVar.d();
            }
            if (wVarZ.h()) {
                wVarZ = n(strS2);
            } else {
                z12 = z13;
            }
            z11 = z12;
            strS = strS2;
        } else {
            strS = bVar.s(lVar);
            if (strS == null) {
                strS = this.f90954b.b(lVar, lVar.d());
            }
            if (strS == null) {
                return;
            }
            zI = this.f90958f.i(lVar);
            z11 = z13;
        }
        ro.w wVar = wVarZ;
        boolean z14 = zI;
        o(map, j(strS)).j0(lVar, wVar, z11, z14, bVar.q0(lVar));
    }

    protected void k(String str) {
        if (this.f90955c || str == null) {
            return;
        }
        if (this.f90972t == null) {
            this.f90972t = new HashSet<>();
        }
        this.f90972t.add(str);
    }

    protected void l(b.a aVar, k kVar) {
        if (aVar == null) {
            return;
        }
        Object objE = aVar.e();
        if (this.f90973u == null) {
            this.f90973u = new LinkedHashMap<>();
        }
        k kVarPut = this.f90973u.put(objE, kVar);
        if (kVarPut == null || kVarPut.getClass() != kVar.getClass()) {
            return;
        }
        O("Duplicate injectable value with id '%s' (of type %s)", objE, ip.h.h(objE));
    }

    protected h0 o(Map<String, h0> map, String str) {
        h0 h0Var = map.get(str);
        if (h0Var != null) {
            return h0Var;
        }
        h0 h0Var2 = new h0(this.f90953a, this.f90959g, this.f90955c, ro.w.a(str));
        map.put(str, h0Var2);
        return h0Var2;
    }

    protected h0 p(Map<String, h0> map, ro.w wVar) {
        String strC = wVar.c();
        h0 h0Var = map.get(strC);
        if (h0Var != null) {
            return h0Var;
        }
        h0 h0Var2 = new h0(this.f90953a, this.f90959g, this.f90955c, wVar);
        map.put(strC, h0Var2);
        return h0Var2;
    }

    protected void q(Map<String, h0> map) {
        boolean z11 = !N() && this.f90953a.E(ro.q.INFER_PROPERTY_MUTATORS);
        Iterator<h0> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().E0(z11, this.f90955c ? null : this);
        }
    }

    protected void r(Map<String, h0> map) {
        Iterator<h0> it = map.values().iterator();
        while (it.hasNext()) {
            h0 next = it.next();
            if (!next.m0()) {
                it.remove();
            } else if (next.l0()) {
                if (N()) {
                    next.D0();
                    k(next.getName());
                } else if (next.k0()) {
                    next.D0();
                    if (!next.d()) {
                        k(next.getName());
                    }
                } else {
                    it.remove();
                    k(next.getName());
                }
            }
        }
    }

    protected void s(Map<String, h0> map) {
        HashSet<String> hashSet;
        Iterator<Map.Entry<String, h0>> it = map.entrySet().iterator();
        LinkedList<h0> linkedList = null;
        while (it.hasNext()) {
            h0 value = it.next().getValue();
            Set<ro.w> setR0 = value.r0();
            if (!setR0.isEmpty()) {
                it.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (setR0.size() == 1) {
                    linkedList.add(value.G0(setR0.iterator().next()));
                } else {
                    linkedList.addAll(value.p0(setR0));
                }
            }
        }
        if (linkedList != null) {
            for (h0 h0Var : linkedList) {
                String name = h0Var.getName();
                h0 h0Var2 = map.get(name);
                if (h0Var2 == null) {
                    map.put(name, h0Var);
                } else {
                    h0Var2.f0(h0Var);
                }
                if (v(h0Var, this.f90964l) && (hashSet = this.f90972t) != null) {
                    hashSet.remove(name);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void t(java.util.Map<java.lang.String, yo.h0> r9, ro.x r10) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.f0.t(java.util.Map, ro.x):void");
    }

    protected void u(Map<String, h0> map) {
        ro.w wVarI0;
        Iterator<Map.Entry<String, h0>> it = map.entrySet().iterator();
        LinkedList<h0> linkedList = null;
        while (it.hasNext()) {
            h0 value = it.next().getValue();
            k kVarV = value.v();
            if (kVarV != null && (wVarI0 = this.f90959g.i0(kVarV)) != null && wVarI0.e() && !wVarI0.equals(value.getFullName())) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(value.G0(wVarI0));
                it.remove();
            }
        }
        if (linkedList != null) {
            for (h0 h0Var : linkedList) {
                String name = h0Var.getName();
                h0 h0Var2 = map.get(name);
                if (h0Var2 == null) {
                    map.put(name, h0Var);
                } else {
                    h0Var2.f0(h0Var);
                }
            }
        }
    }

    protected boolean v(h0 h0Var, List<h0> list) {
        if (list != null) {
            String strW0 = h0Var.w0();
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (list.get(i11).w0().equals(strW0)) {
                    list.set(i11, h0Var);
                    return true;
                }
            }
        }
        return false;
    }

    protected boolean w(List<k> list) {
        do {
            k kVar = list.get(0);
            k kVar2 = list.get(1);
            if (kVar instanceof i) {
                if (!(kVar2 instanceof l)) {
                    return false;
                }
                list.remove(0);
            } else {
                if (!(kVar instanceof l) || !(kVar2 instanceof i)) {
                    return false;
                }
                list.remove(1);
            }
        } while (list.size() > 1);
        return true;
    }

    protected void x(Map<String, h0> map) {
        Collection<h0> collectionValues;
        ro.b bVar = this.f90959g;
        Boolean boolY = bVar.Y(this.f90957e);
        boolean zG = boolY == null ? this.f90953a.G() : boolY.booleanValue();
        boolean zI = i(map.values());
        String[] strArrX = bVar.X(this.f90957e);
        if (zG || zI || this.f90964l != null || strArrX != null) {
            int size = map.size();
            Map<? extends Object, ? extends Object> treeMap = zG ? new TreeMap<>() : new LinkedHashMap<>(size + size);
            for (h0 h0Var : map.values()) {
                treeMap.put(h0Var.getName(), h0Var);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(size + size);
            if (strArrX != null) {
                for (String name : strArrX) {
                    h0 h0Var2 = (h0) treeMap.remove(name);
                    if (h0Var2 == null) {
                        Iterator<h0> it = map.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            h0 next = it.next();
                            if (name.equals(next.w0())) {
                                name = next.getName();
                                h0Var2 = next;
                                break;
                            }
                        }
                    }
                    if (h0Var2 != null) {
                        linkedHashMap.put(name, h0Var2);
                    }
                }
            }
            if (zI) {
                TreeMap treeMap2 = new TreeMap();
                Iterator<Map.Entry<? extends Object, ? extends Object>> it2 = treeMap.entrySet().iterator();
                while (it2.hasNext()) {
                    h0 h0Var3 = (h0) it2.next().getValue();
                    Integer numC = h0Var3.i().c();
                    if (numC != null) {
                        treeMap2.put(numC, h0Var3);
                        it2.remove();
                    }
                }
                for (h0 h0Var4 : treeMap2.values()) {
                    linkedHashMap.put(h0Var4.getName(), h0Var4);
                }
            }
            if (this.f90964l != null && (!zG || this.f90953a.E(ro.q.SORT_CREATOR_PROPERTIES_FIRST))) {
                if (zG) {
                    TreeMap treeMap3 = new TreeMap();
                    for (h0 h0Var5 : this.f90964l) {
                        treeMap3.put(h0Var5.getName(), h0Var5);
                    }
                    collectionValues = treeMap3.values();
                } else {
                    collectionValues = this.f90964l;
                }
                for (h0 h0Var6 : collectionValues) {
                    String name2 = h0Var6.getName();
                    if (treeMap.containsKey(name2)) {
                        linkedHashMap.put(name2, h0Var6);
                    }
                }
            }
            linkedHashMap.putAll(treeMap);
            map.clear();
            map.putAll(linkedHashMap);
        }
    }

    protected void y() {
        LinkedHashMap<String, h0> linkedHashMap = new LinkedHashMap<>();
        if (!N() || this.f90955c) {
            d(linkedHashMap);
        }
        g(linkedHashMap);
        if (!this.f90957e.t()) {
            c(linkedHashMap);
        }
        r(linkedHashMap);
        q(linkedHashMap);
        s(linkedHashMap);
        f(linkedHashMap);
        Iterator<h0> it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            it.next().B0(this.f90955c);
        }
        ro.x xVarM = m();
        if (xVarM != null) {
            t(linkedHashMap, xVarM);
        }
        Iterator<h0> it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            it2.next().F0();
        }
        if (this.f90953a.E(ro.q.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            u(linkedHashMap);
        }
        x(linkedHashMap);
        this.f90963k = linkedHashMap;
        this.f90962j = true;
    }

    public k z() {
        if (!this.f90962j) {
            y();
        }
        LinkedList<k> linkedList = this.f90967o;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            O("Multiple 'any-getter' fields defined (%s vs %s)", this.f90967o.get(0), this.f90967o.get(1));
        }
        return this.f90967o.getFirst();
    }
}
