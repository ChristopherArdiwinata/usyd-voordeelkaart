package cv;

import cv.c;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableSortedMap.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c<K, V> implements Iterable<Map.Entry<K, V>> {
    public abstract boolean a(K k11);

    public abstract V b(K k11);

    public abstract Comparator<K> c();

    public abstract K d();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!c().equals(cVar.c()) || size() != cVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = cVar.iterator();
        while (it.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract c<K, V> f(K k11, V v11);

    public abstract Iterator<Map.Entry<K, V>> g(K k11);

    public abstract c<K, V> h(K k11);

    public int hashCode() {
        int iHashCode = c().hashCode();
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public abstract boolean isEmpty();

    @Override // java.lang.Iterable
    public abstract Iterator<Map.Entry<K, V>> iterator();

    public abstract int size();

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        boolean z11 = true;
        for (Map.Entry<K, V> entry : this) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append("(");
            sb2.append(entry.getKey());
            sb2.append("=>");
            sb2.append(entry.getValue());
            sb2.append(")");
        }
        sb2.append("};");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: ImmutableSortedMap.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final InterfaceC0305a f22790a = new InterfaceC0305a() { // from class: cv.b
            @Override // cv.c.a.InterfaceC0305a
            public final Object a(Object obj) {
                return c.a.a(obj);
            }
        };

        /* JADX INFO: renamed from: cv.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableSortedMap.java */
        public interface InterfaceC0305a<C, D> {
            D a(C c11);
        }

        public static <A, B, C> c<A, C> b(List<A> list, Map<B, C> map, InterfaceC0305a<A, B> interfaceC0305a, Comparator<A> comparator) {
            return list.size() < 25 ? cv.a.m(list, map, interfaceC0305a, comparator) : k.i(list, map, interfaceC0305a, comparator);
        }

        public static <K, V> c<K, V> c(Comparator<K> comparator) {
            return new cv.a(comparator);
        }

        public static <A> InterfaceC0305a<A, A> d() {
            return f22790a;
        }

        public static /* synthetic */ Object a(Object obj) {
            return obj;
        }
    }
}
