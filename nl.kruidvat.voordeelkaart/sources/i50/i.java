package i50;

import java.util.ArrayList;
import java.util.List;
import k60.c2;
import k60.d2;
import k60.e1;
import k60.f2;
import k60.g2;
import k60.h0;
import k60.k2;
import k60.n0;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.w0;
import k60.x0;
import k60.x1;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.s;
import l30.z;
import m60.l;
import p40.l1;

/* JADX INFO: compiled from: RawSubstitution.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends g2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f36597e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i50.a f36598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final i50.a f36599g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f36600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c2 f36601d;

    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        k2 k2Var = k2.COMMON;
        f36598f = b.b(k2Var, false, true, null, 5, null).l(c.FLEXIBLE_LOWER_BOUND);
        f36599g = b.b(k2Var, false, true, null, 5, null).l(c.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(c2 c2Var) {
        g gVar = new g();
        this.f36600c = gVar;
        if (c2Var == null) {
            c2Var = new c2(gVar, null, 2, 0 == true ? 1 : 0);
        }
        this.f36601d = c2Var;
    }

    private final s<e1, Boolean> j(e1 e1Var, p40.e eVar, i50.a aVar) {
        if (e1Var.M0().getParameters().isEmpty()) {
            return z.a(e1Var, Boolean.FALSE);
        }
        if (m40.j.d0(e1Var)) {
            d2 d2Var = e1Var.K0().get(0);
            p2 p2VarB = d2Var.b();
            t0 type = d2Var.getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            return z.a(w0.k(e1Var.L0(), e1Var.M0(), u.e(new f2(p2VarB, l(type, aVar))), e1Var.N0(), null, 16, null), Boolean.FALSE);
        }
        if (x0.a(e1Var)) {
            return z.a(l.d(m60.k.ERROR_RAW_TYPE, e1Var.M0().toString()), Boolean.FALSE);
        }
        d60.k kVarD = eVar.D(this);
        kotlin.jvm.internal.s.h(kVarD, "getMemberScope(...)");
        t1 t1VarL0 = e1Var.L0();
        x1 x1VarJ = eVar.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        List<l1> parameters = eVar.j().getParameters();
        kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(u.y(parameters, 10));
        for (l1 l1Var : parameters) {
            g gVar = this.f36600c;
            kotlin.jvm.internal.s.f(l1Var);
            arrayList.add(h0.b(gVar, l1Var, aVar, this.f36601d, null, 8, null));
        }
        return z.a(w0.n(t1VarL0, x1VarJ, arrayList, e1Var.N0(), kVarD, new h(eVar, this, e1Var, aVar)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 k(p40.e eVar, i iVar, e1 e1Var, i50.a aVar, l60.g kotlinTypeRefiner) {
        p40.e eVarB;
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t50.b bVarN = a60.e.n(eVar);
        if (bVarN == null || (eVarB = kotlinTypeRefiner.b(bVarN)) == null || kotlin.jvm.internal.s.e(eVarB, eVar)) {
            return null;
        }
        return iVar.j(e1Var, eVarB, aVar).c();
    }

    private final t0 l(t0 t0Var, i50.a aVar) {
        p40.h hVarH = t0Var.M0().h();
        if (hVarH instanceof l1) {
            return l(this.f36601d.e((l1) hVarH, aVar.j(true)), aVar);
        }
        if (!(hVarH instanceof p40.e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + hVarH).toString());
        }
        p40.h hVarH2 = n0.d(t0Var).M0().h();
        if (hVarH2 instanceof p40.e) {
            s<e1, Boolean> sVarJ = j(n0.c(t0Var), (p40.e) hVarH, f36598f);
            e1 e1VarA = sVarJ.a();
            boolean zBooleanValue = sVarJ.b().booleanValue();
            s<e1, Boolean> sVarJ2 = j(n0.d(t0Var), (p40.e) hVarH2, f36599g);
            e1 e1VarA2 = sVarJ2.a();
            return (zBooleanValue || sVarJ2.b().booleanValue()) ? new k(e1VarA, e1VarA2) : w0.e(e1VarA, e1VarA2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + hVarH2 + "\" while for lower it's \"" + hVarH + '\"').toString());
    }

    static /* synthetic */ t0 m(i iVar, t0 t0Var, i50.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = new i50.a(k2.COMMON, null, false, false, null, null, 62, null);
        }
        return iVar.l(t0Var, aVar);
    }

    @Override // k60.g2
    public boolean f() {
        return false;
    }

    @Override // k60.g2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public f2 e(t0 key) {
        kotlin.jvm.internal.s.i(key, "key");
        return new f2(m(this, key, null, 2, null));
    }

    public /* synthetic */ i(c2 c2Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : c2Var);
    }
}
