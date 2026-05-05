package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t4 f15669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final x f15670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f15671c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f15672d = new HashMap();

    public t4(t4 t4Var, x xVar) {
        this.f15669a = t4Var;
        this.f15670b = xVar;
    }

    public final p a(p pVar) {
        return this.f15670b.b(this, pVar);
    }

    public final p b(f fVar) {
        p pVarB = p.f15590w;
        Iterator itN = fVar.n();
        while (itN.hasNext()) {
            pVarB = this.f15670b.b(this, fVar.q(((Integer) itN.next()).intValue()));
            if (pVarB instanceof h) {
                break;
            }
        }
        return pVarB;
    }

    public final t4 c() {
        return new t4(this, this.f15670b);
    }

    public final boolean d(String str) {
        if (this.f15671c.containsKey(str)) {
            return true;
        }
        t4 t4Var = this.f15669a;
        if (t4Var != null) {
            return t4Var.d(str);
        }
        return false;
    }

    public final void e(String str, p pVar) {
        t4 t4Var;
        Map map = this.f15671c;
        if (!map.containsKey(str) && (t4Var = this.f15669a) != null && t4Var.d(str)) {
            t4Var.e(str, pVar);
        } else {
            if (this.f15672d.containsKey(str)) {
                return;
            }
            if (pVar == null) {
                map.remove(str);
            } else {
                map.put(str, pVar);
            }
        }
    }

    public final void f(String str, p pVar) {
        if (this.f15672d.containsKey(str)) {
            return;
        }
        if (pVar == null) {
            this.f15671c.remove(str);
        } else {
            this.f15671c.put(str, pVar);
        }
    }

    public final void g(String str, p pVar) {
        f(str, pVar);
        this.f15672d.put(str, Boolean.TRUE);
    }

    public final p h(String str) {
        Map map = this.f15671c;
        if (map.containsKey(str)) {
            return (p) map.get(str);
        }
        t4 t4Var = this.f15669a;
        if (t4Var != null) {
            return t4Var.h(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }
}
