package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends w {
    protected d0() {
        this.f15736a.add(m0.AND);
        this.f15736a.add(m0.NOT);
        this.f15736a.add(m0.OR);
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        m0 m0Var = m0.ADD;
        int iOrdinal = u5.e(str).ordinal();
        if (iOrdinal == 1) {
            u5.a(m0.AND.name(), 2, list);
            p pVarA = t4Var.a((p) list.get(0));
            return pVarA.f().booleanValue() ? t4Var.a((p) list.get(1)) : pVarA;
        }
        if (iOrdinal == 47) {
            u5.a(m0.NOT.name(), 1, list);
            return new g(Boolean.valueOf(!t4Var.a((p) list.get(0)).f().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        u5.a(m0.OR.name(), 2, list);
        p pVarA2 = t4Var.a((p) list.get(0));
        return !pVarA2.f().booleanValue() ? t4Var.a((p) list.get(1)) : pVarA2;
    }
}
