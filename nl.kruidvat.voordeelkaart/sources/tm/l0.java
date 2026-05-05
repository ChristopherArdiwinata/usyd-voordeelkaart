package tm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import qm.s;
import um.c;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73933a = c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73934b = c.a.a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    static qm.s a(um.c cVar, hm.f fVar) throws IOException {
        Object objE;
        ArrayList arrayList = new ArrayList();
        String strS = null;
        s.b bVar = null;
        s.c cVar2 = null;
        Object obj = null;
        pm.a aVarC = null;
        pm.b bVarE = null;
        String str = null;
        float fA = 0.0f;
        boolean z11 = false;
        pm.d dVar = null;
        while (cVar.u()) {
            switch (cVar.h0(f73933a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    aVarC = d.c(cVar, fVar);
                    break;
                case 2:
                    bVarE = d.e(cVar, fVar);
                    break;
                case 3:
                    dVar = d.h(cVar, fVar);
                    break;
                case 4:
                    bVar = s.b.values()[cVar.E() - 1];
                    break;
                case 5:
                    cVar2 = s.c.values()[cVar.E() - 1];
                    break;
                case 6:
                    fA = (float) cVar.A();
                    break;
                case 7:
                    z11 = cVar.z();
                    break;
                case 8:
                    cVar.f();
                    while (cVar.u()) {
                        cVar.g();
                        String strS2 = str;
                        objE = strS2;
                        while (cVar.u()) {
                            int iH0 = cVar.h0(f73934b);
                            if (iH0 == 0) {
                                strS2 = cVar.S();
                            } else if (iH0 != 1) {
                                cVar.i0();
                                cVar.n0();
                            } else {
                                objE = d.e(cVar, fVar);
                            }
                        }
                        cVar.s();
                        strS2.getClass();
                        switch (strS2) {
                            case "d":
                            case "g":
                                fVar.v(true);
                                arrayList.add(objE);
                                break;
                            case "o":
                                obj = objE;
                                break;
                        }
                        str = null;
                    }
                    cVar.k();
                    if (arrayList.size() == 1) {
                        arrayList.add((pm.b) arrayList.get(0));
                    }
                    break;
                default:
                    cVar.n0();
                    continue;
            }
            str = null;
        }
        if (dVar == null) {
            dVar = new pm.d(Collections.singletonList(new wm.a(100)));
        }
        if (bVar == null) {
            bVar = s.b.BUTT;
        }
        if (cVar2 == null) {
            cVar2 = s.c.MITER;
        }
        return new qm.s(strS, obj, arrayList, aVarC, dVar, bVarE, bVar, cVar2, fA, z11);
    }
}
