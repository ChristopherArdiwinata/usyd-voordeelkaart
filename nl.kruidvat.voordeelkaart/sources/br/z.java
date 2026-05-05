package br;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class z implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f11356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f11357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a0 f11358c;

    z(a0 a0Var) {
        this.f11358c = a0Var;
        this.f11356a = a0Var.f10636c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11356a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f11356a.next();
        this.f11357b = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new e1(key, this.f11358c.f10637d.f(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        t.e(this.f11357b != null, "no calls to next() since the last call to remove()");
        this.f11356a.remove();
        this.f11358c.f10637d.f10822d -= this.f11357b.size();
        this.f11357b.clear();
        this.f11357b = null;
    }
}
