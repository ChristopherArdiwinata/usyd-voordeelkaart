package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class m implements p, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f15506a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.l
    public final p b(String str) {
        Map map = this.f15506a;
        return map.containsKey(str) ? (p) map.get(str) : p.f15590w;
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final void c(String str, p pVar) {
        if (pVar == null) {
            this.f15506a.remove(str);
        } else {
            this.f15506a.put(str, pVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        return "[object Object]";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return this.f15506a.equals(((m) obj).f15506a);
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
        return l.d(this.f15506a);
    }

    public final int hashCode() {
        return this.f15506a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final boolean i(String str) {
        return this.f15506a.containsKey(str);
    }

    public final List j() {
        return new ArrayList(this.f15506a.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        m mVar = new m();
        for (Map.Entry entry : this.f15506a.entrySet()) {
            if (entry.getValue() instanceof l) {
                mVar.f15506a.put((String) entry.getKey(), (p) entry.getValue());
            } else {
                mVar.f15506a.put((String) entry.getKey(), ((p) entry.getValue()).l());
            }
        }
        return mVar;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public p m(String str, t4 t4Var, List list) {
        return "toString".equals(str) ? new t(toString()) : l.a(this, new t(str), t4Var, list);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        Map map = this.f15506a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb2.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }
}
