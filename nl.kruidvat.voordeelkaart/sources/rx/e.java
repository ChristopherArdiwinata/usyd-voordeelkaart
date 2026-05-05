package rx;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f66366a = new HashMap();

    @NonNull
    protected abstract V a(@NonNull K k11);

    @NonNull
    public V b(@NonNull K k11) {
        synchronized (this.f66366a) {
            try {
                if (this.f66366a.containsKey(k11)) {
                    return (V) this.f66366a.get(k11);
                }
                V vA = a(k11);
                this.f66366a.put(k11, vA);
                return vA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
