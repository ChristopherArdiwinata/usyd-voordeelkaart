package k60;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 {
    public static final k0 a(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        o2 o2VarP0 = t0Var.P0();
        kotlin.jvm.internal.s.g(o2VarP0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (k0) o2VarP0;
    }

    public static final boolean b(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return t0Var.P0() instanceof k0;
    }

    public static final e1 c(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        o2 o2VarP0 = t0Var.P0();
        if (o2VarP0 instanceof k0) {
            return ((k0) o2VarP0).U0();
        }
        if (o2VarP0 instanceof e1) {
            return (e1) o2VarP0;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final e1 d(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        o2 o2VarP0 = t0Var.P0();
        if (o2VarP0 instanceof k0) {
            return ((k0) o2VarP0).V0();
        }
        if (o2VarP0 instanceof e1) {
            return (e1) o2VarP0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
