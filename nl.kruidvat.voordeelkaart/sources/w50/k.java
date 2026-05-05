package w50;

import k60.e1;
import k60.t0;
import p40.a0;
import p40.i0;
import p40.q1;
import p40.t1;
import p40.y0;
import p40.z0;

/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t50.c f83013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t50.b f83014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t50.c f83015c;

    static {
        t50.c cVar = new t50.c("kotlin.jvm.JvmInline");
        f83013a = cVar;
        f83014b = t50.b.f71088d.c(cVar);
        f83015c = new t50.c("kotlin.jvm.JvmName");
    }

    public static final boolean a(p40.a aVar) {
        kotlin.jvm.internal.s.i(aVar, "<this>");
        if (!(aVar instanceof z0)) {
            return false;
        }
        y0 y0VarT = ((z0) aVar).T();
        kotlin.jvm.internal.s.h(y0VarT, "getCorrespondingProperty(...)");
        return f(y0VarT);
    }

    public static final boolean b(p40.m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        return (mVar instanceof p40.e) && (((p40.e) mVar).S() instanceof a0);
    }

    public static final boolean c(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p40.h hVarH = t0Var.M0().h();
        if (hVarH != null) {
            return b(hVarH);
        }
        return false;
    }

    public static final boolean d(p40.m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        return (mVar instanceof p40.e) && (((p40.e) mVar).S() instanceof i0);
    }

    public static final boolean e(t1 t1Var) {
        a0<e1> a0VarQ;
        kotlin.jvm.internal.s.i(t1Var, "<this>");
        if (t1Var.M() != null) {
            return false;
        }
        p40.m mVarB = t1Var.b();
        t50.f fVarC = null;
        p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
        if (eVar != null && (a0VarQ = a60.e.q(eVar)) != null) {
            fVarC = a0VarQ.c();
        }
        return kotlin.jvm.internal.s.e(fVarC, t1Var.getName());
    }

    public static final boolean f(t1 t1Var) {
        q1<e1> q1VarS;
        kotlin.jvm.internal.s.i(t1Var, "<this>");
        if (t1Var.M() != null) {
            return false;
        }
        p40.m mVarB = t1Var.b();
        p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
        if (eVar == null || (q1VarS = eVar.S()) == null) {
            return false;
        }
        t50.f name = t1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        return q1VarS.a(name);
    }

    public static final boolean g(p40.m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        return b(mVar) || d(mVar);
    }

    public static final boolean h(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p40.h hVarH = t0Var.M0().h();
        if (hVarH != null) {
            return g(hVarH);
        }
        return false;
    }

    public static final boolean i(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p40.h hVarH = t0Var.M0().h();
        return (hVarH == null || !d(hVarH) || l60.u.f46372a.P(t0Var)) ? false : true;
    }

    public static final t0 j(t0 t0Var) {
        a0<e1> a0VarQ;
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p40.h hVarH = t0Var.M0().h();
        p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
        if (eVar == null || (a0VarQ = a60.e.q(eVar)) == null) {
            return null;
        }
        return (e1) a0VarQ.d();
    }
}
