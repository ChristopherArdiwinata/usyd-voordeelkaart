package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p40.f1;
import u60.b;

/* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k50.g f34629n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final f50.c f34630o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(g50.k c11, k50.g jClass, f50.c ownerDescriptor) {
        super(c11);
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(jClass, "jClass");
        kotlin.jvm.internal.s.i(ownerDescriptor, "ownerDescriptor");
        this.f34629n = jClass;
        this.f34630o = ownerDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(k50.q it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection n0(t50.f fVar, d60.k it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.c(fVar, x40.d.WHEN_GET_SUPER_MEMBERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection o0(d60.k it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.d();
    }

    private final <R> Set<R> p0(p40.e eVar, Set<R> set, z30.l<? super d60.k, ? extends Collection<? extends R>> lVar) {
        u60.b.b(kotlin.collections.u.e(eVar), x0.f34618a, new a(eVar, set, lVar));
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable q0(p40.e eVar) {
        Collection<k60.t0> collectionM = eVar.j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        return w60.k.z(w60.k.T(kotlin.collections.u.e0(collectionM), y0.f34620a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.e r0(k60.t0 t0Var) {
        p40.h hVarH = t0Var.M0().h();
        if (hVarH instanceof p40.e) {
            return (p40.e) hVarH;
        }
        return null;
    }

    private final p40.y0 t0(p40.y0 y0Var) {
        if (y0Var.getKind().a()) {
            return y0Var;
        }
        Collection<? extends p40.y0> collectionD = y0Var.d();
        kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
        Collection<? extends p40.y0> collection = collectionD;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
        for (p40.y0 y0Var2 : collection) {
            kotlin.jvm.internal.s.f(y0Var2);
            arrayList.add(t0(y0Var2));
        }
        return (p40.y0) kotlin.collections.u.T0(kotlin.collections.u.i0(arrayList));
    }

    private final Set<f1> u0(t50.f fVar, p40.e eVar) {
        z0 z0VarB = f50.h.b(eVar);
        return z0VarB == null ? kotlin.collections.a1.d() : kotlin.collections.u.p1(z0VarB.b(fVar, x40.d.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // h50.t0
    protected void B(Collection<f1> result, t50.f name) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(name, "name");
        Collection<? extends f1> collectionE = e50.a.e(name, u0(name, R()), result, R(), L().a().c(), L().a().k().a());
        kotlin.jvm.internal.s.h(collectionE, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionE);
        if (this.f34629n.w()) {
            if (kotlin.jvm.internal.s.e(name, m40.p.f49238f)) {
                f1 f1VarG = w50.h.g(R());
                kotlin.jvm.internal.s.h(f1VarG, "createEnumValueOfMethod(...)");
                result.add(f1VarG);
            } else if (kotlin.jvm.internal.s.e(name, m40.p.f49236d)) {
                f1 f1VarH = w50.h.h(R());
                kotlin.jvm.internal.s.h(f1VarH, "createEnumValuesMethod(...)");
                result.add(f1VarH);
            }
        }
    }

    @Override // h50.a1, h50.t0
    protected void C(t50.f name, Collection<p40.y0> result) {
        t50.f fVar;
        Collection<p40.y0> collection;
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(result, "result");
        Set setP0 = p0(R(), new LinkedHashSet(), new w0(name));
        if (result.isEmpty()) {
            fVar = name;
            collection = result;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setP0) {
                p40.y0 y0VarT0 = t0((p40.y0) obj);
                Object arrayList = linkedHashMap.get(y0VarT0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(y0VarT0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionE = e50.a.e(fVar, (Collection) ((Map.Entry) it.next()).getValue(), collection, R(), L().a().c(), L().a().k().a());
                kotlin.jvm.internal.s.h(collectionE, "resolveOverridesForStaticMembers(...)");
                kotlin.collections.u.D(arrayList2, collectionE);
            }
            collection.addAll(arrayList2);
        } else {
            fVar = name;
            collection = result;
            Collection<? extends p40.y0> collectionE2 = e50.a.e(fVar, setP0, collection, R(), L().a().c(), L().a().k().a());
            kotlin.jvm.internal.s.h(collectionE2, "resolveOverridesForStaticMembers(...)");
            collection.addAll(collectionE2);
        }
        if (this.f34629n.w() && kotlin.jvm.internal.s.e(fVar, m40.p.f49237e)) {
            u60.a.a(collection, w50.h.f(R()));
        }
    }

    @Override // h50.t0
    protected Set<t50.f> D(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        Set<t50.f> setO1 = kotlin.collections.u.o1(N().invoke().e());
        p0(R(), setO1, v0.f34614a);
        if (this.f34629n.w()) {
            setO1.add(m40.p.f49237e);
        }
        return setO1;
    }

    @Override // d60.l, d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h50.t0
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public b z() {
        return new b(this.f34629n, u0.f34611a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h50.t0
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public f50.c R() {
        return this.f34630o;
    }

    @Override // h50.t0
    protected Set<t50.f> v(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        return kotlin.collections.a1.d();
    }

    @Override // h50.t0
    protected Set<t50.f> x(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        Set<t50.f> setO1 = kotlin.collections.u.o1(N().invoke().a());
        z0 z0VarB = f50.h.b(R());
        Set<t50.f> setA = z0VarB != null ? z0VarB.a() : null;
        if (setA == null) {
            setA = kotlin.collections.a1.d();
        }
        setO1.addAll(setA);
        if (this.f34629n.w()) {
            setO1.addAll(kotlin.collections.u.q(m40.p.f49238f, m40.p.f49236d));
        }
        setO1.addAll(L().a().w().d(R(), L()));
        return setO1;
    }

    @Override // h50.t0
    protected void y(Collection<f1> result, t50.f name) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(name, "name");
        L().a().w().b(R(), name, result, L());
    }

    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class a extends b.AbstractC1126b<p40.e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p40.e f34631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set<R> f34632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<d60.k, Collection<R>> f34633c;

        /* JADX WARN: Multi-variable type inference failed */
        a(p40.e eVar, Set<R> set, z30.l<? super d60.k, ? extends Collection<? extends R>> lVar) {
            this.f34631a = eVar;
            this.f34632b = set;
            this.f34633c = lVar;
        }

        @Override // u60.b.d
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return l30.j0.f45804a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // u60.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(p40.e current) {
            kotlin.jvm.internal.s.i(current, "current");
            if (current == this.f34631a) {
                return true;
            }
            d60.k kVarI0 = current.i0();
            kotlin.jvm.internal.s.h(kVarI0, "getStaticScope(...)");
            if (!(kVarI0 instanceof a1)) {
                return true;
            }
            this.f34632b.addAll((Collection<? extends R>) ((Collection) this.f34633c.invoke(kVarI0)));
            return false;
        }

        public void e() {
        }
    }
}
