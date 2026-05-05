package br;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
class e0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f10720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Collection f10721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f0 f10722c;

    e0(f0 f0Var, Iterator it) {
        this.f10722c = f0Var;
        this.f10721b = f0Var.f10741b;
        this.f10720a = it;
    }

    final void a() {
        this.f10722c.zzb();
        if (this.f10722c.f10741b != this.f10721b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f10720a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f10720a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10720a.remove();
        i0 i0Var = this.f10722c.f10744e;
        i0Var.f10822d--;
        this.f10722c.b();
    }

    e0(f0 f0Var) {
        this.f10722c = f0Var;
        Collection collection = f0Var.f10741b;
        this.f10721b = collection;
        this.f10720a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
