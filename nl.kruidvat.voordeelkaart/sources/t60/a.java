package t60;

import d60.k;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.s;
import u60.j;

/* JADX INFO: compiled from: scopeUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Collection<T> a(Collection<? extends T> collection, Collection<? extends T> collection2) {
        s.i(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == 0) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final j<k> b(Iterable<? extends k> scopes) {
        s.i(scopes, "scopes");
        j<k> jVar = new j<>();
        for (k kVar : scopes) {
            k kVar2 = kVar;
            if (kVar2 != null && kVar2 != k.b.f23280b) {
                jVar.add(kVar);
            }
        }
        return jVar;
    }
}
