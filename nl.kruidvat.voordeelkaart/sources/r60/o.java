package r60;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f64759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64760b;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator<T>, a40.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f64761a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o<T> f64762b;

        a(o<T> oVar) {
            this.f64762b = oVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64761a;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f64761a) {
                throw new NoSuchElementException();
            }
            this.f64761a = false;
            return this.f64762b.f();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(T value, int i11) {
        super(null);
        kotlin.jvm.internal.s.i(value, "value");
        this.f64759a = value;
        this.f64760b = i11;
    }

    @Override // r60.c
    public int b() {
        return 1;
    }

    @Override // r60.c
    public void c(int i11, T value) {
        kotlin.jvm.internal.s.i(value, "value");
        throw new IllegalStateException();
    }

    public final int d() {
        return this.f64760b;
    }

    public final T f() {
        return this.f64759a;
    }

    @Override // r60.c
    public T get(int i11) {
        if (i11 == this.f64760b) {
            return this.f64759a;
        }
        return null;
    }

    @Override // r60.c, java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this);
    }
}
