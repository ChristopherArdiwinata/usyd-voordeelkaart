package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f15750a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final k0 f15751b = new k0();

    public x() {
        a(new v());
        a(new y());
        a(new z());
        a(new d0());
        a(new i0());
        a(new j0());
        a(new l0());
    }

    final void a(w wVar) {
        Iterator it = wVar.f15736a.iterator();
        while (it.hasNext()) {
            this.f15750a.put(((m0) it.next()).b().toString(), wVar);
        }
    }

    public final p b(t4 t4Var, p pVar) {
        u5.l(t4Var);
        if (!(pVar instanceof q)) {
            return pVar;
        }
        q qVar = (q) pVar;
        ArrayList arrayListB = qVar.b();
        String strA = qVar.a();
        Map map = this.f15750a;
        return (map.containsKey(strA) ? (w) map.get(strA) : this.f15751b).a(strA, t4Var, arrayListB);
    }
}
