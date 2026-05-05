package br;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
abstract class u0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f11213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11215c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ y0 f11216d;

    /* synthetic */ u0(y0 y0Var, t0 t0Var) {
        this.f11216d = y0Var;
        this.f11213a = y0Var.f11317e;
        this.f11214b = y0Var.j();
    }

    private final void b() {
        if (this.f11216d.f11317e != this.f11213a) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object a(int i11);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11214b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f11214b;
        this.f11215c = i11;
        Object objA = a(i11);
        this.f11214b = this.f11216d.k(this.f11214b);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        t.e(this.f11215c >= 0, "no calls to next() since the last call to remove()");
        this.f11213a += 32;
        int i11 = this.f11215c;
        y0 y0Var = this.f11216d;
        y0Var.remove(y0.l(y0Var, i11));
        this.f11214b--;
        this.f11215c = -1;
    }
}
