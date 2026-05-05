package br;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class z1 extends l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient k1 f11359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f11360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f11361e = 1;

    z1(k1 k1Var, Object[] objArr, int i11, int i12) {
        this.f11359c = k1Var;
        this.f11360d = objArr;
    }

    @Override // br.d1
    final int a(Object[] objArr, int i11) {
        return g().a(objArr, i11);
    }

    @Override // br.d1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f11359c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // br.d1
    /* JADX INFO: renamed from: d */
    public final g2 iterator() {
        return g().listIterator(0);
    }

    @Override // br.l1
    final i1 h() {
        return new y1(this);
    }

    @Override // br.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f11361e;
    }
}
