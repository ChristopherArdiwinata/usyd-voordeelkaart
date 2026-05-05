package ar;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient i f9048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient f f9049d;

    o(i iVar, f fVar) {
        this.f9048c = iVar;
        this.f9049d = fVar;
    }

    @Override // ar.c
    final int a(Object[] objArr, int i11) {
        return this.f9049d.a(objArr, 0);
    }

    @Override // ar.c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f9048c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f9049d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9048c.size();
    }
}
