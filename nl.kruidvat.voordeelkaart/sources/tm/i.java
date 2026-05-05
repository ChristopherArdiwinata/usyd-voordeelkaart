package tm;

import android.graphics.PointF;
import java.io.IOException;
import om.b;
import um.c;

/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements n0<om.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f73915a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73916b = c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private i() {
    }

    @Override // tm.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public om.b a(um.c cVar, float f11) throws IOException {
        b.a aVar = b.a.CENTER;
        cVar.g();
        b.a aVar2 = aVar;
        String strS = null;
        String strS2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fA = 0.0f;
        float fA2 = 0.0f;
        float fA3 = 0.0f;
        float fA4 = 0.0f;
        int iE = 0;
        int iD = 0;
        int iD2 = 0;
        boolean z11 = true;
        while (cVar.u()) {
            switch (cVar.h0(f73916b)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    strS2 = cVar.S();
                    break;
                case 2:
                    fA = (float) cVar.A();
                    break;
                case 3:
                    int iE2 = cVar.E();
                    aVar2 = b.a.CENTER;
                    if (iE2 <= aVar2.ordinal() && iE2 >= 0) {
                        aVar2 = b.a.values()[iE2];
                    }
                    break;
                case 4:
                    iE = cVar.E();
                    break;
                case 5:
                    fA2 = (float) cVar.A();
                    break;
                case 6:
                    fA3 = (float) cVar.A();
                    break;
                case 7:
                    iD = s.d(cVar);
                    break;
                case 8:
                    iD2 = s.d(cVar);
                    break;
                case 9:
                    fA4 = (float) cVar.A();
                    break;
                case 10:
                    z11 = cVar.z();
                    break;
                case 11:
                    cVar.f();
                    PointF pointF3 = new PointF(((float) cVar.A()) * f11, ((float) cVar.A()) * f11);
                    cVar.k();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.f();
                    PointF pointF4 = new PointF(((float) cVar.A()) * f11, ((float) cVar.A()) * f11);
                    cVar.k();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.i0();
                    cVar.n0();
                    break;
            }
        }
        cVar.s();
        return new om.b(strS, strS2, fA, aVar2, iE, fA2, fA3, iD, iD2, fA4, z11, pointF, pointF2);
    }
}
