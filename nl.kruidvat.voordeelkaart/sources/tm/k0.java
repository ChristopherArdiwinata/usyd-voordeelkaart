package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes3.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f73931a = c.a.a("nm", "ind", "ks", "hd");

    static qm.r a(um.c cVar, hm.f fVar) throws IOException {
        String strS = null;
        int iE = 0;
        boolean z11 = false;
        pm.h hVarK = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73931a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                iE = cVar.E();
            } else if (iH0 == 2) {
                hVarK = d.k(cVar, fVar);
            } else if (iH0 != 3) {
                cVar.n0();
            } else {
                z11 = cVar.z();
            }
        }
        return new qm.r(strS, iE, hVarK, z11);
    }
}
