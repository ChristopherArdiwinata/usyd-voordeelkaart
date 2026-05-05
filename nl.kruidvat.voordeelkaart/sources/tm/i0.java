package tm;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import um.c;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes3.dex */
class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73917a = c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static qm.p a(um.c cVar, hm.f fVar) throws IOException {
        pm.d dVar = null;
        String strS = null;
        pm.a aVarC = null;
        boolean z11 = false;
        boolean z12 = false;
        int iE = 1;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73917a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                aVarC = d.c(cVar, fVar);
            } else if (iH0 == 2) {
                dVar = d.h(cVar, fVar);
            } else if (iH0 == 3) {
                z11 = cVar.z();
            } else if (iH0 == 4) {
                iE = cVar.E();
            } else if (iH0 != 5) {
                cVar.i0();
                cVar.n0();
            } else {
                z12 = cVar.z();
            }
        }
        if (dVar == null) {
            dVar = new pm.d(Collections.singletonList(new wm.a(100)));
        }
        return new qm.p(strS, z11, iE == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar, z12);
    }
}
