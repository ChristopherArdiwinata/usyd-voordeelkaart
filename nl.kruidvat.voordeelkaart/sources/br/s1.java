package br;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
abstract class s1 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f11165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Collection f11166b;

    s1() {
    }

    abstract Set b();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f11165a;
        if (set != null) {
            return set;
        }
        Set setB = b();
        this.f11165a = setB;
        return setB;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f11166b;
        if (collection != null) {
            return collection;
        }
        r1 r1Var = new r1(this);
        this.f11166b = r1Var;
        return r1Var;
    }
}
