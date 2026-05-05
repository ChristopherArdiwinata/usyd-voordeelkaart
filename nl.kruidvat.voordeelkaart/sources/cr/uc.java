package cr;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class uc extends pc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient oc f22502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient mc f22503d;

    uc(oc ocVar, mc mcVar) {
        this.f22502c = ocVar;
        this.f22503d = mcVar;
    }

    @Override // cr.la
    final int a(Object[] objArr, int i11) {
        return this.f22503d.a(objArr, 0);
    }

    @Override // cr.la, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f22502c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f22503d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22502c.size();
    }
}
