package o0;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import o0.b;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f55410e = new HashMap<>();

    @Override // o0.b
    protected b.c<K, V> b(K k11) {
        return this.f55410e.get(k11);
    }

    public boolean contains(K k11) {
        return this.f55410e.containsKey(k11);
    }

    @Override // o0.b
    public V g(@NonNull K k11, @NonNull V v11) {
        b.c<K, V> cVarB = b(k11);
        if (cVarB != null) {
            return cVarB.f55416b;
        }
        this.f55410e.put(k11, f(k11, v11));
        return null;
    }

    @Override // o0.b
    public V h(@NonNull K k11) {
        V v11 = (V) super.h(k11);
        this.f55410e.remove(k11);
        return v11;
    }

    public Map.Entry<K, V> i(K k11) {
        if (contains(k11)) {
            return this.f55410e.get(k11).f55418d;
        }
        return null;
    }
}
