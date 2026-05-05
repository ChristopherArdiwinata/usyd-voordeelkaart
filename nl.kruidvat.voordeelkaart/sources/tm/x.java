package tm;

import java.io.IOException;
import qm.i;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes3.dex */
class x {
    static qm.i a(um.c cVar, hm.f fVar) throws IOException {
        String strI;
        cVar.g();
        i.a aVar = null;
        pm.h hVarK = null;
        pm.d dVarH = null;
        boolean z11 = false;
        while (cVar.u()) {
            strI = cVar.I();
            strI.getClass();
            switch (strI) {
                case "o":
                    dVarH = d.h(cVar, fVar);
                    break;
                case "pt":
                    hVarK = d.k(cVar, fVar);
                    break;
                case "inv":
                    z11 = cVar.z();
                    break;
                case "mode":
                    String strS = cVar.S();
                    strS.getClass();
                    switch (strS) {
                        case "a":
                            aVar = i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            fVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            vm.e.c("Unknown mask mode " + strI + ". Defaulting to Add.");
                            aVar = i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.n0();
                    break;
            }
        }
        cVar.s();
        return new qm.i(aVar, hVarK, dVarH, z11);
    }
}
