package w50;

import java.util.Collection;
import k60.x1;
import l60.g;
import p40.b;
import p40.d0;
import p40.g1;
import p40.l1;
import p40.n0;
import w50.o;

/* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f83011a = new g();

    private g() {
    }

    public static /* synthetic */ boolean f(g gVar, p40.a aVar, p40.a aVar2, boolean z11, boolean z12, boolean z13, l60.g gVar2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        boolean z14 = z12;
        if ((i11 & 16) != 0) {
            z13 = false;
        }
        return gVar.e(aVar, aVar2, z11, z14, z13, gVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(p40.m mVar, p40.m mVar2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(boolean z11, p40.a aVar, p40.a aVar2, x1 c12, x1 c22) {
        kotlin.jvm.internal.s.i(c12, "c1");
        kotlin.jvm.internal.s.i(c22, "c2");
        if (kotlin.jvm.internal.s.e(c12, c22)) {
            return true;
        }
        p40.h hVarH = c12.h();
        p40.h hVarH2 = c22.h();
        if ((hVarH instanceof l1) && (hVarH2 instanceof l1)) {
            return f83011a.n((l1) hVarH, (l1) hVarH2, z11, new f(aVar, aVar2));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(p40.a aVar, p40.a aVar2, p40.m mVar, p40.m mVar2) {
        return kotlin.jvm.internal.s.e(mVar, aVar) && kotlin.jvm.internal.s.e(mVar2, aVar2);
    }

    private final boolean j(p40.e eVar, p40.e eVar2) {
        return kotlin.jvm.internal.s.e(eVar.j(), eVar2.j());
    }

    public static /* synthetic */ boolean l(g gVar, p40.m mVar, p40.m mVar2, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        return gVar.k(mVar, mVar2, z11, z12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean o(g gVar, l1 l1Var, l1 l1Var2, boolean z11, z30.p pVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            pVar = c.f83004a;
        }
        return gVar.n(l1Var, l1Var2, z11, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(p40.m mVar, p40.m mVar2) {
        return false;
    }

    private final boolean q(p40.m mVar, p40.m mVar2, z30.p<? super p40.m, ? super p40.m, Boolean> pVar, boolean z11) {
        p40.m mVarB = mVar.b();
        p40.m mVarB2 = mVar2.b();
        return ((mVarB instanceof p40.b) || (mVarB2 instanceof p40.b)) ? pVar.invoke(mVarB, mVarB2).booleanValue() : l(this, mVarB, mVarB2, z11, false, 8, null);
    }

    private final g1 r(p40.a aVar) {
        while (aVar instanceof p40.b) {
            p40.b bVar = (p40.b) aVar;
            if (bVar.getKind() != b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends p40.b> collectionD = bVar.d();
            kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
            aVar = (p40.b) kotlin.collections.u.U0(collectionD);
            if (aVar == null) {
                return null;
            }
        }
        return aVar.g();
    }

    public final boolean e(p40.a a11, p40.a b11, boolean z11, boolean z12, boolean z13, l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (kotlin.jvm.internal.s.e(a11, b11)) {
            return true;
        }
        if (!kotlin.jvm.internal.s.e(a11.getName(), b11.getName())) {
            return false;
        }
        if (z12 && (a11 instanceof d0) && (b11 instanceof d0) && ((d0) a11).g0() != ((d0) b11).g0()) {
            return false;
        }
        if ((kotlin.jvm.internal.s.e(a11.b(), b11.b()) && (!z11 || !kotlin.jvm.internal.s.e(r(a11), r(b11)))) || i.E(a11) || i.E(b11) || !q(a11, b11, d.f83005a, z11)) {
            return false;
        }
        o oVarI = o.i(kotlinTypeRefiner, new e(z11, a11, b11));
        kotlin.jvm.internal.s.h(oVarI, "create(...)");
        o.i.a aVarC = oVarI.E(a11, b11, null, !z13).c();
        o.i.a aVar = o.i.a.OVERRIDABLE;
        return aVarC == aVar && oVarI.E(b11, a11, null, z13 ^ true).c() == aVar;
    }

    public final boolean k(p40.m mVar, p40.m mVar2, boolean z11, boolean z12) {
        return ((mVar instanceof p40.e) && (mVar2 instanceof p40.e)) ? j((p40.e) mVar, (p40.e) mVar2) : ((mVar instanceof l1) && (mVar2 instanceof l1)) ? o(this, (l1) mVar, (l1) mVar2, z11, null, 8, null) : ((mVar instanceof p40.a) && (mVar2 instanceof p40.a)) ? f(this, (p40.a) mVar, (p40.a) mVar2, z11, z12, false, g.a.f46346a, 16, null) : ((mVar instanceof n0) && (mVar2 instanceof n0)) ? kotlin.jvm.internal.s.e(((n0) mVar).e(), ((n0) mVar2).e()) : kotlin.jvm.internal.s.e(mVar, mVar2);
    }

    public final boolean m(l1 a11, l1 b11, boolean z11) {
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        return o(this, a11, b11, z11, null, 8, null);
    }

    public final boolean n(l1 a11, l1 b11, boolean z11, z30.p<? super p40.m, ? super p40.m, Boolean> equivalentCallables) {
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        kotlin.jvm.internal.s.i(equivalentCallables, "equivalentCallables");
        if (kotlin.jvm.internal.s.e(a11, b11)) {
            return true;
        }
        return !kotlin.jvm.internal.s.e(a11.b(), b11.b()) && q(a11, b11, equivalentCallables, z11) && a11.getIndex() == b11.getIndex();
    }
}
