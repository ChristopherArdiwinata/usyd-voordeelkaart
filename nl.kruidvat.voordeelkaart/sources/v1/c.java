package v1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.r;
import b1.y0;
import i1.e0;
import j1.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ResolutionsMerger.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final double f77088h = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f77089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rational f77090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rational f77091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<d0<?>> f77092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m1.l f77093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i1.d0 f77094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<d0<?>, List<Size>> f77095g;

    /* JADX INFO: compiled from: ResolutionsMerger.java */
    private static class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rational f77096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f77097b;

        a(Rational rational, boolean z11) {
            this.f77096a = rational;
            this.f77097b = z11;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            float fC = c.c(rational, this.f77096a);
            float fC2 = c.c(rational2, this.f77096a);
            return this.f77097b ? Float.compare(fC2, fC) : Float.compare(fC, fC2);
        }
    }

    c(e0 e0Var, Set<d0<?>> set) {
        this(w.m(e0Var.m().g()), e0Var.m(), set);
    }

    private static boolean A(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (!y(it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    private boolean B(Rational rational, Size size) {
        if (this.f77090b.equals(rational) || j1.a.a(size, rational)) {
            return false;
        }
        return b(this.f77090b.floatValue(), rational.floatValue(), O(size).floatValue());
    }

    private boolean C(Size size, Size size2) {
        return B(O(size), size2);
    }

    private boolean D() {
        Iterator<Size> it = l().iterator();
        while (it.hasNext()) {
            if (!j1.a.a(it.next(), this.f77091c)) {
                return true;
            }
        }
        return false;
    }

    private static List<Size> E(List<Size> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    static Rect F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    private List<Size> G(List<Size> list, boolean z11) {
        Map<Rational, List<Size>> mapX = x(list);
        ArrayList arrayList = new ArrayList(mapX.keySet());
        L(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Rational rational : arrayList) {
            if (!rational.equals(j1.a.f40868c) && !rational.equals(j1.a.f40866a)) {
                List<Size> list2 = mapX.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(I(rational, list2, z11));
            }
        }
        return arrayList2;
    }

    private List<Size> H(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        if (D()) {
            arrayList.addAll(I(this.f77090b, list, false));
        }
        int size = arrayList.size();
        if (K()) {
            size = 0;
        }
        arrayList.addAll(size, I(this.f77091c, list, false));
        arrayList.addAll(G(list, false));
        if (arrayList.isEmpty()) {
            y0.l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(G(list, true));
        }
        y0.a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    private List<Size> I(Rational rational, List<Size> list, boolean z11) {
        List<Size> listG = g(rational, list);
        M(listG);
        HashSet hashSet = new HashSet(listG);
        Iterator<d0<?>> it = this.f77092d.iterator();
        while (it.hasNext()) {
            List<Size> listV = v(it.next());
            if (!z11) {
                listV = d(rational, listV);
            }
            if (listV.isEmpty()) {
                return new ArrayList();
            }
            listG = f(listV, listG);
            hashSet.retainAll(p(listV, listG));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listG) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private boolean J() {
        boolean z11;
        u1.c cVarY;
        Iterator<d0<?>> it = this.f77092d.iterator();
        while (true) {
            z11 = false;
            if (!it.hasNext()) {
                break;
            }
            d0<?> next = it.next();
            if (!next.c0(false) && (next instanceof androidx.camera.core.impl.q) && (cVarY = ((androidx.camera.core.impl.q) next).y(null)) != null) {
                z11 = true;
                if (cVarY.a() == 1) {
                    break;
                }
            }
        }
        return z11;
    }

    private boolean K() {
        if (this.f77092d.isEmpty()) {
            return false;
        }
        Iterator<d0<?>> it = this.f77092d.iterator();
        while (it.hasNext()) {
            Iterator<Size> it2 = v(it.next()).iterator();
            boolean z11 = false;
            boolean z12 = false;
            while (it2.hasNext()) {
                boolean zA = j1.a.a(it2.next(), this.f77091c);
                if (zA) {
                    z11 = true;
                }
                if (z12 && zA) {
                    return false;
                }
                if (!zA) {
                    z12 = true;
                }
            }
            if (!z11) {
                return false;
            }
        }
        return true;
    }

    private void L(List<Rational> list) {
        Collections.sort(list, new a(N(this.f77089a), true));
    }

    static void M(List<Size> list) {
        Collections.sort(list, new j1.d(true));
    }

    private static Rational N(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private static Rational O(Size size) {
        Rational rational = j1.a.f40866a;
        if (j1.a.a(size, rational)) {
            return rational;
        }
        Rational rational2 = j1.a.f40868c;
        return j1.a.a(size, rational2) ? rational2 : N(size);
    }

    private boolean b(float f11, float f12, float f13) {
        if (f11 != f12 && f12 != f13) {
            if (f11 > f12) {
                return f12 < f13;
            }
            if (f12 > f13) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float c(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    private List<Size> d(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (!B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static List<Size> e(List<Size> list) {
        Rational rationalN;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            Iterator it = map.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    rationalN = null;
                    break;
                }
                rationalN = (Rational) it.next();
                if (j1.a.a(size, rationalN)) {
                    break;
                }
            }
            if (rationalN != null) {
                Size size2 = (Size) map.get(rationalN);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalN = N(size);
            }
            arrayList.add(size);
            map.put(rationalN, size);
        }
        return arrayList;
    }

    static List<Size> f(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    static List<Size> g(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (j1.a.a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static Rational h(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > f77088h ? j1.a.f40868c : j1.a.f40866a;
    }

    private List<Size> i() {
        return this.f77094f.i(34);
    }

    private List<Size> j() {
        return this.f77094f.l(34);
    }

    private static Rect k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalN = N(size);
        if (rational.floatValue() == rationalN.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > rationalN.floatValue()) {
                float f11 = width;
                float fFloatValue = f11 / rational.floatValue();
                float f12 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f12, f11, fFloatValue + f12);
            } else {
                float f13 = height;
                float fFloatValue2 = rational.floatValue() * f13;
                float f14 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f14, 0.0f, fFloatValue2 + f14, f13);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    private Set<Size> l() {
        HashSet hashSet = new HashSet();
        Iterator<d0<?>> it = this.f77092d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(v(it.next()));
        }
        return hashSet;
    }

    static Rect m(Size size, Size size2) {
        return k(N(size2), size);
    }

    private static Rational n(Rational rational) {
        Rational rational2 = j1.a.f40866a;
        if (rational.equals(rational2)) {
            return j1.a.f40868c;
        }
        if (rational.equals(j1.a.f40868c)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    static List<Size> p(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listE = E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listE) {
            if (z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    private PreferredChildSize t(Rect rect, d0<?> d0Var, boolean z11) {
        Size sizeQ;
        Size size;
        if (z11) {
            Pair<Size, Size> pairS = s(w.m(rect), d0Var);
            sizeQ = (Size) pairS.first;
            size = (Size) pairS.second;
        } else {
            Size sizeM = w.m(rect);
            sizeQ = q(sizeM, d0Var);
            rect = m(sizeM, sizeQ);
            size = sizeQ;
        }
        return new PreferredChildSize(rect, size, sizeQ);
    }

    private static Rational u(Size size) {
        Rational rationalH = h(size);
        y0.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalH + ".");
        return rationalH;
    }

    private List<Size> v(d0<?> d0Var) {
        if (!this.f77092d.contains(d0Var)) {
            throw new IllegalArgumentException("Invalid child config: " + d0Var);
        }
        if (this.f77095g.containsKey(d0Var)) {
            List<Size> list = this.f77095g.get(d0Var);
            Objects.requireNonNull(list);
            return list;
        }
        List<Size> listE = e(this.f77093e.m(d0Var));
        this.f77095g.put(d0Var, listE);
        return listE;
    }

    private static List<Size> w(List<Pair<Integer, Size[]>> list) {
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    private Map<Rational, List<Size>> x(List<Size> list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = j1.a.f40866a;
        map.put(rational, new ArrayList());
        Rational rational2 = j1.a.f40868c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        for (Size size : list) {
            if (size.getHeight() > 0) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it.next();
                    if (j1.a.a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalN = N(size);
                    arrayList2.add(rationalN);
                    map.put(rationalN, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    static boolean y(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    private static boolean z(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (y(it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    List<Size> o(r rVar) {
        List<Size> listJ = j();
        if (J()) {
            ArrayList arrayList = new ArrayList(listJ);
            arrayList.addAll(i());
            listJ = arrayList;
        }
        List list = (List) rVar.g(androidx.camera.core.impl.q.f4000t, null);
        if (list != null) {
            listJ = w(list);
        }
        return H(listJ);
    }

    Size q(Size size, d0<?> d0Var) {
        List<Size> listV = v(d0Var);
        for (Size size2 : listV) {
            if (!C(size, size2) && !y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listV) {
            if (!y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    PreferredChildSize r(d0<?> d0Var, Rect rect, int i11, boolean z11) {
        boolean z12;
        if (w.i(i11)) {
            rect = F(rect);
            z12 = true;
        } else {
            z12 = false;
        }
        PreferredChildSize preferredChildSizeT = t(rect, d0Var, z11);
        return z12 ? new PreferredChildSize(F(preferredChildSizeT.getCropRectBeforeScaling()), w.n(preferredChildSizeT.getChildSizeToScale()), preferredChildSizeT.getOriginalSelectedChildSize()) : preferredChildSizeT;
    }

    Pair<Size, Size> s(Size size, d0<?> d0Var) {
        for (Size size2 : v(d0Var)) {
            Size sizeM = w.m(m(size2, size));
            if (!y(sizeM, size)) {
                return Pair.create(size2, sizeM);
            }
        }
        return Pair.create(size, size);
    }

    private c(Size size, i1.d0 d0Var, Set<d0<?>> set) {
        this(size, d0Var, set, new m1.l(d0Var, size));
    }

    c(Size size, i1.d0 d0Var, Set<d0<?>> set, m1.l lVar) {
        this.f77095g = new HashMap();
        this.f77089a = size;
        Rational rationalU = u(size);
        this.f77090b = rationalU;
        this.f77091c = n(rationalU);
        this.f77094f = d0Var;
        this.f77092d = set;
        this.f77093e = lVar;
    }
}
