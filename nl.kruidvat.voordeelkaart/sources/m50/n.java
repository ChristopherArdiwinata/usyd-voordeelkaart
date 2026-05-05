package m50;

import i60.m0;
import i60.t0;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import n50.a;
import p40.n0;

/* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f49413b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<a.EnumC0778a> f49414c = a1.c(a.EnumC0778a.CLASS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<a.EnumC0778a> f49415d = a1.i(a.EnumC0778a.FILE_FACADE, a.EnumC0778a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final q50.c f49416e = new q50.c(1, 1, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final q50.c f49417f = new q50.c(1, 1, 11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final q50.c f49418g = new q50.c(1, 1, 13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g60.n f49419a;

    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q50.c a() {
            return n.f49418g;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection d() {
        return kotlin.collections.u.n();
    }

    private final i60.r e(x xVar) {
        return f().g().e() ? i60.r.STABLE : xVar.e().j() ? i60.r.UNSTABLE : i60.r.STABLE;
    }

    private final g60.y<q50.c> g(x xVar) {
        if (i() || xVar.e().d().h(h())) {
            return null;
        }
        return new g60.y<>(xVar.e().d(), q50.c.f62502i, h(), h().k(xVar.e().d().j()), xVar.b());
    }

    private final q50.c h() {
        return f().g().d();
    }

    private final boolean i() {
        return f().g().f();
    }

    private final boolean j(x xVar) {
        return !f().g().b() && xVar.e().i() && kotlin.jvm.internal.s.e(xVar.e().d(), f49417f);
    }

    private final boolean k(x xVar) {
        return (f().g().g() && (xVar.e().i() || kotlin.jvm.internal.s.e(xVar.e().d(), f49416e))) || j(xVar);
    }

    private final String[] m(x xVar, Set<? extends a.EnumC0778a> set) {
        n50.a aVarE = xVar.e();
        String[] strArrA = aVarE.a();
        if (strArrA == null) {
            strArrA = aVarE.b();
        }
        if (strArrA == null || !set.contains(aVarE.c())) {
            return null;
        }
        return strArrA;
    }

    public final d60.k c(n0 descriptor, x kotlinClass) {
        String[] strArrG;
        l30.s<s50.e, o50.m> sVarM;
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(kotlinClass, "kotlinClass");
        String[] strArrM = m(kotlinClass, f49415d);
        if (strArrM == null || (strArrG = kotlinClass.e().g()) == null) {
            return null;
        }
        try {
            try {
                sVarM = s50.h.m(strArrM, strArrG);
            } catch (InvalidProtocolBufferException e11) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.b(), e11);
            }
        } catch (Throwable th2) {
            if (i() || kotlinClass.e().d().h(h())) {
                throw th2;
            }
            sVarM = null;
        }
        if (sVarM == null) {
            return null;
        }
        s50.e eVarA = sVarM.a();
        o50.m mVarB = sVarM.b();
        r rVar = new r(kotlinClass, mVarB, eVarA, g(kotlinClass), k(kotlinClass), e(kotlinClass));
        return new m0(descriptor, mVarB, eVarA, kotlinClass.e().d(), rVar, f(), "scope for " + rVar + " in " + descriptor, m.f49412a);
    }

    public final g60.n f() {
        g60.n nVar = this.f49419a;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.s.y("components");
        return null;
    }

    public final g60.i l(x kotlinClass) {
        String[] strArrG;
        l30.s<s50.e, o50.c> sVarI;
        kotlin.jvm.internal.s.i(kotlinClass, "kotlinClass");
        String[] strArrM = m(kotlinClass, f49414c);
        if (strArrM == null || (strArrG = kotlinClass.e().g()) == null) {
            return null;
        }
        try {
            try {
                sVarI = s50.h.i(strArrM, strArrG);
            } catch (InvalidProtocolBufferException e11) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.b(), e11);
            }
        } catch (Throwable th2) {
            if (i() || kotlinClass.e().d().h(h())) {
                throw th2;
            }
            sVarI = null;
        }
        if (sVarI == null) {
            return null;
        }
        return new g60.i(sVarI.a(), sVarI.b(), kotlinClass.e().d(), new z(kotlinClass, g(kotlinClass), new t0(k(kotlinClass), null, 2, null), e(kotlinClass)));
    }

    public final p40.e n(x kotlinClass) {
        kotlin.jvm.internal.s.i(kotlinClass, "kotlinClass");
        g60.i iVarL = l(kotlinClass);
        if (iVarL == null) {
            return null;
        }
        return f().f().e(kotlinClass.a(), iVarL);
    }

    public final void o(g60.n nVar) {
        kotlin.jvm.internal.s.i(nVar, "<set-?>");
        this.f49419a = nVar;
    }

    public final void p(k components) {
        kotlin.jvm.internal.s.i(components, "components");
        o(components.a());
    }
}
