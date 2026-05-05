package dt;

import java.util.Comparator;

/* JADX INFO: compiled from: Ordering.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v<T> implements Comparator<T> {
    protected v() {
    }

    public static <T> v<T> a(Comparator<T> comparator) {
        return comparator instanceof v ? (v) comparator : new f(comparator);
    }

    public <F> v<F> b(ct.g<F, ? extends T> gVar) {
        return new c(gVar, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t11, T t12);
}
