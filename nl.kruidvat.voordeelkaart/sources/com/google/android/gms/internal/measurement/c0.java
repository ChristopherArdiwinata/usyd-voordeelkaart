package com.google.android.gms.internal.measurement;

import com.adjust.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static p a(String str, f fVar, t4 t4Var, List list) {
        double dO;
        Double dValueOf = Double.valueOf(-1.0d);
        String strE = ",";
        double dO2 = 0.0d;
        j jVar = null;
        int i11 = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    u5.a("toString", 0, list);
                    return new t(fVar.y(","));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    f fVar2 = (f) fVar.l();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            p pVarA = t4Var.a((p) it.next());
                            if (pVarA instanceof h) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            int iO = fVar2.o();
                            if (pVarA instanceof f) {
                                f fVar3 = (f) pVarA;
                                Iterator itN = fVar3.n();
                                while (itN.hasNext()) {
                                    Integer num = (Integer) itN.next();
                                    fVar2.r(num.intValue() + iO, fVar3.q(num.intValue()));
                                }
                            } else {
                                fVar2.r(iO, pVarA);
                            }
                        }
                    }
                    return fVar2;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1274492040:
                if (str.equals("filter")) {
                    u5.a("filter", 1, list);
                    p pVarA2 = t4Var.a((p) list.get(0));
                    if (!(pVarA2 instanceof o)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (fVar.p() == 0) {
                        return new f();
                    }
                    f fVar4 = (f) fVar.l();
                    f fVarC = c(fVar, t4Var, (o) pVarA2, null, Boolean.TRUE);
                    f fVar5 = new f();
                    Iterator itN2 = fVarC.n();
                    while (itN2.hasNext()) {
                        fVar5.r(fVar5.o(), fVar4.q(((Integer) itN2.next()).intValue()));
                    }
                    return fVar5;
                }
                throw new IllegalArgumentException("Command not supported");
            case -934873754:
                if (str.equals("reduce")) {
                    return b(fVar, t4Var, list, true);
                }
                throw new IllegalArgumentException("Command not supported");
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new f();
                    }
                    int i12 = (int) u5.i(t4Var.a((p) list.get(0)).g().doubleValue());
                    if (i12 < 0) {
                        i12 = Math.max(0, i12 + fVar.o());
                    } else if (i12 > fVar.o()) {
                        i12 = fVar.o();
                    }
                    int iO2 = fVar.o();
                    f fVar6 = new f();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) u5.i(t4Var.a((p) list.get(1)).g().doubleValue()));
                        if (iMax > 0) {
                            for (int i13 = i12; i13 < Math.min(iO2, i12 + iMax); i13++) {
                                fVar6.r(fVar6.o(), fVar.q(i12));
                                fVar.x(i12);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i14 = 2; i14 < list.size(); i14++) {
                                p pVarA3 = t4Var.a((p) list.get(i14));
                                if (pVarA3 instanceof h) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                fVar.w((i12 + i14) - 2, pVarA3);
                            }
                        }
                    } else {
                        while (i12 < iO2) {
                            fVar6.r(fVar6.o(), fVar.q(i12));
                            fVar.r(i12, null);
                            i12++;
                        }
                    }
                    return fVar6;
                }
                throw new IllegalArgumentException("Command not supported");
            case -678635926:
                if (str.equals("forEach")) {
                    u5.a("forEach", 1, list);
                    p pVarA4 = t4Var.a((p) list.get(0));
                    if (!(pVarA4 instanceof o)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (fVar.p() == 0) {
                        return p.f15590w;
                    }
                    c(fVar, t4Var, (o) pVarA4, null, null);
                    return p.f15590w;
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    u5.c("lastIndexOf", 2, list);
                    p pVarA5 = p.f15590w;
                    if (!list.isEmpty()) {
                        pVarA5 = t4Var.a((p) list.get(0));
                    }
                    int iO3 = fVar.o() - 1;
                    if (list.size() > 1) {
                        p pVarA6 = t4Var.a((p) list.get(1));
                        dO = Double.isNaN(pVarA6.g().doubleValue()) ? fVar.o() - 1 : u5.i(pVarA6.g().doubleValue());
                        if (dO < 0.0d) {
                            dO += (double) fVar.o();
                        }
                    } else {
                        dO = iO3;
                    }
                    if (dO < 0.0d) {
                        return new i(dValueOf);
                    }
                    for (int iMin = (int) Math.min(fVar.o(), dO); iMin >= 0; iMin--) {
                        if (fVar.t(iMin) && u5.f(fVar.q(iMin), pVarA5)) {
                            return new i(Double.valueOf(iMin));
                        }
                    }
                    return new i(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        f fVar7 = new f();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            p pVarA7 = t4Var.a((p) it2.next());
                            if (pVarA7 instanceof h) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            fVar7.r(fVar7.o(), pVarA7);
                        }
                        int iO4 = fVar7.o();
                        Iterator itN3 = fVar.n();
                        while (itN3.hasNext()) {
                            Integer num2 = (Integer) itN3.next();
                            fVar7.r(num2.intValue() + iO4, fVar.q(num2.intValue()));
                        }
                        fVar.v();
                        Iterator itN4 = fVar7.n();
                        while (itN4.hasNext()) {
                            Integer num3 = (Integer) itN4.next();
                            fVar.r(num3.intValue(), fVar7.q(num3.intValue()));
                        }
                    }
                    return new i(Double.valueOf(fVar.o()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 107868:
                if (str.equals("map")) {
                    u5.a("map", 1, list);
                    p pVarA8 = t4Var.a((p) list.get(0));
                    if (pVarA8 instanceof o) {
                        return fVar.o() == 0 ? new f() : c(fVar, t4Var, (o) pVarA8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 111185:
                if (str.equals("pop")) {
                    u5.a("pop", 0, list);
                    int iO5 = fVar.o();
                    if (iO5 == 0) {
                        return p.f15590w;
                    }
                    int i15 = iO5 - 1;
                    p pVarQ = fVar.q(i15);
                    fVar.x(i15);
                    return pVarQ;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3267882:
                if (str.equals("join")) {
                    u5.c("join", 1, list);
                    if (fVar.o() == 0) {
                        return p.P;
                    }
                    if (!list.isEmpty()) {
                        p pVarA9 = t4Var.a((p) list.get(0));
                        strE = ((pVarA9 instanceof n) || (pVarA9 instanceof u)) ? "" : pVarA9.e();
                    }
                    return new t(fVar.y(strE));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3452698:
                if (str.equals(Constants.PUSH)) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            fVar.r(fVar.o(), t4Var.a((p) it3.next()));
                        }
                    }
                    return new i(Double.valueOf(fVar.o()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536116:
                if (str.equals("some")) {
                    u5.a("some", 1, list);
                    p pVarA10 = t4Var.a((p) list.get(0));
                    if (!(pVarA10 instanceof j)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (fVar.o() == 0) {
                        return p.O;
                    }
                    j jVar2 = (j) pVarA10;
                    Iterator itN5 = fVar.n();
                    while (itN5.hasNext()) {
                        int iIntValue = ((Integer) itN5.next()).intValue();
                        if (fVar.t(iIntValue) && jVar2.j(t4Var, Arrays.asList(fVar.q(iIntValue), new i(Double.valueOf(iIntValue)), fVar)).f().booleanValue()) {
                            return p.K;
                        }
                    }
                    return p.O;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536286:
                if (str.equals("sort")) {
                    u5.c("sort", 1, list);
                    if (fVar.o() >= 2) {
                        List listJ = fVar.j();
                        if (!list.isEmpty()) {
                            p pVarA11 = t4Var.a((p) list.get(0));
                            if (!(pVarA11 instanceof j)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            jVar = (j) pVarA11;
                        }
                        Collections.sort(listJ, new a0(jVar, t4Var));
                        fVar.v();
                        Iterator it4 = listJ.iterator();
                        while (it4.hasNext()) {
                            fVar.r(i11, (p) it4.next());
                            i11++;
                        }
                    }
                    return fVar;
                }
                throw new IllegalArgumentException("Command not supported");
            case 96891675:
                if (str.equals("every")) {
                    u5.a("every", 1, list);
                    p pVarA12 = t4Var.a((p) list.get(0));
                    if (pVarA12 instanceof o) {
                        return fVar.o() == 0 ? p.K : c(fVar, t4Var, (o) pVarA12, Boolean.FALSE, Boolean.TRUE).o() != fVar.o() ? p.O : p.K;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 109407362:
                if (str.equals("shift")) {
                    u5.a("shift", 0, list);
                    if (fVar.o() == 0) {
                        return p.f15590w;
                    }
                    p pVarQ2 = fVar.q(0);
                    fVar.x(0);
                    return pVarQ2;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    u5.c("slice", 2, list);
                    if (list.isEmpty()) {
                        return fVar.l();
                    }
                    double dO3 = fVar.o();
                    double dI = u5.i(t4Var.a((p) list.get(0)).g().doubleValue());
                    double dMax = dI < 0.0d ? Math.max(dI + dO3, 0.0d) : Math.min(dI, dO3);
                    if (list.size() == 2) {
                        double dI2 = u5.i(t4Var.a((p) list.get(1)).g().doubleValue());
                        dO3 = dI2 < 0.0d ? Math.max(dO3 + dI2, 0.0d) : Math.min(dO3, dI2);
                    }
                    f fVar8 = new f();
                    for (int i16 = (int) dMax; i16 < dO3; i16++) {
                        fVar8.r(fVar8.o(), fVar.q(i16));
                    }
                    return fVar8;
                }
                throw new IllegalArgumentException("Command not supported");
            case 965561430:
                if (str.equals("reduceRight")) {
                    return b(fVar, t4Var, list, false);
                }
                throw new IllegalArgumentException("Command not supported");
            case 1099846370:
                if (str.equals("reverse")) {
                    u5.a("reverse", 0, list);
                    int iO6 = fVar.o();
                    if (iO6 != 0) {
                        while (i11 < iO6 / 2) {
                            if (fVar.t(i11)) {
                                p pVarQ3 = fVar.q(i11);
                                fVar.r(i11, null);
                                int i17 = (iO6 - 1) - i11;
                                if (fVar.t(i17)) {
                                    fVar.r(i11, fVar.q(i17));
                                }
                                fVar.r(i17, pVarQ3);
                            }
                            i11++;
                        }
                    }
                    return fVar;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    u5.c("indexOf", 2, list);
                    p pVarA13 = p.f15590w;
                    if (!list.isEmpty()) {
                        pVarA13 = t4Var.a((p) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dI3 = u5.i(t4Var.a((p) list.get(1)).g().doubleValue());
                        if (dI3 >= fVar.o()) {
                            return new i(dValueOf);
                        }
                        dO2 = dI3 < 0.0d ? ((double) fVar.o()) + dI3 : dI3;
                    }
                    Iterator itN6 = fVar.n();
                    while (itN6.hasNext()) {
                        int iIntValue2 = ((Integer) itN6.next()).intValue();
                        double d11 = iIntValue2;
                        if (d11 >= dO2 && u5.f(fVar.q(iIntValue2), pVarA13)) {
                            return new i(Double.valueOf(d11));
                        }
                    }
                    return new i(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static p b(f fVar, t4 t4Var, List list, boolean z11) {
        p pVarJ;
        u5.b("reduce", 1, list);
        u5.c("reduce", 2, list);
        p pVarA = t4Var.a((p) list.get(0));
        if (!(pVarA instanceof j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            pVarJ = t4Var.a((p) list.get(1));
            if (pVarJ instanceof h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (fVar.o() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            pVarJ = null;
        }
        j jVar = (j) pVarA;
        int iO = fVar.o();
        int i11 = z11 ? 0 : iO - 1;
        int i12 = z11 ? iO - 1 : 0;
        int i13 = true == z11 ? 1 : -1;
        if (pVarJ == null) {
            pVarJ = fVar.q(i11);
            i11 += i13;
        }
        while ((i12 - i11) * i13 >= 0) {
            if (fVar.t(i11)) {
                pVarJ = jVar.j(t4Var, Arrays.asList(pVarJ, fVar.q(i11), new i(Double.valueOf(i11)), fVar));
                if (pVarJ instanceof h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i11 += i13;
            } else {
                i11 += i13;
            }
        }
        return pVarJ;
    }

    private static f c(f fVar, t4 t4Var, j jVar, Boolean bool, Boolean bool2) {
        f fVar2 = new f();
        Iterator itN = fVar.n();
        while (itN.hasNext()) {
            int iIntValue = ((Integer) itN.next()).intValue();
            if (fVar.t(iIntValue)) {
                p pVarJ = jVar.j(t4Var, Arrays.asList(fVar.q(iIntValue), new i(Double.valueOf(iIntValue)), fVar));
                if (pVarJ.f().equals(bool)) {
                    break;
                }
                if (bool2 == null || pVarJ.f().equals(bool2)) {
                    fVar2.r(iIntValue, pVarJ);
                }
            }
        }
        return fVar2;
    }
}
