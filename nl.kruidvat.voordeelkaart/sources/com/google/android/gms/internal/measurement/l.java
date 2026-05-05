package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface l {
    static p a(l lVar, p pVar, t4 t4Var, List list) {
        if (lVar.i(pVar.e())) {
            p pVarB = lVar.b(pVar.e());
            if (pVarB instanceof j) {
                return ((j) pVarB).j(t4Var, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", pVar.e()));
        }
        if (!"hasOwnProperty".equals(pVar.e())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", pVar.e()));
        }
        u5.a("hasOwnProperty", 1, list);
        return lVar.i(t4Var.a((p) list.get(0)).e()) ? p.K : p.O;
    }

    static Iterator d(Map map) {
        return new k(map.keySet().iterator());
    }

    p b(String str);

    void c(String str, p pVar);

    boolean i(String str);
}
