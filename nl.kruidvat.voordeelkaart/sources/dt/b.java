package dt;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> extends d0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f24455a = a.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f24456b;

    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean c() {
        this.f24455a = a.FAILED;
        this.f24456b = a();
        if (this.f24455a == a.DONE) {
            return false;
        }
        this.f24455a = a.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.f24455a = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ct.o.t(this.f24455a != a.FAILED);
        int iOrdinal = this.f24455a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f24455a = a.NOT_READY;
        T t11 = (T) t.a(this.f24456b);
        this.f24456b = null;
        return t11;
    }
}
