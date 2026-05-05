package br;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
class f0 extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f10740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f10741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f0 f10742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Collection f10743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ i0 f10744e;

    f0(i0 i0Var, Object obj, Collection collection, f0 f0Var) {
        this.f10744e = i0Var;
        this.f10740a = obj;
        this.f10741b = collection;
        this.f10742c = f0Var;
        this.f10743d = f0Var == null ? null : f0Var.f10741b;
    }

    final void a() {
        f0 f0Var = this.f10742c;
        if (f0Var != null) {
            f0Var.a();
            return;
        }
        i0 i0Var = this.f10744e;
        i0Var.f10821c.put(this.f10740a, this.f10741b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.f10741b.isEmpty();
        boolean zAdd = this.f10741b.add(obj);
        if (zAdd) {
            this.f10744e.f10822d++;
            if (zIsEmpty) {
                a();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f10741b.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f10741b.size();
        this.f10744e.f10822d += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        a();
        return true;
    }

    final void b() {
        f0 f0Var = this.f10742c;
        if (f0Var != null) {
            f0Var.b();
        } else if (this.f10741b.isEmpty()) {
            i0 i0Var = this.f10744e;
            i0Var.f10821c.remove(this.f10740a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f10741b.clear();
        this.f10744e.f10822d -= size;
        b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.f10741b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.f10741b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.f10741b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.f10741b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new e0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zzb();
        boolean zRemove = this.f10741b.remove(obj);
        if (zRemove) {
            i0 i0Var = this.f10744e;
            i0Var.f10822d--;
            b();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f10741b.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f10741b.size();
            this.f10744e.f10822d += size2 - size;
            b();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f10741b.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f10741b.size();
            this.f10744e.f10822d += size2 - size;
            b();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.f10741b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.f10741b.toString();
    }

    final void zzb() {
        f0 f0Var = this.f10742c;
        if (f0Var != null) {
            f0Var.zzb();
            f0 f0Var2 = this.f10742c;
            if (f0Var2.f10741b != this.f10743d) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f10741b.isEmpty()) {
            i0 i0Var = this.f10744e;
            Collection collection = (Collection) i0Var.f10821c.get(this.f10740a);
            if (collection != null) {
                this.f10741b = collection;
            }
        }
    }
}
