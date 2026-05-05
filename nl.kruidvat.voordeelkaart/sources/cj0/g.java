package cj0;

import org.jsoup.nodes.t;

/* JADX INFO: compiled from: NodeTraversor.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static void a(h hVar, t tVar) {
        zi0.b.i(hVar);
        zi0.b.i(tVar);
        t tVarM = tVar;
        int i11 = 0;
        while (tVarM != null) {
            t tVarV = tVarM.V();
            int iN = tVarV != null ? tVarV.n() : 0;
            t tVarH = tVarM.H();
            hVar.c(tVarM, i11);
            if (tVarV == null || tVarM.D()) {
                if (tVarM.n() > 0) {
                    tVarM = tVarM.m(0);
                    i11++;
                } else {
                    while (tVarM.H() == null && i11 > 0) {
                        hVar.a(tVarM, i11);
                        tVarM = tVarM.V();
                        i11--;
                    }
                    hVar.a(tVarM, i11);
                    if (tVarM == tVar) {
                        return;
                    } else {
                        tVarM = tVarM.H();
                    }
                }
            } else if (iN == tVarV.n()) {
                tVarM = tVarV.m(tVarM.l0());
            } else if (tVarH == null) {
                do {
                    i11--;
                    hVar.a(tVarV, i11);
                    if (tVarV == tVar) {
                        break;
                    }
                    if (tVarV.H() != null) {
                        tVarM = tVarV.H();
                        break;
                    }
                    tVarV = tVarV.V();
                } while (tVarV != null);
                tVarM = tVarV;
                if (tVarM == tVar || tVarM == null) {
                    return;
                }
            } else {
                tVarM = tVarH;
            }
        }
    }
}
