package d60;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: MemberScopeImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l implements k {
    @Override // d60.k
    public Set<t50.f> a() {
        Collection<p40.m> collectionE = e(d.f23258v, u60.i.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof f1) {
                t50.f name = ((f1) obj).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // d60.k
    public Collection<? extends f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return kotlin.collections.u.n();
    }

    @Override // d60.k
    public Collection<? extends y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return kotlin.collections.u.n();
    }

    @Override // d60.k
    public Set<t50.f> d() {
        Collection<p40.m> collectionE = e(d.f23259w, u60.i.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof f1) {
                t50.f name = ((f1) obj).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // d60.n
    public Collection<p40.m> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return kotlin.collections.u.n();
    }

    @Override // d60.k
    public Set<t50.f> f() {
        return null;
    }

    @Override // d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return null;
    }
}
