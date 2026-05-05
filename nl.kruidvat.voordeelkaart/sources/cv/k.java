package cv;

import cv.c;
import cv.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: RBTreeSortedMap.java */
/* JADX INFO: loaded from: classes4.dex */
public class k<K, V> extends c<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h<K, V> f22801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Comparator<K> f22802b;

    public static <A, B, C> k<A, C> i(List<A> list, Map<B, C> map, c.a.InterfaceC0305a<A, B> interfaceC0305a, Comparator<A> comparator) {
        return b.b(list, map, interfaceC0305a, comparator);
    }

    public static <A, B> k<A, B> j(Map<A, B> map, Comparator<A> comparator) {
        return b.b(new ArrayList(map.keySet()), map, c.a.d(), comparator);
    }

    private h<K, V> l(K k11) {
        h<K, V> hVarA = this.f22801a;
        while (!hVarA.isEmpty()) {
            int iCompare = this.f22802b.compare(k11, hVarA.getKey());
            if (iCompare < 0) {
                hVarA = hVarA.a();
            } else {
                if (iCompare == 0) {
                    return hVarA;
                }
                hVarA = hVarA.c();
            }
        }
        return null;
    }

    @Override // cv.c
    public boolean a(K k11) {
        return l(k11) != null;
    }

    @Override // cv.c
    public V b(K k11) {
        h<K, V> hVarL = l(k11);
        if (hVarL != null) {
            return hVarL.getValue();
        }
        return null;
    }

    @Override // cv.c
    public Comparator<K> c() {
        return this.f22802b;
    }

    @Override // cv.c
    public K d() {
        return this.f22801a.h().getKey();
    }

    @Override // cv.c
    public c<K, V> f(K k11, V v11) {
        return new k(this.f22801a.f(k11, v11, this.f22802b).d(null, null, h.a.BLACK, null, null), this.f22802b);
    }

    @Override // cv.c
    public Iterator<Map.Entry<K, V>> g(K k11) {
        return new d(this.f22801a, k11, this.f22802b, false);
    }

    @Override // cv.c
    public c<K, V> h(K k11) {
        return !a(k11) ? this : new k(this.f22801a.g(k11, this.f22802b).d(null, null, h.a.BLACK, null, null), this.f22802b);
    }

    @Override // cv.c
    public boolean isEmpty() {
        return this.f22801a.isEmpty();
    }

    @Override // cv.c, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new d(this.f22801a, null, this.f22802b, false);
    }

    @Override // cv.c
    public int size() {
        return this.f22801a.size();
    }

    private k(h<K, V> hVar, Comparator<K> comparator) {
        this.f22801a = hVar;
        this.f22802b = comparator;
    }

    /* JADX INFO: compiled from: RBTreeSortedMap.java */
    private static class b<A, B, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<A> f22803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<B, C> f22804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c.a.InterfaceC0305a<A, B> f22805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private j<A, C> f22806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j<A, C> f22807e;

        /* JADX INFO: renamed from: cv.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RBTreeSortedMap.java */
        static class C0307b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f22812a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f22813b;

            C0307b() {
            }
        }

        private b(List<A> list, Map<B, C> map, c.a.InterfaceC0305a<A, B> interfaceC0305a) {
            this.f22803a = list;
            this.f22804b = map;
            this.f22805c = interfaceC0305a;
        }

        private h<A, C> a(int i11, int i12) {
            if (i12 == 0) {
                return g.b();
            }
            if (i12 == 1) {
                A a11 = this.f22803a.get(i11);
                return new f(a11, d(a11), null, null);
            }
            int i13 = i12 / 2;
            int i14 = i11 + i13;
            h<A, C> hVarA = a(i11, i13);
            h<A, C> hVarA2 = a(i14 + 1, i13);
            A a12 = this.f22803a.get(i14);
            return new f(a12, d(a12), hVarA, hVarA2);
        }

        public static <A, B, C> k<A, C> b(List<A> list, Map<B, C> map, c.a.InterfaceC0305a<A, B> interfaceC0305a, Comparator<A> comparator) {
            b bVar = new b(list, map, interfaceC0305a);
            Collections.sort(list, comparator);
            int size = list.size();
            for (C0307b c0307b : new a(list.size())) {
                int i11 = c0307b.f22813b;
                size -= i11;
                if (c0307b.f22812a) {
                    bVar.c(h.a.BLACK, i11, size);
                } else {
                    bVar.c(h.a.BLACK, i11, size);
                    int i12 = c0307b.f22813b;
                    size -= i12;
                    bVar.c(h.a.RED, i12, size);
                }
            }
            h hVarB = bVar.f22806d;
            if (hVarB == null) {
                hVarB = g.b();
            }
            return new k<>(hVarB, comparator);
        }

        private void c(h.a aVar, int i11, int i12) {
            h<A, C> hVarA = a(i12 + 1, i11 - 1);
            A a11 = this.f22803a.get(i12);
            j<A, C> iVar = aVar == h.a.RED ? new i<>(a11, d(a11), null, hVarA) : new f<>(a11, d(a11), null, hVarA);
            if (this.f22806d == null) {
                this.f22806d = iVar;
                this.f22807e = iVar;
            } else {
                this.f22807e.s(iVar);
                this.f22807e = iVar;
            }
        }

        private C d(A a11) {
            return this.f22804b.get(this.f22805c.a(a11));
        }

        /* JADX INFO: compiled from: RBTreeSortedMap.java */
        static class a implements Iterable<C0307b> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f22808a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f22809b;

            public a(int i11) {
                int i12 = i11 + 1;
                int iFloor = (int) Math.floor(Math.log(i12) / Math.log(2.0d));
                this.f22809b = iFloor;
                this.f22808a = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i12);
            }

            @Override // java.lang.Iterable
            public Iterator<C0307b> iterator() {
                return new C0306a();
            }

            /* JADX INFO: renamed from: cv.k$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RBTreeSortedMap.java */
            class C0306a implements Iterator<C0307b> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private int f22810a;

                C0306a() {
                    this.f22810a = a.this.f22809b - 1;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public C0307b next() {
                    long j11 = a.this.f22808a & ((long) (1 << this.f22810a));
                    C0307b c0307b = new C0307b();
                    c0307b.f22812a = j11 == 0;
                    c0307b.f22813b = (int) Math.pow(2.0d, this.f22810a);
                    this.f22810a--;
                    return c0307b;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f22810a >= 0;
                }

                @Override // java.util.Iterator
                public void remove() {
                }
            }
        }
    }
}
