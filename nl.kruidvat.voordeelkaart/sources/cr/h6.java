package cr;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class h6 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22062b;

    protected h6(int i11, int i12) {
        f4.b(i12, i11, "index");
        this.f22061a = i11;
        this.f22062b = i12;
    }

    protected abstract Object a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f22062b < this.f22061a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22062b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f22062b;
        this.f22062b = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22062b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f22062b - 1;
        this.f22062b = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22062b - 1;
    }
}
