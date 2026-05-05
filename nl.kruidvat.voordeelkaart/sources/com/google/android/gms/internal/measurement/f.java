package com.google.android.gms.internal.measurement;

import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Iterable, p, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SortedMap f15350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f15351b;

    public f() {
        this.f15350a = new TreeMap();
        this.f15351b = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final p b(String str) {
        p pVar;
        return "length".equals(str) ? new i(Double.valueOf(o())) : (!i(str) || (pVar = (p) this.f15351b.get(str)) == null) ? p.f15590w : pVar;
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final void c(String str, p pVar) {
        if (pVar == null) {
            this.f15351b.remove(str);
        } else {
            this.f15351b.put(str, pVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        return y(",");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (o() != fVar.o()) {
            return false;
        }
        SortedMap sortedMap = this.f15350a;
        if (sortedMap.isEmpty()) {
            return fVar.f15350a.isEmpty();
        }
        for (int iIntValue = ((Integer) sortedMap.firstKey()).intValue(); iIntValue <= ((Integer) sortedMap.lastKey()).intValue(); iIntValue++) {
            if (!q(iIntValue).equals(fVar.q(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        SortedMap sortedMap = this.f15350a;
        return sortedMap.size() == 1 ? q(0).g() : sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return new d(this, this.f15350a.keySet().iterator(), this.f15351b.keySet().iterator());
    }

    public final int hashCode() {
        return this.f15350a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.l
    public final boolean i(String str) {
        return "length".equals(str) || this.f15351b.containsKey(str);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this);
    }

    public final List j() {
        ArrayList arrayList = new ArrayList(o());
        for (int i11 = 0; i11 < o(); i11++) {
            arrayList.add(q(i11));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        f fVar = new f();
        for (Map.Entry entry : this.f15350a.entrySet()) {
            if (entry.getValue() instanceof l) {
                fVar.f15350a.put((Integer) entry.getKey(), (p) entry.getValue());
            } else {
                fVar.f15350a.put((Integer) entry.getKey(), ((p) entry.getValue()).l());
            }
        }
        return fVar;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || Constants.PUSH.equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? c0.a(str, this, t4Var, list) : l.a(this, new t(str), t4Var, list);
    }

    public final Iterator n() {
        return this.f15350a.keySet().iterator();
    }

    public final int o() {
        SortedMap sortedMap = this.f15350a;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    public final int p() {
        return this.f15350a.size();
    }

    public final p q(int i11) {
        p pVar;
        if (i11 < o()) {
            return (!t(i11) || (pVar = (p) this.f15350a.get(Integer.valueOf(i11))) == null) ? p.f15590w : pVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @RequiresNonNull({"elements"})
    public final void r(int i11, p pVar) {
        if (i11 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
            sb2.append("Out of bounds index: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (pVar == null) {
            this.f15350a.remove(Integer.valueOf(i11));
        } else {
            this.f15350a.put(Integer.valueOf(i11), pVar);
        }
    }

    public final boolean t(int i11) {
        if (i11 >= 0) {
            SortedMap sortedMap = this.f15350a;
            if (i11 <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i11));
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
        sb2.append("Out of bounds index: ");
        sb2.append(i11);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final String toString() {
        return y(",");
    }

    public final void v() {
        this.f15350a.clear();
    }

    public final void w(int i11, p pVar) {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
            sb2.append("Invalid value index: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 >= o()) {
            r(i11, pVar);
            return;
        }
        SortedMap sortedMap = this.f15350a;
        for (int iIntValue = ((Integer) sortedMap.lastKey()).intValue(); iIntValue >= i11; iIntValue--) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            p pVar2 = (p) sortedMap.get(numValueOf);
            if (pVar2 != null) {
                r(iIntValue + 1, pVar2);
                sortedMap.remove(numValueOf);
            }
        }
        r(i11, pVar);
    }

    public final void x(int i11) {
        SortedMap sortedMap = this.f15350a;
        int iIntValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i11 > iIntValue || i11 < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i11));
        if (i11 == iIntValue) {
            int i12 = i11 - 1;
            Integer numValueOf = Integer.valueOf(i12);
            if (sortedMap.containsKey(numValueOf) || i12 < 0) {
                return;
            }
            sortedMap.put(numValueOf, p.f15590w);
            return;
        }
        while (true) {
            i11++;
            if (i11 > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i11);
            p pVar = (p) sortedMap.get(numValueOf2);
            if (pVar != null) {
                sortedMap.put(Integer.valueOf(i11 - 1), pVar);
                sortedMap.remove(numValueOf2);
            }
        }
    }

    public final String y(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.f15350a.isEmpty()) {
            int i11 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i11 >= o()) {
                    break;
                }
                p pVarQ = q(i11);
                sb2.append(str2);
                if (!(pVarQ instanceof u) && !(pVarQ instanceof n)) {
                    sb2.append(pVarQ.e());
                }
                i11++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    public f(List list) {
        this();
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                r(i11, (p) list.get(i11));
            }
        }
    }
}
