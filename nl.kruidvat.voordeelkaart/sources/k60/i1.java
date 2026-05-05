package k60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import k60.z;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i1 {
    public static final a a(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        o2 o2VarP0 = t0Var.P0();
        if (o2VarP0 instanceof a) {
            return (a) o2VarP0;
        }
        return null;
    }

    public static final e1 b(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        a aVarA = a(t0Var);
        if (aVarA != null) {
            return aVarA.Y0();
        }
        return null;
    }

    public static final boolean c(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return t0Var.P0() instanceof z;
    }

    private static final s0 d(s0 s0Var) {
        t0 t0Var;
        Collection<t0> collectionM = s0Var.m();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionM, 10));
        Iterator<T> it = collectionM.iterator();
        boolean z11 = false;
        while (true) {
            t0Var = null;
            if (!it.hasNext()) {
                break;
            }
            t0 t0VarF = (t0) it.next();
            if (l2.l(t0VarF)) {
                t0VarF = f(t0VarF.P0(), false, 1, null);
                z11 = true;
            }
            arrayList.add(t0VarF);
        }
        if (!z11) {
            return null;
        }
        t0 t0VarL = s0Var.l();
        if (t0VarL != null) {
            if (l2.l(t0VarL)) {
                t0VarL = f(t0VarL.P0(), false, 1, null);
            }
            t0Var = t0VarL;
        }
        return new s0(arrayList).t(t0Var);
    }

    public static final o2 e(o2 o2Var, boolean z11) {
        kotlin.jvm.internal.s.i(o2Var, "<this>");
        z zVarC = z.a.c(z.f43303d, o2Var, z11, false, 4, null);
        if (zVarC != null) {
            return zVarC;
        }
        e1 e1VarG = g(o2Var);
        return e1VarG != null ? e1VarG : o2Var.Q0(false);
    }

    public static /* synthetic */ o2 f(o2 o2Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return e(o2Var, z11);
    }

    private static final e1 g(t0 t0Var) {
        s0 s0VarD;
        x1 x1VarM0 = t0Var.M0();
        s0 s0Var = x1VarM0 instanceof s0 ? (s0) x1VarM0 : null;
        if (s0Var == null || (s0VarD = d(s0Var)) == null) {
            return null;
        }
        return s0VarD.j();
    }

    public static final e1 h(e1 e1Var, boolean z11) {
        kotlin.jvm.internal.s.i(e1Var, "<this>");
        z zVarC = z.a.c(z.f43303d, e1Var, z11, false, 4, null);
        if (zVarC != null) {
            return zVarC;
        }
        e1 e1VarG = g(e1Var);
        return e1VarG == null ? e1Var.Q0(false) : e1VarG;
    }

    public static /* synthetic */ e1 i(e1 e1Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return h(e1Var, z11);
    }

    public static final e1 j(e1 e1Var, e1 abbreviatedType) {
        kotlin.jvm.internal.s.i(e1Var, "<this>");
        kotlin.jvm.internal.s.i(abbreviatedType, "abbreviatedType");
        return x0.a(e1Var) ? e1Var : new a(e1Var, abbreviatedType);
    }

    public static final l60.i k(l60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return new l60.i(iVar.V0(), iVar.M0(), iVar.X0(), iVar.L0(), iVar.N0(), true);
    }
}
