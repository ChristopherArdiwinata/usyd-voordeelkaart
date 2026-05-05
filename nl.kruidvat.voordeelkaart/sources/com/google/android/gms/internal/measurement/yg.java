package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class yg extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w7 f15777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f15778d;

    public yg(w7 w7Var) {
        super("require");
        this.f15778d = new HashMap();
        this.f15777c = w7Var;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        p pVar;
        u5.a("require", 1, list);
        String strE = t4Var.a((p) list.get(0)).e();
        Map map = this.f15778d;
        if (map.containsKey(strE)) {
            return (p) map.get(strE);
        }
        Map map2 = this.f15777c.f15743a;
        if (map2.containsKey(strE)) {
            try {
                pVar = (p) ((Callable) map2.get(strE)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strE)));
            }
        } else {
            pVar = p.f15590w;
        }
        if (pVar instanceof j) {
            this.f15778d.put(strE, (j) pVar);
        }
        return pVar;
    }
}
