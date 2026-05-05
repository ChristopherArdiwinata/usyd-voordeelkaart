package br;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
abstract class w extends h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11261b;

    protected w(int i11, int i12) {
        t.b(i12, i11, "index");
        this.f11260a = i11;
        this.f11261b = i12;
    }

    protected abstract Object a(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11261b < this.f11260a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11261b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f11261b;
        this.f11261b = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11261b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f11261b - 1;
        this.f11261b = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11261b - 1;
    }
}
