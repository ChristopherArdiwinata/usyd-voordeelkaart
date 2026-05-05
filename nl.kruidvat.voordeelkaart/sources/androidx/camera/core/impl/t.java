package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.k;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: OptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements k {
    protected static final Comparator<k.a<?>> Q;
    private static final t R;
    protected final TreeMap<k.a<?>, Map<k.c, Object>> P;

    static {
        Comparator<k.a<?>> comparator = new Comparator() { // from class: i1.w1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((k.a) obj).c().compareTo(((k.a) obj2).c());
            }
        };
        Q = comparator;
        R = new t(new TreeMap(comparator));
    }

    t(TreeMap<k.a<?>, Map<k.c, Object>> treeMap) {
        this.P = treeMap;
    }

    public static t i0() {
        return R;
    }

    public static t j0(k kVar) {
        if (t.class.equals(kVar.getClass())) {
            return (t) kVar;
        }
        TreeMap treeMap = new TreeMap(Q);
        for (k.a<?> aVar : kVar.e()) {
            Set<k.c> setF = kVar.f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (k.c cVar : setF) {
                arrayMap.put(cVar, kVar.d(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new t(treeMap);
    }

    @Override // androidx.camera.core.impl.k
    public <ValueT> ValueT a(k.a<ValueT> aVar) {
        Map<k.c, Object> map = this.P.get(aVar);
        if (map != null) {
            return (ValueT) map.get((k.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.k
    public boolean b(k.a<?> aVar) {
        return this.P.containsKey(aVar);
    }

    @Override // androidx.camera.core.impl.k
    public void c(String str, k.b bVar) {
        for (Map.Entry<k.a<?>, Map<k.c, Object>> entry : this.P.tailMap(k.a.a(str, Void.class)).entrySet()) {
            if (!entry.getKey().c().startsWith(str) || !bVar.a(entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.core.impl.k
    public <ValueT> ValueT d(k.a<ValueT> aVar, k.c cVar) {
        Map<k.c, Object> map = this.P.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
    }

    @Override // androidx.camera.core.impl.k
    public Set<k.a<?>> e() {
        return Collections.unmodifiableSet(this.P.keySet());
    }

    @Override // androidx.camera.core.impl.k
    public Set<k.c> f(k.a<?> aVar) {
        Map<k.c, Object> map = this.P.get(aVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.k
    public <ValueT> ValueT g(k.a<ValueT> aVar, ValueT valuet) {
        Map<k.c, Object> map = this.P.get(aVar);
        return map == null ? valuet : (ValueT) map.get((k.c) Collections.min(map.keySet()));
    }

    @Override // androidx.camera.core.impl.k
    public k.c h(k.a<?> aVar) {
        Map<k.c, Object> map = this.P.get(aVar);
        if (map != null) {
            return (k.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}
