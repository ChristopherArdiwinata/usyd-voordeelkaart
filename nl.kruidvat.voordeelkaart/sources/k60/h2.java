package k60;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h2 {
    public static final e1 a(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        o2 o2VarP0 = t0Var.P0();
        e1 e1Var = o2VarP0 instanceof e1 ? (e1) o2VarP0 : null;
        if (e1Var != null) {
            return e1Var;
        }
        throw new IllegalStateException(("This is should be simple type: " + t0Var).toString());
    }

    public static final t0 b(t0 t0Var, List<? extends d2> newArguments, q40.h newAnnotations) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        kotlin.jvm.internal.s.i(newArguments, "newArguments");
        kotlin.jvm.internal.s.i(newAnnotations, "newAnnotations");
        return e(t0Var, newArguments, newAnnotations, null, 4, null);
    }

    public static final t0 c(t0 t0Var, List<? extends d2> newArguments, q40.h newAnnotations, List<? extends d2> newArgumentsForUpperBound) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        kotlin.jvm.internal.s.i(newArguments, "newArguments");
        kotlin.jvm.internal.s.i(newAnnotations, "newAnnotations");
        kotlin.jvm.internal.s.i(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == t0Var.K0()) && newAnnotations == t0Var.getAnnotations()) {
            return t0Var;
        }
        t1 t1VarL0 = t0Var.L0();
        if ((newAnnotations instanceof q40.p) && ((q40.p) newAnnotations).isEmpty()) {
            newAnnotations = q40.h.f62446x0.b();
        }
        t1 t1VarA = u1.a(t1VarL0, newAnnotations);
        o2 o2VarP0 = t0Var.P0();
        if (o2VarP0 instanceof k0) {
            k0 k0Var = (k0) o2VarP0;
            return w0.e(d(k0Var.U0(), newArguments, t1VarA), d(k0Var.V0(), newArgumentsForUpperBound, t1VarA));
        }
        if (o2VarP0 instanceof e1) {
            return d((e1) o2VarP0, newArguments, t1VarA);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final e1 d(e1 e1Var, List<? extends d2> newArguments, t1 newAttributes) {
        kotlin.jvm.internal.s.i(e1Var, "<this>");
        kotlin.jvm.internal.s.i(newArguments, "newArguments");
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return (newArguments.isEmpty() && newAttributes == e1Var.L0()) ? e1Var : newArguments.isEmpty() ? e1Var.S0(newAttributes) : e1Var instanceof m60.i ? ((m60.i) e1Var).Y0(newArguments) : w0.k(newAttributes, e1Var.M0(), newArguments, e1Var.N0(), null, 16, null);
    }

    public static /* synthetic */ t0 e(t0 t0Var, List list, q40.h hVar, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = t0Var.K0();
        }
        if ((i11 & 2) != 0) {
            hVar = t0Var.getAnnotations();
        }
        if ((i11 & 4) != 0) {
            list2 = list;
        }
        return c(t0Var, list, hVar, list2);
    }

    public static /* synthetic */ e1 f(e1 e1Var, List list, t1 t1Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = e1Var.K0();
        }
        if ((i11 & 2) != 0) {
            t1Var = e1Var.L0();
        }
        return d(e1Var, list, t1Var);
    }
}
