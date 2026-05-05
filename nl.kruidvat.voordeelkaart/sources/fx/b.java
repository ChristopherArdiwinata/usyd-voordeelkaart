package fx;

import ex.b;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: Algorithm.java */
/* JADX INFO: loaded from: classes4.dex */
public interface b<T extends ex.b> {
    Collection<T> b();

    boolean c(Collection<T> collection);

    void d();

    Set<? extends ex.a<T>> f(float f11);

    int g();

    void lock();

    void unlock();
}
