package p40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.x1;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 {
    public static final w0 d(k60.t0 t0Var) {
        kotlin.jvm.internal.s.i(t0Var, "<this>");
        h hVarH = t0Var.M0().h();
        return e(t0Var, hVarH instanceof i ? (i) hVarH : null, 0);
    }

    private static final w0 e(k60.t0 t0Var, i iVar, int i11) {
        if (iVar == null || m60.l.m(iVar)) {
            return null;
        }
        int size = iVar.p().size() + i11;
        if (iVar.w()) {
            List<d2> listSubList = t0Var.K0().subList(i11, size);
            m mVarB = iVar.b();
            return new w0(iVar, listSubList, e(t0Var, mVarB instanceof i ? (i) mVarB : null, size));
        }
        if (size != t0Var.K0().size()) {
            w50.i.E(iVar);
        }
        return new w0(iVar, t0Var.K0().subList(i11, t0Var.K0().size()), null);
    }

    private static final c f(l1 l1Var, m mVar, int i11) {
        return new c(l1Var, mVar, i11);
    }

    public static final List<l1> g(i iVar) {
        List<l1> listN;
        m next;
        x1 x1VarJ;
        kotlin.jvm.internal.s.i(iVar, "<this>");
        List<l1> listP = iVar.p();
        kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
        if (!iVar.w() && !(iVar.b() instanceof a)) {
            return listP;
        }
        List listZ = w60.k.Z(w60.k.L(w60.k.G(w60.k.X(a60.e.u(iVar), m1.f60932a), n1.f60933a), o1.f60934a));
        Iterator<m> it = a60.e.u(iVar).iterator();
        while (true) {
            listN = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next instanceof e) {
                break;
            }
        }
        e eVar = (e) next;
        if (eVar != null && (x1VarJ = eVar.j()) != null) {
            listN = x1VarJ.getParameters();
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        if (listZ.isEmpty() && listN.isEmpty()) {
            List<l1> listP2 = iVar.p();
            kotlin.jvm.internal.s.h(listP2, "getDeclaredTypeParameters(...)");
            return listP2;
        }
        List<l1> listP0 = kotlin.collections.u.P0(listZ, listN);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP0, 10));
        for (l1 l1Var : listP0) {
            kotlin.jvm.internal.s.f(l1Var);
            arrayList.add(f(l1Var, iVar, listP.size()));
        }
        return kotlin.collections.u.P0(listP, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(m it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it instanceof a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(m it) {
        kotlin.jvm.internal.s.i(it, "it");
        return !(it instanceof l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w60.h j(m it) {
        kotlin.jvm.internal.s.i(it, "it");
        List<l1> typeParameters = ((a) it).getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
        return kotlin.collections.u.e0(typeParameters);
    }
}
