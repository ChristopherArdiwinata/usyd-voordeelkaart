package o40;

import java.util.Collection;
import kotlin.collections.a1;

/* JADX INFO: compiled from: JavaToKotlinClassMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f56170a = new d();

    private d() {
    }

    public static /* synthetic */ p40.e f(d dVar, t50.c cVar, m40.j jVar, Integer num, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        return dVar.e(cVar, jVar, num);
    }

    public final p40.e a(p40.e mutable) {
        kotlin.jvm.internal.s.i(mutable, "mutable");
        t50.c cVarO = c.f56150a.o(w50.i.m(mutable));
        if (cVarO != null) {
            p40.e eVarP = a60.e.m(mutable).p(cVarO);
            kotlin.jvm.internal.s.h(eVarP, "getBuiltInClassByFqName(...)");
            return eVarP;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    public final p40.e b(p40.e readOnly) {
        kotlin.jvm.internal.s.i(readOnly, "readOnly");
        t50.c cVarP = c.f56150a.p(w50.i.m(readOnly));
        if (cVarP != null) {
            p40.e eVarP = a60.e.m(readOnly).p(cVarP);
            kotlin.jvm.internal.s.h(eVarP, "getBuiltInClassByFqName(...)");
            return eVarP;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    public final boolean c(p40.e mutable) {
        kotlin.jvm.internal.s.i(mutable, "mutable");
        return c.f56150a.k(w50.i.m(mutable));
    }

    public final boolean d(p40.e readOnly) {
        kotlin.jvm.internal.s.i(readOnly, "readOnly");
        return c.f56150a.l(w50.i.m(readOnly));
    }

    public final p40.e e(t50.c fqName, m40.j builtIns, Integer num) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        t50.b bVarM = (num == null || !kotlin.jvm.internal.s.e(fqName, c.f56150a.h())) ? c.f56150a.m(fqName) : m40.p.a(num.intValue());
        if (bVarM != null) {
            return builtIns.p(bVarM.a());
        }
        return null;
    }

    public final Collection<p40.e> g(t50.c fqName, m40.j builtIns) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        p40.e eVarF = f(this, fqName, builtIns, null, 4, null);
        if (eVarF == null) {
            return a1.d();
        }
        t50.c cVarP = c.f56150a.p(a60.e.p(eVarF));
        if (cVarP == null) {
            return a1.c(eVarF);
        }
        p40.e eVarP = builtIns.p(cVarP);
        kotlin.jvm.internal.s.h(eVarP, "getBuiltInClassByFqName(...)");
        return kotlin.collections.u.q(eVarF, eVarP);
    }
}
