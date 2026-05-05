package d60;

import d60.k;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.d0;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: ChainedMemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23233d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k[] f23235c;

    /* JADX INFO: compiled from: ChainedMemberScope.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String debugName, Iterable<? extends k> scopes) {
            kotlin.jvm.internal.s.i(debugName, "debugName");
            kotlin.jvm.internal.s.i(scopes, "scopes");
            u60.j jVar = new u60.j();
            for (k kVar : scopes) {
                if (kVar != k.b.f23280b) {
                    if (kVar instanceof b) {
                        kotlin.collections.u.F(jVar, ((b) kVar).f23235c);
                    } else {
                        jVar.add(kVar);
                    }
                }
            }
            return b(debugName, jVar);
        }

        public final k b(String debugName, List<? extends k> scopes) {
            kotlin.jvm.internal.s.i(debugName, "debugName");
            kotlin.jvm.internal.s.i(scopes, "scopes");
            int size = scopes.size();
            return size != 0 ? size != 1 ? new b(debugName, (k[]) scopes.toArray(new k[0]), null) : scopes.get(0) : k.b.f23280b;
        }

        private a() {
        }
    }

    public /* synthetic */ b(String str, k[] kVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVarArr);
    }

    @Override // d60.k
    public Set<t50.f> a() {
        k[] kVarArr = this.f23235c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            kotlin.collections.u.D(linkedHashSet, kVar.a());
        }
        return linkedHashSet;
    }

    @Override // d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        k[] kVarArr = this.f23235c;
        int length = kVarArr.length;
        if (length == 0) {
            return kotlin.collections.u.n();
        }
        if (length == 1) {
            return kVarArr[0].b(name, location);
        }
        Collection<f1> collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = t60.a.a(collectionA, kVar.b(name, location));
        }
        return collectionA == null ? a1.d() : collectionA;
    }

    @Override // d60.k
    public Collection<y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        k[] kVarArr = this.f23235c;
        int length = kVarArr.length;
        if (length == 0) {
            return kotlin.collections.u.n();
        }
        if (length == 1) {
            return kVarArr[0].c(name, location);
        }
        Collection<y0> collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = t60.a.a(collectionA, kVar.c(name, location));
        }
        return collectionA == null ? a1.d() : collectionA;
    }

    @Override // d60.k
    public Set<t50.f> d() {
        k[] kVarArr = this.f23235c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            kotlin.collections.u.D(linkedHashSet, kVar.d());
        }
        return linkedHashSet;
    }

    @Override // d60.n
    public Collection<p40.m> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        k[] kVarArr = this.f23235c;
        int length = kVarArr.length;
        if (length == 0) {
            return kotlin.collections.u.n();
        }
        if (length == 1) {
            return kVarArr[0].e(kindFilter, nameFilter);
        }
        Collection<p40.m> collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = t60.a.a(collectionA, kVar.e(kindFilter, nameFilter));
        }
        return collectionA == null ? a1.d() : collectionA;
    }

    @Override // d60.k
    public Set<t50.f> f() {
        return m.a(kotlin.collections.n.X(this.f23235c));
    }

    @Override // d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        p40.h hVar = null;
        for (k kVar : this.f23235c) {
            p40.h hVarG = kVar.g(name, location);
            if (hVarG != null) {
                if (!(hVarG instanceof p40.i) || !((d0) hVarG).g0()) {
                    return hVarG;
                }
                if (hVar == null) {
                    hVar = hVarG;
                }
            }
        }
        return hVar;
    }

    public String toString() {
        return this.f23234b;
    }

    private b(String str, k[] kVarArr) {
        this.f23234b = str;
        this.f23235c = kVarArr;
    }
}
