package d60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p40.k1;

/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f23273b;

    public g(k workerScope) {
        kotlin.jvm.internal.s.i(workerScope, "workerScope");
        this.f23273b = workerScope;
    }

    @Override // d60.l, d60.k
    public Set<t50.f> a() {
        return this.f23273b.a();
    }

    @Override // d60.l, d60.k
    public Set<t50.f> d() {
        return this.f23273b.d();
    }

    @Override // d60.l, d60.k
    public Set<t50.f> f() {
        return this.f23273b.f();
    }

    @Override // d60.l, d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        p40.h hVarG = this.f23273b.g(name, location);
        if (hVarG != null) {
            p40.e eVar = hVarG instanceof p40.e ? (p40.e) hVarG : null;
            if (eVar != null) {
                return eVar;
            }
            if (hVarG instanceof k1) {
                return (k1) hVarG;
            }
        }
        return null;
    }

    @Override // d60.l, d60.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<p40.h> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        d dVarN = kindFilter.n(d.f23239c.c());
        if (dVarN == null) {
            return kotlin.collections.u.n();
        }
        Collection<p40.m> collectionE = this.f23273b.e(dVarN, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionE) {
            if (obj instanceof p40.i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f23273b;
    }
}
