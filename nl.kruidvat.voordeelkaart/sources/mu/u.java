package mu;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: classes4.dex */
class u<T> implements yv.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f50093b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<yv.b<T>> f50092a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection<yv.b<T>> collection) {
        this.f50092a.addAll(collection);
    }

    static u<?> b(Collection<yv.b<?>> collection) {
        return new u<>((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator<yv.b<T>> it = this.f50092a.iterator();
            while (it.hasNext()) {
                this.f50093b.add(it.next().get());
            }
            this.f50092a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    synchronized void a(yv.b<T> bVar) {
        try {
            if (this.f50093b == null) {
                this.f50092a.add(bVar);
            } else {
                this.f50093b.add(bVar.get());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // yv.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f50093b == null) {
            synchronized (this) {
                try {
                    if (this.f50093b == null) {
                        this.f50093b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f50093b);
    }
}
