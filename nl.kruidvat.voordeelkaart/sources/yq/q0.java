package yq;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class q0 extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f91132b;

    protected q0(int i11, int i12) {
        o0.b(i12, i11, "index");
        this.f91131a = i11;
        this.f91132b = i12;
    }

    protected abstract Object a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f91132b < this.f91131a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f91132b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f91132b;
        this.f91132b = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f91132b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f91132b - 1;
        this.f91132b = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f91132b - 1;
    }
}
