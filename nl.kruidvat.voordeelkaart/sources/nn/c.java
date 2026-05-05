package nn;

import fo.k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: DiskCacheWriteLocker.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f54916a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f54917b = new b();

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f54918a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54919b;

        a() {
        }
    }

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f54920a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f54920a) {
                aVarPoll = this.f54920a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f54920a) {
                try {
                    if (this.f54920a.size() < 10) {
                        this.f54920a.offer(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = this.f54916a.get(str);
                if (aVarA == null) {
                    aVarA = this.f54917b.a();
                    this.f54916a.put(str, aVarA);
                }
                aVarA.f54919b++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVarA.f54918a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) k.e(this.f54916a.get(str));
                int i11 = aVar.f54919b;
                if (i11 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f54919b);
                }
                int i12 = i11 - 1;
                aVar.f54919b = i12;
                if (i12 == 0) {
                    a aVarRemove = this.f54916a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f54917b.b(aVarRemove);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVar.f54918a.unlock();
    }
}
