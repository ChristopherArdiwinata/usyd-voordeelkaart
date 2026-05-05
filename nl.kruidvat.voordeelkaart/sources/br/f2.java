package br;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
abstract class f2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f10745a;

    f2(Iterator it) {
        it.getClass();
        this.f10745a = it;
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10745a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f10745a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10745a.remove();
    }
}
