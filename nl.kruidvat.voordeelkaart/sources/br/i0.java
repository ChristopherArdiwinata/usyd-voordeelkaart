package br;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
abstract class i0 extends k0 implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Map f10821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f10822d;

    protected i0(Map map) {
        t.c(map.isEmpty());
        this.f10821c = map;
    }

    static /* bridge */ /* synthetic */ void n(i0 i0Var, Object obj) {
        Object objRemove;
        try {
            objRemove = i0Var.f10821c.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            i0Var.f10822d -= size;
        }
    }

    @Override // br.k0
    final Map c() {
        return new a0(this, this.f10821c);
    }

    @Override // br.k0
    final Set d() {
        return new c0(this, this.f10821c);
    }

    abstract Collection e();

    abstract Collection f(Object obj, Collection collection);

    public final Collection h(Object obj) {
        Collection collectionE = (Collection) this.f10821c.get(obj);
        if (collectionE == null) {
            collectionE = e();
        }
        return f(obj, collectionE);
    }

    final List i(Object obj, List list, f0 f0Var) {
        return list instanceof RandomAccess ? new d0(this, obj, list, f0Var) : new h0(this, obj, list, f0Var);
    }

    @Override // br.u1
    public final boolean l(Object obj, Object obj2) {
        Collection collection = (Collection) this.f10821c.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f10822d++;
            return true;
        }
        Collection collectionE = e();
        if (!collectionE.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f10822d++;
        this.f10821c.put(obj, collectionE);
        return true;
    }

    public final void o() {
        Iterator it = this.f10821c.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f10821c.clear();
        this.f10822d = 0;
    }
}
