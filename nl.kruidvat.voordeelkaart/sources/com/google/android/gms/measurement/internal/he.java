package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.se;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class he {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.e7 f16252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BitSet f16253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitSet f16254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f16255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f16256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ e f16257h;

    /* synthetic */ he(e eVar, String str, com.google.android.gms.internal.measurement.e7 e7Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, byte[] bArr) {
        Objects.requireNonNull(eVar);
        this.f16257h = eVar;
        this.f16250a = str;
        this.f16253d = bitSet;
        this.f16254e = bitSet2;
        this.f16255f = map;
        this.f16256g = new f2.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f16256g.put(num, arrayList);
        }
        this.f16251b = false;
        this.f16252c = e7Var;
    }

    final void a(@NonNull c cVar) {
        int iA = cVar.a();
        if (cVar.f15956c != null) {
            this.f16254e.set(iA, true);
        }
        Boolean bool = cVar.f15957d;
        if (bool != null) {
            this.f16253d.set(iA, bool.booleanValue());
        }
        if (cVar.f15958e != null) {
            Map map = this.f16255f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l11 = (Long) map.get(numValueOf);
            long jLongValue = cVar.f15958e.longValue() / 1000;
            if (l11 == null || jLongValue > l11.longValue()) {
                this.f16255f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (cVar.f15959f != null) {
            Map map2 = this.f16256g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f16256g.put(numValueOf2, arrayList);
            }
            if (cVar.b()) {
                arrayList.clear();
            }
            se.a();
            w6 w6Var = this.f16257h.f16952a;
            m mVarW = w6Var.w();
            String str = this.f16250a;
            b5 b5Var = c5.G0;
            if (mVarW.H(str, b5Var) && cVar.c()) {
                arrayList.clear();
            }
            se.a();
            if (!w6Var.w().H(this.f16250a, b5Var)) {
                arrayList.add(Long.valueOf(cVar.f15959f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(cVar.f15959f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    @NonNull
    final com.google.android.gms.internal.measurement.b6 b(int i11) {
        ArrayList arrayList;
        List list;
        com.google.android.gms.internal.measurement.a6 a6VarL = com.google.android.gms.internal.measurement.b6.L();
        a6VarL.v(i11);
        a6VarL.y(this.f16251b);
        com.google.android.gms.internal.measurement.e7 e7Var = this.f16252c;
        if (e7Var != null) {
            a6VarL.x(e7Var);
        }
        com.google.android.gms.internal.measurement.d7 d7VarM = com.google.android.gms.internal.measurement.e7.M();
        d7VarM.x(td.Q(this.f16253d));
        d7VarM.v(td.Q(this.f16254e));
        Map map = this.f16255f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f16255f.keySet()) {
                int iIntValue = num.intValue();
                Long l11 = (Long) this.f16255f.get(num);
                if (l11 != null) {
                    com.google.android.gms.internal.measurement.k6 k6VarI = com.google.android.gms.internal.measurement.l6.I();
                    k6VarI.v(iIntValue);
                    k6VarI.w(l11.longValue());
                    arrayList2.add((com.google.android.gms.internal.measurement.l6) k6VarI.s());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            d7VarM.z(arrayList);
        }
        Map map2 = this.f16256g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f16256g.keySet()) {
                com.google.android.gms.internal.measurement.f7 f7VarJ = com.google.android.gms.internal.measurement.g7.J();
                f7VarJ.v(num2.intValue());
                List list2 = (List) this.f16256g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    f7VarJ.w(list2);
                }
                arrayList3.add((com.google.android.gms.internal.measurement.g7) f7VarJ.s());
            }
            list = arrayList3;
        }
        d7VarM.C(list);
        a6VarL.w(d7VarM);
        return (com.google.android.gms.internal.measurement.b6) a6VarL.s();
    }

    final /* synthetic */ BitSet c() {
        return this.f16253d;
    }

    /* synthetic */ he(e eVar, String str, byte[] bArr) {
        Objects.requireNonNull(eVar);
        this.f16257h = eVar;
        this.f16250a = str;
        this.f16251b = true;
        this.f16253d = new BitSet();
        this.f16254e = new BitSet();
        this.f16255f = new f2.a();
        this.f16256g = new f2.a();
    }
}
