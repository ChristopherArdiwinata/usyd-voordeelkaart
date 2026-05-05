package a30;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SmallMap.java */
/* JADX INFO: loaded from: classes5.dex */
public class d<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f574a;

    /* JADX INFO: compiled from: SmallMap.java */
    private class a implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f575a;

        a(int i11) {
            this.f575a = i11;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return getKey().equals(aVar.getKey()) && getValue().equals(aVar.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) d.this.f574a[this.f575a];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return (V) d.this.f574a[this.f575a + 1];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return getKey().hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            if (v11 == null) {
                throw new NullPointerException("Key or value must not be null.");
            }
            V v12 = (V) getValue();
            d.this.f574a[this.f575a + 1] = v11;
            return v12;
        }
    }

    private int c(Object obj) {
        if (!isEmpty() && obj != null) {
            int i11 = 0;
            while (true) {
                Object[] objArr = this.f574a;
                if (i11 >= objArr.length) {
                    break;
                }
                if (obj.equals(objArr[i11])) {
                    return i11;
                }
                i11 += 2;
            }
        }
        return -1;
    }

    private int d(Object obj) {
        if (!isEmpty() && obj != null) {
            int i11 = 1;
            while (true) {
                Object[] objArr = this.f574a;
                if (i11 >= objArr.length) {
                    break;
                }
                if (obj.equals(objArr[i11])) {
                    return i11;
                }
                i11 += 2;
            }
        }
        return -1;
    }

    @Override // java.util.Map
    public void clear() {
        this.f574a = null;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return d(obj) >= 0;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i11 = 0; i11 < this.f574a.length; i11 += 2) {
            linkedHashSet.add(new a(i11));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        int iC = c(obj);
        if (iC < 0) {
            return null;
        }
        return (V) this.f574a[iC + 1];
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        Object[] objArr = this.f574a;
        return objArr == null || objArr.length == 0;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i11 = 0;
        while (true) {
            Object[] objArr = this.f574a;
            if (i11 >= objArr.length) {
                return Collections.unmodifiableSet(linkedHashSet);
            }
            linkedHashSet.add(objArr[i11]);
            i11 += 2;
        }
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null || v11 == null) {
            throw new NullPointerException("Key or value must not be null.");
        }
        if (this.f574a == null) {
            this.f574a = new Object[]{k11, v11};
            return null;
        }
        int iC = c(k11);
        if (iC >= 0) {
            Object[] objArr = this.f574a;
            int i11 = iC + 1;
            V v12 = (V) objArr[i11];
            objArr[i11] = v11;
            return v12;
        }
        Object[] objArr2 = this.f574a;
        int length = objArr2.length;
        Object[] objArr3 = new Object[length + 2];
        System.arraycopy(objArr2, 0, objArr3, 0, length);
        objArr3[length] = k11;
        objArr3[length + 1] = v11;
        this.f574a = objArr3;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        Object[] objArr = this.f574a;
        int i11 = 0;
        if (objArr == null || objArr.length == 0) {
            this.f574a = new Object[map.size() << 1];
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new NullPointerException("Key or value must not be null.");
                }
                int i12 = i11 + 1;
                this.f574a[i11] = entry.getKey();
                i11 += 2;
                this.f574a[i12] = entry.getValue();
            }
            return;
        }
        int length = objArr.length;
        int size = (map.size() << 1) + length;
        Object[] objArr2 = new Object[size];
        System.arraycopy(this.f574a, 0, objArr2, 0, length);
        for (Map.Entry<? extends K, ? extends V> entry2 : map.entrySet()) {
            if (entry2.getKey() == null || entry2.getValue() == null) {
                throw new NullPointerException("Key or value must not be null.");
            }
            int iC = c(entry2.getKey());
            if (iC >= 0) {
                objArr2[iC + 1] = entry2.getValue();
            } else {
                int i13 = length + 1;
                objArr2[length] = entry2.getKey();
                length += 2;
                objArr2[i13] = entry2.getValue();
            }
        }
        if (length < size) {
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr2 = objArr3;
        }
        this.f574a = objArr2;
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        int iC = c(obj);
        if (iC < 0) {
            return null;
        }
        Object[] objArr = this.f574a;
        V v11 = (V) objArr[iC + 1];
        int length = objArr.length;
        if (length == 2) {
            this.f574a = null;
            return v11;
        }
        Object[] objArr2 = new Object[length - 2];
        System.arraycopy(objArr, 0, objArr2, 0, iC);
        System.arraycopy(this.f574a, iC + 2, objArr2, iC, (length - iC) - 2);
        this.f574a = objArr2;
        return v11;
    }

    @Override // java.util.Map
    public int size() {
        Object[] objArr = this.f574a;
        if (objArr == null) {
            return 0;
        }
        return objArr.length >> 1;
    }

    @Override // java.util.Map
    public Collection<V> values() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        int i11 = 1;
        ArrayList arrayList = new ArrayList(this.f574a.length >> 1);
        while (true) {
            Object[] objArr = this.f574a;
            if (i11 >= objArr.length) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add(objArr[i11]);
            i11 += 2;
        }
    }
}
