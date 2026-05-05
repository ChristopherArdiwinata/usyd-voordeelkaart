package tm;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import um.c;

/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: classes3.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73940a = c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73941b = c.a.a("p", "k");

    static qm.e a(um.c cVar, hm.f fVar) throws IOException {
        pm.d dVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strS = null;
        qm.g gVar = null;
        pm.c cVarG = null;
        pm.f fVarI = null;
        pm.f fVarI2 = null;
        boolean z11 = false;
        while (cVar.u()) {
            switch (cVar.h0(f73940a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    cVar.g();
                    int iE = -1;
                    while (cVar.u()) {
                        int iH0 = cVar.h0(f73941b);
                        if (iH0 == 0) {
                            iE = cVar.E();
                        } else if (iH0 != 1) {
                            cVar.i0();
                            cVar.n0();
                        } else {
                            cVarG = d.g(cVar, fVar, iE);
                        }
                    }
                    cVar.s();
                    break;
                case 2:
                    dVar = d.h(cVar, fVar);
                    break;
                case 3:
                    gVar = cVar.E() == 1 ? qm.g.LINEAR : qm.g.RADIAL;
                    break;
                case 4:
                    fVarI = d.i(cVar, fVar);
                    break;
                case 5:
                    fVarI2 = d.i(cVar, fVar);
                    break;
                case 6:
                    fillType = cVar.E() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    z11 = cVar.z();
                    break;
                default:
                    cVar.i0();
                    cVar.n0();
                    break;
            }
        }
        if (dVar == null) {
            dVar = new pm.d(Collections.singletonList(new wm.a(100)));
        }
        return new qm.e(strS, gVar, fillType, cVarG, dVar, fVarI, fVarI2, null, null, z11);
    }
}
