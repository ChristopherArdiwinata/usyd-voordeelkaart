package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: BlurEffectParser.java */
/* JADX INFO: loaded from: classes3.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73905a = c.a.a("ef");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73906b = c.a.a("ty", "v");

    private static qm.a a(um.c cVar, hm.f fVar) throws IOException {
        cVar.g();
        qm.a aVar = null;
        while (true) {
            boolean z11 = false;
            while (cVar.u()) {
                int iH0 = cVar.h0(f73906b);
                if (iH0 != 0) {
                    if (iH0 != 1) {
                        cVar.i0();
                        cVar.n0();
                    } else if (z11) {
                        aVar = new qm.a(d.e(cVar, fVar));
                    } else {
                        cVar.n0();
                    }
                } else if (cVar.E() == 0) {
                    z11 = true;
                }
            }
            cVar.s();
            return aVar;
        }
    }

    static qm.a b(um.c cVar, hm.f fVar) throws IOException {
        qm.a aVar = null;
        while (cVar.u()) {
            if (cVar.h0(f73905a) != 0) {
                cVar.i0();
                cVar.n0();
            } else {
                cVar.f();
                while (cVar.u()) {
                    qm.a aVarA = a(cVar, fVar);
                    if (aVarA != null) {
                        aVar = aVarA;
                    }
                }
                cVar.k();
            }
        }
        return aVar;
    }
}
