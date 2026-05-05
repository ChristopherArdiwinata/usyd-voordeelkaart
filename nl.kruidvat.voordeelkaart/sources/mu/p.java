package mu;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CycleDetector.java */
/* JADX INFO: loaded from: classes4.dex */
class p {

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final mu.c<?> f50076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<b> f50077b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<b> f50078c = new HashSet();

        b(mu.c<?> cVar) {
            this.f50076a = cVar;
        }

        void a(b bVar) {
            this.f50077b.add(bVar);
        }

        void b(b bVar) {
            this.f50078c.add(bVar);
        }

        mu.c<?> c() {
            return this.f50076a;
        }

        Set<b> d() {
            return this.f50077b;
        }

        boolean e() {
            return this.f50077b.isEmpty();
        }

        boolean f() {
            return this.f50078c.isEmpty();
        }

        void g(b bVar) {
            this.f50078c.remove(bVar);
        }
    }

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0<?> f50079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f50080b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f50079a.equals(this.f50079a) && cVar.f50080b == this.f50080b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f50079a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f50080b).hashCode();
        }

        private c(a0<?> a0Var, boolean z11) {
            this.f50079a = a0Var;
            this.f50080b = z11;
        }
    }

    static void a(List<mu.c<?>> list) {
        Set<b> setC = c(list);
        Set<b> setB = b(setC);
        int i11 = 0;
        while (!setB.isEmpty()) {
            b next = setB.iterator().next();
            setB.remove(next);
            i11++;
            for (b bVar : next.d()) {
                bVar.g(next);
                if (bVar.f()) {
                    setB.add(bVar);
                }
            }
        }
        if (i11 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : setC) {
            if (!bVar2.f() && !bVar2.e()) {
                arrayList.add(bVar2.c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    private static Set<b> b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> c(List<mu.c<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<mu.c<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (q qVar : bVar.c().g()) {
                            if (qVar.e() && (set = (Set) map.get(new c(qVar.c(), qVar.g()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            mu.c<?> next = it.next();
            b bVar3 = new b(next);
            for (a0<? super Object> a0Var : next.j()) {
                c cVar = new c(a0Var, !next.p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f50080b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", a0Var));
                }
                set2.add(bVar3);
            }
        }
    }
}
