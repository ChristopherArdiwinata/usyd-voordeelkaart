package l60;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.l2;
import k60.p2;
import k60.t0;
import k60.x1;
import k60.y1;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {
    private static final t0 a(t0 t0Var) {
        return q60.c.b(t0Var).d();
    }

    private static final String b(x1 x1Var) {
        StringBuilder sb2 = new StringBuilder();
        c("type: " + x1Var, sb2);
        c("hashCode: " + x1Var.hashCode(), sb2);
        c("javaClass: " + x1Var.getClass().getCanonicalName(), sb2);
        for (p40.m mVarH = x1Var.h(); mVarH != null; mVarH = mVarH.b()) {
            c("fqName: " + v50.n.f80199h.M(mVarH), sb2);
            c("javaClass: " + mVarH.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    private static final StringBuilder c(String str, StringBuilder sb2) {
        kotlin.jvm.internal.s.i(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
        return sb2;
    }

    public static final t0 d(t0 subtype, t0 supertype, z typeCheckingProcedureCallbacks) {
        kotlin.jvm.internal.s.i(subtype, "subtype");
        kotlin.jvm.internal.s.i(supertype, "supertype");
        kotlin.jvm.internal.s.i(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new w(subtype, null));
        x1 x1VarM0 = supertype.M0();
        while (!arrayDeque.isEmpty()) {
            w wVar = (w) arrayDeque.poll();
            t0 t0VarB = wVar.b();
            x1 x1VarM02 = t0VarB.M0();
            if (typeCheckingProcedureCallbacks.a(x1VarM02, x1VarM0)) {
                boolean zN0 = t0VarB.N0();
                for (w wVarA = wVar.a(); wVarA != null; wVarA = wVarA.a()) {
                    t0 t0VarB2 = wVarA.b();
                    List<d2> listK0 = t0VarB2.K0();
                    if (listK0 == null || !listK0.isEmpty()) {
                        Iterator<T> it = listK0.iterator();
                        while (it.hasNext()) {
                            p2 p2VarB = ((d2) it.next()).b();
                            p2 p2Var = p2.INVARIANT;
                            if (p2VarB != p2Var) {
                                t0 t0VarO = x50.e.h(y1.f43300c.a(t0VarB2), false, 1, null).c().o(t0VarB, p2Var);
                                kotlin.jvm.internal.s.h(t0VarO, "safeSubstitute(...)");
                                t0VarB = a(t0VarO);
                                break;
                            }
                        }
                        t0VarB = y1.f43300c.a(t0VarB2).c().o(t0VarB, p2.INVARIANT);
                        kotlin.jvm.internal.s.f(t0VarB);
                    } else {
                        t0VarB = y1.f43300c.a(t0VarB2).c().o(t0VarB, p2.INVARIANT);
                        kotlin.jvm.internal.s.f(t0VarB);
                    }
                    zN0 = zN0 || t0VarB2.N0();
                }
                x1 x1VarM03 = t0VarB.M0();
                if (typeCheckingProcedureCallbacks.a(x1VarM03, x1VarM0)) {
                    return l2.p(t0VarB, zN0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + b(x1VarM03) + ", \n\nsupertype: " + b(x1VarM0) + " \n" + typeCheckingProcedureCallbacks.a(x1VarM03, x1VarM0));
            }
            for (t0 t0Var : x1VarM02.m()) {
                kotlin.jvm.internal.s.f(t0Var);
                arrayDeque.add(new w(t0Var, wVar));
            }
        }
        return null;
    }
}
