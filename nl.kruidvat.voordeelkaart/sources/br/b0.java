package br;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class b0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map.Entry f10660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f10661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c0 f10662c;

    b0(c0 c0Var, Iterator it) {
        this.f10661b = it;
        this.f10662c = c0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10661b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f10661b.next();
        this.f10660a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        t.e(this.f10660a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f10660a.getValue();
        this.f10661b.remove();
        this.f10662c.f10694b.f10822d -= collection.size();
        collection.clear();
        this.f10660a = null;
    }
}
