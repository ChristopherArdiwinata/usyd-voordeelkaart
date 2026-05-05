package br;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l1 extends d1 implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient i1 f10968b;

    l1() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return e2.b(this, obj);
    }

    public final i1 g() {
        i1 i1Var = this.f10968b;
        if (i1Var != null) {
            return i1Var;
        }
        i1 i1VarH = h();
        this.f10968b = i1VarH;
        return i1VarH;
    }

    i1 h() {
        Object[] array = toArray();
        int i11 = i1.f10824c;
        return i1.h(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return e2.a(this);
    }
}
