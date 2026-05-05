package m40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.e1;
import k60.t0;
import k60.u1;
import k60.w0;
import kotlin.collections.r0;
import kotlin.collections.u;
import l30.z;
import m40.p;
import n40.f;
import y50.y;

/* JADX INFO: compiled from: functionTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public static final int a(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        q40.c cVarK = t0Var.getAnnotations().k(p.a.D);
        if (cVarK == null) {
            return 0;
        }
        y50.g gVar = (y50.g) r0.j(cVarK.a(), p.f49249q);
        kotlin.jvm.internal.s.g(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((y50.n) gVar).b().intValue();
    }

    public static final e1 b(j builtIns, q40.h annotations, t0 t0Var, List<? extends t0> contextReceiverTypes, List<? extends t0> parameterTypes, List<t50.f> list, t0 returnType, boolean z11) {
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(contextReceiverTypes, "contextReceiverTypes");
        kotlin.jvm.internal.s.i(parameterTypes, "parameterTypes");
        kotlin.jvm.internal.s.i(returnType, "returnType");
        List<d2> listG = g(t0Var, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        p40.e eVarF = f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (t0Var == null ? 0 : 1), z11);
        if (t0Var != null) {
            annotations = v(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = u(annotations, builtIns, contextReceiverTypes.size());
        }
        return w0.h(u1.b(annotations), eVarF, listG);
    }

    public static final t50.f d(t0 t0Var) {
        String strB;
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        q40.c cVarK = t0Var.getAnnotations().k(p.a.E);
        if (cVarK == null) {
            return null;
        }
        Object objU0 = u.U0(cVarK.a().values());
        y yVar = objU0 instanceof y ? (y) objU0 : null;
        if (yVar != null && (strB = yVar.b()) != null) {
            if (!t50.f.k(strB)) {
                strB = null;
            }
            if (strB != null) {
                return t50.f.i(strB);
            }
        }
        return null;
    }

    public static final List<t0> e(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p(t0Var);
        int iA = a(t0Var);
        if (iA == 0) {
            return u.n();
        }
        List<d2> listSubList = t0Var.K0().subList(0, iA);
        ArrayList arrayList = new ArrayList(u.y(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((d2) it.next()).getType());
        }
        return arrayList;
    }

    public static final p40.e f(j builtIns, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        p40.e eVarY = z11 ? builtIns.Y(i11) : builtIns.D(i11);
        kotlin.jvm.internal.s.f(eVarY);
        return eVarY;
    }

    public static final List<d2> g(t0 t0Var, List<? extends t0> contextReceiverTypes, List<? extends t0> parameterTypes, List<t50.f> list, t0 returnType, j builtIns) {
        t50.f fVar;
        j jVar;
        kotlin.jvm.internal.s.i(contextReceiverTypes, "contextReceiverTypes");
        kotlin.jvm.internal.s.i(parameterTypes, "parameterTypes");
        kotlin.jvm.internal.s.i(returnType, "returnType");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        int i11 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (t0Var != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(u.y(contextReceiverTypes, 10));
        Iterator<T> it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(p60.d.d((t0) it.next()));
        }
        arrayList.addAll(arrayList2);
        u60.a.a(arrayList, t0Var != null ? p60.d.d(t0Var) : null);
        for (Object obj : parameterTypes) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            t0 t0VarC = (t0) obj;
            if (list == null || (fVar = list.get(i11)) == null || fVar.j()) {
                fVar = null;
            }
            if (fVar != null) {
                t50.c cVar = p.a.E;
                t50.f fVar2 = p.f49245m;
                String strB = fVar.b();
                kotlin.jvm.internal.s.h(strB, "asString(...)");
                jVar = builtIns;
                t0VarC = p60.d.C(t0VarC, q40.h.f62446x0.a(u.O0(t0VarC.getAnnotations(), new q40.l(jVar, cVar, r0.f(z.a(fVar2, new y(strB))), false, 8, null))));
            } else {
                jVar = builtIns;
            }
            arrayList.add(p60.d.d(t0VarC));
            i11 = i12;
            builtIns = jVar;
        }
        arrayList.add(p60.d.d(returnType));
        return arrayList;
    }

    public static final n40.f h(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p40.h hVarH = t0Var.M0().h();
        if (hVarH != null) {
            return i(hVarH);
        }
        return null;
    }

    public static final n40.f i(p40.m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        if ((mVar instanceof p40.e) && j.C0(mVar)) {
            return j(a60.e.p(mVar));
        }
        return null;
    }

    private static final n40.f j(t50.d dVar) {
        if (!dVar.f() || dVar.e()) {
            return null;
        }
        n40.g gVarA = n40.g.f51089c.a();
        t50.c cVarD = dVar.m().d();
        String strB = dVar.j().b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        return gVarA.b(cVarD, strB);
    }

    public static final t0 k(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p(t0Var);
        if (!t(t0Var)) {
            return null;
        }
        return t0Var.K0().get(a(t0Var)).getType();
    }

    public static final t0 l(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p(t0Var);
        t0 type = ((d2) u.E0(t0Var.K0())).getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        return type;
    }

    public static final List<d2> m(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p(t0Var);
        return t0Var.K0().subList(a(t0Var) + (n(t0Var) ? 1 : 0), r0.size() - 1);
    }

    public static final boolean n(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return p(t0Var) && t(t0Var);
    }

    public static final boolean o(p40.m mVar) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        n40.f fVarI = i(mVar);
        return kotlin.jvm.internal.s.e(fVarI, f.a.f51085f) || kotlin.jvm.internal.s.e(fVarI, f.d.f51088f);
    }

    public static final boolean p(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        p40.h hVarH = t0Var.M0().h();
        return hVarH != null && o(hVarH);
    }

    public static final boolean q(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return kotlin.jvm.internal.s.e(h(t0Var), f.a.f51085f);
    }

    public static final boolean r(t50.d fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return fqName.l(p.A) && kotlin.jvm.internal.s.e(j(fqName), f.a.f51085f);
    }

    public static final boolean s(t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        return kotlin.jvm.internal.s.e(h(t0Var), f.d.f51088f);
    }

    private static final boolean t(t0 t0Var) {
        return t0Var.getAnnotations().k(p.a.C) != null;
    }

    public static final q40.h u(q40.h hVar, j builtIns, int i11) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        t50.c cVar = p.a.D;
        if (hVar.v0(cVar)) {
            return hVar;
        }
        return q40.h.f62446x0.a(u.O0(hVar, new q40.l(builtIns, cVar, r0.f(z.a(p.f49249q, new y50.n(i11))), false, 8, null)));
    }

    public static final q40.h v(q40.h hVar, j builtIns) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        t50.c cVar = p.a.C;
        if (hVar.v0(cVar)) {
            return hVar;
        }
        return q40.h.f62446x0.a(u.O0(hVar, new q40.l(builtIns, cVar, r0.i(), false, 8, null)));
    }
}
