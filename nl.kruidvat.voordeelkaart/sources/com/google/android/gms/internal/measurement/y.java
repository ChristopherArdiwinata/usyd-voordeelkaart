package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends w {
    public y() {
        this.f15736a.add(m0.EQUALS);
        this.f15736a.add(m0.GREATER_THAN);
        this.f15736a.add(m0.GREATER_THAN_EQUALS);
        this.f15736a.add(m0.IDENTITY_EQUALS);
        this.f15736a.add(m0.IDENTITY_NOT_EQUALS);
        this.f15736a.add(m0.LESS_THAN);
        this.f15736a.add(m0.LESS_THAN_EQUALS);
        this.f15736a.add(m0.NOT_EQUALS);
    }

    private static boolean c(p pVar, p pVar2) {
        if (pVar instanceof l) {
            pVar = new t(pVar.e());
        }
        if (pVar2 instanceof l) {
            pVar2 = new t(pVar2.e());
        }
        if ((pVar instanceof t) && (pVar2 instanceof t)) {
            return pVar.e().compareTo(pVar2.e()) < 0;
        }
        double dDoubleValue = pVar.g().doubleValue();
        double dDoubleValue2 = pVar2.g().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean d(p pVar, p pVar2) {
        if (pVar.getClass().equals(pVar2.getClass())) {
            if ((pVar instanceof u) || (pVar instanceof n)) {
                return true;
            }
            return pVar instanceof i ? (Double.isNaN(pVar.g().doubleValue()) || Double.isNaN(pVar2.g().doubleValue()) || pVar.g().doubleValue() != pVar2.g().doubleValue()) ? false : true : pVar instanceof t ? pVar.e().equals(pVar2.e()) : pVar instanceof g ? pVar.f().equals(pVar2.f()) : pVar == pVar2;
        }
        if (((pVar instanceof u) || (pVar instanceof n)) && ((pVar2 instanceof u) || (pVar2 instanceof n))) {
            return true;
        }
        boolean z11 = pVar instanceof i;
        if (z11 && (pVar2 instanceof t)) {
            return d(pVar, new i(pVar2.g()));
        }
        boolean z12 = pVar instanceof t;
        if (z12 && (pVar2 instanceof i)) {
            return d(new i(pVar.g()), pVar2);
        }
        if (pVar instanceof g) {
            return d(new i(pVar.g()), pVar2);
        }
        if (pVar2 instanceof g) {
            return d(pVar, new i(pVar2.g()));
        }
        if ((z12 || z11) && (pVar2 instanceof l)) {
            return d(pVar, new t(pVar2.e()));
        }
        if ((pVar instanceof l) && ((pVar2 instanceof t) || (pVar2 instanceof i))) {
            return d(new t(pVar.e()), pVar2);
        }
        return false;
    }

    private static boolean e(p pVar, p pVar2) {
        if (pVar instanceof l) {
            pVar = new t(pVar.e());
        }
        if (pVar2 instanceof l) {
            pVar2 = new t(pVar2.e());
        }
        return (((pVar instanceof t) && (pVar2 instanceof t)) || !(Double.isNaN(pVar.g().doubleValue()) || Double.isNaN(pVar2.g().doubleValue()))) && !c(pVar2, pVar);
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        boolean zD;
        boolean zD2;
        u5.a(u5.e(str).name(), 2, list);
        p pVarA = t4Var.a((p) list.get(0));
        p pVarA2 = t4Var.a((p) list.get(1));
        int iOrdinal = u5.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zD2 = d(pVarA, pVarA2);
            } else if (iOrdinal == 42) {
                zD = c(pVarA, pVarA2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zD = c(pVarA2, pVarA);
                        break;
                    case 38:
                        zD = e(pVarA2, pVarA);
                        break;
                    case 39:
                        zD = u5.f(pVarA, pVarA2);
                        break;
                    case 40:
                        zD2 = u5.f(pVarA, pVarA2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                zD = e(pVarA, pVarA2);
            }
            zD = !zD2;
        } else {
            zD = d(pVarA, pVarA2);
        }
        return zD ? p.K : p.O;
    }
}
