package dt;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: ComparatorOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
final class f<T> extends v<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator<T> f24460a;

    f(Comparator<T> comparator) {
        this.f24460a = (Comparator) ct.o.n(comparator);
    }

    @Override // dt.v, java.util.Comparator
    public int compare(T t11, T t12) {
        return this.f24460a.compare(t11, t12);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f24460a.equals(((f) obj).f24460a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24460a.hashCode();
    }

    public String toString() {
        return this.f24460a.toString();
    }
}
