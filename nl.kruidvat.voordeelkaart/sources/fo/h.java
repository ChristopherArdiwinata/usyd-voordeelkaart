package fo;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class h<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f30551a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f30552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f30553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f30554d;

    /* JADX INFO: compiled from: LruCache.java */
    static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Y f30555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f30556b;

        a(Y y11, int i11) {
            this.f30555a = y11;
            this.f30556b = i11;
        }
    }

    public h(long j11) {
        this.f30552b = j11;
        this.f30553c = j11;
    }

    private void f() {
        m(this.f30553c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(@NonNull T t11) {
        a<Y> aVar;
        aVar = this.f30551a.get(t11);
        return aVar != null ? aVar.f30555a : null;
    }

    public synchronized long h() {
        return this.f30553c;
    }

    protected int i(Y y11) {
        return 1;
    }

    public synchronized Y k(@NonNull T t11, Y y11) {
        int i11 = i(y11);
        long j11 = i11;
        if (j11 >= this.f30553c) {
            j(t11, y11);
            return null;
        }
        if (y11 != null) {
            this.f30554d += j11;
        }
        a<Y> aVarPut = this.f30551a.put(t11, y11 == null ? null : new a<>(y11, i11));
        if (aVarPut != null) {
            this.f30554d -= (long) aVarPut.f30556b;
            if (!aVarPut.f30555a.equals(y11)) {
                j(t11, aVarPut.f30555a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f30555a : null;
    }

    public synchronized Y l(@NonNull T t11) {
        a<Y> aVarRemove = this.f30551a.remove(t11);
        if (aVarRemove == null) {
            return null;
        }
        this.f30554d -= (long) aVarRemove.f30556b;
        return aVarRemove.f30555a;
    }

    protected synchronized void m(long j11) {
        while (this.f30554d > j11) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f30551a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f30554d -= (long) value.f30556b;
            T key = next.getKey();
            it.remove();
            j(key, value.f30555a);
        }
    }

    protected void j(@NonNull T t11, Y y11) {
    }
}
