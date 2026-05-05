package l60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import k60.e1;
import k60.g0;
import k60.k0;
import k60.n0;
import k60.o2;
import k60.w0;
import k60.x0;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final o2 a(Collection<? extends o2> types) {
        e1 e1VarU0;
        kotlin.jvm.internal.s.i(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (o2) kotlin.collections.u.S0(types);
        }
        Collection<? extends o2> collection = types;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
        boolean z11 = false;
        boolean z12 = false;
        for (o2 o2Var : collection) {
            z11 = z11 || x0.a(o2Var);
            if (o2Var instanceof e1) {
                e1VarU0 = (e1) o2Var;
            } else {
                if (!(o2Var instanceof k0)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (g0.a(o2Var)) {
                    return o2Var;
                }
                e1VarU0 = ((k0) o2Var).U0();
                z12 = true;
            }
            arrayList.add(e1VarU0);
        }
        if (z11) {
            return m60.l.d(m60.k.INTERSECTION_OF_ERROR_TYPES, types.toString());
        }
        if (!z12) {
            return b0.f46342a.d(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(n0.d((o2) it.next()));
        }
        b0 b0Var = b0.f46342a;
        return w0.e(b0Var.d(arrayList), b0Var.d(arrayList2));
    }
}
