package k20;

import g20.l;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import o20.q;

/* JADX INFO: compiled from: DefaultResourceCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<l, SoftReference<q>> f42997a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<l, SoftReference<s20.b>> f42998b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<l, SoftReference<q20.d>> f42999c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<l, SoftReference<w20.a>> f43000d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<l, SoftReference<Object>> f43001e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<l, SoftReference<Object>> f43002f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<l, SoftReference<com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent.b>> f43003g = new HashMap();

    @Override // k20.h
    public q20.d a(l lVar) throws IOException {
        SoftReference<q20.d> softReference = this.f42999c.get(lVar);
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    @Override // k20.h
    public void b(l lVar, q20.d dVar) throws IOException {
        this.f42999c.put(lVar, new SoftReference<>(dVar));
    }

    @Override // k20.h
    public w20.a c(l lVar) {
        SoftReference<w20.a> softReference = this.f43000d.get(lVar);
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    @Override // k20.h
    public q d(l lVar) throws IOException {
        SoftReference<q> softReference = this.f42997a.get(lVar);
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    @Override // k20.h
    public void e(l lVar, w20.a aVar) {
        this.f43000d.put(lVar, new SoftReference<>(aVar));
    }

    @Override // k20.h
    public void f(l lVar, q qVar) throws IOException {
        this.f42997a.put(lVar, new SoftReference<>(qVar));
    }
}
