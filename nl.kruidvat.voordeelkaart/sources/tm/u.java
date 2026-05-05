package tm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import um.c;

/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: classes3.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f73952a = c.a.a("k");

    static <T> List<wm.a<T>> a(um.c cVar, hm.f fVar, float f11, n0<T> n0Var, boolean z11) throws IOException {
        um.c cVar2;
        hm.f fVar2;
        float f12;
        n0<T> n0Var2;
        boolean z12;
        ArrayList arrayList = new ArrayList();
        if (cVar.b0() == c.b.STRING) {
            fVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.g();
        while (cVar.u()) {
            if (cVar.h0(f73952a) != 0) {
                cVar.n0();
            } else if (cVar.b0() == c.b.BEGIN_ARRAY) {
                cVar.f();
                if (cVar.b0() == c.b.NUMBER) {
                    um.c cVar3 = cVar;
                    hm.f fVar3 = fVar;
                    float f13 = f11;
                    n0<T> n0Var3 = n0Var;
                    boolean z13 = z11;
                    wm.a aVarC = t.c(cVar3, fVar3, f13, n0Var3, false, z13);
                    cVar2 = cVar3;
                    fVar2 = fVar3;
                    f12 = f13;
                    n0Var2 = n0Var3;
                    z12 = z13;
                    arrayList.add(aVarC);
                } else {
                    cVar2 = cVar;
                    fVar2 = fVar;
                    f12 = f11;
                    n0Var2 = n0Var;
                    z12 = z11;
                    while (cVar2.u()) {
                        arrayList.add(t.c(cVar2, fVar2, f12, n0Var2, true, z12));
                    }
                }
                cVar2.k();
                cVar = cVar2;
                fVar = fVar2;
                f11 = f12;
                n0Var = n0Var2;
                z11 = z12;
            } else {
                um.c cVar4 = cVar;
                arrayList.add(t.c(cVar4, fVar, f11, n0Var, false, z11));
                cVar = cVar4;
            }
        }
        cVar.s();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends wm.a<T>> list) {
        int i11;
        T t11;
        int size = list.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            wm.a<T> aVar = list.get(i12);
            i12++;
            wm.a<T> aVar2 = list.get(i12);
            aVar.f84325h = Float.valueOf(aVar2.f84324g);
            if (aVar.f84320c == null && (t11 = aVar2.f84319b) != null) {
                aVar.f84320c = t11;
                if (aVar instanceof km.i) {
                    ((km.i) aVar).j();
                }
            }
        }
        wm.a<T> aVar3 = list.get(i11);
        if ((aVar3.f84319b == null || aVar3.f84320c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
