package p40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection<n0> f60938a;

    /* JADX WARN: Multi-variable type inference failed */
    public r0(Collection<? extends n0> packageFragments) {
        kotlin.jvm.internal.s.i(packageFragments, "packageFragments");
        this.f60938a = packageFragments;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t50.c f(n0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(t50.c cVar, t50.c it) {
        kotlin.jvm.internal.s.i(it, "it");
        return !it.c() && kotlin.jvm.internal.s.e(it.d(), cVar);
    }

    @Override // p40.t0
    public boolean a(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        Collection<n0> collection = this.f60938a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.s.e(((n0) it.next()).e(), fqName)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p40.t0
    public void b(t50.c fqName, Collection<n0> packageFragments) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(packageFragments, "packageFragments");
        for (Object obj : this.f60938a) {
            if (kotlin.jvm.internal.s.e(((n0) obj).e(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // p40.o0
    @l30.e
    public List<n0> c(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        Collection<n0> collection = this.f60938a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (kotlin.jvm.internal.s.e(((n0) obj).e(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p40.o0
    public Collection<t50.c> n(t50.c fqName, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return w60.k.Z(w60.k.G(w60.k.R(kotlin.collections.u.e0(this.f60938a), p0.f60935a), new q0(fqName)));
    }
}
