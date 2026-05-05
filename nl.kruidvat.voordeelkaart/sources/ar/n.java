package ar;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient i f9045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f9046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f9047e;

    n(i iVar, Object[] objArr, int i11, int i12) {
        this.f9045c = iVar;
        this.f9046d = objArr;
        this.f9047e = i12;
    }

    @Override // ar.c
    final int a(Object[] objArr, int i11) {
        return f().a(objArr, 0);
    }

    @Override // ar.c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f9045c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // ar.j
    final f g() {
        return new m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9047e;
    }
}
