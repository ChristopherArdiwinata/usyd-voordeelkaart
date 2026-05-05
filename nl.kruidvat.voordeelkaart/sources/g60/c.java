package g60;

import java.util.Collection;
import java.util.List;
import kotlin.collections.a1;

/* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements p40.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j60.n f31315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f31316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.h0 f31317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected n f31318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.h<t50.c, p40.n0> f31319e;

    public c(j60.n storageManager, a0 finder, p40.h0 moduleDescriptor) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(finder, "finder");
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        this.f31315a = storageManager;
        this.f31316b = finder;
        this.f31317c = moduleDescriptor;
        this.f31319e = storageManager.i(new b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.n0 f(c cVar, t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        r rVarE = cVar.e(fqName);
        if (rVarE == null) {
            return null;
        }
        rVarE.K0(cVar.g());
        return rVarE;
    }

    @Override // p40.t0
    public boolean a(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return (this.f31319e.x(fqName) ? (p40.n0) this.f31319e.invoke(fqName) : e(fqName)) == null;
    }

    @Override // p40.t0
    public void b(t50.c fqName, Collection<p40.n0> packageFragments) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(packageFragments, "packageFragments");
        u60.a.a(packageFragments, this.f31319e.invoke(fqName));
    }

    @Override // p40.o0
    @l30.e
    public List<p40.n0> c(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return kotlin.collections.u.r(this.f31319e.invoke(fqName));
    }

    protected abstract r e(t50.c cVar);

    protected final n g() {
        n nVar = this.f31318d;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.s.y("components");
        return null;
    }

    protected final a0 h() {
        return this.f31316b;
    }

    protected final p40.h0 i() {
        return this.f31317c;
    }

    protected final j60.n j() {
        return this.f31315a;
    }

    protected final void k(n nVar) {
        kotlin.jvm.internal.s.i(nVar, "<set-?>");
        this.f31318d = nVar;
    }

    @Override // p40.o0
    public Collection<t50.c> n(t50.c fqName, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return a1.d();
    }
}
