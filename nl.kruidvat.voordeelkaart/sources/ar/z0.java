package ar;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class z0 extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9072b;

    protected z0(int i11, int i12) {
        x0.b(i12, i11, "index");
        this.f9071a = i11;
        this.f9072b = i12;
    }

    protected abstract Object a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f9072b < this.f9071a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f9072b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f9072b;
        this.f9072b = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f9072b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f9072b - 1;
        this.f9072b = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f9072b - 1;
    }
}
