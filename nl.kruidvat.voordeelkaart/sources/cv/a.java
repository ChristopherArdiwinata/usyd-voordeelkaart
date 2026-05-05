package cv;

import cv.c;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ArraySortedMap.java */
/* JADX INFO: loaded from: classes4.dex */
public class a<K, V> extends c<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K[] f22783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V[] f22784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Comparator<K> f22785c;

    /* JADX INFO: renamed from: cv.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArraySortedMap.java */
    class C0304a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f22787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22788c;

        C0304a(int i11, boolean z11) {
            this.f22787b = i11;
            this.f22788c = z11;
            this.f22786a = i11;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            Object obj = a.this.f22783a[this.f22786a];
            Object[] objArr = a.this.f22784b;
            int i11 = this.f22786a;
            Object obj2 = objArr[i11];
            this.f22786a = this.f22788c ? i11 - 1 : i11 + 1;
            return new AbstractMap.SimpleImmutableEntry(obj, obj2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f22788c ? this.f22786a >= 0 : this.f22786a < a.this.f22783a.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
        }
    }

    public a(Comparator<K> comparator) {
        this.f22783a = (K[]) new Object[0];
        this.f22784b = (V[]) new Object[0];
        this.f22785c = comparator;
    }

    private static <T> T[] l(T[] tArr, int i11, T t11) {
        T[] tArr2 = (T[]) new Object[tArr.length + 1];
        System.arraycopy(tArr, 0, tArr2, 0, i11);
        tArr2[i11] = t11;
        System.arraycopy(tArr, i11, tArr2, i11 + 1, (r0 - i11) - 1);
        return tArr2;
    }

    public static <A, B, C> a<A, C> m(List<A> list, Map<B, C> map, c.a.InterfaceC0305a<A, B> interfaceC0305a, Comparator<A> comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i11 = 0;
        for (A a11 : list) {
            objArr[i11] = a11;
            objArr2[i11] = map.get(interfaceC0305a.a(a11));
            i11++;
        }
        return new a<>(comparator, objArr, objArr2);
    }

    private int n(K k11) {
        int i11 = 0;
        for (K k12 : this.f22783a) {
            if (this.f22785c.compare(k11, k12) == 0) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    private int o(K k11) {
        int i11 = 0;
        while (true) {
            K[] kArr = this.f22783a;
            if (i11 >= kArr.length || this.f22785c.compare(kArr[i11], k11) >= 0) {
                break;
            }
            i11++;
        }
        return i11;
    }

    private Iterator<Map.Entry<K, V>> p(int i11, boolean z11) {
        return new C0304a(i11, z11);
    }

    private static <T> T[] q(T[] tArr, int i11) {
        int length = tArr.length - 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i11);
        System.arraycopy(tArr, i11 + 1, tArr2, i11, length - i11);
        return tArr2;
    }

    private static <T> T[] r(T[] tArr, int i11, T t11) {
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        tArr2[i11] = t11;
        return tArr2;
    }

    @Override // cv.c
    public boolean a(K k11) {
        return n(k11) != -1;
    }

    @Override // cv.c
    public V b(K k11) {
        int iN = n(k11);
        if (iN != -1) {
            return this.f22784b[iN];
        }
        return null;
    }

    @Override // cv.c
    public Comparator<K> c() {
        return this.f22785c;
    }

    @Override // cv.c
    public K d() {
        K[] kArr = this.f22783a;
        if (kArr.length > 0) {
            return kArr[0];
        }
        return null;
    }

    @Override // cv.c
    public c<K, V> f(K k11, V v11) {
        int iN = n(k11);
        if (iN != -1) {
            K[] kArr = this.f22783a;
            if (kArr[iN] == k11 && this.f22784b[iN] == v11) {
                return this;
            }
            return new a(this.f22785c, r(kArr, iN, k11), r(this.f22784b, iN, v11));
        }
        if (this.f22783a.length <= 25) {
            int iO = o(k11);
            return new a(this.f22785c, l(this.f22783a, iO, k11), l(this.f22784b, iO, v11));
        }
        HashMap map = new HashMap(this.f22783a.length + 1);
        int i11 = 0;
        while (true) {
            K[] kArr2 = this.f22783a;
            if (i11 >= kArr2.length) {
                map.put(k11, v11);
                return k.j(map, this.f22785c);
            }
            map.put(kArr2[i11], this.f22784b[i11]);
            i11++;
        }
    }

    @Override // cv.c
    public Iterator<Map.Entry<K, V>> g(K k11) {
        return p(o(k11), false);
    }

    @Override // cv.c
    public c<K, V> h(K k11) {
        int iN = n(k11);
        if (iN == -1) {
            return this;
        }
        return new a(this.f22785c, q(this.f22783a, iN), q(this.f22784b, iN));
    }

    @Override // cv.c
    public boolean isEmpty() {
        return this.f22783a.length == 0;
    }

    @Override // cv.c, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return p(0, false);
    }

    @Override // cv.c
    public int size() {
        return this.f22783a.length;
    }

    private a(Comparator<K> comparator, K[] kArr, V[] vArr) {
        this.f22783a = kArr;
        this.f22784b = vArr;
        this.f22785c = comparator;
    }
}
