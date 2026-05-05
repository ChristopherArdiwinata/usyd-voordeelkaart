package br;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class s0 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y0 f11164a;

    s0(y0 y0Var) {
        this.f11164a = y0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11164a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapQ = this.f11164a.q();
        if (mapQ != null) {
            return mapQ.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iD = this.f11164a.D(entry.getKey());
            if (iD != -1 && r.a(y0.o(this.f11164a, iD), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        y0 y0Var = this.f11164a;
        Map mapQ = y0Var.q();
        return mapQ != null ? mapQ.entrySet().iterator() : new q0(y0Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapQ = this.f11164a.q();
        if (mapQ != null) {
            return mapQ.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        y0 y0Var = this.f11164a;
        if (y0Var.x()) {
            return false;
        }
        int iC = y0Var.C();
        Object key = entry.getKey();
        Object value = entry.getValue();
        y0 y0Var2 = this.f11164a;
        int iB = z0.b(key, value, iC, y0.n(y0Var2), y0Var2.b(), y0Var2.c(), y0Var2.d());
        if (iB == -1) {
            return false;
        }
        this.f11164a.v(iB, iC);
        y0 y0Var3 = this.f11164a;
        y0Var3.f11318f--;
        this.f11164a.t();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f11164a.size();
    }
}
