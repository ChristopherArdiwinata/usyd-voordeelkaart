package l20;

import g20.i;
import g20.o;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: COSDictionaryMap.java */
/* JADX INFO: loaded from: classes5.dex */
public class b<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f45759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, V> f45760b;

    public b(Map<K, V> map, g20.d dVar) {
        this.f45760b = map;
        this.f45759a = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b<String, Object> b(g20.d dVar) throws IOException {
        Object objValueOf;
        if (dVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (i iVar : dVar.p2()) {
            g20.b bVarU1 = dVar.U1(iVar);
            if (bVarU1 instanceof o) {
                objValueOf = ((o) bVarU1).A0();
            } else if (bVarU1 instanceof g20.h) {
                objValueOf = Integer.valueOf(((g20.h) bVarU1).D0());
            } else if (bVarU1 instanceof i) {
                objValueOf = ((i) bVarU1).A0();
            } else if (bVarU1 instanceof g20.f) {
                objValueOf = Float.valueOf(((g20.f) bVarU1).r0());
            } else {
                if (!(bVarU1 instanceof g20.c)) {
                    throw new IOException("Error:unknown type of object to convert:" + bVarU1);
                }
                objValueOf = ((g20.c) bVarU1).A0() ? Boolean.TRUE : Boolean.FALSE;
            }
            map.put(iVar.A0(), objValueOf);
        }
        return new b<>(map, dVar);
    }

    @Override // java.util.Map
    public void clear() {
        this.f45759a.clear();
        this.f45760b.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f45760b.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f45760b.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return Collections.unmodifiableSet(this.f45760b.entrySet());
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f45759a.equals(this.f45759a);
        }
        return false;
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.f45760b.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f45759a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.f45760b.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V put(K k11, V v11) {
        this.f45759a.x2(i.D0((String) k11), ((c) v11).d0());
        return this.f45760b.put(k11, v11);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        this.f45759a.q2(i.D0((String) obj));
        return this.f45760b.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f45759a.size();
    }

    public String toString() {
        return this.f45760b.toString();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.f45760b.values();
    }
}
