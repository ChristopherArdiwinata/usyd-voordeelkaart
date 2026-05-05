package com.google.firebase.firestore.local;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;

/* JADX INFO: compiled from: MemoryDocumentOverlayCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class j0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TreeMap<pv.k, qv.k> f19199a = new TreeMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Set<pv.k>> f19200b = new HashMap();

    private void e(int i11, qv.f fVar) {
        qv.k kVar = this.f19199a.get(fVar.g());
        if (kVar != null) {
            this.f19200b.get(Integer.valueOf(kVar.c())).remove(fVar.g());
        }
        this.f19199a.put(fVar.g(), qv.k.a(i11, fVar));
        if (this.f19200b.get(Integer.valueOf(i11)) == null) {
            this.f19200b.put(Integer.valueOf(i11), new HashSet());
        }
        this.f19200b.get(Integer.valueOf(i11)).add(fVar.g());
    }

    @Override // com.google.firebase.firestore.local.b
    public void a(int i11) {
        if (this.f19200b.containsKey(Integer.valueOf(i11))) {
            Set<pv.k> set = this.f19200b.get(Integer.valueOf(i11));
            this.f19200b.remove(Integer.valueOf(i11));
            Iterator<pv.k> it = set.iterator();
            while (it.hasNext()) {
                this.f19199a.remove(it.next());
            }
        }
    }

    @Override // com.google.firebase.firestore.local.b
    public void b(int i11, Map<pv.k, qv.f> map) {
        for (Map.Entry<pv.k, qv.f> entry : map.entrySet()) {
            e(i11, (qv.f) vv.s.d(entry.getValue(), "null value for key: %s", entry.getKey()));
        }
    }

    @Override // com.google.firebase.firestore.local.b
    public Map<pv.k, qv.k> c(SortedSet<pv.k> sortedSet) {
        HashMap map = new HashMap();
        for (pv.k kVar : sortedSet) {
            qv.k kVar2 = this.f19199a.get(kVar);
            if (kVar2 != null) {
                map.put(kVar, kVar2);
            }
        }
        return map;
    }

    @Override // com.google.firebase.firestore.local.b
    public Map<pv.k, qv.k> d(String str, int i11, int i12) {
        TreeMap treeMap = new TreeMap();
        for (qv.k kVar : this.f19199a.values()) {
            if (kVar.b().k().equals(str) && kVar.c() > i11) {
                Map map = (Map) treeMap.get(Integer.valueOf(kVar.c()));
                if (map == null) {
                    map = new HashMap();
                    treeMap.put(Integer.valueOf(kVar.c()), map);
                }
                map.put(kVar.b(), kVar);
            }
        }
        HashMap map2 = new HashMap();
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            map2.putAll((Map) it.next());
            if (map2.size() >= i12) {
                break;
            }
        }
        return map2;
    }
}
