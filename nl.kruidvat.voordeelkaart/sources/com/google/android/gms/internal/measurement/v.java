package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends w {
    public v() {
        this.f15736a.add(m0.BITWISE_AND);
        this.f15736a.add(m0.BITWISE_LEFT_SHIFT);
        this.f15736a.add(m0.BITWISE_NOT);
        this.f15736a.add(m0.BITWISE_OR);
        this.f15736a.add(m0.BITWISE_RIGHT_SHIFT);
        this.f15736a.add(m0.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f15736a.add(m0.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        m0 m0Var = m0.ADD;
        switch (u5.e(str).ordinal()) {
            case 4:
                u5.a(m0.BITWISE_AND.name(), 2, list);
                return new i(Double.valueOf(u5.g(t4Var.a((p) list.get(0)).g().doubleValue()) & u5.g(t4Var.a((p) list.get(1)).g().doubleValue())));
            case 5:
                u5.a(m0.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(u5.g(t4Var.a((p) list.get(0)).g().doubleValue()) << ((int) (u5.h(t4Var.a((p) list.get(1)).g().doubleValue()) & 31))));
            case 6:
                u5.a(m0.BITWISE_NOT.name(), 1, list);
                return new i(Double.valueOf(~u5.g(t4Var.a((p) list.get(0)).g().doubleValue())));
            case 7:
                u5.a(m0.BITWISE_OR.name(), 2, list);
                return new i(Double.valueOf(u5.g(t4Var.a((p) list.get(0)).g().doubleValue()) | u5.g(t4Var.a((p) list.get(1)).g().doubleValue())));
            case 8:
                u5.a(m0.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(u5.g(t4Var.a((p) list.get(0)).g().doubleValue()) >> ((int) (u5.h(t4Var.a((p) list.get(1)).g().doubleValue()) & 31))));
            case 9:
                u5.a(m0.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(u5.h(t4Var.a((p) list.get(0)).g().doubleValue()) >>> ((int) (u5.h(t4Var.a((p) list.get(1)).g().doubleValue()) & 31))));
            case 10:
                u5.a(m0.BITWISE_XOR.name(), 2, list);
                return new i(Double.valueOf(u5.g(t4Var.a((p) list.get(0)).g().doubleValue()) ^ u5.g(t4Var.a((p) list.get(1)).g().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
