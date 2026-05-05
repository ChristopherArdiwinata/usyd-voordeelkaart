package k60;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final t0 a(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        if (t0Var instanceof m2) {
            return ((m2) t0Var).e0();
        }
        return null;
    }

    public static final o2 b(o2 o2Var, t0 origin) {
        kotlin.jvm.internal.s.i(o2Var, "<this>");
        kotlin.jvm.internal.s.i(origin, "origin");
        return d(o2Var, a(origin));
    }

    public static final o2 c(o2 o2Var, t0 origin, z30.l<? super t0, ? extends t0> transform) {
        kotlin.jvm.internal.s.i(o2Var, "<this>");
        kotlin.jvm.internal.s.i(origin, "origin");
        kotlin.jvm.internal.s.i(transform, "transform");
        t0 t0VarA = a(origin);
        return d(o2Var, t0VarA != null ? transform.invoke(t0VarA) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o2 d(o2 o2Var, t0 t0Var) {
        kotlin.jvm.internal.s.i(o2Var, "<this>");
        if (o2Var instanceof m2) {
            return d(((m2) o2Var).F0(), t0Var);
        }
        if (t0Var == null || kotlin.jvm.internal.s.e(t0Var, o2Var)) {
            return o2Var;
        }
        if (o2Var instanceof e1) {
            return new h1((e1) o2Var, t0Var);
        }
        if (o2Var instanceof k0) {
            return new m0((k0) o2Var, t0Var);
        }
        throw new NoWhenBranchMatchedException();
    }
}
