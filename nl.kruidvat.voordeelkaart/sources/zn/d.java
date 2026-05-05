package zn;

import androidx.annotation.NonNull;
import fo.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ModelToResourceClassCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<j> f93542a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a<j, List<Class<?>>> f93543b = new f2.a<>();

    public List<Class<?>> a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        j andSet = this.f93542a.getAndSet(null);
        if (andSet == null) {
            andSet = new j(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f93543b) {
            list = this.f93543b.get(andSet);
        }
        this.f93542a.set(andSet);
        return list;
    }

    public void b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f93543b) {
            this.f93543b.put(new j(cls, cls2, cls3), list);
        }
    }
}
