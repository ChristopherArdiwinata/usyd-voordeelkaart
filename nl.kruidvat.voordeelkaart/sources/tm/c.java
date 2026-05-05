package tm;

import android.graphics.PointF;
import java.io.IOException;
import um.c;

/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73901a = c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73902b = c.a.a("k");

    private static void a(pm.b bVar, hm.f fVar) {
        Float fValueOf = Float.valueOf(0.0f);
        if (bVar.b().isEmpty()) {
            bVar.b().add(new wm.a(fVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fVar.f())));
        } else if (((wm.a) bVar.b().get(0)).f84319b == 0) {
            bVar.b().set(0, new wm.a(fVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fVar.f())));
        }
    }

    private static boolean b(pm.e eVar) {
        if (eVar != null) {
            return eVar.g() && eVar.b().get(0).f84319b.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean c(pm.o<PointF, PointF> oVar) {
        if (oVar != null) {
            return !(oVar instanceof pm.i) && oVar.g() && oVar.b().get(0).f84319b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(pm.b bVar) {
        if (bVar != null) {
            return bVar.g() && ((Float) ((wm.a) bVar.b().get(0)).f84319b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(pm.g gVar) {
        if (gVar != null) {
            return gVar.g() && ((wm.d) ((wm.a) gVar.b().get(0)).f84319b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(pm.b bVar) {
        if (bVar != null) {
            return bVar.g() && ((Float) ((wm.a) bVar.b().get(0)).f84319b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean g(pm.b bVar) {
        if (bVar != null) {
            return bVar.g() && ((Float) ((wm.a) bVar.b().get(0)).f84319b).floatValue() == 0.0f;
        }
        return true;
    }

    public static pm.n h(um.c cVar, hm.f fVar) throws IOException {
        boolean z11 = cVar.b0() == c.b.BEGIN_OBJECT;
        if (z11) {
            cVar.g();
        }
        pm.e eVarA = null;
        pm.o<PointF, PointF> oVarB = null;
        pm.b bVarF = null;
        pm.g gVarJ = null;
        pm.b bVarF2 = null;
        pm.b bVarF3 = null;
        pm.b bVarF4 = null;
        pm.b bVarF5 = null;
        pm.b bVarF6 = null;
        pm.d dVarH = null;
        pm.b bVarF7 = null;
        pm.b bVarF8 = null;
        while (cVar.u()) {
            switch (cVar.h0(f73901a)) {
                case 0:
                    cVar.g();
                    while (cVar.u()) {
                        if (cVar.h0(f73902b) != 0) {
                            cVar.i0();
                            cVar.n0();
                        } else {
                            eVarA = a.a(cVar, fVar);
                        }
                    }
                    cVar.s();
                    break;
                case 1:
                    oVarB = a.b(cVar, fVar);
                    break;
                case 2:
                    gVarJ = d.j(cVar, fVar);
                    break;
                case 3:
                    bVarF6 = d.f(cVar, fVar, false);
                    a(bVarF6, fVar);
                    break;
                case 4:
                    bVarF = d.f(cVar, fVar, false);
                    a(bVarF, fVar);
                    break;
                case 5:
                    dVarH = d.h(cVar, fVar);
                    break;
                case 6:
                    bVarF7 = d.f(cVar, fVar, false);
                    break;
                case 7:
                    bVarF8 = d.f(cVar, fVar, false);
                    break;
                case 8:
                    bVarF2 = d.f(cVar, fVar, false);
                    break;
                case 9:
                    bVarF3 = d.f(cVar, fVar, false);
                    break;
                case 10:
                    bVarF4 = d.f(cVar, fVar, false);
                    a(bVarF4, fVar);
                    break;
                case 11:
                    bVarF5 = d.f(cVar, fVar, false);
                    a(bVarF5, fVar);
                    break;
                default:
                    cVar.i0();
                    cVar.n0();
                    break;
            }
        }
        if (z11) {
            cVar.s();
        }
        return new pm.n(b(eVarA) ? null : eVarA, c(oVarB) ? null : oVarB, e(gVarJ) ? null : gVarJ, d(bVarF) ? null : bVarF, dVarH, bVarF7, bVarF8, g(bVarF2) ? null : bVarF2, f(bVarF3) ? null : bVarF3, d(bVarF4) ? null : bVarF4, d(bVarF5) ? null : bVarF5, d(bVarF6) ? null : bVarF6);
    }
}
