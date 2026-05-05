package xi0;

import java.util.Iterator;

/* JADX INFO: compiled from: SelfDescribingValueIterator.java */
/* JADX INFO: loaded from: classes6.dex */
public class c<T> implements Iterator<wi0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<T> f87603a;

    public c(Iterator<T> it) {
        this.f87603a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public wi0.c next() {
        return new b(this.f87603a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f87603a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f87603a.remove();
    }
}
