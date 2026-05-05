package qo;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ThreadLocalBufferManager.java */
/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f63560a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<SoftReference<qo.a>, Boolean> f63561b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue<qo.a> f63562c = new ReferenceQueue<>();

    /* JADX INFO: compiled from: ThreadLocalBufferManager.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f63563a = new q();
    }

    q() {
    }

    public static q a() {
        return a.f63563a;
    }

    private void b() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f63562c.poll();
            if (softReference == null) {
                return;
            } else {
                this.f63561b.remove(softReference);
            }
        }
    }

    public SoftReference<qo.a> c(qo.a aVar) {
        SoftReference<qo.a> softReference = new SoftReference<>(aVar, this.f63562c);
        this.f63561b.put(softReference, Boolean.TRUE);
        b();
        return softReference;
    }
}
