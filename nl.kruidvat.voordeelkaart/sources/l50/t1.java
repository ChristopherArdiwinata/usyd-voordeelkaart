package l50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import k60.j2;

/* JADX INFO: compiled from: typeEnhancementUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 {
    public static final i a(i iVar, Collection<i> superQualifiers, boolean z11, boolean z12, boolean z13) {
        l lVarF;
        kotlin.jvm.internal.s.i(iVar, "<this>");
        kotlin.jvm.internal.s.i(superQualifiers, "superQualifiers");
        Collection<i> collection = superQualifiers;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            l lVarB = b((i) it.next());
            if (lVarB != null) {
                arrayList.add(lVarB);
            }
        }
        l lVarF2 = f(kotlin.collections.u.p1(arrayList), b(iVar), z11);
        if (lVarF2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = collection.iterator();
            while (it2.hasNext()) {
                l lVarF3 = ((i) it2.next()).f();
                if (lVarF3 != null) {
                    arrayList2.add(lVarF3);
                }
            }
            lVarF = f(kotlin.collections.u.p1(arrayList2), iVar.f(), z11);
        } else {
            lVarF = lVarF2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = collection.iterator();
        while (it3.hasNext()) {
            j jVarE = ((i) it3.next()).e();
            if (jVarE != null) {
                arrayList3.add(jVarE);
            }
        }
        j jVar = (j) e(kotlin.collections.u.p1(arrayList3), j.MUTABLE, j.READ_ONLY, iVar.e(), z11);
        if (lVarF == null || z13 || (z12 && lVarF == l.NULLABLE)) {
            lVarF = null;
        }
        boolean z14 = false;
        boolean z15 = lVarF != null && lVarF2 == null;
        if (lVarF == l.NOT_NULL) {
            if (d(iVar, z15)) {
                z14 = true;
                break;
            }
            if (!collection.isEmpty()) {
                Iterator<T> it4 = collection.iterator();
                while (it4.hasNext()) {
                    if (d((i) it4.next(), z15)) {
                        z14 = true;
                        break;
                    }
                }
            }
        }
        return new i(lVarF, jVar, z14, z15);
    }

    private static final l b(i iVar) {
        if (iVar.g()) {
            return null;
        }
        return iVar.f();
    }

    public static final boolean c(j2 j2Var, o60.i type) {
        kotlin.jvm.internal.s.i(j2Var, "<this>");
        kotlin.jvm.internal.s.i(type, "type");
        t50.c ENHANCED_NULLABILITY_ANNOTATION = d50.j0.f23151v;
        kotlin.jvm.internal.s.h(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return j2Var.q0(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    private static final boolean d(i iVar, boolean z11) {
        return iVar.g() == z11 && iVar.d();
    }

    private static final <T> T e(Set<? extends T> set, T t11, T t12, T t13, boolean z11) {
        Set<? extends T> setP1;
        if (!z11) {
            if (t13 != null && (setP1 = kotlin.collections.u.p1(kotlin.collections.a1.m(set, t13))) != null) {
                set = setP1;
            }
            return (T) kotlin.collections.u.U0(set);
        }
        T t14 = set.contains(t11) ? t11 : set.contains(t12) ? t12 : null;
        if (kotlin.jvm.internal.s.e(t14, t11) && kotlin.jvm.internal.s.e(t13, t12)) {
            return null;
        }
        return t13 == null ? t14 : t13;
    }

    private static final l f(Set<? extends l> set, l lVar, boolean z11) {
        l lVar2 = l.FORCE_FLEXIBILITY;
        return lVar == lVar2 ? lVar2 : (l) e(set, l.NOT_NULL, l.NULLABLE, lVar, z11);
    }
}
