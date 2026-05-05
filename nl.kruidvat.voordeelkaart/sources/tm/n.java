package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes3.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73938a = c.a.a("fFamily", "fName", "fStyle", "ascent");

    static om.c a(um.c cVar) throws IOException {
        cVar.g();
        String strS = null;
        String strS2 = null;
        float fA = 0.0f;
        String strS3 = null;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73938a);
            if (iH0 == 0) {
                strS = cVar.S();
            } else if (iH0 == 1) {
                strS3 = cVar.S();
            } else if (iH0 == 2) {
                strS2 = cVar.S();
            } else if (iH0 != 3) {
                cVar.i0();
                cVar.n0();
            } else {
                fA = (float) cVar.A();
            }
        }
        cVar.s();
        return new om.c(strS, strS3, strS2, fA);
    }
}
