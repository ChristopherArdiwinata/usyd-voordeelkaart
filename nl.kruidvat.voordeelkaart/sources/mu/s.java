package mu;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes4.dex */
class s implements kv.d, kv.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<kv.b<Object>, Executor>> f50086a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<kv.a<?>> f50087b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f50088c;

    s(Executor executor) {
        this.f50088c = executor;
    }

    private synchronized Set<Map.Entry<kv.b<Object>, Executor>> e(kv.a<?> aVar) {
        ConcurrentHashMap<kv.b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.f50086a.get(aVar.b());
        } catch (Throwable th2) {
            throw th2;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    @Override // kv.d
    public synchronized <T> void a(Class<T> cls, Executor executor, kv.b<? super T> bVar) {
        try {
            z.b(cls);
            z.b(bVar);
            z.b(executor);
            if (!this.f50086a.containsKey(cls)) {
                this.f50086a.put(cls, new ConcurrentHashMap<>());
            }
            this.f50086a.get(cls).put(bVar, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // kv.d
    public <T> void b(Class<T> cls, kv.b<? super T> bVar) {
        a(cls, this.f50088c, bVar);
    }

    void d() {
        Queue<kv.a<?>> queue;
        synchronized (this) {
            try {
                queue = this.f50087b;
                if (queue != null) {
                    this.f50087b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (queue != null) {
            Iterator<kv.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
        }
    }

    public void f(final kv.a<?> aVar) {
        z.b(aVar);
        synchronized (this) {
            try {
                Queue<kv.a<?>> queue = this.f50087b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry<kv.b<Object>, Executor> entry : e(aVar)) {
                    entry.getValue().execute(new Runnable() { // from class: mu.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((kv.b) entry.getKey()).a(aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
