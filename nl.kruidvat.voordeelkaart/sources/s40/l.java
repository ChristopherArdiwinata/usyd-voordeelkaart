package s40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CompositePackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements p40.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p40.o0> f67194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f67195b;

    /* JADX WARN: Multi-variable type inference failed */
    public l(List<? extends p40.o0> providers, String debugName) {
        kotlin.jvm.internal.s.i(providers, "providers");
        kotlin.jvm.internal.s.i(debugName, "debugName");
        this.f67194a = providers;
        this.f67195b = debugName;
        providers.size();
        kotlin.collections.u.p1(providers).size();
    }

    @Override // p40.t0
    public boolean a(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        List<p40.o0> list = this.f67194a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!p40.s0.b((p40.o0) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p40.t0
    public void b(t50.c fqName, Collection<p40.n0> packageFragments) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(packageFragments, "packageFragments");
        Iterator<p40.o0> it = this.f67194a.iterator();
        while (it.hasNext()) {
            p40.s0.a(it.next(), fqName, packageFragments);
        }
    }

    @Override // p40.o0
    @l30.e
    public List<p40.n0> c(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<p40.o0> it = this.f67194a.iterator();
        while (it.hasNext()) {
            p40.s0.a(it.next(), fqName, arrayList);
        }
        return kotlin.collections.u.k1(arrayList);
    }

    @Override // p40.o0
    public Collection<t50.c> n(t50.c fqName, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<p40.o0> it = this.f67194a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().n(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f67195b;
    }
}
