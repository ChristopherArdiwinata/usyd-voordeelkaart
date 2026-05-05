package r60;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f64750a = new i();

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator, a40.a {
        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private i() {
        super(null);
    }

    @Override // r60.c
    public int b() {
        return 0;
    }

    @Override // r60.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void get(int i11) {
        return null;
    }

    @Override // r60.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(int i11, Void value) {
        kotlin.jvm.internal.s.i(value, "value");
        throw new IllegalStateException();
    }

    @Override // r60.c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }
}
