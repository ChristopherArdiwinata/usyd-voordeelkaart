package tm;

import android.graphics.Color;
import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rm.e;
import um.c;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73953a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73954b = c.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f73955c = c.a.a("ty", "nm");

    /* JADX INFO: compiled from: LayerParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f73956a;

        static {
            int[] iArr = new int[e.b.values().length];
            f73956a = iArr;
            try {
                iArr[e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73956a[e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static rm.e a(hm.f fVar) {
        Rect rectB = fVar.b();
        List list = Collections.EMPTY_LIST;
        return new rm.e(list, fVar, "__container", -1L, e.a.PRE_COMP, -1L, null, list, new pm.n(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, e.b.NONE, null, false, null, null, qm.h.NORMAL);
    }

    public static rm.e b(um.c cVar, hm.f fVar) throws IOException {
        Float f11;
        boolean z11;
        float f12;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        e.b bVar = e.b.NONE;
        qm.h hVar = qm.h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.g();
        boolean z12 = false;
        e.b bVar2 = bVar;
        qm.h hVar2 = hVar;
        float fA = 0.0f;
        float f13 = 0.0f;
        float fA2 = 0.0f;
        float fA3 = 0.0f;
        float fA4 = 0.0f;
        String strS = null;
        pm.j jVarD = null;
        pm.k kVarA = null;
        pm.b bVarF = null;
        qm.a aVarB = null;
        j jVarB = null;
        long jE = 0;
        int iE = 0;
        int iE2 = 0;
        int color = 0;
        boolean z13 = false;
        long jE2 = -1;
        float fA5 = 1.0f;
        String strS2 = "UNSET";
        String strS3 = null;
        pm.n nVar = null;
        e.a aVar = null;
        boolean z14 = false;
        while (cVar.u()) {
            switch (cVar.h0(f73953a)) {
                case 0:
                    strS2 = cVar.S();
                    z12 = false;
                    break;
                case 1:
                    jE = cVar.E();
                    z12 = false;
                    break;
                case 2:
                    strS = cVar.S();
                    z12 = false;
                    break;
                case 3:
                    f12 = fA5;
                    int iE3 = cVar.E();
                    aVar = e.a.UNKNOWN;
                    if (iE3 < aVar.ordinal()) {
                        aVar = e.a.values()[iE3];
                    }
                    fA5 = f12;
                    z12 = false;
                    break;
                case 4:
                    jE2 = cVar.E();
                    z12 = false;
                    break;
                case 5:
                    iE = (int) (cVar.E() * vm.m.e());
                    z12 = false;
                    break;
                case 6:
                    iE2 = (int) (cVar.E() * vm.m.e());
                    z12 = false;
                    break;
                case 7:
                    color = Color.parseColor(cVar.S());
                    z12 = false;
                    break;
                case 8:
                    nVar = c.h(cVar, fVar);
                    z12 = false;
                    break;
                case 9:
                    f12 = fA5;
                    int iE4 = cVar.E();
                    if (iE4 >= e.b.values().length) {
                        fVar.a("Unsupported matte type: " + iE4);
                    } else {
                        bVar2 = e.b.values()[iE4];
                        int i11 = a.f73956a[bVar2.ordinal()];
                        if (i11 == 1) {
                            fVar.a("Unsupported matte type: Luma");
                        } else if (i11 == 2) {
                            fVar.a("Unsupported matte type: Luma Inverted");
                        }
                        fVar.s(1);
                    }
                    fA5 = f12;
                    z12 = false;
                    break;
                case 10:
                    f12 = fA5;
                    cVar.f();
                    while (cVar.u()) {
                        arrayList.add(x.a(cVar, fVar));
                    }
                    fVar.s(arrayList.size());
                    cVar.k();
                    fA5 = f12;
                    z12 = false;
                    break;
                case 11:
                    f12 = fA5;
                    cVar.f();
                    while (cVar.u()) {
                        qm.c cVarA = h.a(cVar, fVar);
                        if (cVarA != null) {
                            arrayList2.add(cVarA);
                        }
                    }
                    cVar.k();
                    fA5 = f12;
                    z12 = false;
                    break;
                case 12:
                    f12 = fA5;
                    cVar.g();
                    while (cVar.u()) {
                        int iH0 = cVar.h0(f73954b);
                        if (iH0 == 0) {
                            jVarD = d.d(cVar, fVar);
                        } else if (iH0 != 1) {
                            cVar.i0();
                            cVar.n0();
                        } else {
                            cVar.f();
                            if (cVar.u()) {
                                kVarA = b.a(cVar, fVar);
                            }
                            while (cVar.u()) {
                                cVar.n0();
                            }
                            cVar.k();
                        }
                    }
                    cVar.s();
                    fA5 = f12;
                    z12 = false;
                    break;
                case 13:
                    f12 = fA5;
                    cVar.f();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.u()) {
                        cVar.g();
                        while (cVar.u()) {
                            int iH02 = cVar.h0(f73955c);
                            if (iH02 == 0) {
                                int iE5 = cVar.E();
                                if (iE5 == 29) {
                                    aVarB = e.b(cVar, fVar);
                                } else if (iE5 == 25) {
                                    jVarB = new k().b(cVar, fVar);
                                }
                            } else if (iH02 != 1) {
                                cVar.i0();
                                cVar.n0();
                            } else {
                                arrayList3.add(cVar.S());
                            }
                        }
                        cVar.s();
                    }
                    cVar.k();
                    fVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fA5 = f12;
                    z12 = false;
                    break;
                case 14:
                    fA5 = (float) cVar.A();
                    z12 = false;
                    break;
                case 15:
                    fA4 = (float) cVar.A();
                    z12 = false;
                    break;
                case 16:
                    f12 = fA5;
                    fA2 = (float) (cVar.A() * ((double) vm.m.e()));
                    fA5 = f12;
                    z12 = false;
                    break;
                case 17:
                    f12 = fA5;
                    fA3 = (float) (cVar.A() * ((double) vm.m.e()));
                    fA5 = f12;
                    z12 = false;
                    break;
                case 18:
                    fA = (float) cVar.A();
                    break;
                case 19:
                    f13 = (float) cVar.A();
                    break;
                case 20:
                    bVarF = d.f(cVar, fVar, z12);
                    break;
                case 21:
                    strS3 = cVar.S();
                    break;
                case 22:
                    z13 = cVar.z();
                    break;
                case 23:
                    z14 = cVar.E() != 1 ? z12 : true;
                    break;
                case 24:
                    int iE6 = cVar.E();
                    if (iE6 < qm.h.values().length) {
                        hVar2 = qm.h.values()[iE6];
                    } else {
                        fVar.a("Unsupported Blend Mode: " + iE6);
                        hVar2 = qm.h.NORMAL;
                    }
                    break;
                default:
                    cVar.i0();
                    cVar.n0();
                    f12 = fA5;
                    fA5 = f12;
                    z12 = false;
                    break;
            }
        }
        float f14 = fA5;
        cVar.s();
        ArrayList arrayList4 = new ArrayList();
        if (fA > 0.0f) {
            z11 = z14;
            f11 = fValueOf;
            arrayList4.add(new wm.a(fVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fA)));
        } else {
            f11 = fValueOf;
            z11 = z14;
        }
        if (f13 <= 0.0f) {
            f13 = fVar.f();
        }
        arrayList4.add(new wm.a(fVar, fValueOf2, fValueOf2, null, fA, Float.valueOf(f13)));
        arrayList4.add(new wm.a(fVar, f11, f11, null, f13, Float.valueOf(Float.MAX_VALUE)));
        if (strS2.endsWith(".ai") || "ai".equals(strS3)) {
            fVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z11) {
            if (nVar == null) {
                nVar = new pm.n();
            }
            nVar.p(z11);
        }
        return new rm.e(arrayList2, fVar, strS2, jE, aVar, jE2, strS, arrayList, nVar, iE, iE2, color, f14, fA4, fA2, fA3, jVarD, kVarA, arrayList4, bVar2, bVarF, z13, aVarB, jVarB, hVar2);
    }
}
