package tm;

import java.io.IOException;
import java.util.ArrayList;
import um.c;

/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes3.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73935a = c.a.a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73936b = c.a.a("shapes");

    static om.d a(um.c cVar, hm.f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.g();
        double dA = 0.0d;
        String strS = null;
        String strS2 = null;
        char cCharAt = 0;
        double dA2 = 0.0d;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73935a);
            if (iH0 == 0) {
                cCharAt = cVar.S().charAt(0);
            } else if (iH0 == 1) {
                dA2 = cVar.A();
            } else if (iH0 == 2) {
                dA = cVar.A();
            } else if (iH0 == 3) {
                strS = cVar.S();
            } else if (iH0 == 4) {
                strS2 = cVar.S();
            } else if (iH0 != 5) {
                cVar.i0();
                cVar.n0();
            } else {
                cVar.g();
                while (cVar.u()) {
                    if (cVar.h0(f73936b) != 0) {
                        cVar.i0();
                        cVar.n0();
                    } else {
                        cVar.f();
                        while (cVar.u()) {
                            arrayList.add((qm.q) h.a(cVar, fVar));
                        }
                        cVar.k();
                    }
                }
                cVar.s();
            }
        }
        cVar.s();
        return new om.d(arrayList, cCharAt, dA2, dA, strS, strS2);
    }
}
