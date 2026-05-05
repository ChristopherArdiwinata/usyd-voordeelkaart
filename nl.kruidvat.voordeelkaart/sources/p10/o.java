package p10;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: LinkedHashTreeMap.java */
/* JADX INFO: loaded from: classes5.dex */
final class o<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<Comparable> f59298i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator<? super K> f59299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    g<K, V>[] f59300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g<K, V> f59301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f59302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f59303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f59304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o<K, V>.d f59305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o<K, V>.e f59306h;

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f59307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f59308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f59309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f59310d;

        b() {
        }

        void a(g<K, V> gVar) {
            gVar.f59322c = null;
            gVar.f59320a = null;
            gVar.f59321b = null;
            gVar.f59328i = 1;
            int i11 = this.f59308b;
            if (i11 > 0) {
                int i12 = this.f59310d;
                if ((i12 & 1) == 0) {
                    this.f59310d = i12 + 1;
                    this.f59308b = i11 - 1;
                    this.f59309c++;
                }
            }
            gVar.f59320a = this.f59307a;
            this.f59307a = gVar;
            int i13 = this.f59310d;
            int i14 = i13 + 1;
            this.f59310d = i14;
            int i15 = this.f59308b;
            if (i15 > 0 && (i14 & 1) == 0) {
                this.f59310d = i13 + 2;
                this.f59308b = i15 - 1;
                this.f59309c++;
            }
            int i16 = 4;
            while (true) {
                int i17 = i16 - 1;
                if ((this.f59310d & i17) != i17) {
                    return;
                }
                int i18 = this.f59309c;
                if (i18 == 0) {
                    g<K, V> gVar2 = this.f59307a;
                    g<K, V> gVar3 = gVar2.f59320a;
                    g<K, V> gVar4 = gVar3.f59320a;
                    gVar3.f59320a = gVar4.f59320a;
                    this.f59307a = gVar3;
                    gVar3.f59321b = gVar4;
                    gVar3.f59322c = gVar2;
                    gVar3.f59328i = gVar2.f59328i + 1;
                    gVar4.f59320a = gVar3;
                    gVar2.f59320a = gVar3;
                } else if (i18 == 1) {
                    g<K, V> gVar5 = this.f59307a;
                    g<K, V> gVar6 = gVar5.f59320a;
                    this.f59307a = gVar6;
                    gVar6.f59322c = gVar5;
                    gVar6.f59328i = gVar5.f59328i + 1;
                    gVar5.f59320a = gVar6;
                    this.f59309c = 0;
                } else if (i18 == 2) {
                    this.f59309c = 0;
                }
                i16 *= 2;
            }
        }

        void b(int i11) {
            this.f59308b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
            this.f59310d = 0;
            this.f59309c = 0;
            this.f59307a = null;
        }

        g<K, V> c() {
            g<K, V> gVar = this.f59307a;
            if (gVar.f59320a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    static class c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f59311a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f59311a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f59320a;
            gVar.f59320a = null;
            g<K, V> gVar3 = gVar.f59322c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.f59311a = gVar4;
                    return gVar;
                }
                gVar2.f59320a = gVar4;
                gVar3 = gVar2.f59321b;
            }
        }

        void b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f59320a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f59321b;
            }
            this.f59311a = gVar2;
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    final class d extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: compiled from: LinkedHashTreeMap.java */
        class a extends o<K, V>.f<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && o.this.f((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> gVarF;
            if (!(obj instanceof Map.Entry) || (gVarF = o.this.f((Map.Entry) obj)) == null) {
                return false;
            }
            o.this.j(gVarF, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o.this.f59302d;
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    final class e extends AbstractSet<K> {

        /* JADX INFO: compiled from: LinkedHashTreeMap.java */
        class a extends o<K, V>.f<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f59325f;
            }
        }

        e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return o.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return o.this.k(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o.this.f59302d;
        }
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    abstract class f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f59316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f59317b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59318c;

        f() {
            this.f59316a = o.this.f59301c.f59323d;
            this.f59318c = o.this.f59303e;
        }

        final g<K, V> a() {
            g<K, V> gVar = this.f59316a;
            o oVar = o.this;
            if (gVar == oVar.f59301c) {
                throw new NoSuchElementException();
            }
            if (oVar.f59303e != this.f59318c) {
                throw new ConcurrentModificationException();
            }
            this.f59316a = gVar.f59323d;
            this.f59317b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59316a != o.this.f59301c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.f59317b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            o.this.j(gVar, true);
            this.f59317b = null;
            this.f59318c = o.this.f59303e;
        }
    }

    o() {
        this(null);
    }

    private void b() {
        g<K, V>[] gVarArrC = c(this.f59300b);
        this.f59300b = gVarArrC;
        this.f59304f = (gVarArrC.length / 2) + (gVarArrC.length / 4);
    }

    static <K, V> g<K, V>[] c(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i11 = 0; i11 < length; i11++) {
            g<K, V> gVar = gVarArr[i11];
            if (gVar != null) {
                cVar.b(gVar);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    g<K, V> gVarA = cVar.a();
                    if (gVarA == null) {
                        break;
                    }
                    if ((gVarA.f59326g & length) == 0) {
                        i12++;
                    } else {
                        i13++;
                    }
                }
                bVar.b(i12);
                bVar2.b(i13);
                cVar.b(gVar);
                while (true) {
                    g<K, V> gVarA2 = cVar.a();
                    if (gVarA2 == null) {
                        break;
                    }
                    if ((gVarA2.f59326g & length) == 0) {
                        bVar.a(gVarA2);
                    } else {
                        bVar2.a(gVarA2);
                    }
                }
                gVarArr2[i11] = i12 > 0 ? bVar.c() : null;
                gVarArr2[i11 + length] = i13 > 0 ? bVar2.c() : null;
            }
        }
        return gVarArr2;
    }

    private boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void h(g<K, V> gVar, boolean z11) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f59321b;
            g<K, V> gVar3 = gVar.f59322c;
            int i11 = gVar2 != null ? gVar2.f59328i : 0;
            int i12 = gVar3 != null ? gVar3.f59328i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                g<K, V> gVar4 = gVar3.f59321b;
                g<K, V> gVar5 = gVar3.f59322c;
                int i14 = (gVar4 != null ? gVar4.f59328i : 0) - (gVar5 != null ? gVar5.f59328i : 0);
                if (i14 != -1 && (i14 != 0 || z11)) {
                    n(gVar3);
                }
                m(gVar);
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                g<K, V> gVar6 = gVar2.f59321b;
                g<K, V> gVar7 = gVar2.f59322c;
                int i15 = (gVar6 != null ? gVar6.f59328i : 0) - (gVar7 != null ? gVar7.f59328i : 0);
                if (i15 != 1 && (i15 != 0 || z11)) {
                    m(gVar2);
                }
                n(gVar);
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                gVar.f59328i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                gVar.f59328i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            gVar = gVar.f59320a;
        }
    }

    private void l(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f59320a;
        gVar.f59320a = null;
        if (gVar2 != null) {
            gVar2.f59320a = gVar3;
        }
        if (gVar3 == null) {
            int i11 = gVar.f59326g;
            this.f59300b[i11 & (r0.length - 1)] = gVar2;
        } else if (gVar3.f59321b == gVar) {
            gVar3.f59321b = gVar2;
        } else {
            gVar3.f59322c = gVar2;
        }
    }

    private void m(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f59321b;
        g<K, V> gVar3 = gVar.f59322c;
        g<K, V> gVar4 = gVar3.f59321b;
        g<K, V> gVar5 = gVar3.f59322c;
        gVar.f59322c = gVar4;
        if (gVar4 != null) {
            gVar4.f59320a = gVar;
        }
        l(gVar, gVar3);
        gVar3.f59321b = gVar;
        gVar.f59320a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f59328i : 0, gVar4 != null ? gVar4.f59328i : 0) + 1;
        gVar.f59328i = iMax;
        gVar3.f59328i = Math.max(iMax, gVar5 != null ? gVar5.f59328i : 0) + 1;
    }

    private void n(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f59321b;
        g<K, V> gVar3 = gVar.f59322c;
        g<K, V> gVar4 = gVar2.f59321b;
        g<K, V> gVar5 = gVar2.f59322c;
        gVar.f59321b = gVar5;
        if (gVar5 != null) {
            gVar5.f59320a = gVar;
        }
        l(gVar, gVar2);
        gVar2.f59322c = gVar;
        gVar.f59320a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f59328i : 0, gVar5 != null ? gVar5.f59328i : 0) + 1;
        gVar.f59328i = iMax;
        gVar2.f59328i = Math.max(iMax, gVar4 != null ? gVar4.f59328i : 0) + 1;
    }

    private static int o(int i11) {
        int i12 = i11 ^ ((i11 >>> 20) ^ (i11 >>> 12));
        return (i12 >>> 4) ^ ((i12 >>> 7) ^ i12);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f59300b, (Object) null);
        this.f59302d = 0;
        this.f59303e++;
        g<K, V> gVar = this.f59301c;
        g<K, V> gVar2 = gVar.f59323d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f59323d;
            gVar2.f59324e = null;
            gVar2.f59323d = null;
            gVar2 = gVar3;
        }
        gVar.f59324e = gVar;
        gVar.f59323d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return g(obj) != null;
    }

    g<K, V> e(K k11, boolean z11) {
        int iCompareTo;
        g<K, V> gVar;
        Comparator<? super K> comparator = this.f59299a;
        g<K, V>[] gVarArr = this.f59300b;
        int iO = o(k11.hashCode());
        int length = (gVarArr.length - 1) & iO;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == f59298i ? (Comparable) k11 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(gVar2.f59325f) : comparator.compare(k11, gVar2.f59325f);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = iCompareTo < 0 ? gVar2.f59321b : gVar2.f59322c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i11 = iCompareTo;
        if (!z11) {
            return null;
        }
        g<K, V> gVar4 = this.f59301c;
        if (gVar2 != null) {
            g<K, V> gVar5 = gVar2;
            gVar = new g<>(gVar5, k11, iO, gVar4, gVar4.f59324e);
            if (i11 < 0) {
                gVar5.f59321b = gVar;
            } else {
                gVar5.f59322c = gVar;
            }
            h(gVar5, true);
        } else {
            if (comparator == f59298i && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            gVar = new g<>(gVar2, k11, iO, gVar4, gVar4.f59324e);
            gVarArr[length] = gVar;
        }
        int i12 = this.f59302d;
        this.f59302d = i12 + 1;
        if (i12 > this.f59304f) {
            b();
        }
        this.f59303e++;
        return gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        o<K, V>.d dVar = this.f59305g;
        if (dVar != null) {
            return dVar;
        }
        o<K, V>.d dVar2 = new d();
        this.f59305g = dVar2;
        return dVar2;
    }

    g<K, V> f(Map.Entry<?, ?> entry) {
        g<K, V> gVarG = g(entry.getKey());
        if (gVarG == null || !d(gVarG.f59327h, entry.getValue())) {
            return null;
        }
        return gVarG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    g<K, V> g(Object obj) {
        if (obj != 0) {
            try {
                return e(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> gVarG = g(obj);
        if (gVarG != null) {
            return gVarG.f59327h;
        }
        return null;
    }

    void j(g<K, V> gVar, boolean z11) {
        int i11;
        if (z11) {
            g<K, V> gVar2 = gVar.f59324e;
            gVar2.f59323d = gVar.f59323d;
            gVar.f59323d.f59324e = gVar2;
            gVar.f59324e = null;
            gVar.f59323d = null;
        }
        g<K, V> gVar3 = gVar.f59321b;
        g<K, V> gVar4 = gVar.f59322c;
        g<K, V> gVar5 = gVar.f59320a;
        int i12 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                l(gVar, gVar3);
                gVar.f59321b = null;
            } else if (gVar4 != null) {
                l(gVar, gVar4);
                gVar.f59322c = null;
            } else {
                l(gVar, null);
            }
            h(gVar5, false);
            this.f59302d--;
            this.f59303e++;
            return;
        }
        g<K, V> gVarB = gVar3.f59328i > gVar4.f59328i ? gVar3.b() : gVar4.a();
        j(gVarB, false);
        g<K, V> gVar6 = gVar.f59321b;
        if (gVar6 != null) {
            i11 = gVar6.f59328i;
            gVarB.f59321b = gVar6;
            gVar6.f59320a = gVarB;
            gVar.f59321b = null;
        } else {
            i11 = 0;
        }
        g<K, V> gVar7 = gVar.f59322c;
        if (gVar7 != null) {
            i12 = gVar7.f59328i;
            gVarB.f59322c = gVar7;
            gVar7.f59320a = gVarB;
            gVar.f59322c = null;
        }
        gVarB.f59328i = Math.max(i11, i12) + 1;
        l(gVar, gVarB);
    }

    g<K, V> k(Object obj) {
        g<K, V> gVarG = g(obj);
        if (gVarG != null) {
            j(gVarG, true);
        }
        return gVarG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        o<K, V>.e eVar = this.f59306h;
        if (eVar != null) {
            return eVar;
        }
        o<K, V>.e eVar2 = new e();
        this.f59306h = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        g<K, V> gVarE = e(k11, true);
        V v12 = gVarE.f59327h;
        gVarE.f59327h = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> gVarK = k(obj);
        if (gVarK != null) {
            return gVarK.f59327h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f59302d;
    }

    o(Comparator<? super K> comparator) {
        this.f59302d = 0;
        this.f59303e = 0;
        this.f59299a = comparator == null ? f59298i : comparator;
        this.f59301c = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.f59300b = gVarArr;
        this.f59304f = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    /* JADX INFO: compiled from: LinkedHashTreeMap.java */
    static final class g<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f59320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f59321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f59322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f59323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g<K, V> f59324e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f59325f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f59326g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        V f59327h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f59328i;

        g() {
            this.f59325f = null;
            this.f59326g = -1;
            this.f59324e = this;
            this.f59323d = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f59321b; gVar2 != null; gVar2 = gVar2.f59321b) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f59322c; gVar2 != null; gVar2 = gVar2.f59322c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k11 = this.f59325f;
                if (k11 != null ? k11.equals(entry.getKey()) : entry.getKey() == null) {
                    V v11 = this.f59327h;
                    if (v11 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v11.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f59325f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f59327h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f59325f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f59327h;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f59327h;
            this.f59327h = v11;
            return v12;
        }

        public String toString() {
            return this.f59325f + "=" + this.f59327h;
        }

        g(g<K, V> gVar, K k11, int i11, g<K, V> gVar2, g<K, V> gVar3) {
            this.f59320a = gVar;
            this.f59325f = k11;
            this.f59326g = i11;
            this.f59328i = 1;
            this.f59323d = gVar2;
            this.f59324e = gVar3;
            gVar3.f59323d = this;
            gVar2.f59324e = this;
        }
    }
}
