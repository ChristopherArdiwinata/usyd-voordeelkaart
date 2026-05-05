package b60;

import java.util.Iterator;
import java.util.List;
import k60.t0;
import kotlin.jvm.internal.s;
import m40.p;
import p40.h;
import p40.l1;
import p40.m;
import p40.s1;
import p40.t;
import w50.i;
import w50.k;

/* JADX INFO: compiled from: inlineClassManglingRules.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final boolean a(p40.e eVar) {
        return s.e(a60.e.o(eVar), p.f49256x);
    }

    private static final boolean b(t0 t0Var, boolean z11) {
        h hVarH = t0Var.M0().h();
        l1 l1Var = hVarH instanceof l1 ? (l1) hVarH : null;
        if (l1Var == null) {
            return false;
        }
        return (z11 || !k.d(l1Var)) && e(p60.d.o(l1Var));
    }

    public static final boolean c(t0 t0Var) {
        s.i(t0Var, "<this>");
        h hVarH = t0Var.M0().h();
        return hVarH != null && ((k.b(hVarH) && d(hVarH)) || k.i(t0Var));
    }

    public static final boolean d(m mVar) {
        s.i(mVar, "<this>");
        return k.g(mVar) && !a((p40.e) mVar);
    }

    private static final boolean e(t0 t0Var) {
        return c(t0Var) || b(t0Var, true);
    }

    public static final boolean f(p40.b descriptor) {
        s.i(descriptor, "descriptor");
        p40.d dVar = descriptor instanceof p40.d ? (p40.d) descriptor : null;
        if (dVar == null || t.g(dVar.getVisibility())) {
            return false;
        }
        p40.e eVarA0 = dVar.a0();
        s.h(eVarA0, "getConstructedClass(...)");
        if (k.g(eVarA0) || i.G(dVar.a0())) {
            return false;
        }
        List<s1> listI = dVar.i();
        s.h(listI, "getValueParameters(...)");
        if (listI != null && listI.isEmpty()) {
            return false;
        }
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            t0 type = ((s1) it.next()).getType();
            s.h(type, "getType(...)");
            if (e(type)) {
                return true;
            }
        }
        return false;
    }
}
