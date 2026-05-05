package tm;

import java.io.IOException;
import qm.j;
import um.c;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes3.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73961a = c.a.a("nm", "mm", "hd");

    static qm.j a(um.c cVar) throws IOException {
        String strS = null;
        boolean z11 = false;
        j.a aVarB = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73961a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                aVarB = j.a.b(cVar.E());
            } else if (iH0 != 2) {
                cVar.i0();
                cVar.n0();
            } else {
                z11 = cVar.z();
            }
        }
        return new qm.j(strS, aVarB, z11);
    }
}
