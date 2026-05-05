package h50;

import d50.u;
import d60.d;
import h50.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m50.v;
import n50.a;
import p40.f1;

/* JADX INFO: compiled from: LazyJavaPackageScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k50.u f34528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d0 f34529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j60.j<Set<String>> f34530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j60.h<a, p40.e> f34531q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t50.f f34532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k50.g f34533b;

        public a(t50.f name, k50.g gVar) {
            kotlin.jvm.internal.s.i(name, "name");
            this.f34532a = name;
            this.f34533b = gVar;
        }

        public final k50.g a() {
            return this.f34533b;
        }

        public final t50.f b() {
            return this.f34532a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && kotlin.jvm.internal.s.e(this.f34532a, ((a) obj).f34532a);
        }

        public int hashCode() {
            return this.f34532a.hashCode();
        }
    }

    /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
    private static abstract class b {

        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final p40.e f34534a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p40.e descriptor) {
                super(null);
                kotlin.jvm.internal.s.i(descriptor, "descriptor");
                this.f34534a = descriptor;
            }

            public final p40.e a() {
                return this.f34534a;
            }
        }

        /* JADX INFO: renamed from: h50.g0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class C0483b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0483b f34535a = new C0483b();

            private C0483b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: LazyJavaPackageScope.kt */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f34536a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(g50.k c11, k50.u jPackage, d0 ownerDescriptor) {
        super(c11);
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(jPackage, "jPackage");
        kotlin.jvm.internal.s.i(ownerDescriptor, "ownerDescriptor");
        this.f34528n = jPackage;
        this.f34529o = ownerDescriptor;
        this.f34530p = c11.e().h(new e0(c11, this));
        this.f34531q = c11.e().i(new f0(this, c11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.e i0(g0 g0Var, g50.k kVar, a request) {
        kotlin.jvm.internal.s.i(request, "request");
        t50.b bVar = new t50.b(g0Var.R().e(), request.b());
        v.a aVarB = request.a() != null ? kVar.a().j().b(request.a(), g0Var.m0()) : kVar.a().j().a(bVar, g0Var.m0());
        m50.x xVarA = aVarB != null ? aVarB.a() : null;
        t50.b bVarA = xVarA != null ? xVarA.a() : null;
        if (bVarA != null && (bVarA.j() || bVarA.i())) {
            return null;
        }
        b bVarP0 = g0Var.p0(xVarA);
        if (bVarP0 instanceof b.a) {
            return ((b.a) bVarP0).a();
        }
        if (bVarP0 instanceof b.c) {
            return null;
        }
        if (!(bVarP0 instanceof b.C0483b)) {
            throw new NoWhenBranchMatchedException();
        }
        k50.g gVarA = request.a();
        if (gVarA == null) {
            gVarA = kVar.a().d().b(new u.a(bVar, null, null, 4, null));
        }
        k50.g gVar = gVarA;
        if ((gVar != null ? gVar.J() : null) != k50.d0.BINARY) {
            t50.c cVarE = gVar != null ? gVar.e() : null;
            if (cVarE == null || cVarE.c() || !kotlin.jvm.internal.s.e(cVarE.d(), g0Var.R().e())) {
                return null;
            }
            n nVar = new n(kVar, g0Var.R(), gVar, null, 8, null);
            kVar.a().e().a(nVar);
            return nVar;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + gVar + "\nClassId: " + bVar + "\nfindKotlinClass(JavaClass) = " + m50.w.a(kVar.a().j(), gVar, g0Var.m0()) + "\nfindKotlinClass(ClassId) = " + m50.w.b(kVar.a().j(), bVar, g0Var.m0()) + '\n');
    }

    private final p40.e j0(t50.f fVar, k50.g gVar) {
        if (!t50.h.f71109a.a(fVar)) {
            return null;
        }
        Set<String> setInvoke = this.f34530p.invoke();
        if (gVar != null || setInvoke == null || setInvoke.contains(fVar.b())) {
            return this.f34531q.invoke(new a(fVar, gVar));
        }
        return null;
    }

    private final q50.c m0() {
        return L().a().b().f().g().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set o0(g50.k kVar, g0 g0Var) {
        return kVar.a().d().c(g0Var.R().e());
    }

    private final b p0(m50.x xVar) {
        if (xVar == null) {
            return b.C0483b.f34535a;
        }
        if (xVar.e().c() != a.EnumC0778a.CLASS) {
            return b.c.f34536a;
        }
        p40.e eVarN = L().a().b().n(xVar);
        return eVarN != null ? new b.a(eVarN) : b.C0483b.f34535a;
    }

    @Override // h50.t0
    protected void B(Collection<f1> result, t50.f name) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(name, "name");
    }

    @Override // h50.t0
    protected Set<t50.f> D(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        return kotlin.collections.a1.d();
    }

    @Override // h50.t0, d60.l, d60.k
    public Collection<p40.y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return kotlin.collections.u.n();
    }

    @Override // h50.t0, d60.l, d60.n
    public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        d.a aVar = d60.d.f23239c;
        if (!kindFilter.a(aVar.e() | aVar.c())) {
            return kotlin.collections.u.n();
        }
        Collection<p40.m> collectionInvoke = K().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            p40.m mVar = (p40.m) obj;
            if (mVar instanceof p40.e) {
                t50.f name = ((p40.e) mVar).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final p40.e k0(k50.g javaClass) {
        kotlin.jvm.internal.s.i(javaClass, "javaClass");
        return j0(javaClass.getName(), javaClass);
    }

    @Override // d60.l, d60.n
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public p40.e g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return j0(name, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h50.t0
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public d0 R() {
        return this.f34529o;
    }

    @Override // h50.t0
    protected Set<t50.f> v(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        if (!kindFilter.a(d60.d.f23239c.e())) {
            return kotlin.collections.a1.d();
        }
        Set<String> setInvoke = this.f34530p.invoke();
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(t50.f.i((String) it.next()));
            }
            return hashSet;
        }
        k50.u uVar = this.f34528n;
        if (lVar == null) {
            lVar = u60.i.k();
        }
        Collection<k50.g> collectionG = uVar.G(lVar);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k50.g gVar : collectionG) {
            t50.f name = gVar.J() == k50.d0.SOURCE ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // h50.t0
    protected Set<t50.f> x(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        return kotlin.collections.a1.d();
    }

    @Override // h50.t0
    protected c z() {
        return c.a.f34505a;
    }
}
