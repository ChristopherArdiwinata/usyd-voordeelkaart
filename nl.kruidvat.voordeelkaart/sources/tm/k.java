package tm;

import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: DropShadowEffectParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c.a f73924f = c.a.a("ef");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c.a f73925g = c.a.a("nm", "v");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private pm.a f73926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private pm.b f73927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private pm.b f73928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pm.b f73929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private pm.b f73930e;

    private void a(um.c cVar, hm.f fVar) throws IOException {
        cVar.g();
        String strS = "";
        while (cVar.u()) {
            int iH0 = cVar.h0(f73925g);
            if (iH0 != 0) {
                if (iH0 == 1) {
                    strS.getClass();
                    switch (strS) {
                        case "Distance":
                            this.f73929d = d.e(cVar, fVar);
                            break;
                        case "Opacity":
                            this.f73927b = d.f(cVar, fVar, false);
                            break;
                        case "Direction":
                            this.f73928c = d.f(cVar, fVar, false);
                            break;
                        case "Shadow Color":
                            this.f73926a = d.c(cVar, fVar);
                            break;
                        case "Softness":
                            this.f73930e = d.e(cVar, fVar);
                            break;
                        default:
                            cVar.n0();
                            break;
                    }
                } else {
                    cVar.i0();
                    cVar.n0();
                }
            } else {
                strS = cVar.S();
            }
        }
        cVar.s();
    }

    j b(um.c cVar, hm.f fVar) throws IOException {
        pm.b bVar;
        pm.b bVar2;
        pm.b bVar3;
        pm.b bVar4;
        while (cVar.u()) {
            if (cVar.h0(f73924f) != 0) {
                cVar.i0();
                cVar.n0();
            } else {
                cVar.f();
                while (cVar.u()) {
                    a(cVar, fVar);
                }
                cVar.k();
            }
        }
        pm.a aVar = this.f73926a;
        if (aVar == null || (bVar = this.f73927b) == null || (bVar2 = this.f73928c) == null || (bVar3 = this.f73929d) == null || (bVar4 = this.f73930e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
