package kotlin.reflect.jvm.internal.impl.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.reflect.jvm.internal.impl.protobuf.g;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes5.dex */
class t<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<t<K, V>.c> f45244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f45245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile t<K, V>.e f45247e;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    static class a<FieldDescriptorType> extends t<FieldDescriptorType, Object> {
        a(int i11) {
            super(i11, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.t
        public void o() {
            if (!n()) {
                for (int i11 = 0; i11 < k(); i11++) {
                    Map.Entry<FieldDescriptorType, Object> entryJ = j(i11);
                    if (((g.b) entryJ.getKey()).isRepeated()) {
                        entryJ.setValue(Collections.unmodifiableList((List) entryJ.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : l()) {
                    if (((g.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.o();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.q((g.b) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f45248a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f45249b = new C0648b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class C0648b implements Iterable<Object> {
            C0648b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f45248a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f45249b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c implements Comparable<t<K, V>.c>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f45250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f45251b;

        c(t tVar, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(t<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f45250a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f45250a, entry.getKey()) && b(this.f45251b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f45251b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f45250a;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f45251b;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            t.this.g();
            V v12 = this.f45251b;
            this.f45251b = v11;
            return v12;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f45250a);
            String strValueOf2 = String.valueOf(this.f45251b);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        c(K k11, V v11) {
            this.f45250a = k11;
            this.f45251b = v11;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e extends AbstractSet<Map.Entry<K, V>> {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            t.this.q(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = t.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(t.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            t.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return t.this.size();
        }

        /* synthetic */ e(t tVar, a aVar) {
            this();
        }
    }

    /* synthetic */ t(int i11, a aVar) {
        this(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int f(K r5) {
        /*
            r4 = this;
            java.util.List<kotlin.reflect.jvm.internal.impl.protobuf.t<K, V>$c> r0 = r4.f45244b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<kotlin.reflect.jvm.internal.impl.protobuf.t<K, V>$c> r2 = r4.f45244b
            java.lang.Object r2 = r2.get(r1)
            kotlin.reflect.jvm.internal.impl.protobuf.t$c r2 = (kotlin.reflect.jvm.internal.impl.protobuf.t.c) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r5 = -r0
            return r5
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List<kotlin.reflect.jvm.internal.impl.protobuf.t<K, V>$c> r3 = r4.f45244b
            java.lang.Object r3 = r3.get(r2)
            kotlin.reflect.jvm.internal.impl.protobuf.t$c r3 = (kotlin.reflect.jvm.internal.impl.protobuf.t.c) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.t.f(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f45246d) {
            throw new UnsupportedOperationException();
        }
    }

    private void h() {
        g();
        if (!this.f45244b.isEmpty() || (this.f45244b instanceof ArrayList)) {
            return;
        }
        this.f45244b = new ArrayList(this.f45243a);
    }

    private SortedMap<K, V> m() {
        g();
        if (this.f45245c.isEmpty() && !(this.f45245c instanceof TreeMap)) {
            this.f45245c = new TreeMap();
        }
        return (SortedMap) this.f45245c;
    }

    static <FieldDescriptorType extends g.b<FieldDescriptorType>> t<FieldDescriptorType, Object> p(int i11) {
        return new a(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V r(int i11) {
        g();
        V value = this.f45244b.remove(i11).getValue();
        if (!this.f45245c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m().entrySet().iterator();
            this.f45244b.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f45244b.isEmpty()) {
            this.f45244b.clear();
        }
        if (this.f45245c.isEmpty()) {
            return;
        }
        this.f45245c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f45245c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f45247e == null) {
            this.f45247e = new e(this, null);
        }
        return this.f45247e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? this.f45244b.get(iF).getValue() : this.f45245c.get(comparable);
    }

    public Map.Entry<K, V> j(int i11) {
        return this.f45244b.get(i11);
    }

    public int k() {
        return this.f45244b.size();
    }

    public Iterable<Map.Entry<K, V>> l() {
        return this.f45245c.isEmpty() ? b.b() : this.f45245c.entrySet();
    }

    public boolean n() {
        return this.f45246d;
    }

    public void o() {
        if (this.f45246d) {
            return;
        }
        this.f45245c = this.f45245c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f45245c);
        this.f45246d = true;
    }

    public V q(K k11, V v11) {
        g();
        int iF = f(k11);
        if (iF >= 0) {
            return this.f45244b.get(iF).setValue(v11);
        }
        h();
        int i11 = -(iF + 1);
        if (i11 >= this.f45243a) {
            return m().put(k11, v11);
        }
        int size = this.f45244b.size();
        int i12 = this.f45243a;
        if (size == i12) {
            t<K, V>.c cVarRemove = this.f45244b.remove(i12 - 1);
            m().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f45244b.add(i11, new c(k11, v11));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return r(iF);
        }
        if (this.f45245c.isEmpty()) {
            return null;
        }
        return this.f45245c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f45244b.size() + this.f45245c.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f45254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f45255c;

        private d() {
            this.f45253a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f45255c == null) {
                this.f45255c = t.this.f45245c.entrySet().iterator();
            }
            return this.f45255c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f45254b = true;
            int i11 = this.f45253a + 1;
            this.f45253a = i11;
            return i11 < t.this.f45244b.size() ? (Map.Entry) t.this.f45244b.get(this.f45253a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45253a + 1 < t.this.f45244b.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f45254b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f45254b = false;
            t.this.g();
            if (this.f45253a >= t.this.f45244b.size()) {
                a().remove();
                return;
            }
            t tVar = t.this;
            int i11 = this.f45253a;
            this.f45253a = i11 - 1;
            tVar.r(i11);
        }

        /* synthetic */ d(t tVar, a aVar) {
            this();
        }
    }

    private t(int i11) {
        this.f45243a = i11;
        this.f45244b = Collections.EMPTY_LIST;
        this.f45245c = Collections.EMPTY_MAP;
    }
}
