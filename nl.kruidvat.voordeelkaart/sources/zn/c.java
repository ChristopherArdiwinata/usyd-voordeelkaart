package zn;

import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.q;
import fo.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import wn.g;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q<?, ?, ?> f93539c = new q<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f2.a<j, q<?, ?, ?>> f93540a = new f2.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<j> f93541b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.f93541b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> q<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        q<Data, TResource, Transcode> qVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f93540a) {
            qVar = (q) this.f93540a.get(jVarB);
        }
        this.f93541b.set(jVarB);
        return qVar;
    }

    public boolean c(q<?, ?, ?> qVar) {
        return f93539c.equals(qVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, q<?, ?, ?> qVar) {
        synchronized (this.f93540a) {
            f2.a<j, q<?, ?, ?>> aVar = this.f93540a;
            j jVar = new j(cls, cls2, cls3);
            if (qVar == null) {
                qVar = f93539c;
            }
            aVar.put(jVar, qVar);
        }
    }
}
