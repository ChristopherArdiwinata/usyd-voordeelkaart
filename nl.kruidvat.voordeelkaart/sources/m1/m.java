package m1;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.q;
import i1.d0;
import j1.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SupportedOutputSizesSorterLegacy.java */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rational f48979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f48980d;

    m(d0 d0Var, Rational rational) {
        this.f48977a = d0Var.d();
        this.f48978b = d0Var.h();
        this.f48979c = rational;
        boolean z11 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z11 = false;
        }
        this.f48980d = z11;
    }

    private static Size a(Size size, int i11, int i12, int i13) {
        return (size == null || !e(i11, i12, i13)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    private static Rational b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : l.k(list)) {
            if (j1.a.a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational c(q qVar, List<Size> list) {
        if (qVar.C()) {
            return l.n(qVar.F(), this.f48980d);
        }
        Size sizeD = d(qVar);
        if (sizeD != null) {
            return b(sizeD, list);
        }
        return null;
    }

    private Size d(q qVar) {
        return a(qVar.U(null), qVar.K(0), this.f48978b, this.f48977a);
    }

    private static boolean e(int i11, int i12, int i13) {
        int iA = j1.c.a(j1.c.b(i11), i13, 1 == i12);
        return iA == 90 || iA == 270;
    }

    List<Size> f(List<Size> list, androidx.camera.core.impl.d0<?> d0Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new j1.d(true));
        ArrayList arrayList2 = new ArrayList();
        q qVar = (q) d0Var;
        Size sizeI = qVar.i(null);
        Size size = (Size) arrayList.get(0);
        if (sizeI == null || q1.c.b(size) < q1.c.b(sizeI)) {
            sizeI = size;
        }
        Size sizeD = d(qVar);
        Size size2 = q1.c.f62309c;
        int iB = q1.c.b(size2);
        if (q1.c.b(sizeI) < iB) {
            size2 = q1.c.f62307a;
        } else if (sizeD != null && q1.c.b(sizeD) < iB) {
            size2 = sizeD;
        }
        for (Size size3 : arrayList) {
            if (q1.c.b(size3) <= q1.c.b(sizeI) && q1.c.b(size3) >= q1.c.b(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeI + "\ninitial size list: " + arrayList);
        }
        Rational rationalC = c(qVar, arrayList2);
        if (sizeD == null) {
            sizeD = qVar.Q(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalC == null) {
            arrayList3.addAll(arrayList2);
            if (sizeD != null) {
                l.q(arrayList3, sizeD, true);
                return arrayList3;
            }
        } else {
            Map<Rational, List<Size>> mapO = l.o(arrayList2);
            if (sizeD != null) {
                Iterator<Rational> it = mapO.keySet().iterator();
                while (it.hasNext()) {
                    l.q(mapO.get(it.next()), sizeD, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapO.keySet());
            Collections.sort(arrayList4, new a.C0574a(rationalC, this.f48979c));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                for (Size size4 : mapO.get((Rational) it2.next())) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }
}
