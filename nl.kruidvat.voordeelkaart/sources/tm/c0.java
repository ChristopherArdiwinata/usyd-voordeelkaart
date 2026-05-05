package tm;

import android.graphics.PointF;
import java.io.IOException;
import qm.k;
import um.c;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73903a = c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    static qm.k a(um.c cVar, hm.f fVar, int i11) throws IOException {
        boolean z11 = false;
        boolean z12 = i11 == 3;
        String strS = null;
        k.a aVarB = null;
        pm.b bVarF = null;
        pm.o<PointF, PointF> oVarB = null;
        pm.b bVarF2 = null;
        pm.b bVarE = null;
        pm.b bVarE2 = null;
        pm.b bVarF3 = null;
        pm.b bVarF4 = null;
        while (cVar.u()) {
            switch (cVar.h0(f73903a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    aVarB = k.a.b(cVar.E());
                    break;
                case 2:
                    bVarF = d.f(cVar, fVar, false);
                    break;
                case 3:
                    oVarB = a.b(cVar, fVar);
                    break;
                case 4:
                    bVarF2 = d.f(cVar, fVar, false);
                    break;
                case 5:
                    bVarE2 = d.e(cVar, fVar);
                    break;
                case 6:
                    bVarF4 = d.f(cVar, fVar, false);
                    break;
                case 7:
                    bVarE = d.e(cVar, fVar);
                    break;
                case 8:
                    bVarF3 = d.f(cVar, fVar, false);
                    break;
                case 9:
                    z11 = cVar.z();
                    break;
                case 10:
                    z12 = cVar.E() == 3;
                    break;
                default:
                    cVar.i0();
                    cVar.n0();
                    break;
            }
        }
        return new qm.k(strS, aVarB, bVarF, oVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, z11, z12);
    }
}
