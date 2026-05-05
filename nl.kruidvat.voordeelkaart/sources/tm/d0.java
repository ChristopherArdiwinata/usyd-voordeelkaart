package tm;

import android.graphics.PointF;
import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73904a = c.a.a("nm", "p", "s", "r", "hd");

    static qm.l a(um.c cVar, hm.f fVar) throws IOException {
        String strS = null;
        pm.o<PointF, PointF> oVarB = null;
        pm.f fVarI = null;
        pm.b bVarE = null;
        boolean z11 = false;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73904a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                oVarB = a.b(cVar, fVar);
            } else if (iH0 == 2) {
                fVarI = d.i(cVar, fVar);
            } else if (iH0 == 3) {
                bVarE = d.e(cVar, fVar);
            } else if (iH0 != 4) {
                cVar.n0();
            } else {
                z11 = cVar.z();
            }
        }
        return new qm.l(strS, oVarB, fVarI, bVarE, z11);
    }
}
