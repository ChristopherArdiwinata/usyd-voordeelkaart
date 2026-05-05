package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements p, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f15438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map f15439b = new HashMap();

    public j(String str) {
        this.f15438a = str;
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final p b(String str) {
        Map map = this.f15439b;
        return map.containsKey(str) ? (p) map.get(str) : p.f15590w;
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final void c(String str, p pVar) {
        if (pVar == null) {
            this.f15439b.remove(str);
        } else {
            this.f15439b.put(str, pVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        return this.f15438a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        String str = this.f15438a;
        if (str != null) {
            return str.equals(jVar.f15438a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return l.d(this.f15439b);
    }

    public final int hashCode() {
        String str = this.f15438a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final boolean i(String str) {
        return this.f15439b.containsKey(str);
    }

    public abstract p j(t4 t4Var, List list);

    public final String k() {
        return this.f15438a;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        return "toString".equals(str) ? new t(this.f15438a) : l.a(this, new t(str), t4Var, list);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public p l() {
        return this;
    }
}
