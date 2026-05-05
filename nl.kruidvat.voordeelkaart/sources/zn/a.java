package zn;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C1361a<?>> f93535a = new ArrayList();

    /* JADX INFO: renamed from: zn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C1361a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f93536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final jn.d<T> f93537b;

        C1361a(@NonNull Class<T> cls, @NonNull jn.d<T> dVar) {
            this.f93536a = cls;
            this.f93537b = dVar;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f93536a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull jn.d<T> dVar) {
        this.f93535a.add(new C1361a<>(cls, dVar));
    }

    public synchronized <T> jn.d<T> b(@NonNull Class<T> cls) {
        for (C1361a<?> c1361a : this.f93535a) {
            if (c1361a.a(cls)) {
                return (jn.d<T>) c1361a.f93537b;
            }
        }
        return null;
    }
}
