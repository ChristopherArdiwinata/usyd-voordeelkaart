package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends w {
    protected z() {
        this.f15736a.add(m0.APPLY);
        this.f15736a.add(m0.BLOCK);
        this.f15736a.add(m0.BREAK);
        this.f15736a.add(m0.CASE);
        this.f15736a.add(m0.DEFAULT);
        this.f15736a.add(m0.CONTINUE);
        this.f15736a.add(m0.DEFINE_FUNCTION);
        this.f15736a.add(m0.FN);
        this.f15736a.add(m0.IF);
        this.f15736a.add(m0.QUOTE);
        this.f15736a.add(m0.RETURN);
        this.f15736a.add(m0.SWITCH);
        this.f15736a.add(m0.TERNARY);
    }

    private static p c(t4 t4Var, List list) {
        u5.b(m0.FN.name(), 2, list);
        p pVarA = t4Var.a((p) list.get(0));
        p pVarA2 = t4Var.a((p) list.get(1));
        if (!(pVarA2 instanceof f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", pVarA2.getClass().getCanonicalName()));
        }
        List listJ = ((f) pVarA2).j();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new o(pVarA.e(), listJ, arrayList, t4Var);
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        m0 m0Var = m0.ADD;
        int iOrdinal = u5.e(str).ordinal();
        if (iOrdinal == 2) {
            u5.a(m0.APPLY.name(), 3, list);
            p pVarA = t4Var.a((p) list.get(0));
            String strE = t4Var.a((p) list.get(1)).e();
            p pVarA2 = t4Var.a((p) list.get(2));
            if (!(pVarA2 instanceof f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", pVarA2.getClass().getCanonicalName()));
            }
            if (strE.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return pVarA.m(strE, t4Var, ((f) pVarA2).j());
        }
        if (iOrdinal == 15) {
            u5.a(m0.BREAK.name(), 0, list);
            return p.G;
        }
        if (iOrdinal == 25) {
            return c(t4Var, list);
        }
        if (iOrdinal == 41) {
            u5.b(m0.IF.name(), 2, list);
            p pVarA3 = t4Var.a((p) list.get(0));
            p pVarA4 = t4Var.a((p) list.get(1));
            p pVarA5 = list.size() > 2 ? t4Var.a((p) list.get(2)) : null;
            p pVar = p.f15590w;
            p pVarB = pVarA3.f().booleanValue() ? t4Var.b((f) pVarA4) : pVarA5 != null ? t4Var.b((f) pVarA5) : pVar;
            return true != (pVarB instanceof h) ? pVar : pVarB;
        }
        if (iOrdinal == 54) {
            return new f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return p.J;
            }
            u5.a(m0.RETURN.name(), 1, list);
            return new h("return", t4Var.a((p) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                u5.b(m0.DEFINE_FUNCTION.name(), 2, list);
                o oVar = (o) c(t4Var, list);
                if (oVar.k() == null) {
                    t4Var.e("", oVar);
                    return oVar;
                }
                t4Var.e(oVar.k(), oVar);
                return oVar;
            }
            if (iOrdinal == 60) {
                u5.a(m0.SWITCH.name(), 3, list);
                p pVarA6 = t4Var.a((p) list.get(0));
                p pVarA7 = t4Var.a((p) list.get(1));
                p pVarA8 = t4Var.a((p) list.get(2));
                if (!(pVarA7 instanceof f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(pVarA8 instanceof f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                f fVar = (f) pVarA7;
                f fVar2 = (f) pVarA8;
                boolean z11 = false;
                for (int i11 = 0; i11 < fVar.o(); i11++) {
                    if (z11 || pVarA6.equals(t4Var.a(fVar.q(i11)))) {
                        p pVarA9 = t4Var.a(fVar2.q(i11));
                        if (pVarA9 instanceof h) {
                            return ((h) pVarA9).b().equals("break") ? p.f15590w : pVarA9;
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                if (fVar.o() + 1 == fVar2.o()) {
                    p pVarA10 = t4Var.a(fVar2.q(fVar.o()));
                    if (pVarA10 instanceof h) {
                        String strB = ((h) pVarA10).b();
                        if (strB.equals("return") || strB.equals("continue")) {
                            return pVarA10;
                        }
                    }
                }
                return p.f15590w;
            }
            if (iOrdinal == 61) {
                u5.a(m0.TERNARY.name(), 3, list);
                return t4Var.a((p) list.get(0)).f().booleanValue() ? t4Var.a((p) list.get(1)) : t4Var.a((p) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return t4Var.c().b(new f(list));
                case 12:
                    u5.a(m0.BREAK.name(), 0, list);
                    return p.I;
                case 13:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return p.f15590w;
        }
        p pVarA11 = t4Var.a((p) list.get(0));
        return pVarA11 instanceof f ? t4Var.b((f) pVarA11) : p.f15590w;
    }
}
