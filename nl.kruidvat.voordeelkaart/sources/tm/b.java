package tm;

import java.io.IOException;
import java.util.Collections;
import um.c;

/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73897a = c.a.a("s", "a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73898b = c.a.a("s", "e", "o", "r");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f73899c = c.a.a("fc", "sc", "sw", "t", "o");

    public static pm.k a(um.c cVar, hm.f fVar) throws IOException {
        cVar.g();
        pm.m mVarC = null;
        pm.l lVarB = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73897a);
            if (iH0 == 0) {
                lVarB = b(cVar, fVar);
            } else if (iH0 != 1) {
                cVar.i0();
                cVar.n0();
            } else {
                mVarC = c(cVar, fVar);
            }
        }
        cVar.s();
        return new pm.k(mVarC, lVarB);
    }

    private static pm.l b(um.c cVar, hm.f fVar) throws IOException {
        cVar.g();
        pm.d dVar = null;
        pm.d dVarH = null;
        pm.d dVarH2 = null;
        qm.u uVar = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73898b);
            if (iH0 == 0) {
                dVar = d.h(cVar, fVar);
            } else if (iH0 == 1) {
                dVarH = d.h(cVar, fVar);
            } else if (iH0 == 2) {
                dVarH2 = d.h(cVar, fVar);
            } else if (iH0 != 3) {
                cVar.i0();
                cVar.n0();
            } else {
                int iE = cVar.E();
                if (iE == 1 || iE == 2) {
                    uVar = iE == 1 ? qm.u.PERCENT : qm.u.INDEX;
                } else {
                    fVar.a("Unsupported text range units: " + iE);
                    uVar = qm.u.INDEX;
                }
            }
        }
        cVar.s();
        if (dVar == null && dVarH != null) {
            dVar = new pm.d(Collections.singletonList(new wm.a(0)));
        }
        return new pm.l(dVar, dVarH, dVarH2, uVar);
    }

    private static pm.m c(um.c cVar, hm.f fVar) throws IOException {
        cVar.g();
        pm.a aVarC = null;
        pm.a aVarC2 = null;
        pm.b bVarE = null;
        pm.b bVarE2 = null;
        pm.d dVarH = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73899c);
            if (iH0 == 0) {
                aVarC = d.c(cVar, fVar);
            } else if (iH0 == 1) {
                aVarC2 = d.c(cVar, fVar);
            } else if (iH0 == 2) {
                bVarE = d.e(cVar, fVar);
            } else if (iH0 == 3) {
                bVarE2 = d.e(cVar, fVar);
            } else if (iH0 != 4) {
                cVar.i0();
                cVar.n0();
            } else {
                dVarH = d.h(cVar, fVar);
            }
        }
        cVar.s();
        return new pm.m(aVarC, aVarC2, bVarE, bVarE2, dVarH);
    }
}
