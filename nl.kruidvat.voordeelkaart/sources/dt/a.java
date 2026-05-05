package dt;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIndexedListIterator.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class a<E> extends e0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24447b;

    protected a(int i11, int i12) {
        ct.o.q(i12, i11);
        this.f24446a = i11;
        this.f24447b = i12;
    }

    protected abstract E a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f24447b < this.f24446a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f24447b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f24447b;
        this.f24447b = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f24447b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f24447b - 1;
        this.f24447b = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f24447b - 1;
    }
}
