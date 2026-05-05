package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends w {
    protected i0() {
        this.f15736a.add(m0.FOR_IN);
        this.f15736a.add(m0.FOR_IN_CONST);
        this.f15736a.add(m0.FOR_IN_LET);
        this.f15736a.add(m0.FOR_LET);
        this.f15736a.add(m0.FOR_OF);
        this.f15736a.add(m0.FOR_OF_CONST);
        this.f15736a.add(m0.FOR_OF_LET);
        this.f15736a.add(m0.WHILE);
    }

    private static p c(g0 g0Var, p pVar, p pVar2) {
        return e(g0Var, pVar.h(), pVar2);
    }

    private static p d(g0 g0Var, p pVar, p pVar2) {
        if (pVar instanceof Iterable) {
            return e(g0Var, ((Iterable) pVar).iterator(), pVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    private static p e(g0 g0Var, Iterator it, p pVar) {
        if (it != null) {
            while (it.hasNext()) {
                p pVarB = g0Var.a((p) it.next()).b((f) pVar);
                if (pVarB instanceof h) {
                    h hVar = (h) pVarB;
                    if ("break".equals(hVar.b())) {
                        return p.f15590w;
                    }
                    if ("return".equals(hVar.b())) {
                        return hVar;
                    }
                }
            }
        }
        return p.f15590w;
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        m0 m0Var = m0.ADD;
        int iOrdinal = u5.e(str).ordinal();
        if (iOrdinal == 65) {
            u5.a(m0.WHILE.name(), 4, list);
            p pVar = (p) list.get(0);
            p pVar2 = (p) list.get(1);
            p pVar3 = (p) list.get(2);
            p pVarA = t4Var.a((p) list.get(3));
            if (t4Var.a(pVar3).f().booleanValue()) {
                p pVarB = t4Var.b((f) pVarA);
                if (pVarB instanceof h) {
                    h hVar = (h) pVarB;
                    if ("break".equals(hVar.b())) {
                        return p.f15590w;
                    }
                    if ("return".equals(hVar.b())) {
                        return hVar;
                    }
                }
            }
            while (t4Var.a(pVar).f().booleanValue()) {
                p pVarB2 = t4Var.b((f) pVarA);
                if (pVarB2 instanceof h) {
                    h hVar2 = (h) pVarB2;
                    if ("break".equals(hVar2.b())) {
                        return p.f15590w;
                    }
                    if ("return".equals(hVar2.b())) {
                        return hVar2;
                    }
                }
                t4Var.a(pVar2);
            }
            return p.f15590w;
        }
        switch (iOrdinal) {
            case 26:
                u5.a(m0.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof t)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return c(new h0(t4Var, ((p) list.get(0)).e()), t4Var.a((p) list.get(1)), t4Var.a((p) list.get(2)));
            case 27:
                u5.a(m0.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof t)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return c(new e0(t4Var, ((p) list.get(0)).e()), t4Var.a((p) list.get(1)), t4Var.a((p) list.get(2)));
            case 28:
                u5.a(m0.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof t)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return c(new f0(t4Var, ((p) list.get(0)).e()), t4Var.a((p) list.get(1)), t4Var.a((p) list.get(2)));
            case 29:
                u5.a(m0.FOR_LET.name(), 4, list);
                p pVarA2 = t4Var.a((p) list.get(0));
                if (!(pVarA2 instanceof f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                f fVar = (f) pVarA2;
                p pVar4 = (p) list.get(1);
                p pVar5 = (p) list.get(2);
                p pVarA3 = t4Var.a((p) list.get(3));
                t4 t4VarC = t4Var.c();
                for (int i11 = 0; i11 < fVar.o(); i11++) {
                    String strE = fVar.q(i11).e();
                    t4VarC.e(strE, t4Var.h(strE));
                }
                while (t4Var.a(pVar4).f().booleanValue()) {
                    p pVarB3 = t4Var.b((f) pVarA3);
                    if (pVarB3 instanceof h) {
                        h hVar3 = (h) pVarB3;
                        if ("break".equals(hVar3.b())) {
                            return p.f15590w;
                        }
                        if ("return".equals(hVar3.b())) {
                            return hVar3;
                        }
                    }
                    t4 t4VarC2 = t4Var.c();
                    for (int i12 = 0; i12 < fVar.o(); i12++) {
                        String strE2 = fVar.q(i12).e();
                        t4VarC2.e(strE2, t4VarC.h(strE2));
                    }
                    t4VarC2.a(pVar5);
                    t4VarC = t4VarC2;
                }
                return p.f15590w;
            case 30:
                u5.a(m0.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof t)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return d(new h0(t4Var, ((p) list.get(0)).e()), t4Var.a((p) list.get(1)), t4Var.a((p) list.get(2)));
            case 31:
                u5.a(m0.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof t)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return d(new e0(t4Var, ((p) list.get(0)).e()), t4Var.a((p) list.get(1)), t4Var.a((p) list.get(2)));
            case 32:
                u5.a(m0.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof t)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return d(new f0(t4Var, ((p) list.get(0)).e()), t4Var.a((p) list.get(1)), t4Var.a((p) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
