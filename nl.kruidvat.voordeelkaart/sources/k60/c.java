package k60;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import k60.w1;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f43154a = new c();

    private c() {
    }

    private final boolean c(w1 w1Var, o60.j jVar, o60.p pVar) {
        o60.s sVarJ = w1Var.j();
        if (sVarJ.n0(jVar)) {
            return true;
        }
        if (sVarJ.F0(jVar)) {
            return false;
        }
        if (w1Var.o() && sVarJ.m0(jVar)) {
            return true;
        }
        return sVarJ.I(sVarJ.c(jVar), pVar);
    }

    private final boolean e(w1 w1Var, o60.j jVar, o60.j jVar2) {
        o60.s sVarJ = w1Var.j();
        if (h.f43193b) {
            if (!sVarJ.b(jVar) && !sVarJ.s(sVarJ.c(jVar))) {
                w1Var.l(jVar);
            }
            if (!sVarJ.b(jVar2)) {
                w1Var.l(jVar2);
            }
        }
        if (sVarJ.F0(jVar2) || sVarJ.R(jVar) || sVarJ.w(jVar)) {
            return true;
        }
        if ((jVar instanceof o60.d) && sVarJ.V((o60.d) jVar)) {
            return true;
        }
        c cVar = f43154a;
        if (cVar.a(w1Var, jVar, w1.c.b.f43294a)) {
            return true;
        }
        if (sVarJ.w(jVar2) || cVar.a(w1Var, jVar2, w1.c.d.f43296a) || sVarJ.r(jVar)) {
            return false;
        }
        return cVar.b(w1Var, jVar, sVarJ.c(jVar2));
    }

    public final boolean a(w1 w1Var, o60.j type, w1.c supertypesPolicy) {
        kotlin.jvm.internal.s.i(w1Var, "<this>");
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(supertypesPolicy, "supertypesPolicy");
        o60.s sVarJ = w1Var.j();
        if ((sVarJ.r(type) && !sVarJ.F0(type)) || sVarJ.w(type)) {
            return true;
        }
        w1Var.k();
        ArrayDeque<o60.j> arrayDequeH = w1Var.h();
        kotlin.jvm.internal.s.f(arrayDequeH);
        Set<o60.j> setI = w1Var.i();
        kotlin.jvm.internal.s.f(setI);
        arrayDequeH.push(type);
        while (!arrayDequeH.isEmpty()) {
            o60.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.s.f(jVarPop);
            if (setI.add(jVarPop)) {
                w1.c cVar = sVarJ.F0(jVarPop) ? w1.c.C0617c.f43295a : supertypesPolicy;
                if (kotlin.jvm.internal.s.e(cVar, w1.c.C0617c.f43295a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    o60.s sVarJ2 = w1Var.j();
                    Iterator<o60.i> it = sVarJ2.l0(sVarJ2.c(jVarPop)).iterator();
                    while (it.hasNext()) {
                        o60.j jVarA = cVar.a(w1Var, it.next());
                        if ((sVarJ.r(jVarA) && !sVarJ.F0(jVarA)) || sVarJ.w(jVarA)) {
                            w1Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        w1Var.e();
        return false;
    }

    public final boolean b(w1 state, o60.j start, o60.p end) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(start, "start");
        kotlin.jvm.internal.s.i(end, "end");
        o60.s sVarJ = state.j();
        if (f43154a.c(state, start, end)) {
            return true;
        }
        state.k();
        ArrayDeque<o60.j> arrayDequeH = state.h();
        kotlin.jvm.internal.s.f(arrayDequeH);
        Set<o60.j> setI = state.i();
        kotlin.jvm.internal.s.f(setI);
        arrayDequeH.push(start);
        while (!arrayDequeH.isEmpty()) {
            o60.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.s.f(jVarPop);
            if (setI.add(jVarPop)) {
                w1.c cVar = sVarJ.F0(jVarPop) ? w1.c.C0617c.f43295a : w1.c.b.f43294a;
                if (kotlin.jvm.internal.s.e(cVar, w1.c.C0617c.f43295a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    o60.s sVarJ2 = state.j();
                    Iterator<o60.i> it = sVarJ2.l0(sVarJ2.c(jVarPop)).iterator();
                    while (it.hasNext()) {
                        o60.j jVarA = cVar.a(state, it.next());
                        if (f43154a.c(state, jVarA, end)) {
                            state.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        state.e();
        return false;
    }

    public final boolean d(w1 state, o60.j subType, o60.j superType) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        return e(state, subType, superType);
    }
}
