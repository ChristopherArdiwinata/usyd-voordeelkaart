package xq;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class v extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87815b;

    protected v(int i11, int i12) {
        t.c(i12, i11, "index");
        this.f87814a = i11;
        this.f87815b = i12;
    }

    protected abstract Object a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f87815b < this.f87814a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f87815b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f87815b;
        this.f87815b = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f87815b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f87815b - 1;
        this.f87815b = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f87815b - 1;
    }
}
