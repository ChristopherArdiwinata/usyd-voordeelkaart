package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.s;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes3.dex */
class h1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<h1<K, V>.d> f7413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<K, V> f7414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile h1<K, V>.f f7416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<K, V> f7417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile h1<K, V>.c f7418f;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    class a<FieldDescriptorType> extends h1<FieldDescriptorType, Object> {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.t((Comparable) obj, obj2);
        }

        @Override // androidx.glance.appwidget.protobuf.h1
        public void r() {
            if (!q()) {
                for (int i11 = 0; i11 < m(); i11++) {
                    Map.Entry<FieldDescriptorType, Object> entryL = l(i11);
                    if (((s.b) entryL.getKey()).isRepeated()) {
                        entryL.setValue(Collections.unmodifiableList((List) entryL.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : o()) {
                    if (((s.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.r();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends h1<K, V>.f {
        private c() {
            super(h1.this, null);
        }

        @Override // androidx.glance.appwidget.protobuf.h1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(h1.this, null);
        }

        /* synthetic */ c(h1 h1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class d implements Map.Entry<K, V>, Comparable<h1<K, V>.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f7423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f7424b;

        d(h1 h1Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(h1<K, V>.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f7423a;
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
            return b(this.f7423a, entry.getKey()) && b(this.f7424b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f7424b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f7423a;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f7424b;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            h1.this.h();
            V v12 = this.f7424b;
            this.f7424b = v11;
            return v12;
        }

        public String toString() {
            return this.f7423a + "=" + this.f7424b;
        }

        d(K k11, V v11) {
            this.f7423a = k11;
            this.f7424b = v11;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f extends AbstractSet<Map.Entry<K, V>> {
        private f() {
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
            return new e(h1.this, null);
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

        /* synthetic */ f(h1 h1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ h1(a aVar) {
        this();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int g(K r5) {
        /*
            r4 = this;
            java.util.List<androidx.glance.appwidget.protobuf.h1<K, V>$d> r0 = r4.f7413a
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<androidx.glance.appwidget.protobuf.h1<K, V>$d> r2 = r4.f7413a
            java.lang.Object r2 = r2.get(r1)
            androidx.glance.appwidget.protobuf.h1$d r2 = (androidx.glance.appwidget.protobuf.h1.d) r2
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
            java.util.List<androidx.glance.appwidget.protobuf.h1<K, V>$d> r3 = r4.f7413a
            java.lang.Object r3 = r3.get(r2)
            androidx.glance.appwidget.protobuf.h1$d r3 = (androidx.glance.appwidget.protobuf.h1.d) r3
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.h1.g(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f7415c) {
            throw new UnsupportedOperationException();
        }
    }

    private void k() {
        h();
        if (!this.f7413a.isEmpty() || (this.f7413a instanceof ArrayList)) {
            return;
        }
        this.f7413a = new ArrayList(16);
    }

    private SortedMap<K, V> p() {
        h();
        if (this.f7414b.isEmpty() && !(this.f7414b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f7414b = treeMap;
            this.f7417e = treeMap.descendingMap();
        }
        return (SortedMap) this.f7414b;
    }

    static <FieldDescriptorType extends s.b<FieldDescriptorType>> h1<FieldDescriptorType, Object> s() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V u(int i11) {
        h();
        V value = this.f7413a.remove(i11).getValue();
        if (!this.f7414b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = p().entrySet().iterator();
            this.f7413a.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f7413a.isEmpty()) {
            this.f7413a.clear();
        }
        if (this.f7414b.isEmpty()) {
            return;
        }
        this.f7414b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f7414b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f7416d == null) {
            this.f7416d = new f(this, null);
        }
        return this.f7416d;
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
            return this.f7414b.equals(h1Var.f7414b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? this.f7413a.get(iG).getValue() : this.f7414b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM = m();
        int iHashCode = 0;
        for (int i11 = 0; i11 < iM; i11++) {
            iHashCode += this.f7413a.get(i11).hashCode();
        }
        return n() > 0 ? iHashCode + this.f7414b.hashCode() : iHashCode;
    }

    Set<Map.Entry<K, V>> j() {
        if (this.f7418f == null) {
            this.f7418f = new c(this, null);
        }
        return this.f7418f;
    }

    public Map.Entry<K, V> l(int i11) {
        return this.f7413a.get(i11);
    }

    public int m() {
        return this.f7413a.size();
    }

    public int n() {
        return this.f7414b.size();
    }

    public Iterable<Map.Entry<K, V>> o() {
        return this.f7414b.isEmpty() ? Collections.EMPTY_SET : this.f7414b.entrySet();
    }

    public boolean q() {
        return this.f7415c;
    }

    public void r() {
        if (this.f7415c) {
            return;
        }
        this.f7414b = this.f7414b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f7414b);
        this.f7417e = this.f7417e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f7417e);
        this.f7415c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return u(iG);
        }
        if (this.f7414b.isEmpty()) {
            return null;
        }
        return this.f7414b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f7413a.size() + this.f7414b.size();
    }

    public V t(K k11, V v11) {
        h();
        int iG = g(k11);
        if (iG >= 0) {
            return this.f7413a.get(iG).setValue(v11);
        }
        k();
        int i11 = -(iG + 1);
        if (i11 >= 16) {
            return p().put(k11, v11);
        }
        if (this.f7413a.size() == 16) {
            h1<K, V>.d dVarRemove = this.f7413a.remove(15);
            p().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f7413a.add(i11, new d(k11, v11));
        return null;
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f7420b;

        private b() {
            this.f7419a = h1.this.f7413a.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f7420b == null) {
                this.f7420b = h1.this.f7417e.entrySet().iterator();
            }
            return this.f7420b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = h1.this.f7413a;
            int i11 = this.f7419a - 1;
            this.f7419a = i11;
            return (Map.Entry) list.get(i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i11 = this.f7419a;
            return (i11 > 0 && i11 <= h1.this.f7413a.size()) || a().hasNext();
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
    private class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f7428c;

        private e() {
            this.f7426a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f7428c == null) {
                this.f7428c = h1.this.f7414b.entrySet().iterator();
            }
            return this.f7428c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f7427b = true;
            int i11 = this.f7426a + 1;
            this.f7426a = i11;
            return i11 < h1.this.f7413a.size() ? (Map.Entry) h1.this.f7413a.get(this.f7426a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7426a + 1 < h1.this.f7413a.size() || (!h1.this.f7414b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f7427b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f7427b = false;
            h1.this.h();
            if (this.f7426a >= h1.this.f7413a.size()) {
                a().remove();
                return;
            }
            h1 h1Var = h1.this;
            int i11 = this.f7426a;
            this.f7426a = i11 - 1;
            h1Var.u(i11);
        }

        /* synthetic */ e(h1 h1Var, a aVar) {
            this();
        }
    }

    private h1() {
        this.f7413a = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f7414b = map;
        this.f7417e = map;
    }
}
