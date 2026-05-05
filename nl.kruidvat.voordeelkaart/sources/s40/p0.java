package s40;

import d60.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.a1;

/* JADX INFO: compiled from: SubpackagesScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public class p0 extends d60.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.h0 f67205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t50.c f67206c;

    public p0(p40.h0 moduleDescriptor, t50.c fqName) {
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        this.f67205b = moduleDescriptor;
        this.f67206c = fqName;
    }

    @Override // d60.l, d60.n
    public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        if (!kindFilter.a(d60.d.f23239c.f())) {
            return kotlin.collections.u.n();
        }
        if (this.f67206c.c() && kindFilter.l().contains(c.b.f23238a)) {
            return kotlin.collections.u.n();
        }
        Collection<t50.c> collectionN = this.f67205b.n(this.f67206c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionN.size());
        Iterator<t50.c> it = collectionN.iterator();
        while (it.hasNext()) {
            t50.f fVarF = it.next().f();
            if (nameFilter.invoke(fVarF).booleanValue()) {
                u60.a.a(arrayList, h(fVarF));
            }
        }
        return arrayList;
    }

    @Override // d60.l, d60.k
    public Set<t50.f> f() {
        return a1.d();
    }

    protected final p40.u0 h(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        if (name.j()) {
            return null;
        }
        p40.u0 u0VarP0 = this.f67205b.p0(this.f67206c.b(name));
        if (u0VarP0.isEmpty()) {
            return null;
        }
        return u0VarP0;
    }

    public String toString() {
        return "subpackages of " + this.f67206c + " from " + this.f67205b;
    }
}
