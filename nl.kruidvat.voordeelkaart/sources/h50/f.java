package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p40.f1;

/* JADX INFO: compiled from: JvmPackageScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements d60.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f34520f = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(f.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g50.k f34521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f34522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f34523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.i f34524e;

    public f(g50.k c11, k50.u jPackage, d0 packageFragment) {
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(jPackage, "jPackage");
        kotlin.jvm.internal.s.i(packageFragment, "packageFragment");
        this.f34521b = c11;
        this.f34522c = packageFragment;
        this.f34523d = new g0(c11, jPackage, packageFragment);
        this.f34524e = c11.e().f(new e(this));
    }

    private final d60.k[] j() {
        return (d60.k[]) j60.m.a(this.f34524e, this, f34520f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d60.k[] k(f fVar) {
        Collection<m50.x> collectionValues = fVar.f34522c.N0().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            d60.k kVarC = fVar.f34521b.a().b().c(fVar.f34522c, (m50.x) it.next());
            if (kVarC != null) {
                arrayList.add(kVarC);
            }
        }
        return (d60.k[]) t60.a.b(arrayList).toArray(new d60.k[0]);
    }

    @Override // d60.k
    public Set<t50.f> a() {
        d60.k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (d60.k kVar : kVarArrJ) {
            kotlin.collections.u.D(linkedHashSet, kVar.a());
        }
        linkedHashSet.addAll(this.f34523d.a());
        return linkedHashSet;
    }

    @Override // d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        l(name, location);
        g0 g0Var = this.f34523d;
        d60.k[] kVarArrJ = j();
        Collection<? extends f1> collectionB = g0Var.b(name, location);
        int length = kVarArrJ.length;
        int i11 = 0;
        Collection collection = collectionB;
        while (i11 < length) {
            Collection collectionA = t60.a.a(collection, kVarArrJ[i11].b(name, location));
            i11++;
            collection = collectionA;
        }
        return collection == null ? kotlin.collections.a1.d() : collection;
    }

    @Override // d60.k
    public Collection<p40.y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        l(name, location);
        g0 g0Var = this.f34523d;
        d60.k[] kVarArrJ = j();
        Collection<? extends p40.y0> collectionC = g0Var.c(name, location);
        int length = kVarArrJ.length;
        int i11 = 0;
        Collection collection = collectionC;
        while (i11 < length) {
            Collection collectionA = t60.a.a(collection, kVarArrJ[i11].c(name, location));
            i11++;
            collection = collectionA;
        }
        return collection == null ? kotlin.collections.a1.d() : collection;
    }

    @Override // d60.k
    public Set<t50.f> d() {
        d60.k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (d60.k kVar : kVarArrJ) {
            kotlin.collections.u.D(linkedHashSet, kVar.d());
        }
        linkedHashSet.addAll(this.f34523d.d());
        return linkedHashSet;
    }

    @Override // d60.n
    public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        g0 g0Var = this.f34523d;
        d60.k[] kVarArrJ = j();
        Collection<p40.m> collectionE = g0Var.e(kindFilter, nameFilter);
        for (d60.k kVar : kVarArrJ) {
            collectionE = t60.a.a(collectionE, kVar.e(kindFilter, nameFilter));
        }
        return collectionE == null ? kotlin.collections.a1.d() : collectionE;
    }

    @Override // d60.k
    public Set<t50.f> f() {
        Set<t50.f> setA = d60.m.a(kotlin.collections.n.X(j()));
        if (setA == null) {
            return null;
        }
        setA.addAll(this.f34523d.f());
        return setA;
    }

    @Override // d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        l(name, location);
        p40.e eVarL0 = this.f34523d.g(name, location);
        if (eVarL0 != null) {
            return eVarL0;
        }
        p40.h hVar = null;
        for (d60.k kVar : j()) {
            p40.h hVarG = kVar.g(name, location);
            if (hVarG != null) {
                if (!(hVarG instanceof p40.i) || !((p40.d0) hVarG).g0()) {
                    return hVarG;
                }
                if (hVar == null) {
                    hVar = hVarG;
                }
            }
        }
        return hVar;
    }

    public final g0 i() {
        return this.f34523d;
    }

    public void l(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        w40.a.b(this.f34521b.a().l(), location, this.f34522c, name);
    }

    public String toString() {
        return "scope for " + this.f34522c;
    }
}
