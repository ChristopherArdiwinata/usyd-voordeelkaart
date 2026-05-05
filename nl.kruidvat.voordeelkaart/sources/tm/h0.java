package tm;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import um.c;

/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class h0 implements n0<qm.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f73913a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f73914b = c.a.a("c", "v", "i", "o");

    private h0() {
    }

    @Override // tm.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.o a(um.c cVar, float f11) throws IOException {
        if (cVar.b0() == c.b.BEGIN_ARRAY) {
            cVar.f();
        }
        cVar.g();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean z11 = false;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73914b);
            if (iH0 == 0) {
                z11 = cVar.z();
            } else if (iH0 == 1) {
                listF = s.f(cVar, f11);
            } else if (iH0 == 2) {
                listF2 = s.f(cVar, f11);
            } else if (iH0 != 3) {
                cVar.i0();
                cVar.n0();
            } else {
                listF3 = s.f(cVar, f11);
            }
        }
        cVar.s();
        if (cVar.b0() == c.b.END_ARRAY) {
            cVar.k();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new qm.o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 1; i11 < size; i11++) {
            PointF pointF2 = listF.get(i11);
            int i12 = i11 - 1;
            arrayList.add(new om.a(vm.j.a(listF.get(i12), listF3.get(i12)), vm.j.a(pointF2, listF2.get(i11)), pointF2));
        }
        if (z11) {
            PointF pointF3 = listF.get(0);
            int i13 = size - 1;
            arrayList.add(new om.a(vm.j.a(listF.get(i13), listF3.get(i13)), vm.j.a(pointF3, listF2.get(0)), pointF3));
        }
        return new qm.o(pointF, z11, arrayList);
    }
}
