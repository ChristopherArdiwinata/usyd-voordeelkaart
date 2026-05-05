package r60;

import r60.a;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n<K, V, T extends V> extends a.AbstractC1015a<K, V, T> implements c40.c<a<K, V>, V> {
    public n(int i11) {
        super(i11);
    }

    @Override // c40.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T getValue(a<K, V> thisRef, g40.l<?> property) {
        kotlin.jvm.internal.s.i(thisRef, "thisRef");
        kotlin.jvm.internal.s.i(property, "property");
        return b(thisRef);
    }
}
