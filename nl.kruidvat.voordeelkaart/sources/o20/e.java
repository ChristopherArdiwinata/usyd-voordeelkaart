package o20;

import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: FontCache.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<g, SoftReference<r10.b>> f55575a = new ConcurrentHashMap();

    public void a(g gVar, r10.b bVar) {
        this.f55575a.put(gVar, new SoftReference<>(bVar));
    }

    public r10.b b(g gVar) {
        SoftReference<r10.b> softReference = this.f55575a.get(gVar);
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }
}
