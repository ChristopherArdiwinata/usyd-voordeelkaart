package tm;

import android.graphics.Rect;
import f2.m1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import rm.e;
import um.c;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73957a = c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static c.a f73958b = c.a.a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f73959c = c.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c.a f73960d = c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static hm.f a(um.c cVar) throws IOException {
        float f11;
        um.c cVar2 = cVar;
        float fE = vm.m.e();
        f2.a0<rm.e> a0Var = new f2.a0<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        m1<om.d> m1Var = new m1<>();
        hm.f fVar = new hm.f();
        cVar2.g();
        float fA = 0.0f;
        float fA2 = 0.0f;
        float fA3 = 0.0f;
        int iA = 0;
        int iA2 = 0;
        while (cVar2.u()) {
            switch (cVar2.h0(f73957a)) {
                case 0:
                    f11 = fE;
                    iA2 = (int) cVar.A();
                    cVar2 = cVar;
                    fE = f11;
                    break;
                case 1:
                    f11 = fE;
                    iA = (int) cVar.A();
                    cVar2 = cVar;
                    fE = f11;
                    break;
                case 2:
                    f11 = fE;
                    fA = (float) cVar.A();
                    cVar2 = cVar;
                    fE = f11;
                    break;
                case 3:
                    f11 = fE;
                    fA2 = ((float) cVar.A()) - 0.01f;
                    cVar2 = cVar;
                    fE = f11;
                    break;
                case 4:
                    f11 = fE;
                    fA3 = (float) cVar.A();
                    cVar2 = cVar;
                    fE = f11;
                    break;
                case 5:
                    String[] strArrSplit = cVar2.S().split("\\.");
                    if (!vm.m.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        fVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    cVar2 = cVar;
                    break;
                case 6:
                    e(cVar2, fVar, arrayList, a0Var);
                    cVar2 = cVar;
                    break;
                case 7:
                    b(cVar2, fVar, map, map2);
                    cVar2 = cVar;
                    break;
                case 8:
                    d(cVar2, map3);
                    cVar2 = cVar;
                    break;
                case 9:
                    c(cVar2, fVar, m1Var);
                    cVar2 = cVar;
                    break;
                case 10:
                    f(cVar2, arrayList2);
                    cVar2 = cVar;
                    break;
                default:
                    cVar2.i0();
                    cVar2.n0();
                    cVar2 = cVar;
                    break;
            }
        }
        float f12 = fE;
        fVar.t(new Rect(0, 0, (int) (iA2 * f12), (int) (iA * f12)), fA, fA2, fA3, arrayList, a0Var, map, map2, vm.m.e(), m1Var, map3, arrayList2, iA2, iA);
        return fVar;
    }

    private static void b(um.c cVar, hm.f fVar, Map<String, List<rm.e>> map, Map<String, hm.d0> map2) throws IOException {
        cVar.f();
        while (cVar.u()) {
            ArrayList arrayList = new ArrayList();
            f2.a0 a0Var = new f2.a0();
            cVar.g();
            int iE = 0;
            int iE2 = 0;
            String strS = null;
            String strS2 = null;
            String strS3 = null;
            while (cVar.u()) {
                int iH0 = cVar.h0(f73958b);
                if (iH0 == 0) {
                    strS = cVar.S();
                } else if (iH0 == 1) {
                    cVar.f();
                    while (cVar.u()) {
                        rm.e eVarB = v.b(cVar, fVar);
                        a0Var.k(eVarB.e(), eVarB);
                        arrayList.add(eVarB);
                    }
                    cVar.k();
                } else if (iH0 == 2) {
                    iE = cVar.E();
                } else if (iH0 == 3) {
                    iE2 = cVar.E();
                } else if (iH0 == 4) {
                    strS2 = cVar.S();
                } else if (iH0 != 5) {
                    cVar.i0();
                    cVar.n0();
                } else {
                    strS3 = cVar.S();
                }
            }
            cVar.s();
            if (strS2 != null) {
                hm.d0 d0Var = new hm.d0(iE, iE2, strS, strS2, strS3);
                map2.put(d0Var.e(), d0Var);
            } else {
                map.put(strS, arrayList);
            }
        }
        cVar.k();
    }

    private static void c(um.c cVar, hm.f fVar, m1<om.d> m1Var) throws IOException {
        cVar.f();
        while (cVar.u()) {
            om.d dVarA = m.a(cVar, fVar);
            m1Var.n(dVarA.hashCode(), dVarA);
        }
        cVar.k();
    }

    private static void d(um.c cVar, Map<String, om.c> map) throws IOException {
        cVar.g();
        while (cVar.u()) {
            if (cVar.h0(f73959c) != 0) {
                cVar.i0();
                cVar.n0();
            } else {
                cVar.f();
                while (cVar.u()) {
                    om.c cVarA = n.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.k();
            }
        }
        cVar.s();
    }

    private static void e(um.c cVar, hm.f fVar, List<rm.e> list, f2.a0<rm.e> a0Var) throws IOException {
        cVar.f();
        int i11 = 0;
        while (cVar.u()) {
            rm.e eVarB = v.b(cVar, fVar);
            if (eVarB.g() == e.a.IMAGE) {
                i11++;
            }
            list.add(eVarB);
            a0Var.k(eVarB.e(), eVarB);
            if (i11 > 4) {
                vm.e.c("You have " + i11 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.k();
    }

    private static void f(um.c cVar, List<om.h> list) throws IOException {
        cVar.f();
        while (cVar.u()) {
            cVar.g();
            float fA = 0.0f;
            String strS = null;
            float fA2 = 0.0f;
            while (cVar.u()) {
                int iH0 = cVar.h0(f73960d);
                if (iH0 == 0) {
                    strS = cVar.S();
                } else if (iH0 == 1) {
                    fA = (float) cVar.A();
                } else if (iH0 != 2) {
                    cVar.i0();
                    cVar.n0();
                } else {
                    fA2 = (float) cVar.A();
                }
            }
            cVar.s();
            list.add(new om.h(strS, fA, fA2));
        }
        cVar.k();
    }
}
