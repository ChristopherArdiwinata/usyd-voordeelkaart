package cp;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: StdSubtypeResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class o extends bp.d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected LinkedHashSet<bp.b> f21797a;

    @Override // bp.d
    public Collection<bp.b> a(to.q<?> qVar, yo.d dVar) {
        to.q<?> qVar2;
        ro.b bVarG = qVar.g();
        HashMap<bp.b, bp.b> map = new HashMap<>();
        if (this.f21797a != null) {
            Class<?> clsE = dVar.e();
            for (bp.b bVar : this.f21797a) {
                if (clsE.isAssignableFrom(bVar.b())) {
                    qVar2 = qVar;
                    e(yo.e.m(qVar, bVar.b()), bVar, qVar2, bVarG, map);
                } else {
                    qVar2 = qVar;
                }
                qVar = qVar2;
            }
        }
        e(dVar, new bp.b(dVar.e(), null), qVar, bVarG, map);
        return new ArrayList(map.values());
    }

    @Override // bp.d
    public Collection<bp.b> b(to.q<?> qVar, yo.k kVar, ro.k kVar2) {
        Class<?> clsE;
        List<bp.b> listC0;
        to.q<?> qVar2;
        ro.b bVarG = qVar.g();
        if (kVar2 != null) {
            clsE = kVar2.q();
        } else {
            if (kVar == null) {
                throw new IllegalArgumentException("Both property and base type are nulls");
            }
            clsE = kVar.e();
        }
        HashMap<bp.b, bp.b> map = new HashMap<>();
        LinkedHashSet<bp.b> linkedHashSet = this.f21797a;
        if (linkedHashSet != null) {
            for (bp.b bVar : linkedHashSet) {
                if (clsE.isAssignableFrom(bVar.b())) {
                    qVar2 = qVar;
                    e(yo.e.m(qVar, bVar.b()), bVar, qVar2, bVarG, map);
                } else {
                    qVar2 = qVar;
                }
                qVar = qVar2;
            }
        }
        to.q<?> qVar3 = qVar;
        if (kVar != null && (listC0 = bVarG.c0(kVar)) != null) {
            for (bp.b bVar2 : listC0) {
                e(yo.e.m(qVar3, bVar2.b()), bVar2, qVar3, bVarG, map);
            }
        }
        e(yo.e.m(qVar3, clsE), new bp.b(clsE, null), qVar3, bVarG, map);
        return new ArrayList(map.values());
    }

    @Override // bp.d
    public Collection<bp.b> c(to.q<?> qVar, yo.d dVar) {
        Class<?> clsE = dVar.e();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f(dVar, new bp.b(clsE, null), qVar, hashSet, linkedHashMap);
        LinkedHashSet<bp.b> linkedHashSet = this.f21797a;
        if (linkedHashSet != null) {
            for (bp.b bVar : linkedHashSet) {
                if (clsE.isAssignableFrom(bVar.b())) {
                    f(yo.e.m(qVar, bVar.b()), bVar, qVar, hashSet, linkedHashMap);
                }
            }
        }
        return g(clsE, hashSet, linkedHashMap);
    }

    @Override // bp.d
    public Collection<bp.b> d(to.q<?> qVar, yo.k kVar, ro.k kVar2) {
        List<bp.b> listC0;
        ro.b bVarG = qVar.g();
        Class<?> clsQ = kVar2.q();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f(yo.e.m(qVar, clsQ), new bp.b(clsQ, null), qVar, hashSet, linkedHashMap);
        if (kVar != null && (listC0 = bVarG.c0(kVar)) != null) {
            for (bp.b bVar : listC0) {
                f(yo.e.m(qVar, bVar.b()), bVar, qVar, hashSet, linkedHashMap);
            }
        }
        LinkedHashSet<bp.b> linkedHashSet = this.f21797a;
        if (linkedHashSet != null) {
            for (bp.b bVar2 : linkedHashSet) {
                if (clsQ.isAssignableFrom(bVar2.b())) {
                    f(yo.e.m(qVar, bVar2.b()), bVar2, qVar, hashSet, linkedHashMap);
                }
            }
        }
        return g(clsQ, hashSet, linkedHashMap);
    }

    protected void e(yo.d dVar, bp.b bVar, to.q<?> qVar, ro.b bVar2, HashMap<bp.b, bp.b> map) {
        String strD0;
        if (!bVar.c() && (strD0 = bVar2.d0(dVar)) != null) {
            bVar = new bp.b(bVar.b(), strD0);
        }
        bp.b bVar3 = new bp.b(bVar.b());
        if (map.containsKey(bVar3)) {
            if (!bVar.c() || map.get(bVar3).c()) {
                return;
            }
            map.put(bVar3, bVar);
            return;
        }
        map.put(bVar3, bVar);
        List<bp.b> listC0 = bVar2.c0(dVar);
        if (listC0 == null || listC0.isEmpty()) {
            return;
        }
        for (bp.b bVar4 : listC0) {
            e(yo.e.m(qVar, bVar4.b()), bVar4, qVar, bVar2, map);
        }
    }

    protected void f(yo.d dVar, bp.b bVar, to.q<?> qVar, Set<Class<?>> set, Map<String, bp.b> map) {
        List<bp.b> listC0;
        String strD0;
        ro.b bVarG = qVar.g();
        if (!bVar.c() && (strD0 = bVarG.d0(dVar)) != null) {
            bVar = new bp.b(bVar.b(), strD0);
        }
        if (bVar.c()) {
            map.put(bVar.a(), bVar);
        }
        if (!set.add(bVar.b()) || (listC0 = bVarG.c0(dVar)) == null || listC0.isEmpty()) {
            return;
        }
        for (bp.b bVar2 : listC0) {
            f(yo.e.m(qVar, bVar2.b()), bVar2, qVar, set, map);
        }
    }

    protected Collection<bp.b> g(Class<?> cls, Set<Class<?>> set, Map<String, bp.b> map) {
        ArrayList arrayList = new ArrayList(map.values());
        Iterator<bp.b> it = map.values().iterator();
        while (it.hasNext()) {
            set.remove(it.next().b());
        }
        for (Class<?> cls2 : set) {
            if (cls2 != cls || !Modifier.isAbstract(cls2.getModifiers())) {
                arrayList.add(new bp.b(cls2));
            }
        }
        return arrayList;
    }
}
