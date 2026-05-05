package d60;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public static final Set<t50.f> a(Iterable<? extends k> iterable) {
        kotlin.jvm.internal.s.i(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator<? extends k> it = iterable.iterator();
        while (it.hasNext()) {
            Set<t50.f> setF = it.next().f();
            if (setF == null) {
                return null;
            }
            kotlin.collections.u.D(hashSet, setF);
        }
        return hashSet;
    }
}
