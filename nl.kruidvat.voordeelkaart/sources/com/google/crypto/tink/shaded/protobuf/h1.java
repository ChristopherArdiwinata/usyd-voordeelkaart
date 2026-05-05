package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.t;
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

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes4.dex */
class h1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<h1<K, V>.e> f18772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f18773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile h1<K, V>.g f18775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<K, V> f18776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile h1<K, V>.c f18777g;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    class a<FieldDescriptorType> extends h1<FieldDescriptorType, Object> {
        a(int i11) {
            super(i11, null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.t((Comparable) obj, obj2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h1
        public void r() {
            if (!q()) {
                for (int i11 = 0; i11 < m(); i11++) {
                    Map.Entry<FieldDescriptorType, Object> entryL = l(i11);
                    if (((t.b) entryL.getKey()).isRepeated()) {
                        entryL.setValue(Collections.unmodifiableList((List) entryL.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : o()) {
                    if (((t.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.r();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends h1<K, V>.g {
        private c() {
            super(h1.this, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(h1.this, null);
        }

        /* synthetic */ c(h1 h1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f18782a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f18783b = new b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        class a implements Iterator<Object> {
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

        /* JADX INFO: compiled from: SmallSortedMap.java */
        class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f18782a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f18783b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e implements Map.Entry<K, V>, Comparable<h1<K, V>.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f18784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f18785b;

        e(h1 h1Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(h1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f18784a;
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
            return b(this.f18784a, entry.getKey()) && b(this.f18785b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f18785b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f18784a;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f18785b;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            h1.this.h();
            V v12 = this.f18785b;
            this.f18785b = v11;
            return v12;
        }

        public String toString() {
            return this.f18784a + "=" + this.f18785b;
        }

        e(K k11, V v11) {
            this.f18784a = k11;
            this.f18785b = v11;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            h1.this.t(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = h1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(h1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            h1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h1.this.size();
        }

        /* synthetic */ g(h1 h1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ h1(int i11, a aVar) {
        this(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int g(K r5) {
        /*
            r4 = this;
            java.util.List<com.google.crypto.tink.shaded.protobuf.h1<K, V>$e> r0 = r4.f18772b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<com.google.crypto.tink.shaded.protobuf.h1<K, V>$e> r2 = r4.f18772b
            java.lang.Object r2 = r2.get(r1)
            com.google.crypto.tink.shaded.protobuf.h1$e r2 = (com.google.crypto.tink.shaded.protobuf.h1.e) r2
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
            java.util.List<com.google.crypto.tink.shaded.protobuf.h1<K, V>$e> r3 = r4.f18772b
            java.lang.Object r3 = r3.get(r2)
            com.google.crypto.tink.shaded.protobuf.h1$e r3 = (com.google.crypto.tink.shaded.protobuf.h1.e) r3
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.h1.g(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f18774d) {
            throw new UnsupportedOperationException();
        }
    }

    private void k() {
        h();
        if (!this.f18772b.isEmpty() || (this.f18772b instanceof ArrayList)) {
            return;
        }
        this.f18772b = new ArrayList(this.f18771a);
    }

    private SortedMap<K, V> p() {
        h();
        if (this.f18773c.isEmpty() && !(this.f18773c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f18773c = treeMap;
            this.f18776f = treeMap.descendingMap();
        }
        return (SortedMap) this.f18773c;
    }

    static <FieldDescriptorType extends t.b<FieldDescriptorType>> h1<FieldDescriptorType, Object> s(int i11) {
        return new a(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V u(int i11) {
        h();
        V value = this.f18772b.remove(i11).getValue();
        if (!this.f18773c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = p().entrySet().iterator();
            this.f18772b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f18772b.isEmpty()) {
            this.f18772b.clear();
        }
        if (this.f18773c.isEmpty()) {
            return;
        }
        this.f18773c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f18773c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f18775e == null) {
            this.f18775e = new g(this, null);
        }
        return this.f18775e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return super.equals(obj);
        }
        h1 h1Var = (h1) obj;
        int size = size();
        if (size != h1Var.size()) {
            return false;
        }
        int iM = m();
        if (iM != h1Var.m()) {
            return entrySet().equals(h1Var.entrySet());
        }
        for (int i11 = 0; i11 < iM; i11++) {
            if (!l(i11).equals(h1Var.l(i11))) {
                return false;
            }
        }
        if (iM != size) {
            return this.f18773c.equals(h1Var.f18773c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? this.f18772b.get(iG).getValue() : this.f18773c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM = m();
        int iHashCode = 0;
        for (int i11 = 0; i11 < iM; i11++) {
            iHashCode += this.f18772b.get(i11).hashCode();
        }
        return n() > 0 ? iHashCode + this.f18773c.hashCode() : iHashCode;
    }

    Set<Map.Entry<K, V>> j() {
        if (this.f18777g == null) {
            this.f18777g = new c(this, null);
        }
        return this.f18777g;
    }

    public Map.Entry<K, V> l(int i11) {
        return this.f18772b.get(i11);
    }

    public int m() {
        return this.f18772b.size();
    }

    public int n() {
        return this.f18773c.size();
    }

    public Iterable<Map.Entry<K, V>> o() {
        return this.f18773c.isEmpty() ? d.b() : this.f18773c.entrySet();
    }

    public boolean q() {
        return this.f18774d;
    }

    public void r() {
        if (this.f18774d) {
            return;
        }
        this.f18773c = this.f18773c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f18773c);
        this.f18776f = this.f18776f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f18776f);
        this.f18774d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return u(iG);
        }
        if (this.f18773c.isEmpty()) {
            return null;
        }
        return this.f18773c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f18772b.size() + this.f18773c.size();
    }

    public V t(K k11, V v11) {
        h();
        int iG = g(k11);
        if (iG >= 0) {
            return this.f18772b.get(iG).setValue(v11);
        }
        k();
        int i11 = -(iG + 1);
        if (i11 >= this.f18771a) {
            return p().put(k11, v11);
        }
        int size = this.f18772b.size();
        int i12 = this.f18771a;
        if (size == i12) {
            h1<K, V>.e eVarRemove = this.f18772b.remove(i12 - 1);
            p().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f18772b.add(i11, new e(k11, v11));
        return null;
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f18779b;

        private b() {
            this.f18778a = h1.this.f18772b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f18779b == null) {
                this.f18779b = h1.this.f18776f.entrySet().iterator();
            }
            return this.f18779b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = h1.this.f18772b;
            int i11 = this.f18778a - 1;
            this.f18778a = i11;
            return (Map.Entry) list.get(i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i11 = this.f18778a;
            return (i11 > 0 && i11 <= h1.this.f18772b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(h1 h1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f18789c;

        private f() {
            this.f18787a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f18789c == null) {
                this.f18789c = h1.this.f18773c.entrySet().iterator();
            }
            return this.f18789c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f18788b = true;
            int i11 = this.f18787a + 1;
            this.f18787a = i11;
            return i11 < h1.this.f18772b.size() ? (Map.Entry) h1.this.f18772b.get(this.f18787a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18787a + 1 < h1.this.f18772b.size() || (!h1.this.f18773c.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f18788b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f18788b = false;
            h1.this.h();
            if (this.f18787a >= h1.this.f18772b.size()) {
                a().remove();
                return;
            }
            h1 h1Var = h1.this;
            int i11 = this.f18787a;
            this.f18787a = i11 - 1;
            h1Var.u(i11);
        }

        /* synthetic */ f(h1 h1Var, a aVar) {
            this();
        }
    }

    private h1(int i11) {
        this.f18771a = i11;
        this.f18772b = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f18773c = map;
        this.f18776f = map;
    }
}
