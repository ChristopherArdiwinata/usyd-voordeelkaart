package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes3.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73912a = c.a.a("ty", "d");

    static qm.c a(um.c cVar, hm.f fVar) throws IOException {
        qm.c cVarA;
        String strS;
        cVar.g();
        int iE = 2;
        while (true) {
            cVarA = null;
            if (!cVar.u()) {
                strS = null;
                break;
            }
            int iH0 = cVar.h0(f73912a);
            if (iH0 == 0) {
                strS = cVar.S();
                break;
            }
            if (iH0 != 1) {
                cVar.i0();
                cVar.n0();
            } else {
                iE = cVar.E();
            }
        }
        if (strS == null) {
            return null;
        }
        switch (strS) {
            case "el":
                cVarA = f.a(cVar, fVar, iE);
                break;
            case "fl":
                cVarA = i0.a(cVar, fVar);
                break;
            case "gf":
                cVarA = p.a(cVar, fVar);
                break;
            case "gr":
                cVarA = j0.a(cVar, fVar);
                break;
            case "gs":
                cVarA = q.a(cVar, fVar);
                break;
            case "mm":
                cVarA = y.a(cVar);
                fVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                cVarA = d0.a(cVar, fVar);
                break;
            case "rd":
                cVarA = f0.a(cVar, fVar);
                break;
            case "rp":
                cVarA = e0.a(cVar, fVar);
                break;
            case "sh":
                cVarA = k0.a(cVar, fVar);
                break;
            case "sr":
                cVarA = c0.a(cVar, fVar, iE);
                break;
            case "st":
                cVarA = l0.a(cVar, fVar);
                break;
            case "tm":
                cVarA = m0.a(cVar, fVar);
                break;
            case "tr":
                cVarA = c.h(cVar, fVar);
                break;
            default:
                vm.e.c("Unknown shape type " + strS);
                break;
        }
        while (cVar.u()) {
            cVar.n0();
        }
        cVar.s();
        return cVarA;
    }
}
