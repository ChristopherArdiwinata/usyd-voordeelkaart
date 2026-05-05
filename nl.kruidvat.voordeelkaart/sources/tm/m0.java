package tm;

import java.io.IOException;
import qm.t;
import um.c;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes3.dex */
class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73937a = c.a.a("s", "e", "o", "nm", "m", "hd");

    static qm.t a(um.c cVar, hm.f fVar) throws IOException {
        String strS = null;
        t.a aVarB = null;
        pm.b bVarF = null;
        pm.b bVarF2 = null;
        pm.b bVarF3 = null;
        boolean z11 = false;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73937a);
            if (iH0 == 0) {
                bVarF = d.f(cVar, fVar, false);
            } else if (iH0 == 1) {
                bVarF2 = d.f(cVar, fVar, false);
            } else if (iH0 == 2) {
                bVarF3 = d.f(cVar, fVar, false);
            } else if (iH0 == 3) {
                strS = cVar.S();
            } else if (iH0 == 4) {
                aVarB = t.a.b(cVar.E());
            } else if (iH0 != 5) {
                cVar.n0();
            } else {
                z11 = cVar.z();
            }
        }
        return new qm.t(strS, aVarB, bVarF, bVarF2, bVarF3, z11);
    }
}
