package g50;

import d50.t;
import g50.p;
import h50.d0;
import java.util.Collection;
import java.util.List;
import k50.u;
import kotlin.jvm.internal.s;
import p40.n0;
import p40.t0;

/* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f31294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j60.a<t50.c, d0> f31295b;

    public j(d components) {
        s.i(components, "components");
        k kVar = new k(components, p.a.f31307a, l30.n.c(null));
        this.f31294a = kVar;
        this.f31295b = kVar.e().b();
    }

    private final d0 e(t50.c cVar) {
        u uVarA = t.a(this.f31294a.a().d(), cVar, false, 2, null);
        if (uVarA == null) {
            return null;
        }
        return this.f31295b.a(cVar, new i(this, uVarA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 f(j jVar, u uVar) {
        return new d0(jVar.f31294a, uVar);
    }

    @Override // p40.t0
    public boolean a(t50.c fqName) {
        s.i(fqName, "fqName");
        return t.a(this.f31294a.a().d(), fqName, false, 2, null) == null;
    }

    @Override // p40.t0
    public void b(t50.c fqName, Collection<n0> packageFragments) {
        s.i(fqName, "fqName");
        s.i(packageFragments, "packageFragments");
        u60.a.a(packageFragments, e(fqName));
    }

    @Override // p40.o0
    @l30.e
    public List<d0> c(t50.c fqName) {
        s.i(fqName, "fqName");
        return kotlin.collections.u.r(e(fqName));
    }

    @Override // p40.o0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List<t50.c> n(t50.c fqName, z30.l<? super t50.f, Boolean> nameFilter) {
        s.i(fqName, "fqName");
        s.i(nameFilter, "nameFilter");
        d0 d0VarE = e(fqName);
        List<t50.c> listP0 = d0VarE != null ? d0VarE.P0() : null;
        return listP0 == null ? kotlin.collections.u.n() : listP0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f31294a.a().m();
    }
}
