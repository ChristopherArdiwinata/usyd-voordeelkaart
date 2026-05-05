package dt;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: compiled from: Iterators.java */
    private static final class a<T> extends d0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f24483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f24484b;

        a(T t11) {
            this.f24483a = t11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f24484b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f24484b) {
                throw new NoSuchElementException();
            }
            this.f24484b = true;
            return this.f24483a;
        }
    }

    public static boolean a(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static <T> d0<T> b(T t11) {
        return new a(t11);
    }
}
