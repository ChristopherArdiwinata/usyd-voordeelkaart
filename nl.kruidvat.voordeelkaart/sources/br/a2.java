package br;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class a2 extends l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient k1 f10638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient i1 f10639d;

    a2(k1 k1Var, i1 i1Var) {
        this.f10638c = k1Var;
        this.f10639d = i1Var;
    }

    @Override // br.d1
    final int a(Object[] objArr, int i11) {
        return this.f10639d.a(objArr, i11);
    }

    @Override // br.d1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f10638c.get(obj) != null;
    }

    @Override // br.d1
    /* JADX INFO: renamed from: d */
    public final g2 iterator() {
        return this.f10639d.listIterator(0);
    }

    @Override // br.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f10639d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
