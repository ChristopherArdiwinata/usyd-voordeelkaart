package d60;

import d60.n;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import k60.g2;
import k60.i2;
import p40.f1;
import p40.i1;
import p40.y0;

/* JADX INFO: compiled from: SubstitutingScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f23290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l30.m f23291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i2 f23292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<p40.m, p40.m> f23293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l30.m f23294f;

    public t(k workerScope, i2 givenSubstitutor) {
        kotlin.jvm.internal.s.i(workerScope, "workerScope");
        kotlin.jvm.internal.s.i(givenSubstitutor, "givenSubstitutor");
        this.f23290b = workerScope;
        this.f23291c = l30.n.b(new r(givenSubstitutor));
        g2 g2VarK = givenSubstitutor.k();
        kotlin.jvm.internal.s.h(g2VarK, "getSubstitution(...)");
        this.f23292d = x50.e.h(g2VarK, false, 1, null).c();
        this.f23294f = l30.n.b(new s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection h(t tVar) {
        return tVar.l(n.a.a(tVar.f23290b, null, null, 3, null));
    }

    private final Collection<p40.m> k() {
        return (Collection) this.f23294f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <D extends p40.m> Collection<D> l(Collection<? extends D> collection) {
        if (this.f23292d.l() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetG = u60.a.g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetG.add(m((p40.m) it.next()));
        }
        return linkedHashSetG;
    }

    private final <D extends p40.m> D m(D d11) {
        if (this.f23292d.l()) {
            return d11;
        }
        if (this.f23293e == null) {
            this.f23293e = new HashMap();
        }
        Map<p40.m, p40.m> map = this.f23293e;
        kotlin.jvm.internal.s.f(map);
        p40.m mVarC = map.get(d11);
        if (mVarC == null) {
            if (!(d11 instanceof i1)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d11).toString());
            }
            mVarC = ((i1) d11).c(this.f23292d);
            if (mVarC == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d11 + " substitution fails");
            }
            map.put(d11, mVarC);
        }
        D d12 = (D) mVarC;
        kotlin.jvm.internal.s.g(d12, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return d12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i2 n(i2 i2Var) {
        return i2Var.k().c();
    }

    @Override // d60.k
    public Set<t50.f> a() {
        return this.f23290b.a();
    }

    @Override // d60.k
    public Collection<? extends f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return l(this.f23290b.b(name, location));
    }

    @Override // d60.k
    public Collection<? extends y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return l(this.f23290b.c(name, location));
    }

    @Override // d60.k
    public Set<t50.f> d() {
        return this.f23290b.d();
    }

    @Override // d60.n
    public Collection<p40.m> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return k();
    }

    @Override // d60.k
    public Set<t50.f> f() {
        return this.f23290b.f();
    }

    @Override // d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        p40.h hVarG = this.f23290b.g(name, location);
        if (hVarG != null) {
            return (p40.h) m(hVarG);
        }
        return null;
    }
}
