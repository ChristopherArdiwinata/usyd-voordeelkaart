package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u5 {
    public static void a(String str, int i11, List list) {
        if (list.size() != i11) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i11), Integer.valueOf(list.size())));
        }
    }

    public static void b(String str, int i11, List list) {
        if (list.size() < i11) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i11), Integer.valueOf(list.size())));
        }
    }

    public static void c(String str, int i11, List list) {
        if (list.size() > i11) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i11), Integer.valueOf(list.size())));
        }
    }

    public static boolean d(p pVar) {
        if (pVar == null) {
            return false;
        }
        Double dG = pVar.g();
        return !dG.isNaN() && dG.doubleValue() >= 0.0d && dG.equals(Double.valueOf(Math.floor(dG.doubleValue())));
    }

    public static m0 e(String str) {
        m0 m0VarA = null;
        if (str != null && !str.isEmpty()) {
            m0VarA = m0.a(Integer.parseInt(str));
        }
        if (m0VarA != null) {
            return m0VarA;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static boolean f(p pVar, p pVar2) {
        if (!pVar.getClass().equals(pVar2.getClass())) {
            return false;
        }
        if ((pVar instanceof u) || (pVar instanceof n)) {
            return true;
        }
        if (!(pVar instanceof i)) {
            return pVar instanceof t ? pVar.e().equals(pVar2.e()) : pVar instanceof g ? pVar.f().equals(pVar2.f()) : pVar == pVar2;
        }
        if (Double.isNaN(pVar.g().doubleValue()) || Double.isNaN(pVar2.g().doubleValue())) {
            return false;
        }
        return pVar.g().equals(pVar2.g());
    }

    public static int g(double d11) {
        if (Double.isNaN(d11) || Double.isInfinite(d11) || d11 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d11 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d11))) % 4.294967296E9d);
    }

    public static long h(double d11) {
        return ((long) g(d11)) & 4294967295L;
    }

    public static double i(double d11) {
        if (Double.isNaN(d11)) {
            return 0.0d;
        }
        if (Double.isInfinite(d11) || d11 == 0.0d || d11 == 0.0d) {
            return d11;
        }
        return ((double) (d11 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d11));
    }

    public static Object j(p pVar) {
        if (p.f15591z.equals(pVar)) {
            return null;
        }
        if (p.f15590w.equals(pVar)) {
            return "";
        }
        if (pVar instanceof m) {
            return k((m) pVar);
        }
        if (!(pVar instanceof f)) {
            return !pVar.g().isNaN() ? pVar.g() : pVar.e();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((f) pVar).iterator();
        while (it.hasNext()) {
            Object objJ = j((p) it.next());
            if (objJ != null) {
                arrayList.add(objJ);
            }
        }
        return arrayList;
    }

    public static Map k(m mVar) {
        HashMap map = new HashMap();
        for (String str : mVar.j()) {
            Object objJ = j(mVar.b(str));
            if (objJ != null) {
                map.put(str, objJ);
            }
        }
        return map;
    }

    public static int l(t4 t4Var) {
        int iG = g(t4Var.h("runtime.counter").g().doubleValue() + 1.0d);
        if (iG > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        t4Var.e("runtime.counter", new i(Double.valueOf(iG)));
        return iG;
    }
}
