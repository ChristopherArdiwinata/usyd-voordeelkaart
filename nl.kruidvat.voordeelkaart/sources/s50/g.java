package s50;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;
import r50.a;

/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public static final List<a.e.c> a(List<a.e.c> list) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());
        for (a.e.c cVar : list) {
            int iB = cVar.B();
            for (int i11 = 0; i11 < iB; i11++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
