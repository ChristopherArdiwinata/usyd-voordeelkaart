package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes3.dex */
class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73907a = c.a.a("nm", "c", "o", "tr", "hd");

    static qm.m a(um.c cVar, hm.f fVar) throws IOException {
        String strS = null;
        pm.b bVarF = null;
        pm.b bVarF2 = null;
        pm.n nVarH = null;
        boolean z11 = false;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73907a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                bVarF = d.f(cVar, fVar, false);
            } else if (iH0 == 2) {
                bVarF2 = d.f(cVar, fVar, false);
            } else if (iH0 == 3) {
                nVarH = c.h(cVar, fVar);
            } else if (iH0 != 4) {
                cVar.n0();
            } else {
                z11 = cVar.z();
            }
        }
        return new qm.m(strS, bVarF, bVarF2, nVarH, z11);
    }
}
