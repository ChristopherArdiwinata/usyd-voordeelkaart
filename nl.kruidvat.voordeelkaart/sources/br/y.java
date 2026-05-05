package br;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class y extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0 f11311a;

    y(a0 a0Var) {
        this.f11311a = a0Var;
    }

    @Override // br.p1
    final Map a() {
        return this.f11311a;
    }

    @Override // br.p1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.f11311a.f10636c.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new z(this.f11311a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        a0 a0Var = this.f11311a;
        i0.n(a0Var.f10637d, entry.getKey());
        return true;
    }
}
