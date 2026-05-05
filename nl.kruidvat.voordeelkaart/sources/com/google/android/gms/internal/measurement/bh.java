package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TreeMap f15240a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TreeMap f15241b = new TreeMap();

    private static final int c(t4 t4Var, o oVar, p pVar) {
        p pVarJ = oVar.j(t4Var, Collections.singletonList(pVar));
        if (pVarJ instanceof i) {
            return u5.g(pVarJ.g().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i11, o oVar, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f15241b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f15240a;
        }
        if (treeMap.containsKey(Integer.valueOf(i11))) {
            i11 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i11), oVar);
    }

    public final void b(t4 t4Var, c cVar) {
        x9 x9Var = new x9(cVar);
        TreeMap treeMap = this.f15240a;
        for (Integer num : treeMap.keySet()) {
            b bVarClone = cVar.c().clone();
            int iC = c(t4Var, (o) treeMap.get(num), x9Var);
            if (iC == 2 || iC == -1) {
                cVar.d(bVarClone);
            }
        }
        TreeMap treeMap2 = this.f15241b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            c(t4Var, (o) treeMap2.get((Integer) it.next()), x9Var);
        }
    }
}
