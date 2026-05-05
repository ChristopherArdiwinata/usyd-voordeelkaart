package tm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import qm.s;
import um.c;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73942a = c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73943b = c.a.a("p", "k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f73944c = c.a.a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    static qm.f a(um.c cVar, hm.f fVar) throws IOException {
        pm.d dVar;
        ArrayList arrayList = new ArrayList();
        qm.g gVar = null;
        String strS = null;
        pm.c cVarG = null;
        pm.f fVarI = null;
        pm.f fVarI2 = null;
        pm.b bVarE = null;
        s.b bVar = null;
        s.c cVar2 = null;
        pm.b bVar2 = null;
        float fA = 0.0f;
        boolean z11 = false;
        pm.d dVarH = null;
        while (cVar.u()) {
            qm.g gVar2 = gVar;
            switch (cVar.h0(f73942a)) {
                case 0:
                    strS = cVar.S();
                    gVar = gVar2;
                    break;
                case 1:
                    dVar = dVarH;
                    cVar.g();
                    int iE = -1;
                    while (cVar.u()) {
                        int iH0 = cVar.h0(f73943b);
                        if (iH0 == 0) {
                            iE = cVar.E();
                        } else if (iH0 != 1) {
                            cVar.i0();
                            cVar.n0();
                        } else {
                            cVarG = d.g(cVar, fVar, iE);
                        }
                    }
                    cVar.s();
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 2:
                    dVarH = d.h(cVar, fVar);
                    gVar = gVar2;
                    break;
                case 3:
                    dVar = dVarH;
                    gVar = cVar.E() == 1 ? qm.g.LINEAR : qm.g.RADIAL;
                    dVarH = dVar;
                    break;
                case 4:
                    fVarI = d.i(cVar, fVar);
                    gVar = gVar2;
                    break;
                case 5:
                    fVarI2 = d.i(cVar, fVar);
                    gVar = gVar2;
                    break;
                case 6:
                    bVarE = d.e(cVar, fVar);
                    gVar = gVar2;
                    break;
                case 7:
                    dVar = dVarH;
                    bVar = s.b.values()[cVar.E() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 8:
                    dVar = dVarH;
                    cVar2 = s.c.values()[cVar.E() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 9:
                    dVar = dVarH;
                    fA = (float) cVar.A();
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 10:
                    z11 = cVar.z();
                    gVar = gVar2;
                    break;
                case 11:
                    cVar.f();
                    while (cVar.u()) {
                        cVar.g();
                        String strS2 = null;
                        pm.b bVarE2 = null;
                        while (cVar.u()) {
                            int iH02 = cVar.h0(f73944c);
                            if (iH02 != 0) {
                                pm.d dVar2 = dVarH;
                                if (iH02 != 1) {
                                    cVar.i0();
                                    cVar.n0();
                                } else {
                                    bVarE2 = d.e(cVar, fVar);
                                }
                                dVarH = dVar2;
                            } else {
                                strS2 = cVar.S();
                            }
                        }
                        pm.d dVar3 = dVarH;
                        cVar.s();
                        if (strS2.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strS2.equals("d") || strS2.equals("g")) {
                                fVar.v(true);
                                arrayList.add(bVarE2);
                            }
                            dVarH = dVar3;
                        }
                        dVarH = dVar3;
                    }
                    dVar = dVarH;
                    cVar.k();
                    if (arrayList.size() == 1) {
                        arrayList.add((pm.b) arrayList.get(0));
                    }
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                default:
                    cVar.i0();
                    cVar.n0();
                    gVar = gVar2;
                    break;
            }
        }
        pm.d dVar4 = dVarH;
        return new qm.f(strS, gVar, cVarG, dVar4 == null ? new pm.d(Collections.singletonList(new wm.a(100))) : dVar4, fVarI, fVarI2, bVarE, bVar, cVar2, fA, arrayList, bVar2, z11);
    }
}
