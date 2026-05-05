package ar;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ n f9035d;

    m(n nVar) {
        this.f9035d = nVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        x0.a(i11, this.f9035d.f9047e, "index");
        int i12 = i11 + i11;
        Object obj = this.f9035d.f9046d[i12];
        Objects.requireNonNull(obj);
        Object obj2 = this.f9035d.f9046d[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9035d.f9047e;
    }
}
