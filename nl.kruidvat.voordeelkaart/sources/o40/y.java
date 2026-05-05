package o40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.y1;
import kotlin.collections.r0;
import p40.l1;

/* JADX INFO: compiled from: mappingUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y {
    public static final y1 a(p40.e from, p40.e to2) {
        kotlin.jvm.internal.s.i(from, "from");
        kotlin.jvm.internal.s.i(to2, "to");
        from.p().size();
        to2.p().size();
        y1.a aVar = y1.f43300c;
        List<l1> listP = from.p();
        kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP, 10));
        Iterator<T> it = listP.iterator();
        while (it.hasNext()) {
            arrayList.add(((l1) it.next()).j());
        }
        List<l1> listP2 = to2.p();
        kotlin.jvm.internal.s.h(listP2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(listP2, 10));
        Iterator<T> it2 = listP2.iterator();
        while (it2.hasNext()) {
            e1 e1VarO = ((l1) it2.next()).o();
            kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
            arrayList2.add(p60.d.d(e1VarO));
        }
        return y1.a.e(aVar, r0.s(kotlin.collections.u.u1(arrayList, arrayList2)), false, 2, null);
    }
}
