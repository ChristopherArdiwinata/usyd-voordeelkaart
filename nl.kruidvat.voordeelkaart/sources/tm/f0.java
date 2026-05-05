package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: RoundedCornersParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73909a = c.a.a("nm", "r", "hd");

    static qm.n a(um.c cVar, hm.f fVar) throws IOException {
        boolean z11 = false;
        String strS = null;
        pm.b bVarF = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73909a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                bVarF = d.f(cVar, fVar, true);
            } else if (iH0 != 2) {
                cVar.n0();
            } else {
                z11 = cVar.z();
            }
        }
        if (z11) {
            return null;
        }
        return new qm.n(strS, bVarF);
    }
}
