package p40;

import java.util.List;

/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y {
    public static final e b(h0 h0Var, t50.b classId) {
        kotlin.jvm.internal.s.i(h0Var, "<this>");
        kotlin.jvm.internal.s.i(classId, "classId");
        h hVarC = c(h0Var, classId);
        if (hVarC instanceof e) {
            return (e) hVarC;
        }
        return null;
    }

    public static final h c(h0 h0Var, t50.b classId) {
        kotlin.jvm.internal.s.i(h0Var, "<this>");
        kotlin.jvm.internal.s.i(classId, "classId");
        h0 h0VarA = w50.t.a(h0Var);
        if (h0VarA == null) {
            u0 u0VarP0 = h0Var.p0(classId.f());
            List<t50.f> listE = classId.g().e();
            h hVarG = u0VarP0.m().g((t50.f) kotlin.collections.u.s0(listE), x40.d.FROM_DESERIALIZATION);
            if (hVarG == null) {
                return null;
            }
            for (t50.f fVar : listE.subList(1, listE.size())) {
                if (!(hVarG instanceof e)) {
                    return null;
                }
                h hVarG2 = ((e) hVarG).R().g(fVar, x40.d.FROM_DESERIALIZATION);
                hVarG = hVarG2 instanceof e ? (e) hVarG2 : null;
                if (hVarG == null) {
                    return null;
                }
            }
            return hVarG;
        }
        u0 u0VarP02 = h0VarA.p0(classId.f());
        List<t50.f> listE2 = classId.g().e();
        h hVarG3 = u0VarP02.m().g((t50.f) kotlin.collections.u.s0(listE2), x40.d.FROM_DESERIALIZATION);
        if (hVarG3 == null) {
            hVarG3 = null;
            break;
        }
        for (t50.f fVar2 : listE2.subList(1, listE2.size())) {
            if (hVarG3 instanceof e) {
                h hVarG4 = ((e) hVarG3).R().g(fVar2, x40.d.FROM_DESERIALIZATION);
                hVarG3 = hVarG4 instanceof e ? (e) hVarG4 : null;
                if (hVarG3 != null) {
                }
            }
            hVarG3 = null;
        }
        if (hVarG3 != null) {
            return hVarG3;
        }
        u0 u0VarP03 = h0Var.p0(classId.f());
        List<t50.f> listE3 = classId.g().e();
        h hVarG5 = u0VarP03.m().g((t50.f) kotlin.collections.u.s0(listE3), x40.d.FROM_DESERIALIZATION);
        if (hVarG5 == null) {
            return null;
        }
        for (t50.f fVar3 : listE3.subList(1, listE3.size())) {
            if (!(hVarG5 instanceof e)) {
                return null;
            }
            h hVarG6 = ((e) hVarG5).R().g(fVar3, x40.d.FROM_DESERIALIZATION);
            hVarG5 = hVarG6 instanceof e ? (e) hVarG6 : null;
            if (hVarG5 == null) {
                return null;
            }
        }
        return hVarG5;
    }

    public static final e d(h0 h0Var, t50.b classId, m0 notFoundClasses) {
        kotlin.jvm.internal.s.i(h0Var, "<this>");
        kotlin.jvm.internal.s.i(classId, "classId");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        e eVarB = b(h0Var, classId);
        return eVarB != null ? eVarB : notFoundClasses.d(classId, w60.k.Z(w60.k.R(w60.k.n(classId, new kotlin.jvm.internal.f0() { // from class: p40.y.a
            @Override // kotlin.jvm.internal.f0, g40.n
            public Object get(Object obj) {
                return ((t50.b) obj).e();
            }
        }), x.f60974a)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(t50.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return 0;
    }

    public static final k1 f(h0 h0Var, t50.b classId) {
        kotlin.jvm.internal.s.i(h0Var, "<this>");
        kotlin.jvm.internal.s.i(classId, "classId");
        h hVarC = c(h0Var, classId);
        if (hVarC instanceof k1) {
            return (k1) hVarC;
        }
        return null;
    }
}
