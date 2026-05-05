package zn;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import jn.j;

/* JADX INFO: compiled from: ResourceEncoderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f93549a = new ArrayList();

    /* JADX INFO: compiled from: ResourceEncoderRegistry.java */
    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f93550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j<T> f93551b;

        a(@NonNull Class<T> cls, @NonNull j<T> jVar) {
            this.f93550a = cls;
            this.f93551b = jVar;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f93550a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull j<Z> jVar) {
        this.f93549a.add(new a<>(cls, jVar));
    }

    public synchronized <Z> j<Z> b(@NonNull Class<Z> cls) {
        int size = this.f93549a.size();
        for (int i11 = 0; i11 < size; i11++) {
            a<?> aVar = this.f93549a.get(i11);
            if (aVar.a(cls)) {
                return (j<Z>) aVar.f93551b;
            }
        }
        return null;
    }
}
