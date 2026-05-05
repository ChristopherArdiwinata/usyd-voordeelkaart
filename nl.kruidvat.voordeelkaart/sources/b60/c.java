package b60;

import d60.k;
import g50.j;
import h50.d0;
import k50.g;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.h;

/* JADX INFO: compiled from: JavaDescriptorResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f9816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e50.j f9817b;

    public c(j packageFragmentProvider, e50.j javaResolverCache) {
        s.i(packageFragmentProvider, "packageFragmentProvider");
        s.i(javaResolverCache, "javaResolverCache");
        this.f9816a = packageFragmentProvider;
        this.f9817b = javaResolverCache;
    }

    public final j a() {
        return this.f9816a;
    }

    public final p40.e b(g javaClass) {
        d0 d0Var;
        s.i(javaClass, "javaClass");
        t50.c cVarE = javaClass.e();
        if (cVarE != null && javaClass.J() == k50.d0.SOURCE) {
            return this.f9817b.a(cVarE);
        }
        g gVarN = javaClass.n();
        if (gVarN == null) {
            if (cVarE == null || (d0Var = (d0) u.u0(this.f9816a.c(cVarE.d()))) == null) {
                return null;
            }
            return d0Var.M0(javaClass);
        }
        p40.e eVarB = b(gVarN);
        k kVarR = eVarB != null ? eVarB.R() : null;
        h hVarG = kVarR != null ? kVarR.g(javaClass.getName(), x40.d.FROM_JAVA_LOADER) : null;
        if (hVarG instanceof p40.e) {
            return (p40.e) hVarG;
        }
        return null;
    }
}
