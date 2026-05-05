package com.google.firebase.firestore.local;

import com.google.firebase.Timestamp;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import pv.p;

/* JADX INFO: compiled from: LocalDocumentsView.java */
/* JADX INFO: loaded from: classes4.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e1 f19239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0 f19240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f19241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f19242d;

    o(e1 e1Var, v0 v0Var, b bVar, m mVar) {
        this.f19239a = e1Var;
        this.f19240b = v0Var;
        this.f19241c = bVar;
        this.f19242d = mVar;
    }

    private Map<pv.k, x0> a(Map<pv.k, pv.r> map, Map<pv.k, qv.k> map2, Set<pv.k> set) {
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (pv.r rVar : map.values()) {
            qv.k kVar = map2.get(rVar.getKey());
            if (set.contains(rVar.getKey()) && (kVar == null || (kVar.d() instanceof qv.l))) {
                map3.put(rVar.getKey(), rVar);
            } else if (kVar != null) {
                map4.put(rVar.getKey(), kVar.d().e());
                kVar.d().a(rVar, kVar.d().e(), Timestamp.s());
            } else {
                map4.put(rVar.getKey(), qv.d.f63790b);
            }
        }
        map4.putAll(h(map3));
        HashMap map5 = new HashMap();
        for (Map.Entry<pv.k, pv.r> entry : map.entrySet()) {
            map5.put(entry.getKey(), new x0(entry.getValue(), (qv.d) map4.get(entry.getKey())));
        }
        return map5;
    }

    private pv.r b(pv.k kVar, qv.k kVar2) {
        return (kVar2 == null || (kVar2.d() instanceof qv.l)) ? this.f19239a.d(kVar) : pv.r.q(kVar);
    }

    private void g(Map<pv.k, qv.k> map, Set<pv.k> set) {
        TreeSet treeSet = new TreeSet();
        for (pv.k kVar : set) {
            if (!map.containsKey(kVar)) {
                treeSet.add(kVar);
            }
        }
        map.putAll(this.f19241c.c(treeSet));
    }

    private Map<pv.k, qv.d> h(Map<pv.k, pv.r> map) {
        List<qv.g> listB = this.f19240b.b(map.keySet());
        HashMap map2 = new HashMap();
        TreeMap treeMap = new TreeMap();
        for (qv.g gVar : listB) {
            for (pv.k kVar : gVar.f()) {
                pv.r rVar = map.get(kVar);
                if (rVar != null) {
                    map2.put(kVar, gVar.b(rVar, map2.containsKey(kVar) ? (qv.d) map2.get(kVar) : qv.d.f63790b));
                    int iE = gVar.e();
                    if (!treeMap.containsKey(Integer.valueOf(iE))) {
                        treeMap.put(Integer.valueOf(iE), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(iE))).add(kVar);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap map3 = new HashMap();
            for (pv.k kVar2 : (Set) entry.getValue()) {
                if (!hashSet.contains(kVar2)) {
                    qv.f fVarC = qv.f.c(map.get(kVar2), (qv.d) map2.get(kVar2));
                    if (fVarC != null) {
                        map3.put(kVar2, fVarC);
                    }
                    hashSet.add(kVar2);
                }
            }
            this.f19241c.b(((Integer) entry.getKey()).intValue(), map3);
        }
        return map2;
    }

    cv.c<pv.k, pv.h> c(Iterable<pv.k> iterable) {
        return d(this.f19239a.c(iterable), new HashSet());
    }

    cv.c<pv.k, pv.h> d(Map<pv.k, pv.r> map, Set<pv.k> set) {
        HashMap map2 = new HashMap();
        g(map2, map.keySet());
        cv.c<pv.k, pv.h> cVarA = pv.i.a();
        for (Map.Entry<pv.k, x0> entry : a(map, map2, set).entrySet()) {
            cVarA = cVarA.f(entry.getKey(), entry.getValue().a());
        }
        return cVarA;
    }

    n e(String str, p.a aVar, int i11) {
        Map<pv.k, pv.r> mapB = this.f19239a.b(str, aVar, i11);
        Map<pv.k, qv.k> mapD = i11 - mapB.size() > 0 ? this.f19241c.d(str, aVar.i(), i11 - mapB.size()) : new HashMap<>();
        int iMax = -1;
        for (qv.k kVar : mapD.values()) {
            if (!mapB.containsKey(kVar.b())) {
                mapB.put(kVar.b(), b(kVar.b(), kVar));
            }
            iMax = Math.max(iMax, kVar.c());
        }
        g(mapD, mapB.keySet());
        return n.a(iMax, a(mapB, mapD, Collections.EMPTY_SET));
    }

    Map<pv.k, x0> f(Map<pv.k, pv.r> map) {
        HashMap map2 = new HashMap();
        g(map2, map.keySet());
        return a(map, map2, new HashSet());
    }

    void i(Set<pv.k> set) {
        h(this.f19239a.c(set));
    }
}
