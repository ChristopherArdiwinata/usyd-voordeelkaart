package d50;

import k60.e1;
import p40.f1;
import p40.x0;
import p40.y0;

/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 {
    public static final boolean d(p40.b bVar) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        return g(bVar) != null;
    }

    public static final String e(p40.b callableMemberDescriptor) {
        p40.b bVarW;
        t50.f fVarJ;
        kotlin.jvm.internal.s.i(callableMemberDescriptor, "callableMemberDescriptor");
        p40.b bVarF = f(callableMemberDescriptor);
        if (bVarF != null && (bVarW = a60.e.w(bVarF)) != null) {
            if (bVarW instanceof y0) {
                return m.f23182a.b(bVarW);
            }
            if ((bVarW instanceof f1) && (fVarJ = f.f23108o.j((f1) bVarW)) != null) {
                return fVarJ.b();
            }
        }
        return null;
    }

    private static final p40.b f(p40.b bVar) {
        if (m40.j.h0(bVar)) {
            return g(bVar);
        }
        return null;
    }

    public static final <T extends p40.b> T g(T t11) {
        kotlin.jvm.internal.s.i(t11, "<this>");
        if (!u0.f23199a.g().contains(t11.getName()) && !j.f23124a.d().contains(a60.e.w(t11).getName())) {
            return null;
        }
        if ((t11 instanceof y0) || (t11 instanceof x0)) {
            return (T) a60.e.i(t11, false, q0.f23190a, 1, null);
        }
        if (t11 instanceof f1) {
            return (T) a60.e.i(t11, false, r0.f23194a, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return m.f23182a.d(a60.e.w(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return f.f23108o.k((f1) it);
    }

    public static final <T extends p40.b> T j(T t11) {
        kotlin.jvm.internal.s.i(t11, "<this>");
        T t12 = (T) g(t11);
        if (t12 != null) {
            return t12;
        }
        i iVar = i.f23118o;
        t50.f name = t11.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        if (iVar.n(name)) {
            return (T) a60.e.i(t11, false, s0.f23195a, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return m40.j.h0(it) && i.o(it) != null;
    }

    public static final boolean l(p40.e eVar, p40.a specialCallableDescriptor) {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        kotlin.jvm.internal.s.i(specialCallableDescriptor, "specialCallableDescriptor");
        p40.m mVarB = specialCallableDescriptor.b();
        kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        e1 e1VarO = ((p40.e) mVarB).o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        for (p40.e eVarS = w50.i.s(eVar); eVarS != null; eVarS = w50.i.s(eVarS)) {
            if (!(eVarS instanceof f50.c) && l60.y.b(eVarS.o(), e1VarO) != null) {
                return !m40.j.h0(eVarS);
            }
        }
        return false;
    }

    public static final boolean m(p40.b bVar) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        return a60.e.w(bVar).b() instanceof f50.c;
    }

    public static final boolean n(p40.b bVar) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        return m(bVar) || m40.j.h0(bVar);
    }
}
