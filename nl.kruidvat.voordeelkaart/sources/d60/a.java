package d60;

import java.util.Collection;
import java.util.Set;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: AbstractScopeAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements k {
    @Override // d60.k
    public Set<t50.f> a() {
        return i().a();
    }

    @Override // d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return i().b(name, location);
    }

    @Override // d60.k
    public Collection<y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return i().c(name, location);
    }

    @Override // d60.k
    public Set<t50.f> d() {
        return i().d();
    }

    @Override // d60.n
    public Collection<p40.m> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return i().e(kindFilter, nameFilter);
    }

    @Override // d60.k
    public Set<t50.f> f() {
        return i().f();
    }

    @Override // d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return i().g(name, location);
    }

    public final k h() {
        if (!(i() instanceof a)) {
            return i();
        }
        k kVarI = i();
        kotlin.jvm.internal.s.g(kVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) kVarI).h();
    }

    protected abstract k i();
}
