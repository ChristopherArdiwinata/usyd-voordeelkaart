package cv;

import cv.c;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableSortedSet.java */
/* JADX INFO: loaded from: classes4.dex */
public class e<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<T, Void> f22793a;

    /* JADX INFO: compiled from: ImmutableSortedSet.java */
    private static class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<Map.Entry<T, Void>> f22794a;

        public a(Iterator<Map.Entry<T, Void>> it) {
            this.f22794a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f22794a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f22794a.next().getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f22794a.remove();
        }
    }

    public e(List<T> list, Comparator<T> comparator) {
        this.f22793a = c.a.b(list, Collections.EMPTY_MAP, c.a.d(), comparator);
    }

    public e<T> a(T t11) {
        return new e<>(this.f22793a.f(t11, null));
    }

    public Iterator<T> b(T t11) {
        return new a(this.f22793a.g(t11));
    }

    public e<T> c(T t11) {
        c<T, Void> cVarH = this.f22793a.h(t11);
        return cVarH == this.f22793a ? this : new e<>(cVarH);
    }

    public boolean contains(T t11) {
        return this.f22793a.a(t11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f22793a.equals(((e) obj).f22793a);
        }
        return false;
    }

    public int hashCode() {
        return this.f22793a.hashCode();
    }

    public boolean isEmpty() {
        return this.f22793a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.f22793a.iterator());
    }

    public int size() {
        return this.f22793a.size();
    }

    private e(c<T, Void> cVar) {
        this.f22793a = cVar;
    }
}
