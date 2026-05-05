package m1;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.q;
import b1.y0;
import i1.d0;
import j1.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SupportedOutputSizesSorter.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f48972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rational f48975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f48976e;

    public l(d0 d0Var, Size size) {
        this.f48972a = d0Var;
        this.f48973b = d0Var.d();
        this.f48974c = d0Var.h();
        Rational rationalH = size != null ? h(size) : i(d0Var);
        this.f48975d = rationalH;
        this.f48976e = new m(d0Var, rationalH);
    }

    private static LinkedHashMap<Rational, List<Size>> a(List<Size> list, u1.a aVar, Rational rational) {
        return b(o(list), aVar, rational);
    }

    private static LinkedHashMap<Rational, List<Size>> b(Map<Rational, List<Size>> map, u1.a aVar, Rational rational) {
        boolean z11 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z11 = false;
        }
        Rational rationalN = n(aVar.b(), z11);
        if (aVar.a() == 0) {
            Rational rationalN2 = n(aVar.b(), z11);
            for (Rational rational2 : new ArrayList(map.keySet())) {
                if (!rational2.equals(rationalN2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new a.C0574a(rationalN, rational));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, map.get(rational3));
        }
        return linkedHashMap;
    }

    private List<Size> c(List<Size> list, u1.c cVar, int i11) {
        if (cVar.a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f48972a.i(i11));
        Collections.sort(arrayList, new j1.d(true));
        return arrayList;
    }

    private static void d(LinkedHashMap<Rational, List<Size>> linkedHashMap, Size size) {
        int iB = q1.c.b(size);
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = linkedHashMap.get(it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (q1.c.b(size2) <= iB) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    private static List<Size> e(List<Size> list, u1.b bVar, int i11, int i12, int i13) {
        if (bVar == null) {
            return list;
        }
        List<Size> listA = bVar.a(new ArrayList(list), j1.c.a(j1.c.b(i11), i12, i13 == 1));
        if (list.containsAll(listA)) {
            return listA;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    private static void f(LinkedHashMap<Rational, List<Size>> linkedHashMap, u1.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            g(linkedHashMap.get(it.next()), dVar);
        }
    }

    private static void g(List<Size> list, u1.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        int iB = dVar.b();
        if (dVar.equals(u1.d.f74965c)) {
            return;
        }
        Size sizeA = dVar.a();
        if (iB == 0) {
            s(list, sizeA);
            return;
        }
        if (iB == 1) {
            q(list, sizeA, true);
            return;
        }
        if (iB == 2) {
            q(list, sizeA, false);
        } else if (iB == 3) {
            r(list, sizeA, true);
        } else {
            if (iB != 4) {
                return;
            }
            r(list, sizeA, false);
        }
    }

    private Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational i(d0 d0Var) {
        List<Size> listL = d0Var.l(256);
        if (listL.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listL, new j1.d());
        return new Rational(size.getWidth(), size.getHeight());
    }

    private List<Size> j(List<Pair<Integer, Size[]>> list, int i11) {
        List<Size> listL = l(list, i11);
        if (listL == null) {
            listL = this.f48972a.l(i11);
        }
        ArrayList arrayList = new ArrayList(listL);
        Collections.sort(arrayList, new j1.d(true));
        if (arrayList.isEmpty()) {
            y0.l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i11 + ".");
        }
        return arrayList;
    }

    static List<Rational> k(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(j1.a.f40866a);
        arrayList.add(j1.a.f40868c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                    if (j1.a.a(size, (Rational) it.next())) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Size> l(List<Pair<Integer, Size[]>> list, int i11) {
        Size[] sizeArr;
        if (list != null) {
            for (Pair<Integer, Size[]> pair : list) {
                if (((Integer) pair.first).intValue() == i11) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    static Rational n(int i11, boolean z11) {
        if (i11 == -1) {
            return null;
        }
        if (i11 == 0) {
            return z11 ? j1.a.f40866a : j1.a.f40867b;
        }
        if (i11 == 1) {
            return z11 ? j1.a.f40868c : j1.a.f40869d;
        }
        y0.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i11);
        return null;
    }

    static Map<Rational, List<Size>> o(List<Size> list) {
        HashMap map = new HashMap();
        Iterator<Rational> it = k(list).iterator();
        while (it.hasNext()) {
            map.put(it.next(), new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational : map.keySet()) {
                if (j1.a.a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static List<Size> p(u1.c cVar, List<Size> list, Size size, int i11, Rational rational, int i12, int i13) {
        LinkedHashMap<Rational, List<Size>> linkedHashMapA = a(list, cVar.b(), rational);
        if (size != null) {
            d(linkedHashMapA, size);
        }
        f(linkedHashMapA, cVar.d());
        ArrayList arrayList = new ArrayList();
        Iterator<List<Size>> it = linkedHashMapA.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return e(arrayList, cVar.c(), i11, i12, i13);
    }

    static void q(List<Size> list, Size size, boolean z11) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z11) {
            list.addAll(arrayList);
        }
    }

    private static void r(List<Size> list, Size size, boolean z11) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            Size size2 = list.get(i11);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z11) {
            list.addAll(arrayList);
        }
    }

    private static void s(List<Size> list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    public List<Size> m(androidx.camera.core.impl.d0<?> d0Var) {
        q qVar = (q) d0Var;
        List<Size> listN = qVar.N(null);
        if (listN != null) {
            return listN;
        }
        u1.c cVarY = qVar.y(null);
        List<Size> listJ = j(qVar.k(null), d0Var.o());
        if (cVarY == null) {
            return this.f48976e.f(listJ, d0Var);
        }
        Size sizeI = ((q) d0Var).i(null);
        int iK = qVar.K(0);
        if (!d0Var.c0(false)) {
            listJ = c(listJ, cVarY, d0Var.o());
        }
        List<Size> list = listJ;
        y0.a("SupportedOutputSizesCollector", "useCaseConfig = " + d0Var + ", candidateSizes = " + list);
        return p(qVar.l(), list, sizeI, iK, this.f48975d, this.f48973b, this.f48974c);
    }
}
