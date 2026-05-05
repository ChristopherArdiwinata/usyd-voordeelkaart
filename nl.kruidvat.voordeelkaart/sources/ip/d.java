package ip;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ArrayIterator.java */
/* JADX INFO: loaded from: classes4.dex */
public class d<T> implements Iterator<T>, Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T[] f39907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39908b = 0;

    public d(T[] tArr) {
        this.f39907a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f39908b < this.f39907a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        int i11 = this.f39908b;
        T[] tArr = this.f39907a;
        if (i11 >= tArr.length) {
            throw new NoSuchElementException();
        }
        this.f39908b = i11 + 1;
        return tArr[i11];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this;
    }
}
