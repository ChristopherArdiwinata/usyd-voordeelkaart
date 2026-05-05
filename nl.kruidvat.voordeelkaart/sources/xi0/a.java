package xi0;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: ArrayIterator.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements Iterator<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f87600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87601b = 0;

    public a(Object obj) {
        if (!obj.getClass().isArray()) {
            throw new IllegalArgumentException("not an array");
        }
        this.f87600a = obj;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f87601b < Array.getLength(this.f87600a);
    }

    @Override // java.util.Iterator
    public Object next() {
        Object obj = this.f87600a;
        int i11 = this.f87601b;
        this.f87601b = i11 + 1;
        return Array.get(obj, i11);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("cannot remove items from an array");
    }
}
