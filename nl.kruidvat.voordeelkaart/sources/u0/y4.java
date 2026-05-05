package u0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import f1.FpsRangeFeature;
import i1.SurfaceConfig;
import i1.SurfaceStreamSpecQueryResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: SupportedSurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
public final class y4 {
    private final q3 B;
    private final e4 C;
    private final e1.a D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f74875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f74876l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v0.b0 f74877m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y0.f f74878n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f74879o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f74880p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f74881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f74882r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f74883s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f74884t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f74885u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f74886v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    i1.n2 f74887w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p3 f74889y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i1.l2> f74865a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<i1.l2> f74866b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<i1.l2> f74867c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<i1.l2> f74868d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<i1.l2> f74869e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<i1.l2> f74870f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<d, List<i1.l2>> f74871g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<i1.l2> f74872h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<i1.l2> f74873i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<i1.l2> f74874j = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    List<Integer> f74888x = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final y0.y f74890z = new y0.y();
    private final y0.u A = new y0.u();

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i11) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i11);
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    static abstract class b {
        b() {
        }

        static b f(List<Size> list, List<Size> list2, int i11, int i12, int i13) {
            return new e(list, list2, i11, i12, i13);
        }

        abstract List<Size> a();

        abstract List<Size> b();

        abstract int c();

        abstract int d();

        abstract int e();
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    enum c {
        WITHOUT_FEATURE_COMBO,
        WITH_FEATURE_COMBO,
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    public static abstract class d {
        static d j(int i11, boolean z11, int i12, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, Range<Integer> range, boolean z17) {
            return new f(i11, z11, i12, z12, z13, z14, z15, z16, range, z17);
        }

        abstract int a();

        abstract int b();

        abstract Range<Integer> c();

        abstract boolean d();

        abstract boolean e();

        abstract boolean f();

        abstract boolean g();

        abstract boolean h();

        abstract boolean i();

        abstract boolean k();
    }

    y4(Context context, String str, v0.o0 o0Var, g gVar, e1.a aVar) throws CameraUnavailableException {
        this.f74880p = false;
        this.f74881q = false;
        this.f74884t = false;
        this.f74885u = false;
        String str2 = (String) n7.g.g(str);
        this.f74875k = str2;
        this.f74876l = (g) n7.g.g(gVar);
        this.f74878n = new y0.f();
        this.f74889y = p3.c(context);
        try {
            v0.b0 b0VarC = o0Var.c(str2);
            this.f74877m = b0VarC;
            Integer num = (Integer) b0VarC.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f74879o = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) b0VarC.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i11 : iArr) {
                    if (i11 == 3) {
                        this.f74880p = true;
                    } else if (i11 == 6) {
                        this.f74881q = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i11 == 16) {
                        this.f74884t = true;
                    } else if (i11 == 1) {
                        this.f74885u = true;
                    }
                }
            }
            q3 q3Var = new q3(this.f74877m);
            this.B = q3Var;
            this.C = new e4(this.f74877m);
            q();
            if (this.f74884t) {
                t();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f74882r = zHasSystemFeature;
            if (zHasSystemFeature) {
                l();
            }
            if (q3Var.d()) {
                k();
            }
            boolean zH = u4.h(this.f74877m);
            this.f74883s = zH;
            if (zH) {
                p();
            }
            boolean zA = o5.a(this.f74877m);
            this.f74886v = zA;
            if (zA) {
                o();
            }
            r();
            d();
            this.D = aVar;
        } catch (CameraAccessExceptionCompat e11) {
            throw z2.a(e11);
        }
    }

    private Size A(StreamConfigurationMap streamConfigurationMap, int i11, boolean z11, Rational rational) {
        Size[] sizeArrA;
        Size[] sizeArrD = D(streamConfigurationMap, i11, rational);
        if (sizeArrD == null || sizeArrD.length == 0) {
            return null;
        }
        j1.d dVar = new j1.d();
        Size size = (Size) Collections.max(Arrays.asList(sizeArrD), dVar);
        Size size2 = q1.c.f62307a;
        if (z11 && (sizeArrA = a.a(streamConfigurationMap, i11)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), dVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), dVar);
    }

    private int B(List<androidx.camera.core.impl.a> list, boolean z11) {
        int iO = Integer.MAX_VALUE;
        for (androidx.camera.core.impl.a aVar : list) {
            iO = O(iO, aVar.d(), aVar.g(), z11);
        }
        return iO;
    }

    private static Size[] D(StreamConfigurationMap streamConfigurationMap, int i11, Rational rational) {
        Size[] outputSizes;
        try {
            outputSizes = i11 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i11);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        if (rational == null) {
            return outputSizes;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            if (j1.a.a(size, rational)) {
                arrayList.add(size);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    private static int E(Range<Integer> range, Range<Integer> range2) {
        n7.g.j((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    private static int F(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    private Size G() {
        try {
            Size sizeH = H(Integer.parseInt(this.f74875k));
            if (sizeH != null) {
                return sizeH;
            }
        } catch (NumberFormatException unused) {
        }
        Size sizeI = I();
        return sizeI != null ? sizeI : q1.c.f62310d;
    }

    private Size H(int i11) {
        CamcorderProfile camcorderProfileA;
        int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = iArr[i12];
            if (this.f74876l.b(i11, i13) && (camcorderProfileA = this.f74876l.a(i11, i13)) != null) {
                return new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight);
            }
        }
        return null;
    }

    private Size I() {
        Size[] outputSizes;
        try {
            outputSizes = this.f74877m.e().g().getOutputSizes(MediaRecorder.class);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null) {
            return null;
        }
        Arrays.sort(outputSizes, new j1.d(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = q1.c.f62312f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return null;
    }

    private static int J(Map<androidx.camera.core.impl.d0<?>, b1.f0> map) {
        Iterator<b1.f0> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    private List<i1.l2> L(d dVar) {
        if (this.f74871g.containsKey(dVar)) {
            return this.f74871g.get(dVar);
        }
        List<i1.l2> arrayList = new ArrayList<>();
        if (dVar.k()) {
            if (this.f74870f.isEmpty()) {
                m();
            }
            arrayList.addAll(this.f74870f);
        } else if (dVar.i()) {
            if (this.f74873i.isEmpty()) {
                s();
            }
            if (dVar.a() == 0) {
                arrayList.addAll(this.f74873i);
            }
        } else if (dVar.f()) {
            if (this.f74869e.isEmpty()) {
                n();
            }
            arrayList.addAll(this.f74869e);
        } else if (dVar.b() == 8) {
            int iA = dVar.a();
            if (iA == 1) {
                arrayList = this.f74867c;
            } else if (iA != 2) {
                arrayList.addAll(dVar.g() ? this.f74868d : this.f74865a);
            } else {
                arrayList.addAll(this.f74866b);
                arrayList.addAll(this.f74865a);
            }
        } else if (dVar.b() == 10 && dVar.a() == 0) {
            arrayList.addAll(this.f74872h);
        }
        this.f74871g.put(dVar, arrayList);
        return arrayList;
    }

    private Pair<List<SurfaceConfig>, Integer> M(d dVar, List<androidx.camera.core.impl.a> list, List<Size> list2, List<androidx.camera.core.impl.d0<?>> list3, List<Integer> list4, int i11, Map<Integer, androidx.camera.core.impl.a> map, Map<Integer, androidx.camera.core.impl.d0<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a aVar : list) {
            arrayList.add(aVar.h());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), aVar);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            androidx.camera.core.impl.d0<?> d0Var = list3.get(list4.get(i12).intValue());
            int iO = d0Var.o();
            arrayList.add(SurfaceConfig.l(iO, size, P(iO), dVar.a(), dVar.k() ? SurfaceConfig.c.FEATURE_COMBINATION_TABLE : SurfaceConfig.c.CAPTURE_SESSION_TABLES, d0Var.V()));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), d0Var);
            }
            i11 = O(i11, d0Var.o(), size, dVar.f());
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    private Range<Integer> N(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.d0<?>> list2, List<Integer> list3, boolean z11) {
        Range<Integer> rangeQ = androidx.camera.core.impl.x.f4032a;
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            rangeQ = Q(it.next().i(), rangeQ, z11);
        }
        Iterator<Integer> it2 = list3.iterator();
        while (it2.hasNext()) {
            Range<Integer> rangeB = list2.get(it2.next().intValue()).B(androidx.camera.core.impl.x.f4032a);
            Objects.requireNonNull(rangeB);
            rangeQ = Q(rangeB, rangeQ, z11);
        }
        return rangeQ;
    }

    private int O(int i11, int i12, Size size, boolean z11) {
        return Math.min(i11, y(i12, size, z11));
    }

    private Range<Integer> Q(Range<Integer> range, Range<Integer> range2, boolean z11) {
        Range<Integer> range3 = androidx.camera.core.impl.x.f4032a;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z11) {
            n7.g.j(range == range2, "All targetFrameRate should be the same if strict fps is required");
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    private static List<Integer> R(List<androidx.camera.core.impl.d0<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<androidx.camera.core.impl.d0<?>> it = list.iterator();
        while (it.hasNext()) {
            int iE = it.next().E(0);
            if (!arrayList2.contains(Integer.valueOf(iE))) {
                arrayList2.add(Integer.valueOf(iE));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (androidx.camera.core.impl.d0<?> d0Var : list) {
                if (iIntValue == d0Var.E(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(d0Var)));
                }
            }
        }
        return arrayList;
    }

    private static boolean S(int i11, Range<Integer> range, int i12) {
        return androidx.camera.core.impl.x.f4032a.equals(range) || i12 >= i11 || i12 >= ((Integer) range.getUpper()).intValue();
    }

    private boolean T(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.d0<?>> list2) {
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        Boolean boolValueOf = null;
        while (it.hasNext()) {
            boolValueOf = Boolean.valueOf(v(it.next().j(), boolValueOf));
        }
        Iterator<androidx.camera.core.impl.d0<?>> it2 = list2.iterator();
        while (it2.hasNext()) {
            boolValueOf = Boolean.valueOf(v(it2.next().I(), boolValueOf));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    private static boolean U(List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map) {
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().d() == 4101) {
                return true;
            }
        }
        Iterator<androidx.camera.core.impl.d0<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().o() == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean V(d dVar, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().h());
        }
        j1.d dVar2 = new j1.d();
        for (androidx.camera.core.impl.d0<?> d0Var : map.keySet()) {
            List<Size> list2 = map.get(d0Var);
            n7.g.b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + d0Var + ".");
            Size size = (Size) Collections.min(list2, dVar2);
            int iO = d0Var.o();
            arrayList.add(SurfaceConfig.l(iO, size, P(iO), dVar.a(), SurfaceConfig.c.CAPTURE_SESSION_TABLES, d0Var.V()));
        }
        Map<SurfaceConfig, b1.f0> map2 = Collections.EMPTY_MAP;
        List<androidx.camera.core.impl.d0<?>> list3 = Collections.EMPTY_LIST;
        return e(dVar, arrayList, map2, list3, list3);
    }

    private void W(d dVar, Range<Integer> range, Size size, int i11, i1.k2 k2Var, boolean z11, Map<SurfaceConfig.b, Set<Integer>> map, List<Size> list) {
        SurfaceConfig.b configSize = SurfaceConfig.l(i11, size, P(i11), dVar.a(), dVar.k() ? SurfaceConfig.c.FEATURE_COMBINATION_TABLE : SurfaceConfig.c.CAPTURE_SESSION_TABLES, k2Var).getConfigSize();
        Range<Integer> range2 = androidx.camera.core.impl.x.f4032a;
        int iY = (!range2.equals(range) || z11) ? y(i11, size, dVar.f()) : Integer.MAX_VALUE;
        if (dVar.e()) {
            if (configSize == SurfaceConfig.b.NOT_SUPPORT) {
                return;
            }
            if (!range2.equals(range) && iY < ((Integer) range.getUpper()).intValue()) {
                return;
            }
        }
        Set<Integer> hashSet = map.get(configSize);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            map.put(configSize, hashSet);
        }
        if (hashSet.contains(Integer.valueOf(iY))) {
            return;
        }
        list.add(size);
        hashSet.add(Integer.valueOf(iY));
    }

    private void X() {
        this.f74889y.g();
        if (this.f74887w == null) {
            r();
        } else {
            this.f74887w = i1.n2.a(this.f74887w.b(), this.f74887w.n(), this.f74889y.f(), this.f74887w.l(), this.f74887w.j(), this.f74887w.h(), this.f74887w.f(), this.f74887w.d(), this.f74887w.p());
        }
    }

    private SurfaceStreamSpecQueryResult Y(c cVar, d dVar, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map, List<androidx.camera.core.impl.d0<?>> list2, List<Integer> list3, Map<androidx.camera.core.impl.d0<?>, b1.f0> map2, boolean z11) {
        b1.y0.a("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + cVar);
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 1) {
            return Z(h(dVar.a(), dVar.d(), map2, dVar.g(), dVar.i(), dVar.f(), dVar.e(), true, dVar.c(), dVar.h()), list, map, list2, list3, map2, z11);
        }
        if (iOrdinal != 2) {
            return Z(dVar, list, map, list2, list3, map2, z11);
        }
        try {
            return Z(dVar, list, map, list2, list3, map2, z11);
        } catch (IllegalArgumentException e11) {
            b1.y0.b("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e11);
            return Z(h(dVar.a(), dVar.d(), map2, dVar.g(), dVar.i(), dVar.f(), dVar.e(), true, dVar.c(), dVar.h()), list, map, list2, list3, map2, z11);
        }
    }

    private SurfaceStreamSpecQueryResult Z(d dVar, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map, List<androidx.camera.core.impl.d0<?>> list2, List<Integer> list3, Map<androidx.camera.core.impl.d0<?>, b1.f0> map2, boolean z11) {
        HashMap map3;
        HashMap map4;
        int i11;
        int i12;
        List<androidx.camera.core.impl.a> list4 = list;
        List<androidx.camera.core.impl.d0<?>> list5 = list2;
        b1.y0.a("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + dVar);
        if (!dVar.k() && !V(dVar, list, map)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f74875k + ".  May be attempting to bind too many use cases. Existing surfaces: " + list4 + ". New configs: " + list5 + ". GroupableFeature settings: " + dVar);
        }
        Map<androidx.camera.core.impl.d0<?>, List<Size>> mapI = i(map, dVar, z11);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = list3.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.d0<?> d0Var = list5.get(it.next().intValue());
            List<Size> list6 = mapI.get(d0Var);
            if (list6 == null) {
                list6 = Collections.EMPTY_LIST;
            }
            arrayList.add(c(list6, d0Var.o()));
        }
        List<List<Size>> listJ = dVar.f() ? this.C.j(arrayList) : u(arrayList);
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        boolean zD = u4.d(list4, list5);
        int iB = B(list4, dVar.f());
        List<SurfaceConfig> listC = null;
        if (!this.f74883s || zD) {
            map3 = map7;
            map4 = map8;
            i11 = iB;
        } else {
            Iterator<List<Size>> it2 = listJ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    map3 = map7;
                    map4 = map8;
                    i11 = iB;
                    break;
                }
                Pair<List<SurfaceConfig>, Integer> pairM = M(dVar, list4, it2.next(), list5, list3, iB, map7, map8);
                map3 = map7;
                map4 = map8;
                i11 = iB;
                listC = C(dVar, (List) pairM.first, map3, map4);
                if (listC != null) {
                    break;
                }
                map3.clear();
                map4.clear();
                list5 = list2;
                map7 = map3;
                iB = i11;
                list4 = list;
                map8 = map4;
            }
            b1.y0.a("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + listC);
        }
        List<SurfaceConfig> list7 = listC;
        HashMap map9 = map3;
        HashMap map10 = map4;
        b bVarJ = j(dVar, list, list2, list3, listJ, list7, map2, i11, z11);
        b1.y0.a("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + bVarJ);
        List<Size> listA = bVarJ.a();
        int iD = bVarJ.d();
        List<Size> listB = bVarJ.b();
        int iE = bVarJ.e();
        int iC = bVarJ.c();
        if (listA == null) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f74875k + " and Hardware level: " + this.f74879o + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        Range<Integer> rangeX = androidx.camera.core.impl.x.f4032a;
        if (rangeX.equals(dVar.c())) {
            i12 = iC;
            if (dVar.f()) {
                rangeX = x(e4.f74341f, iD, this.C.f(listA));
            }
        } else {
            Range<Integer>[] rangeArrF = dVar.f() ? this.C.f(listA) : (Range[]) this.f74877m.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            Range<Integer> rangeX2 = x(dVar.c(), iD, rangeArrF);
            if (dVar.e() || dVar.h()) {
                boolean zEquals = rangeX2.equals(dVar.c());
                Range<Integer>[] rangeArr = rangeArrF;
                StringBuilder sb2 = new StringBuilder();
                i12 = iC;
                sb2.append("Target FPS range ");
                sb2.append(dVar.c());
                sb2.append(" is not supported. Max FPS supported by the calculated best combination: ");
                sb2.append(iD);
                sb2.append(". Calculated best FPS range for device: ");
                sb2.append(rangeX2);
                sb2.append(". Device supported FPS ranges: ");
                sb2.append(Arrays.toString(rangeArr));
                n7.g.b(zEquals, sb2.toString());
            } else {
                i12 = iC;
            }
            rangeX = rangeX2;
        }
        Iterator<androidx.camera.core.impl.d0<?>> it3 = list2.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.d0<?> next = it3.next();
            Iterator<androidx.camera.core.impl.d0<?>> it4 = it3;
            x.a aVarH = androidx.camera.core.impl.x.a(listA.get(list3.indexOf(Integer.valueOf(list2.indexOf(next))))).g(dVar.f() ? 1 : 0).b((b1.f0) n7.g.g(map2.get(next))).d(u4.e(next)).h(dVar.d());
            if (!androidx.camera.core.impl.x.f4032a.equals(rangeX)) {
                aVarH.c(rangeX);
            }
            map6.put(next, aVarH.a());
            it3 = it4;
        }
        if (list7 != null && iD == iE && listA.size() == listB.size()) {
            int i13 = 0;
            while (true) {
                if (i13 < listA.size()) {
                    if (!listA.get(i13).equals(listB.get(i13))) {
                        break;
                    }
                    i13++;
                } else if (!u4.k(this.f74877m, list, map6, map5)) {
                    u4.l(map6, map5, map9, map10, list7);
                }
            }
        }
        return new SurfaceStreamSpecQueryResult(map6, map5, i12);
    }

    private void b0(Map<Integer, Size> map, int i11, Rational rational) {
        Size sizeA = A(this.f74877m.e().g(), i11, true, rational);
        if (sizeA != null) {
            map.put(Integer.valueOf(i11), sizeA);
        }
    }

    private void c0(Map<Integer, Size> map, Size size, int i11) {
        if (this.f74882r) {
            Size sizeA = A(this.f74877m.e().g(), i11, false, null);
            Integer numValueOf = Integer.valueOf(i11);
            if (sizeA != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeA), new j1.d());
            }
            map.put(numValueOf, size);
        }
    }

    private void d0(Map<Integer, Size> map, int i11) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f74884t || (streamConfigurationMap = (StreamConfigurationMap) this.f74877m.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i11), A(streamConfigurationMap, i11, true, null));
    }

    private static Range<Integer> f(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dF = F(range2.intersect(range));
        double dF2 = F(range3.intersect(range));
        double dF3 = dF2 / ((double) F(range3));
        double dF4 = dF / ((double) F(range2));
        return (dF2 <= dF ? dF2 != dF ? dF4 >= 0.5d || dF3 <= dF4 : dF3 <= dF4 && (dF3 != dF4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dF3 < 0.5d && dF3 < dF4) ? range2 : range3;
    }

    private androidx.camera.core.impl.w g(d dVar, List<SurfaceConfig> list, Map<SurfaceConfig, b1.f0> map, List<androidx.camera.core.impl.d0<?>> list2, List<Integer> list3) {
        Range<Integer> rangeC = dVar.c();
        w.h hVar = new w.h();
        for (int i11 = 0; i11 < list.size(); i11++) {
            SurfaceConfig surfaceConfig = list.get(i11);
            Size sizeH = surfaceConfig.h(P(surfaceConfig.getImageFormat()));
            androidx.camera.core.impl.d0<?> d0Var = list2.get(list3.get(i11).intValue());
            b1.f0 f0Var = map.get(surfaceConfig);
            Objects.requireNonNull(f0Var);
            w.b bVarA = e1.a.a(d0Var, sizeH, f0Var);
            bVarA.s(androidx.camera.core.impl.x.f4032a.equals(rangeC) ? FpsRangeFeature.f26855k : rangeC);
            if (dVar.g()) {
                bVarA.w(2);
            }
            hVar.b(bVarA.p());
            n7.g.j(hVar.g(), "Cannot create a combined SessionConfig for feature combo after adding " + d0Var + " with " + surfaceConfig + " due to [" + hVar.e() + "]; surfaceConfigList = " + list + ", featureSettings = " + dVar + ", newUseCaseConfigs = " + list2);
        }
        return hVar.c();
    }

    private d h(int i11, boolean z11, Map<androidx.camera.core.impl.d0<?>, b1.f0> map, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, Range<Integer> range, boolean z17) {
        int iJ = J(map);
        if (i11 != 0 && z13) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f74875k, i1.f0.a(i11)));
        }
        if (i11 != 0 && iJ == 10) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f74875k, i1.f0.a(i11)));
        }
        if (i11 != 0 && z15) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Feature combination query is not currently supported in %s camera mode.", this.f74875k, i1.f0.a(i11)));
        }
        if (z14 && z15) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z14 && !this.C.m()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        if (z15 && range == androidx.camera.core.impl.x.f4032a && z16) {
            range = FpsRangeFeature.f26855k;
        }
        return d.j(i11, z11, iJ, z12, z13, z14, z15, z16, range, z17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112 A[PHI: r6 r7 r10
      0x0112: PHI (r6v2 boolean) = (r6v1 boolean), (r6v1 boolean), (r6v1 boolean), (r6v3 boolean) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r7v3 int) = (r7v1 int), (r7v1 int), (r7v5 int), (r7v6 int) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r10v3 java.util.List<android.util.Size>) = 
      (r10v1 java.util.List<android.util.Size>)
      (r10v1 java.util.List<android.util.Size>)
      (r10v5 java.util.List<android.util.Size>)
      (r10v6 java.util.List<android.util.Size>)
     binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private u0.y4.b j(final u0.y4.d r30, java.util.List<androidx.camera.core.impl.a> r31, final java.util.List<androidx.camera.core.impl.d0<?>> r32, final java.util.List<java.lang.Integer> r33, java.util.List<java.util.List<android.util.Size>> r34, java.util.List<i1.SurfaceConfig> r35, java.util.Map<androidx.camera.core.impl.d0<?>, b1.f0> r36, int r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.y4.j(u0.y4$d, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.Map, int, boolean):u0.y4$b");
    }

    private void k() {
        this.f74872h.addAll(a4.e());
    }

    private void l() {
        this.f74867c.addAll(a4.g());
    }

    private void m() {
        this.f74870f.addAll(a4.c());
    }

    private void n() {
        if (this.C.m()) {
            this.f74869e.clear();
            Size sizeI = this.C.i();
            if (sizeI != null) {
                this.f74869e.addAll(a4.b(sizeI, P(34)));
            }
        }
    }

    private void o() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f74868d.addAll(a4.l());
        }
    }

    private void p() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f74874j.addAll(a4.n());
        }
    }

    private void q() {
        this.f74865a.addAll(a4.d(this.f74879o, this.f74880p, this.f74881q));
        this.f74865a.addAll(this.f74878n.a(this.f74875k));
    }

    private void r() {
        this.f74887w = i1.n2.a(q1.c.f62309c, new HashMap(), this.f74889y.f(), new HashMap(), G(), new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    private void s() {
        this.f74873i.addAll(a4.o());
    }

    private void t() {
        this.f74866b.addAll(a4.p());
    }

    private List<List<Size>> u(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i12 = size;
        for (int i13 = 0; i13 < list.size(); i13++) {
            List<Size> list2 = list.get(i13);
            for (int i14 = 0; i14 < size; i14++) {
                ((List) arrayList.get(i14)).add(list2.get((i14 % i12) / size2));
            }
            if (i13 < list.size() - 1) {
                i12 = size2;
                size2 /= list.get(i13 + 1).size();
            }
        }
        return arrayList;
    }

    private boolean v(boolean z11, Boolean bool) {
        if (bool == null || bool.booleanValue() == z11) {
            return z11;
        }
        throw new IllegalStateException("All isStrictFpsRequired should be the same");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    private c w(Collection<b1.f0> collection, Range<Integer> range, boolean z11, boolean z12, boolean z13) {
        if (!z13) {
            return c.WITHOUT_FEATURE_COMBO;
        }
        ?? Contains = collection.contains(b1.f0.f9411f);
        int i11 = Contains;
        if (range != null) {
            i11 = Contains;
            if (((Integer) range.getUpper()).intValue() == 60) {
                i11 = Contains + 1;
            }
        }
        if (z11) {
            i11++;
        }
        if (z12) {
            i11++;
        }
        return i11 > 1 ? c.WITH_FEATURE_COMBO : i11 == 1 ? c.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : c.WITHOUT_FEATURE_COMBO;
    }

    private Range<Integer> x(Range<Integer> range, int i11, Range<Integer>[] rangeArr) {
        Range<Integer> rangeF = androidx.camera.core.impl.x.f4032a;
        if (rangeF.equals(range) || rangeArr == null) {
            return rangeF;
        }
        Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i11)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i11)));
        int iF = 0;
        for (Range<Integer> range3 : rangeArr) {
            Objects.requireNonNull(range3);
            if (i11 >= ((Integer) range3.getLower()).intValue()) {
                if (rangeF.equals(androidx.camera.core.impl.x.f4032a)) {
                    rangeF = range3;
                }
                if (range3.equals(range2)) {
                    return range3;
                }
                try {
                    int iF2 = F(range3.intersect(range2));
                    if (iF == 0) {
                        iF = iF2;
                    } else {
                        if (iF2 >= iF) {
                            rangeF = f(range2, rangeF, range3);
                            iF = F(range2.intersect(rangeF));
                        }
                        range3 = rangeF;
                    }
                } catch (IllegalArgumentException unused) {
                    if (iF != 0 || (E(range3, range2) >= E(rangeF, range2) && (E(range3, range2) != E(rangeF, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeF.getUpper()).intValue() && F(range3) >= F(rangeF))))) {
                    }
                }
                rangeF = range3;
            }
        }
        return rangeF;
    }

    private int y(int i11, Size size, boolean z11) {
        n7.g.i(!z11 || i11 == 34);
        return z11 ? this.C.h(size) : z(this.f74877m, i11, size);
    }

    private int z(v0.b0 b0Var, int i11, Size size) {
        v0.t0 t0VarE = b0Var.e();
        Objects.requireNonNull(t0VarE);
        long jE = t0VarE.e(i11, size);
        if (jE > 0) {
            return (int) (1.0E9d / jE);
        }
        if (!this.f74885u) {
            return Integer.MAX_VALUE;
        }
        b1.y0.l("SupportedSurfaceCombination", "minFrameDuration: " + jE + " is invalid for imageFormat = " + i11 + ", size = " + size);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    List<SurfaceConfig> C(d dVar, List<SurfaceConfig> list, Map<Integer, androidx.camera.core.impl.a> map, Map<Integer, androidx.camera.core.impl.d0<?>> map2) {
        if (!u4.n(dVar)) {
            return null;
        }
        Iterator<i1.l2> it = this.f74874j.iterator();
        while (it.hasNext()) {
            final List<SurfaceConfig> listD = it.next().d(list);
            if (listD != null) {
                boolean zA = u4.a(map, map2, listD);
                l30.k0 k0Var = new l30.k0(new z30.a() { // from class: u0.w4
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(u4.c(this.f74783a.f74877m, listD));
                    }
                });
                if (zA && ((Boolean) k0Var.getValue()).booleanValue()) {
                    return listD;
                }
            }
        }
        return null;
    }

    SurfaceStreamSpecQueryResult K(int i11, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean zT;
        Range<Integer> rangeN;
        X();
        boolean zL = e4.l(list, map.keySet());
        Map<androidx.camera.core.impl.d0<?>, List<Size>> mapD = zL ? this.C.d(map) : map;
        ArrayList arrayList = new ArrayList(mapD.keySet());
        List<Integer> listR = R(arrayList);
        Map<androidx.camera.core.impl.d0<?>, b1.f0> mapG = this.B.g(list, arrayList, listR);
        b1.y0.a("SupportedSurfaceCombination", "resolvedDynamicRanges = " + mapG);
        boolean zU = U(list, mapD);
        if (z14) {
            rangeN = androidx.camera.core.impl.x.f4032a;
            zT = false;
        } else {
            zT = T(list, arrayList);
            rangeN = N(list, arrayList, listR, zT);
        }
        Range<Integer> range = rangeN;
        boolean z15 = zT;
        b1.y0.a("SupportedSurfaceCombination", "getSuggestedStreamSpecifications: isPreviewStabilizationOn = " + z11 + ", mIsPreviewStabilizationSupported = " + this.f74886v + ", isFeatureComboInvocation = " + z13);
        if (z11 && !this.f74886v && z13) {
            throw new IllegalArgumentException("Preview stabilization is not supported by the camera.");
        }
        return Y(w(mapG.values(), range, z11, zU, z13), h(i11, z12, mapG, z11, zU, zL, z13, false, range, z15), list, mapD, arrayList, listR, mapG, z14);
    }

    i1.n2 P(int i11) {
        if (!this.f74888x.contains(Integer.valueOf(i11))) {
            c0(this.f74887w.n(), q1.c.f62311e, i11);
            c0(this.f74887w.l(), q1.c.f62313g, i11);
            b0(this.f74887w.h(), i11, null);
            b0(this.f74887w.f(), i11, j1.a.f40866a);
            b0(this.f74887w.d(), i11, j1.a.f40868c);
            d0(this.f74887w.p(), i11);
            this.f74888x.add(Integer.valueOf(i11));
        }
        return this.f74887w;
    }

    SurfaceConfig a0(int i11, int i12, Size size, i1.k2 k2Var) {
        return SurfaceConfig.l(i12, size, P(i12), i11, SurfaceConfig.c.CAPTURE_SESSION_TABLES, k2Var);
    }

    List<Size> c(List<Size> list, int i11) {
        Rational rational;
        int iA = this.f74890z.a(this.f74875k, this.f74877m);
        if (iA == 0) {
            rational = j1.a.f40866a;
        } else if (iA != 1) {
            rational = null;
            if (iA == 2) {
                Size sizeG = P(256).g(256);
                if (sizeG != null) {
                    rational = new Rational(sizeG.getWidth(), sizeG.getHeight());
                }
            } else if (iA != 3) {
                throw new AssertionError("Undefined targetAspectRatio: " + iA);
            }
        } else {
            rational = j1.a.f40868c;
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (j1.a.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.A.a(SurfaceConfig.f(i11), list);
    }

    boolean e(d dVar, List<SurfaceConfig> list, Map<SurfaceConfig, b1.f0> map, List<androidx.camera.core.impl.d0<?>> list2, List<Integer> list3) {
        Iterator<i1.l2> it = L(dVar).iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 = it.next().d(list) != null;
            if (z11) {
                break;
            }
        }
        if (!z11 || !dVar.k()) {
            return z11;
        }
        androidx.camera.core.impl.w wVarG = g(dVar, list, map, list2, list3);
        boolean zB = this.D.b(wVarG);
        Iterator<DeferrableSurface> it2 = wVarG.p().iterator();
        while (it2.hasNext()) {
            it2.next().d();
        }
        return zB;
    }

    Map<androidx.camera.core.impl.d0<?>, List<Size>> i(Map<androidx.camera.core.impl.d0<?>, List<Size>> map, d dVar, boolean z11) {
        HashMap map2 = new HashMap();
        for (androidx.camera.core.impl.d0<?> d0Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            List<Size> list = map.get(d0Var);
            Objects.requireNonNull(list);
            Iterator<Size> it = list.iterator();
            while (it.hasNext()) {
                W(dVar, dVar.c(), it.next(), d0Var.o(), d0Var.V(), z11, map3, arrayList);
            }
            map2.put(d0Var, arrayList);
        }
        return map2;
    }

    private void d() {
    }
}
