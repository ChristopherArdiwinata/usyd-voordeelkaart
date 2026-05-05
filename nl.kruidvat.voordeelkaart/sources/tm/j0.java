package tm;

import java.io.IOException;
import java.util.ArrayList;
import um.c;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes3.dex */
class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73923a = c.a.a("nm", "hd", "it");

    static qm.q a(um.c cVar, hm.f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strS = null;
        boolean z11 = false;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73923a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                z11 = cVar.z();
            } else if (iH0 != 2) {
                cVar.n0();
            } else {
                cVar.f();
                while (cVar.u()) {
                    qm.c cVarA = h.a(cVar, fVar);
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                cVar.k();
            }
        }
        return new qm.q(strS, arrayList, z11);
    }
}
