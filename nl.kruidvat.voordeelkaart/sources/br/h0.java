package br;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
class h0 extends f0 implements List {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ i0 f10796f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h0(i0 i0Var, Object obj, List list, f0 f0Var) {
        super(i0Var, obj, list, f0Var);
        this.f10796f = i0Var;
    }

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        zzb();
        boolean zIsEmpty = this.f10741b.isEmpty();
        ((List) this.f10741b).add(i11, obj);
        this.f10796f.f10822d++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f10741b).addAll(i11, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f10741b.size();
        this.f10796f.f10822d += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        a();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzb();
        return ((List) this.f10741b).get(i11);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.f10741b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.f10741b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new g0(this);
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        zzb();
        Object objRemove = ((List) this.f10741b).remove(i11);
        i0 i0Var = this.f10796f;
        i0Var.f10822d--;
        b();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        zzb();
        return ((List) this.f10741b).set(i11, obj);
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        zzb();
        List listSubList = ((List) this.f10741b).subList(i11, i12);
        f0 f0Var = this.f10742c;
        if (f0Var == null) {
            f0Var = this;
        }
        return this.f10796f.i(this.f10740a, listSubList, f0Var);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        zzb();
        return new g0(this, i11);
    }
}
