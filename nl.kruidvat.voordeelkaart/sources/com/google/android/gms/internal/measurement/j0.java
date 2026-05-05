package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends w {
    protected j0() {
        this.f15736a.add(m0.ADD);
        this.f15736a.add(m0.DIVIDE);
        this.f15736a.add(m0.MODULUS);
        this.f15736a.add(m0.MULTIPLY);
        this.f15736a.add(m0.NEGATE);
        this.f15736a.add(m0.POST_DECREMENT);
        this.f15736a.add(m0.POST_INCREMENT);
        this.f15736a.add(m0.PRE_DECREMENT);
        this.f15736a.add(m0.PRE_INCREMENT);
        this.f15736a.add(m0.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        m0 m0Var = m0.ADD;
        int iOrdinal = u5.e(str).ordinal();
        if (iOrdinal == 0) {
            u5.a(m0.ADD.name(), 2, list);
            p pVarA = t4Var.a((p) list.get(0));
            p pVarA2 = t4Var.a((p) list.get(1));
            if (!(pVarA instanceof l) && !(pVarA instanceof t) && !(pVarA2 instanceof l) && !(pVarA2 instanceof t)) {
                return new i(Double.valueOf(pVarA.g().doubleValue() + pVarA2.g().doubleValue()));
            }
            return new t(String.valueOf(pVarA.e()).concat(String.valueOf(pVarA2.e())));
        }
        if (iOrdinal == 21) {
            u5.a(m0.DIVIDE.name(), 2, list);
            return new i(Double.valueOf(t4Var.a((p) list.get(0)).g().doubleValue() / t4Var.a((p) list.get(1)).g().doubleValue()));
        }
        if (iOrdinal == 59) {
            u5.a(m0.SUBTRACT.name(), 2, list);
            return new i(Double.valueOf(t4Var.a((p) list.get(0)).g().doubleValue() + new i(Double.valueOf(-t4Var.a((p) list.get(1)).g().doubleValue())).g().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            u5.a(str, 2, list);
            p pVarA3 = t4Var.a((p) list.get(0));
            t4Var.a((p) list.get(1));
            return pVarA3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            u5.a(str, 1, list);
            return t4Var.a((p) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                u5.a(m0.MODULUS.name(), 2, list);
                return new i(Double.valueOf(t4Var.a((p) list.get(0)).g().doubleValue() % t4Var.a((p) list.get(1)).g().doubleValue()));
            case 45:
                u5.a(m0.MULTIPLY.name(), 2, list);
                return new i(Double.valueOf(t4Var.a((p) list.get(0)).g().doubleValue() * t4Var.a((p) list.get(1)).g().doubleValue()));
            case 46:
                u5.a(m0.NEGATE.name(), 1, list);
                return new i(Double.valueOf(-t4Var.a((p) list.get(0)).g().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
