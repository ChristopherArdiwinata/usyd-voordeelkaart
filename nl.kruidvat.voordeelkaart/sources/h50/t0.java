package h50;

import d60.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k60.k2;
import k60.l2;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.f1;
import p40.l1;
import p40.s1;
import p40.t1;

/* JADX INFO: compiled from: LazyJavaScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t0 extends d60.l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f34590m = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(t0.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(t0.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(t0.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g50.k f34591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f34592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i<Collection<p40.m>> f34593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.i<c> f34594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j60.g<t50.f, Collection<f1>> f34595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.h<t50.f, p40.y0> f34596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j60.g<t50.f, Collection<f1>> f34597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j60.i f34598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j60.i f34599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j60.i f34600k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j60.g<t50.f, List<p40.y0>> f34601l;

    /* JADX INFO: compiled from: LazyJavaScope.kt */
    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k60.t0 f34602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k60.t0 f34603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<s1> f34604c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<l1> f34605d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f34606e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<String> f34607f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(k60.t0 returnType, k60.t0 t0Var, List<? extends s1> valueParameters, List<? extends l1> typeParameters, boolean z11, List<String> errors) {
            kotlin.jvm.internal.s.i(returnType, "returnType");
            kotlin.jvm.internal.s.i(valueParameters, "valueParameters");
            kotlin.jvm.internal.s.i(typeParameters, "typeParameters");
            kotlin.jvm.internal.s.i(errors, "errors");
            this.f34602a = returnType;
            this.f34603b = t0Var;
            this.f34604c = valueParameters;
            this.f34605d = typeParameters;
            this.f34606e = z11;
            this.f34607f = errors;
        }

        public final List<String> a() {
            return this.f34607f;
        }

        public final boolean b() {
            return this.f34606e;
        }

        public final k60.t0 c() {
            return this.f34603b;
        }

        public final k60.t0 d() {
            return this.f34602a;
        }

        public final List<l1> e() {
            return this.f34605d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.s.e(this.f34602a, aVar.f34602a) && kotlin.jvm.internal.s.e(this.f34603b, aVar.f34603b) && kotlin.jvm.internal.s.e(this.f34604c, aVar.f34604c) && kotlin.jvm.internal.s.e(this.f34605d, aVar.f34605d) && this.f34606e == aVar.f34606e && kotlin.jvm.internal.s.e(this.f34607f, aVar.f34607f);
        }

        public final List<s1> f() {
            return this.f34604c;
        }

        public int hashCode() {
            int iHashCode = this.f34602a.hashCode() * 31;
            k60.t0 t0Var = this.f34603b;
            return ((((((((iHashCode + (t0Var == null ? 0 : t0Var.hashCode())) * 31) + this.f34604c.hashCode()) * 31) + this.f34605d.hashCode()) * 31) + Boolean.hashCode(this.f34606e)) * 31) + this.f34607f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f34602a + ", receiverType=" + this.f34603b + ", valueParameters=" + this.f34604c + ", typeParameters=" + this.f34605d + ", hasStableParameterNames=" + this.f34606e + ", errors=" + this.f34607f + ')';
        }
    }

    /* JADX INFO: compiled from: LazyJavaScope.kt */
    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<s1> f34608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f34609b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends s1> descriptors, boolean z11) {
            kotlin.jvm.internal.s.i(descriptors, "descriptors");
            this.f34608a = descriptors;
            this.f34609b = z11;
        }

        public final List<s1> a() {
            return this.f34608a;
        }

        public final boolean b() {
            return this.f34609b;
        }
    }

    public t0(g50.k c11, t0 t0Var) {
        kotlin.jvm.internal.s.i(c11, "c");
        this.f34591b = c11;
        this.f34592c = t0Var;
        this.f34593d = c11.e().d(new h0(this), kotlin.collections.u.n());
        this.f34594e = c11.e().f(new k0(this));
        this.f34595f = c11.e().c(new l0(this));
        this.f34596g = c11.e().i(new m0(this));
        this.f34597h = c11.e().c(new n0(this));
        this.f34598i = c11.e().f(new o0(this));
        this.f34599j = c11.e().f(new p0(this));
        this.f34600k = c11.e().f(new q0(this));
        this.f34601l = c11.e().c(new r0(this));
    }

    private final s40.k0 E(k50.n nVar) {
        f50.f fVarE1 = f50.f.e1(R(), g50.h.a(this.f34591b, nVar), p40.e0.FINAL, d50.v0.d(nVar.getVisibility()), !nVar.isFinal(), nVar.getName(), this.f34591b.a().t().a(nVar), U(nVar));
        kotlin.jvm.internal.s.h(fVarE1, "create(...)");
        return fVarE1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.y0 F(t0 t0Var, t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        t0 t0Var2 = t0Var.f34592c;
        if (t0Var2 != null) {
            return t0Var2.f34596g.invoke(name);
        }
        k50.n nVarF = t0Var.f34594e.invoke().f(name);
        if (nVarF == null || nVarF.H()) {
            return null;
        }
        return t0Var.a0(nVarF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection G(t0 t0Var, t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        t0 t0Var2 = t0Var.f34592c;
        if (t0Var2 != null) {
            return t0Var2.f34595f.invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        for (k50.r rVar : t0Var.f34594e.invoke().b(name)) {
            f50.e eVarZ = t0Var.Z(rVar);
            if (t0Var.V(eVarZ)) {
                t0Var.f34591b.a().h().b(rVar, eVarZ);
                arrayList.add(eVarZ);
            }
        }
        t0Var.y(arrayList, name);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c H(t0 t0Var) {
        return t0Var.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set I(t0 t0Var) {
        return t0Var.x(d60.d.f23258v, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection J(t0 t0Var, t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet(t0Var.f34595f.invoke(name));
        t0Var.e0(linkedHashSet);
        t0Var.B(linkedHashSet, name);
        return kotlin.collections.u.k1(t0Var.f34591b.a().r().p(t0Var.f34591b, linkedHashSet));
    }

    private final Set<t50.f> M() {
        return (Set) j60.m.a(this.f34600k, this, f34590m[2]);
    }

    private final Set<t50.f> P() {
        return (Set) j60.m.a(this.f34598i, this, f34590m[0]);
    }

    private final Set<t50.f> S() {
        return (Set) j60.m.a(this.f34599j, this, f34590m[1]);
    }

    private final k60.t0 T(k50.n nVar) {
        k60.t0 t0VarP = this.f34591b.g().p(nVar.getType(), i50.b.b(k2.COMMON, false, false, null, 7, null));
        if ((!m40.j.t0(t0VarP) && !m40.j.w0(t0VarP)) || !U(nVar) || !nVar.M()) {
            return t0VarP;
        }
        k60.t0 t0VarN = l2.n(t0VarP);
        kotlin.jvm.internal.s.h(t0VarN, "makeNotNullable(...)");
        return t0VarN;
    }

    private final boolean U(k50.n nVar) {
        return nVar.isFinal() && nVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W(t0 t0Var, t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        ArrayList arrayList = new ArrayList();
        u60.a.a(arrayList, t0Var.f34596g.invoke(name));
        t0Var.C(name, arrayList);
        return w50.i.t(t0Var.R()) ? kotlin.collections.u.k1(arrayList) : kotlin.collections.u.k1(t0Var.f34591b.a().r().p(t0Var.f34591b, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set X(t0 t0Var) {
        return t0Var.D(d60.d.f23259w, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, s40.k0] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, s40.k0] */
    private final p40.y0 a0(k50.n nVar) {
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        ?? E = E(nVar);
        n0Var.f45123a = E;
        E.U0(null, null, null, null);
        ((s40.k0) n0Var.f45123a).a1(T(nVar), kotlin.collections.u.n(), O(), null, kotlin.collections.u.n());
        p40.m mVarR = R();
        p40.e eVar = mVarR instanceof p40.e ? (p40.e) mVarR : null;
        if (eVar != null) {
            n0Var.f45123a = this.f34591b.a().w().g(eVar, (s40.k0) n0Var.f45123a, this.f34591b);
        }
        T t11 = n0Var.f45123a;
        if (w50.i.K((t1) t11, ((s40.k0) t11).getType())) {
            ((s40.k0) n0Var.f45123a).K0(new i0(this, nVar, n0Var));
        }
        this.f34591b.a().h().d(nVar, (p40.y0) n0Var.f45123a);
        return (p40.y0) n0Var.f45123a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j60.j b0(t0 t0Var, k50.n nVar, kotlin.jvm.internal.n0 n0Var) {
        return t0Var.f34591b.e().h(new j0(t0Var, nVar, n0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y50.g c0(t0 t0Var, k50.n nVar, kotlin.jvm.internal.n0 n0Var) {
        return t0Var.f34591b.a().g().a(nVar, (p40.y0) n0Var.f45123a);
    }

    private final void e0(Set<f1> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strC = m50.c0.c((f1) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strC, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection<? extends f1> collectionB = w50.r.b(list, s0.f34587a);
                set.removeAll(list);
                set.addAll(collectionB);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.a f0(f1 selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.s.i(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection t(t0 t0Var) {
        return t0Var.w(d60.d.f23251o, d60.k.f23277a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set u(t0 t0Var) {
        return t0Var.v(d60.d.f23256t, null);
    }

    protected final k60.t0 A(k50.r method, g50.k c11) {
        kotlin.jvm.internal.s.i(method, "method");
        kotlin.jvm.internal.s.i(c11, "c");
        return c11.g().p(method.getReturnType(), i50.b.b(k2.COMMON, method.N().p(), false, null, 6, null));
    }

    protected abstract void B(Collection<f1> collection, t50.f fVar);

    protected abstract void C(t50.f fVar, Collection<p40.y0> collection);

    protected abstract Set<t50.f> D(d60.d dVar, z30.l<? super t50.f, Boolean> lVar);

    protected final j60.i<Collection<p40.m>> K() {
        return this.f34593d;
    }

    protected final g50.k L() {
        return this.f34591b;
    }

    protected final j60.i<c> N() {
        return this.f34594e;
    }

    protected abstract p40.b1 O();

    protected final t0 Q() {
        return this.f34592c;
    }

    protected abstract p40.m R();

    protected boolean V(f50.e eVar) {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        return true;
    }

    protected abstract a Y(k50.r rVar, List<? extends l1> list, k60.t0 t0Var, List<? extends s1> list2);

    protected final f50.e Z(k50.r method) {
        kotlin.jvm.internal.s.i(method, "method");
        f50.e eVarO1 = f50.e.o1(R(), g50.h.a(this.f34591b, method), method.getName(), this.f34591b.a().t().a(method), this.f34594e.invoke().c(method.getName()) != null && method.i().isEmpty());
        kotlin.jvm.internal.s.h(eVarO1, "createJavaMethod(...)");
        g50.k kVarI = g50.c.i(this.f34591b, eVarO1, method, 0, 4, null);
        List<k50.y> typeParameters = method.getTypeParameters();
        List<? extends l1> arrayList = new ArrayList<>(kotlin.collections.u.y(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            l1 l1VarA = kVarI.f().a((k50.y) it.next());
            kotlin.jvm.internal.s.f(l1VarA);
            arrayList.add(l1VarA);
        }
        b bVarD0 = d0(kVarI, eVarO1, method.i());
        a aVarY = Y(method, arrayList, A(method, kVarI), bVarD0.a());
        k60.t0 t0VarC = aVarY.c();
        eVarO1.n1(t0VarC != null ? w50.h.i(eVarO1, t0VarC, q40.h.f62446x0.b()) : null, O(), kotlin.collections.u.n(), aVarY.e(), aVarY.f(), aVarY.d(), p40.e0.Companion.a(false, method.isAbstract(), !method.isFinal()), d50.v0.d(method.getVisibility()), aVarY.c() != null ? kotlin.collections.r0.f(l30.z.a(f50.e.Y, kotlin.collections.u.s0(bVarD0.a()))) : kotlin.collections.r0.i());
        eVarO1.r1(aVarY.b(), bVarD0.b());
        if (!aVarY.a().isEmpty()) {
            kVarI.a().s().b(eVarO1, aVarY.a());
        }
        return eVarO1;
    }

    @Override // d60.l, d60.k
    public Set<t50.f> a() {
        return P();
    }

    @Override // d60.l, d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return !a().contains(name) ? kotlin.collections.u.n() : this.f34597h.invoke(name);
    }

    @Override // d60.l, d60.k
    public Collection<p40.y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return !d().contains(name) ? kotlin.collections.u.n() : this.f34601l.invoke(name);
    }

    @Override // d60.l, d60.k
    public Set<t50.f> d() {
        return S();
    }

    protected final b d0(g50.k c11, p40.z zVar, List<? extends k50.b0> jValueParameters) {
        l30.s sVarA;
        t50.f name;
        kotlin.jvm.internal.s.i(c11, "c");
        p40.z function = zVar;
        kotlin.jvm.internal.s.i(function, "function");
        kotlin.jvm.internal.s.i(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableS1 = kotlin.collections.u.s1(jValueParameters);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterableS1, 10));
        boolean z11 = false;
        for (IndexedValue indexedValue : iterableS1) {
            int index = indexedValue.getIndex();
            k50.b0 b0Var = (k50.b0) indexedValue.b();
            q40.h hVarA = g50.h.a(c11, b0Var);
            i50.a aVarB = i50.b.b(k2.COMMON, false, false, null, 7, null);
            if (b0Var.b()) {
                k50.x type = b0Var.getType();
                k50.f fVar = type instanceof k50.f ? (k50.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + b0Var);
                }
                k60.t0 t0VarL = c11.g().l(fVar, aVarB, true);
                sVarA = l30.z.a(t0VarL, c11.d().f().k(t0VarL));
            } else {
                sVarA = l30.z.a(c11.g().p(b0Var.getType(), aVarB), null);
            }
            k60.t0 t0Var = (k60.t0) sVarA.a();
            k60.t0 t0Var2 = (k60.t0) sVarA.b();
            if (kotlin.jvm.internal.s.e(function.getName().b(), "equals") && jValueParameters.size() == 1 && kotlin.jvm.internal.s.e(c11.d().f().J(), t0Var)) {
                name = t50.f.i("other");
            } else {
                name = b0Var.getName();
                if (name == null) {
                    z11 = true;
                }
                if (name == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('p');
                    sb2.append(index);
                    name = t50.f.i(sb2.toString());
                    kotlin.jvm.internal.s.h(name, "identifier(...)");
                }
            }
            boolean z12 = z11;
            kotlin.jvm.internal.s.f(name);
            arrayList.add(new s40.u0(function, null, index, hVarA, name, t0Var, false, false, false, t0Var2, c11.a().t().a(b0Var)));
            function = zVar;
            z11 = z12;
        }
        return new b(kotlin.collections.u.k1(arrayList), z11);
    }

    @Override // d60.l, d60.n
    public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return this.f34593d.invoke();
    }

    @Override // d60.l, d60.k
    public Set<t50.f> f() {
        return M();
    }

    public String toString() {
        return "Lazy scope for " + R();
    }

    protected abstract Set<t50.f> v(d60.d dVar, z30.l<? super t50.f, Boolean> lVar);

    protected final List<p40.m> w(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        x40.d dVar = x40.d.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.a(d60.d.f23239c.c())) {
            for (t50.f fVar : v(kindFilter, nameFilter)) {
                if (nameFilter.invoke(fVar).booleanValue()) {
                    u60.a.a(linkedHashSet, g(fVar, dVar));
                }
            }
        }
        if (kindFilter.a(d60.d.f23239c.d()) && !kindFilter.l().contains(c.a.f23236a)) {
            for (t50.f fVar2 : x(kindFilter, nameFilter)) {
                if (nameFilter.invoke(fVar2).booleanValue()) {
                    linkedHashSet.addAll(b(fVar2, dVar));
                }
            }
        }
        if (kindFilter.a(d60.d.f23239c.i()) && !kindFilter.l().contains(c.a.f23236a)) {
            for (t50.f fVar3 : D(kindFilter, nameFilter)) {
                if (nameFilter.invoke(fVar3).booleanValue()) {
                    linkedHashSet.addAll(c(fVar3, dVar));
                }
            }
        }
        return kotlin.collections.u.k1(linkedHashSet);
    }

    protected abstract Set<t50.f> x(d60.d dVar, z30.l<? super t50.f, Boolean> lVar);

    protected void y(Collection<f1> result, t50.f name) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(name, "name");
    }

    protected abstract c z();

    public /* synthetic */ t0(g50.k kVar, t0 t0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i11 & 2) != 0 ? null : t0Var);
    }
}
