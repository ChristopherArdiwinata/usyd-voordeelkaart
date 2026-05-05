package dt;

import dt.j;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: compiled from: ImmutableMap.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Map.Entry<?, ?>[] f24470d = new Map.Entry[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient m<Map.Entry<K, V>> f24471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient m<K> f24472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient j<V> f24473c;

    /* JADX INFO: compiled from: ImmutableMap.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator<? super V> f24474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f24475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f24477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C0344a f24478e;

        /* JADX INFO: renamed from: dt.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableMap.java */
        static final class C0344a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f24479a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f24480b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f24481c;

            C0344a(Object obj, Object obj2, Object obj3) {
                this.f24479a = obj;
                this.f24480b = obj2;
                this.f24481c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f24479a + "=" + this.f24480b + " and " + this.f24479a + "=" + this.f24481c);
            }
        }

        public a() {
            this(4);
        }

        private l<K, V> b(boolean z11) {
            Object[] objArrE;
            C0344a c0344a;
            C0344a c0344a2;
            if (z11 && (c0344a2 = this.f24478e) != null) {
                throw c0344a2.a();
            }
            int length = this.f24476c;
            if (this.f24474a == null) {
                objArrE = this.f24475b;
            } else {
                if (this.f24477d) {
                    this.f24475b = Arrays.copyOf(this.f24475b, length * 2);
                }
                objArrE = this.f24475b;
                if (!z11) {
                    objArrE = e(objArrE, this.f24476c);
                    if (objArrE.length < this.f24475b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                j(objArrE, length, this.f24474a);
            }
            this.f24477d = true;
            y yVarR = y.r(length, objArrE, this);
            if (!z11 || (c0344a = this.f24478e) == null) {
                return yVarR;
            }
            throw c0344a.a();
        }

        private void d(int i11) {
            int i12 = i11 * 2;
            Object[] objArr = this.f24475b;
            if (i12 > objArr.length) {
                this.f24475b = Arrays.copyOf(objArr, j.b.c(objArr.length, i12));
                this.f24477d = false;
            }
        }

        private Object[] e(Object[] objArr, int i11) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                Object obj = objArr[i12 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i12);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i11 - bitSet.cardinality()) * 2];
            int i13 = 0;
            int i14 = 0;
            while (i13 < i11 * 2) {
                if (bitSet.get(i13 >>> 1)) {
                    i13 += 2;
                } else {
                    int i15 = i14 + 1;
                    int i16 = i13 + 1;
                    Object obj2 = objArr[i13];
                    Objects.requireNonNull(obj2);
                    objArr2[i14] = obj2;
                    i14 += 2;
                    i13 += 2;
                    Object obj3 = objArr[i16];
                    Objects.requireNonNull(obj3);
                    objArr2[i15] = obj3;
                }
            }
            return objArr2;
        }

        static <V> void j(Object[] objArr, int i11, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i12 * 2;
                Object obj = objArr[i13];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i13 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i12] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i11, v.a(comparator).b(s.c()));
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = i14 * 2;
                objArr[i15] = entryArr[i14].getKey();
                objArr[i15 + 1] = entryArr[i14].getValue();
            }
        }

        public l<K, V> a() {
            return c();
        }

        public l<K, V> c() {
            return b(true);
        }

        public a<K, V> f(K k11, V v11) {
            d(this.f24476c + 1);
            d.a(k11, v11);
            Object[] objArr = this.f24475b;
            int i11 = this.f24476c;
            objArr[i11 * 2] = k11;
            objArr[(i11 * 2) + 1] = v11;
            this.f24476c = i11 + 1;
            return this;
        }

        public a<K, V> g(Map.Entry<? extends K, ? extends V> entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a<K, V> h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                d(this.f24476c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
            return this;
        }

        public a<K, V> i(Map<? extends K, ? extends V> map) {
            return h(map.entrySet());
        }

        a(int i11) {
            this.f24475b = new Object[i11 * 2];
            this.f24476c = 0;
            this.f24477d = false;
        }
    }

    l() {
    }

    public static <K, V> a<K, V> b() {
        return new a<>();
    }

    public static <K, V> l<K, V> c(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static <K, V> l<K, V> d(Map<? extends K, ? extends V> map) {
        if ((map instanceof l) && !(map instanceof SortedMap)) {
            l<K, V> lVar = (l) map;
            if (!lVar.j()) {
                return lVar;
            }
        }
        return c(map.entrySet());
    }

    public static <K, V> l<K, V> l() {
        return (l<K, V>) y.f24545h;
    }

    public static <K, V> l<K, V> m(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        d.a(k11, v11);
        d.a(k12, v12);
        d.a(k13, v13);
        d.a(k14, v14);
        return y.q(4, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14});
    }

    public static <K, V> l<K, V> n(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        d.a(k11, v11);
        d.a(k12, v12);
        d.a(k13, v13);
        d.a(k14, v14);
        d.a(k15, v15);
        return y.q(5, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15});
    }

    @SafeVarargs
    public static <K, V> l<K, V> o(Map.Entry<? extends K, ? extends V>... entryArr) {
        return c(Arrays.asList(entryArr));
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract m<Map.Entry<K, V>> e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return s.a(this, obj);
    }

    abstract m<K> f();

    abstract j<V> g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v11) {
        V v12 = get(obj);
        return v12 != null ? v12 : v11;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public m<Map.Entry<K, V>> entrySet() {
        m<Map.Entry<K, V>> mVar = this.f24471a;
        if (mVar != null) {
            return mVar;
        }
        m<Map.Entry<K, V>> mVarE = e();
        this.f24471a = mVarE;
        return mVarE;
    }

    @Override // java.util.Map
    public int hashCode() {
        return a0.b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract boolean j();

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public m<K> keySet() {
        m<K> mVar = this.f24472b;
        if (mVar != null) {
            return mVar;
        }
        m<K> mVarF = f();
        this.f24472b = mVarF;
        return mVarF;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public j<V> values() {
        j<V> jVar = this.f24473c;
        if (jVar != null) {
            return jVar;
        }
        j<V> jVarG = g();
        this.f24473c = jVarG;
        return jVarG;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return s.b(this);
    }
}
