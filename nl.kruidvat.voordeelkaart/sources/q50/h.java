package q50;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;
import o50.r;
import o50.u;

/* JADX INFO: compiled from: TypeTable.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<r> f62509a;

    public h(u typeTable) {
        s.i(typeTable, "typeTable");
        List<r> listU = typeTable.u();
        if (typeTable.v()) {
            int iR = typeTable.r();
            List<r> listU2 = typeTable.u();
            s.h(listU2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listU2, 10));
            int i11 = 0;
            for (Object obj : listU2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                r rVarP = (r) obj;
                if (i11 >= iR) {
                    rVarP = rVarP.toBuilder().G(true).build();
                }
                arrayList.add(rVarP);
                i11 = i12;
            }
            listU = arrayList;
        }
        s.h(listU, "run(...)");
        this.f62509a = listU;
    }

    public final r a(int i11) {
        return this.f62509a.get(i11);
    }
}
