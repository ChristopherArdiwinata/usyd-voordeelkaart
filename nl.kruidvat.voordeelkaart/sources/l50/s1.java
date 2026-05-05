package l50;

import java.util.List;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q40.h f46273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f46274b;

    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46275a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f46275a = iArr;
        }
    }

    static {
        t50.c ENHANCED_NULLABILITY_ANNOTATION = d50.j0.f23151v;
        kotlin.jvm.internal.s.h(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f46273a = new g(ENHANCED_NULLABILITY_ANNOTATION);
        t50.c ENHANCED_MUTABILITY_ANNOTATION = d50.j0.f23152w;
        kotlin.jvm.internal.s.h(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f46274b = new g(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q40.h e(List<? extends q40.h> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new q40.o((List<? extends q40.h>) kotlin.collections.u.k1(list)) : (q40.h) kotlin.collections.u.T0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.h f(p40.h hVar, i iVar, p1 p1Var) {
        o40.d dVar = o40.d.f56170a;
        if (!q1.a(p1Var) || !(hVar instanceof p40.e)) {
            return null;
        }
        if (iVar.e() == j.READ_ONLY && p1Var == p1.FLEXIBLE_LOWER) {
            p40.e eVar = (p40.e) hVar;
            if (dVar.c(eVar)) {
                return dVar.a(eVar);
            }
        }
        if (iVar.e() == j.MUTABLE && p1Var == p1.FLEXIBLE_UPPER) {
            p40.e eVar2 = (p40.e) hVar;
            if (dVar.d(eVar2)) {
                return dVar.b(eVar2);
            }
        }
        return null;
    }

    public static final q40.h g() {
        return f46273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h(i iVar, p1 p1Var) {
        if (!q1.a(p1Var)) {
            return null;
        }
        l lVarF = iVar.f();
        int i11 = lVarF == null ? -1 : a.f46275a[lVarF.ordinal()];
        if (i11 == 1) {
            return Boolean.TRUE;
        }
        if (i11 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final boolean i(k60.t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return t1.c(l60.u.f46372a, t0Var);
    }
}
