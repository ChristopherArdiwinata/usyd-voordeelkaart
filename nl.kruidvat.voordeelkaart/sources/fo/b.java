package fo;

import f2.l1;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<K, V> extends f2.a<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30539g;

    @Override // f2.l1, java.util.Map
    public void clear() {
        this.f30539g = 0;
        super.clear();
    }

    @Override // f2.l1
    public void h(l1<? extends K, ? extends V> l1Var) {
        this.f30539g = 0;
        super.h(l1Var);
    }

    @Override // f2.l1, java.util.Map
    public int hashCode() {
        if (this.f30539g == 0) {
            this.f30539g = super.hashCode();
        }
        return this.f30539g;
    }

    @Override // f2.l1
    public V j(int i11) {
        this.f30539g = 0;
        return (V) super.j(i11);
    }

    @Override // f2.l1
    public V k(int i11, V v11) {
        this.f30539g = 0;
        return (V) super.k(i11, v11);
    }

    @Override // f2.l1, java.util.Map
    public V put(K k11, V v11) {
        this.f30539g = 0;
        return (V) super.put(k11, v11);
    }
}
