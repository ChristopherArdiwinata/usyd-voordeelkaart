package br;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class a0 extends s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Map f10636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ i0 f10637d;

    a0(i0 i0Var, Map map) {
        this.f10637d = i0Var;
        this.f10636c = map;
    }

    @Override // br.s1
    protected final Set b() {
        return new y(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) t1.a(this.f10636c, obj);
        if (collection == null) {
            return null;
        }
        return this.f10637d.f(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        i0 i0Var = this.f10637d;
        if (this.f10636c == i0Var.f10821c) {
            i0Var.o();
        } else {
            m1.a(new z(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return t1.b(this.f10636c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f10636c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f10636c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f10637d.b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f10636c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionE = this.f10637d.e();
        collectionE.addAll(collection);
        this.f10637d.f10822d -= collection.size();
        collection.clear();
        return collectionE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f10636c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f10636c.toString();
    }
}
