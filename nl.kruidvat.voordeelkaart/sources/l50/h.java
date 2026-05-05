package l50;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.l2;
import k60.o2;
import k60.p2;
import k60.u1;
import k60.x1;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g50.e f46217a;

    /* JADX INFO: compiled from: typeEnhancement.kt */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k60.t0 f46218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f46219b;

        public a(k60.t0 t0Var, int i11) {
            this.f46218a = t0Var;
            this.f46219b = i11;
        }

        public final int a() {
            return this.f46219b;
        }

        public final k60.t0 b() {
            return this.f46218a;
        }
    }

    /* JADX INFO: compiled from: typeEnhancement.kt */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k60.e1 f46220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f46221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f46222c;

        public b(k60.e1 e1Var, int i11, boolean z11) {
            this.f46220a = e1Var;
            this.f46221b = i11;
            this.f46222c = z11;
        }

        public final boolean a() {
            return this.f46222c;
        }

        public final int b() {
            return this.f46221b;
        }

        public final k60.e1 c() {
            return this.f46220a;
        }
    }

    public h(g50.e javaResolverSettings) {
        kotlin.jvm.internal.s.i(javaResolverSettings, "javaResolverSettings");
        this.f46217a = javaResolverSettings;
    }

    private final b b(k60.e1 e1Var, z30.l<? super Integer, i> lVar, int i11, p1 p1Var, boolean z11, boolean z12) {
        x1 x1VarM0;
        Boolean bool;
        a aVar;
        d2 d2VarS;
        z30.l<? super Integer, i> lVar2 = lVar;
        boolean zA = q1.a(p1Var);
        boolean z13 = (z12 && z11) ? false : true;
        k60.t0 t0Var = null;
        if (!zA && e1Var.K0().isEmpty()) {
            return new b(null, 1, false);
        }
        p40.h hVarH = e1Var.M0().h();
        if (hVarH == null) {
            return new b(null, 1, false);
        }
        i iVarInvoke = lVar2.invoke(Integer.valueOf(i11));
        p40.h hVarF = s1.f(hVarH, iVarInvoke, p1Var);
        Boolean boolH = s1.h(iVarInvoke, p1Var);
        if (hVarF == null || (x1VarM0 = hVarF.j()) == null) {
            x1VarM0 = e1Var.M0();
        }
        x1 x1Var = x1VarM0;
        int iA = i11 + 1;
        List<d2> listK0 = e1Var.K0();
        List<p40.l1> parameters = x1Var.getParameters();
        kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
        Iterator<T> it = listK0.iterator();
        Iterator<T> it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.u.y(listK0, 10), kotlin.collections.u.y(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            p40.l1 l1Var = (p40.l1) it2.next();
            d2 d2Var = (d2) next;
            if (z13) {
                bool = boolH;
                if (!d2Var.a()) {
                    aVar = d(d2Var.getType().P0(), lVar2, iA, z12);
                } else if (lVar2.invoke(Integer.valueOf(iA)).f() == l.FORCE_FLEXIBILITY) {
                    o2 o2VarP0 = d2Var.getType().P0();
                    aVar = new a(k60.w0.e(k60.n0.c(o2VarP0).Q0(false), k60.n0.d(o2VarP0).Q0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                bool = boolH;
                aVar = new a(t0Var, 0);
            }
            iA += aVar.a();
            if (aVar.b() != null) {
                k60.t0 t0VarB = aVar.b();
                p2 p2VarB = d2Var.b();
                kotlin.jvm.internal.s.h(p2VarB, "getProjectionKind(...)");
                d2VarS = p60.d.k(t0VarB, p2VarB, l1Var);
            } else if (hVarF == null || d2Var.a()) {
                d2VarS = hVarF != null ? l2.s(l1Var) : null;
            } else {
                k60.t0 type = d2Var.getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                p2 p2VarB2 = d2Var.b();
                kotlin.jvm.internal.s.h(p2VarB2, "getProjectionKind(...)");
                d2VarS = p60.d.k(type, p2VarB2, l1Var);
            }
            arrayList.add(d2VarS);
            lVar2 = lVar;
            boolH = bool;
            t0Var = null;
        }
        Boolean bool2 = boolH;
        int i12 = iA - i11;
        if (hVarF == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (((d2) it3.next()) == null) {
                    }
                }
            }
            return new b(null, i12, false);
        }
        q40.h annotations = e1Var.getAnnotations();
        g gVar = s1.f46274b;
        if (hVarF == null) {
            gVar = null;
        }
        k60.t1 t1VarB = u1.b(s1.e(kotlin.collections.u.s(annotations, gVar, bool2 != null ? s1.g() : null)));
        List<d2> listK02 = e1Var.K0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listK02.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(kotlin.collections.u.y(arrayList, 10), kotlin.collections.u.y(listK02, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            d2 d2Var2 = (d2) it5.next();
            d2 d2Var3 = (d2) next2;
            if (d2Var3 != null) {
                d2Var2 = d2Var3;
            }
            arrayList2.add(d2Var2);
        }
        k60.e1 e1VarK = k60.w0.k(t1VarB, x1Var, arrayList2, bool2 != null ? bool2.booleanValue() : e1Var.N0(), null, 16, null);
        if (iVarInvoke.d()) {
            e1VarK = e(e1VarK);
        }
        return new b(e1VarK, i12, bool2 != null && iVarInvoke.g());
    }

    static /* synthetic */ b c(h hVar, k60.e1 e1Var, z30.l lVar, int i11, p1 p1Var, boolean z11, boolean z12, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            z11 = false;
        }
        if ((i12 & 16) != 0) {
            z12 = false;
        }
        return hVar.b(e1Var, lVar, i11, p1Var, z11, z12);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final l50.h.a d(k60.o2 r21, z30.l<? super java.lang.Integer, l50.i> r22, int r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l50.h.d(k60.o2, z30.l, int, boolean):l50.h$a");
    }

    private final k60.e1 e(k60.e1 e1Var) {
        return this.f46217a.a() ? k60.i1.h(e1Var, true) : new k(e1Var);
    }

    public final k60.t0 a(k60.t0 t0Var, z30.l<? super Integer, i> qualifiers, boolean z11) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        kotlin.jvm.internal.s.i(qualifiers, "qualifiers");
        return d(t0Var.P0(), qualifiers, 0, z11).b();
    }
}
