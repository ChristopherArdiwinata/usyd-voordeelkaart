package k60;

import k60.s1;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 {
    public static final t1 a(t1 t1Var, q40.h newAnnotations) {
        t1 t1VarO;
        kotlin.jvm.internal.s.i(t1Var, "<this>");
        kotlin.jvm.internal.s.i(newAnnotations, "newAnnotations");
        if (u.a(t1Var) == newAnnotations) {
            return t1Var;
        }
        t tVarB = u.b(t1Var);
        if (tVarB != null && (t1VarO = t1Var.o(tVarB)) != null) {
            t1Var = t1VarO;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? t1Var.n(new t(newAnnotations)) : t1Var;
    }

    public static final t1 b(q40.h hVar) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        return s1.a.a(y.f43297a, hVar, null, null, 6, null);
    }
}
