package mn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mn.l;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: classes3.dex */
class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f49944a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f49945b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f49946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f49947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f49948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f49949d;

        a() {
            this(null);
        }

        public void a(V v11) {
            if (this.f49947b == null) {
                this.f49947b = new ArrayList();
            }
            this.f49947b.add(v11);
        }

        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f49947b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f49947b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k11) {
            this.f49949d = this;
            this.f49948c = this;
            this.f49946a = k11;
        }
    }

    g() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f49944a;
        aVar.f49949d = aVar2;
        aVar.f49948c = aVar2.f49948c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f49944a;
        aVar.f49949d = aVar2.f49949d;
        aVar.f49948c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f49949d;
        aVar2.f49948c = aVar.f49948c;
        aVar.f49948c.f49949d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f49948c.f49949d = aVar;
        aVar.f49949d.f49948c = aVar;
    }

    public V a(K k11) {
        a<K, V> aVar = this.f49945b.get(k11);
        if (aVar == null) {
            aVar = new a<>(k11);
            this.f49945b.put(k11, aVar);
        } else {
            k11.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k11, V v11) {
        a<K, V> aVar = this.f49945b.get(k11);
        if (aVar == null) {
            aVar = new a<>(k11);
            c(aVar);
            this.f49945b.put(k11, aVar);
        } else {
            k11.a();
        }
        aVar.a(v11);
    }

    public V f() {
        for (a aVar = this.f49944a.f49949d; !aVar.equals(this.f49944a); aVar = aVar.f49949d) {
            V v11 = (V) aVar.b();
            if (v11 != null) {
                return v11;
            }
            e(aVar);
            this.f49945b.remove(aVar.f49946a);
            ((l) aVar.f49946a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f49944a.f49948c;
        boolean z11 = false;
        while (!aVar.equals(this.f49944a)) {
            sb2.append('{');
            sb2.append(aVar.f49946a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f49948c;
            z11 = true;
        }
        if (z11) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
