package tm;

import android.graphics.PointF;
import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73908a = c.a.a("nm", "p", "s", "hd", "d");

    static qm.b a(um.c cVar, hm.f fVar, int i11) throws IOException {
        boolean z11 = i11 == 3;
        boolean z12 = false;
        String strS = null;
        pm.o<PointF, PointF> oVarB = null;
        pm.f fVarI = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73908a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                oVarB = a.b(cVar, fVar);
            } else if (iH0 == 2) {
                fVarI = d.i(cVar, fVar);
            } else if (iH0 == 3) {
                z12 = cVar.z();
            } else if (iH0 != 4) {
                cVar.i0();
                cVar.n0();
            } else {
                z11 = cVar.E() == 3;
            }
        }
        return new qm.b(strS, oVarB, fVarI, z11, z12);
    }
}
