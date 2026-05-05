package x6;

import java.util.ArrayList;
import w6.e;

/* JADX INFO: compiled from: Grouping.java */
/* JADX INFO: loaded from: classes.dex */
public class i {
    public static o a(w6.e eVar, int i11, ArrayList<o> arrayList, o oVar) {
        int iZ1;
        int i12 = i11 == 0 ? eVar.S0 : eVar.T0;
        if (i12 != -1 && (oVar == null || i12 != oVar.c())) {
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i13);
                if (oVar2.c() == i12) {
                    if (oVar != null) {
                        oVar.g(i11, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i13++;
                }
            }
        } else if (i12 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof w6.j) && (iZ1 = ((w6.j) eVar).z1(i11)) != -1) {
                int i14 = 0;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        break;
                    }
                    o oVar3 = arrayList.get(i14);
                    if (oVar3.c() == iZ1) {
                        oVar = oVar3;
                        break;
                    }
                    i14++;
                }
            }
            if (oVar == null) {
                oVar = new o(i11);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof w6.h) {
                w6.h hVar = (w6.h) eVar;
                hVar.y1().c(hVar.z1() == 0 ? 1 : 0, arrayList, oVar);
            }
            if (i11 == 0) {
                eVar.S0 = oVar.c();
                eVar.Q.c(i11, arrayList, oVar);
                eVar.S.c(i11, arrayList, oVar);
            } else {
                eVar.T0 = oVar.c();
                eVar.R.c(i11, arrayList, oVar);
                eVar.U.c(i11, arrayList, oVar);
                eVar.T.c(i11, arrayList, oVar);
            }
            eVar.X.c(i11, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList<o> arrayList, int i11) {
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            o oVar = arrayList.get(i12);
            if (i11 == oVar.c()) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0349  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(w6.f r17, x6.b.InterfaceC1273b r18) {
        /*
            Method dump skipped, instruction units count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.i.c(w6.f, x6.b$b):boolean");
    }

    public static boolean d(e.b bVar, e.b bVar2, e.b bVar3, e.b bVar4) {
        e.b bVar5;
        e.b bVar6;
        e.b bVar7 = e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = e.b.WRAP_CONTENT) || (bVar3 == e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = e.b.WRAP_CONTENT) || (bVar4 == e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
