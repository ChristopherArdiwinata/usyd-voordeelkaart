package tm;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import um.c;

/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73895a = c.a.a("k", "x", "y");

    public static pm.e a(um.c cVar, hm.f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.b0() == c.b.BEGIN_ARRAY) {
            cVar.f();
            while (cVar.u()) {
                arrayList.add(z.a(cVar, fVar));
            }
            cVar.k();
            u.b(arrayList);
        } else {
            arrayList.add(new wm.a(s.e(cVar, vm.m.e())));
        }
        return new pm.e(arrayList);
    }

    static pm.o<PointF, PointF> b(um.c cVar, hm.f fVar) throws IOException {
        cVar.g();
        pm.e eVarA = null;
        pm.b bVarE = null;
        boolean z11 = false;
        pm.b bVarE2 = null;
        while (cVar.b0() != c.b.END_OBJECT) {
            int iH0 = cVar.h0(f73895a);
            if (iH0 == 0) {
                eVarA = a(cVar, fVar);
            } else if (iH0 != 1) {
                if (iH0 != 2) {
                    cVar.i0();
                    cVar.n0();
                } else if (cVar.b0() == c.b.STRING) {
                    cVar.n0();
                    z11 = true;
                } else {
                    bVarE = d.e(cVar, fVar);
                }
            } else if (cVar.b0() == c.b.STRING) {
                cVar.n0();
                z11 = true;
            } else {
                bVarE2 = d.e(cVar, fVar);
            }
        }
        cVar.s();
        if (z11) {
            fVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new pm.i(bVarE2, bVarE);
    }
}
