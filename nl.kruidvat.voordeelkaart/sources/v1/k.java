package v1;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import b1.a2;
import b1.f0;
import b1.g1;
import b1.p0;
import b1.y0;
import i1.v;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import r1.n0;
import v1.g;

/* JADX INFO: compiled from: VirtualCameraAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class k implements a2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<a2> f77118a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0 f77122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i1.e0 f77123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i1.e0 f77124g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set<d0<?>> f77126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<a2, d0<?>> f77127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f77128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f77129l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<a2, n0> f77119b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<a2, j> f77120c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<a2, Boolean> f77121d = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i1.l f77125h = u();

    /* JADX INFO: compiled from: VirtualCameraAdapter.java */
    static class a extends i1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<k> f77130a;

        a(k kVar) {
            this.f77130a = new WeakReference<>(kVar);
        }

        @Override // i1.l
        public void b(int i11, v vVar) {
            k kVar = this.f77130a.get();
            if (kVar != null) {
                Iterator<a2> it = kVar.f77118a.iterator();
                while (it.hasNext()) {
                    k.R(vVar, it.next().z(), i11);
                }
            }
        }
    }

    k(i1.e0 e0Var, i1.e0 e0Var2, Set<a2> set, e0 e0Var3, g.a aVar) {
        this.f77123f = e0Var;
        this.f77124g = e0Var2;
        this.f77122e = e0Var3;
        this.f77118a = set;
        Map<a2, d0<?>> mapT = T(e0Var, set, e0Var3);
        this.f77127j = mapT;
        HashSet hashSet = new HashSet(mapT.values());
        this.f77126i = hashSet;
        this.f77128k = new c(e0Var, hashSet);
        if (e0Var2 != null) {
            this.f77129l = new c(e0Var2, hashSet);
        }
        for (a2 a2Var : set) {
            this.f77121d.put(a2Var, Boolean.FALSE);
            this.f77120c.put(a2Var, new j(e0Var, this, aVar));
        }
    }

    static DeferrableSurface A(a2 a2Var) {
        List<DeferrableSurface> listP = a2Var instanceof p0 ? a2Var.z().p() : a2Var.z().l().i();
        n7.g.i(listP.size() <= 1);
        if (listP.size() == 1) {
            return listP.get(0);
        }
        return null;
    }

    private static int B(a2 a2Var) {
        if (a2Var instanceof g1) {
            return 1;
        }
        return a2Var instanceof p0 ? 4 : 2;
    }

    private static int F(Set<d0<?>> set) {
        Iterator<d0<?>> it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().E(0));
        }
        return iMax;
    }

    private g1 H() {
        for (a2 a2Var : this.f77118a) {
            if (a2Var instanceof g1) {
                return (g1) a2Var;
            }
        }
        return null;
    }

    private n0 J(a2 a2Var) {
        n0 n0Var = this.f77119b.get(a2Var);
        Objects.requireNonNull(n0Var);
        return n0Var;
    }

    private boolean K(a2 a2Var) {
        Boolean bool = this.f77121d.get(a2Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    private static Range<Integer> Q(Set<d0<?>> set) {
        Range<Integer> rangeIntersect = x.f4032a;
        Iterator<d0<?>> it = set.iterator();
        while (it.hasNext()) {
            Range<Integer> rangeB = it.next().B(rangeIntersect);
            Objects.requireNonNull(rangeB);
            if (x.f4032a.equals(rangeIntersect)) {
                rangeIntersect = rangeB;
            } else {
                try {
                    rangeIntersect = rangeIntersect.intersect(rangeB);
                } catch (IllegalArgumentException unused) {
                    y0.a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeIntersect + " <<>> " + rangeB);
                    return rangeIntersect.extend(rangeB);
                }
            }
        }
        return rangeIntersect;
    }

    static void R(v vVar, w wVar, int i11) {
        Iterator<i1.l> it = wVar.k().iterator();
        while (it.hasNext()) {
            it.next().b(i11, new l(wVar.l().j(), vVar));
        }
    }

    private static Map<a2, d0<?>> T(i1.e0 e0Var, Set<a2> set, e0 e0Var2) {
        HashMap map = new HashMap();
        for (a2 a2Var : set) {
            map.put(a2Var, a2Var.H(e0Var.m(), null, a2Var.m(true, e0Var2)));
        }
        return map;
    }

    private void V(a2 a2Var) {
        int iY = y(a2Var, this.f77123f);
        j jVar = this.f77120c.get(a2Var);
        Objects.requireNonNull(jVar);
        jVar.s(iY);
    }

    private t1.f t(a2 a2Var, c cVar, i1.e0 e0Var, n0 n0Var, int i11, boolean z11, boolean z12) {
        int iR = e0Var.b().r(i11);
        boolean zL = j1.w.l(n0Var.r());
        d0<?> d0Var = this.f77127j.get(a2Var);
        Objects.requireNonNull(d0Var);
        PreferredChildSize preferredChildSizeR = cVar.r(d0Var, n0Var.n(), j1.w.g(n0Var.r()), z11);
        Rect cropRectBeforeScaling = preferredChildSizeR.getCropRectBeforeScaling();
        Size childSizeToScale = preferredChildSizeR.getChildSizeToScale();
        int iU = j1.w.u((n0Var.q() + y(a2Var, e0Var)) - iR);
        return t1.f.h(B(a2Var), w(a2Var), cropRectBeforeScaling, j1.w.o(childSizeToScale, iU), iU, z12 ? false : a2Var.G(e0Var) ^ zL);
    }

    private static void v(n0 n0Var, DeferrableSurface deferrableSurface, w wVar) {
        n0Var.v();
        try {
            n0Var.y(deferrableSurface);
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            if (wVar.d() != null) {
                wVar.d().a(wVar, w.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    private static int w(a2 a2Var) {
        return a2Var instanceof p0 ? 256 : 34;
    }

    private int y(a2 a2Var, i1.e0 e0Var) {
        return e0Var.b().r(((androidx.camera.core.impl.q) a2Var.l()).K(0));
    }

    private static x z(a2 a2Var, x xVar, Map<a2, Size> map) {
        x.a aVarI = xVar.i();
        Size size = map.get(a2Var);
        if (size != null) {
            aVarI.e(size);
        }
        return aVarI.a();
    }

    Set<a2> C() {
        return this.f77118a;
    }

    Map<a2, t1.f> D(n0 n0Var, int i11, boolean z11, boolean z12) {
        HashMap map = new HashMap();
        for (a2 a2Var : this.f77118a) {
            n0 n0Var2 = n0Var;
            t1.f fVarT = t(a2Var, this.f77128k, this.f77123f, n0Var2, i11, z11, z12);
            V(a2Var);
            map.put(a2Var, fVarT);
            n0Var = n0Var2;
        }
        return map;
    }

    Map<a2, s1.d> E(n0 n0Var, n0 n0Var2, int i11, boolean z11) {
        HashMap map = new HashMap();
        for (a2 a2Var : this.f77118a) {
            n0 n0Var3 = n0Var;
            int i12 = i11;
            boolean z12 = z11;
            t1.f fVarT = t(a2Var, this.f77128k, this.f77123f, n0Var3, i12, z12, false);
            c cVar = this.f77129l;
            Objects.requireNonNull(cVar);
            i1.e0 e0Var = this.f77124g;
            Objects.requireNonNull(e0Var);
            n0 n0Var4 = n0Var2;
            t1.f fVarT2 = t(a2Var, cVar, e0Var, n0Var4, i12, z12, false);
            V(a2Var);
            map.put(a2Var, s1.d.c(fVarT, fVarT2));
            n0Var = n0Var3;
            n0Var2 = n0Var4;
            i11 = i12;
            z11 = z12;
        }
        return map;
    }

    i1.l G() {
        return this.f77125h;
    }

    Map<a2, Size> I(n0 n0Var, boolean z11) {
        HashMap map = new HashMap();
        for (a2 a2Var : this.f77118a) {
            c cVar = this.f77128k;
            d0<?> d0Var = this.f77127j.get(a2Var);
            Objects.requireNonNull(d0Var);
            PreferredChildSize preferredChildSizeR = cVar.r(d0Var, n0Var.n(), j1.w.g(n0Var.r()), z11);
            map.put(a2Var, preferredChildSizeR.getOriginalSelectedChildSize());
            y0.a("VirtualCameraAdapter", "Selected child size: " + preferredChildSizeR.getOriginalSelectedChildSize() + ", useCase: " + a2Var);
        }
        return map;
    }

    void L(r rVar) {
        rVar.t(androidx.camera.core.impl.q.f4002v, this.f77128k.o(rVar));
        rVar.t(d0.A, Integer.valueOf(F(this.f77126i)));
        f0 f0VarD = v1.a.d(this.f77126i);
        if (f0VarD == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        rVar.t(androidx.camera.core.impl.p.f3992l, f0VarD);
        rVar.t(d0.C, Q(this.f77126i));
        Iterator<a2> it = this.f77118a.iterator();
        while (it.hasNext()) {
            d0<?> d0Var = this.f77127j.get(it.next());
            Objects.requireNonNull(d0Var);
            d0<?> d0Var2 = d0Var;
            if (d0Var2.A() != 0) {
                rVar.t(d0.I, Integer.valueOf(d0Var2.A()));
            }
            if (d0Var2.G() != 0) {
                rVar.t(d0.H, Integer.valueOf(d0Var2.G()));
            }
        }
    }

    void M() {
        Iterator<a2> it = this.f77118a.iterator();
        while (it.hasNext()) {
            it.next().N();
        }
    }

    void N() {
        Iterator<a2> it = this.f77118a.iterator();
        while (it.hasNext()) {
            it.next().P();
        }
    }

    void O() {
        Iterator<a2> it = this.f77118a.iterator();
        while (it.hasNext()) {
            it.next().Q();
        }
    }

    void P() {
        j1.v.b();
        Iterator<a2> it = this.f77118a.iterator();
        while (it.hasNext()) {
            g(it.next());
        }
    }

    void S(Map<a2, n0> map, Map<a2, Size> map2) {
        this.f77119b.clear();
        this.f77119b.putAll(map);
        for (Map.Entry<a2, n0> entry : this.f77119b.entrySet()) {
            a2 key = entry.getKey();
            n0 value = entry.getValue();
            key.Y(value.n());
            key.X(value.r());
            key.b0(z(key, value.s(), map2), null);
            key.L();
        }
    }

    void U() {
        for (a2 a2Var : this.f77118a) {
            j jVar = this.f77120c.get(a2Var);
            Objects.requireNonNull(jVar);
            a2Var.Z(jVar);
        }
    }

    @Override // b1.a2.c
    public void e(a2 a2Var) {
        j1.v.b();
        if (K(a2Var)) {
            return;
        }
        this.f77121d.put(a2Var, Boolean.TRUE);
        DeferrableSurface deferrableSurfaceA = A(a2Var);
        if (deferrableSurfaceA != null) {
            v(J(a2Var), deferrableSurfaceA, a2Var.z());
        }
    }

    @Override // b1.a2.c
    public void f(a2 a2Var) {
        j1.v.b();
        if (K(a2Var)) {
            n0 n0VarJ = J(a2Var);
            DeferrableSurface deferrableSurfaceA = A(a2Var);
            if (deferrableSurfaceA != null) {
                v(n0VarJ, deferrableSurfaceA, a2Var.z());
            } else {
                n0VarJ.m();
            }
        }
    }

    @Override // b1.a2.c
    public void g(a2 a2Var) {
        DeferrableSurface deferrableSurfaceA;
        j1.v.b();
        n0 n0VarJ = J(a2Var);
        if (K(a2Var) && (deferrableSurfaceA = A(a2Var)) != null) {
            v(n0VarJ, deferrableSurfaceA, a2Var.z());
        }
    }

    @Override // b1.a2.c
    public void n(a2 a2Var) {
        j1.v.b();
        if (K(a2Var)) {
            this.f77121d.put(a2Var, Boolean.FALSE);
            J(a2Var).m();
        }
    }

    void s() {
        for (a2 a2Var : this.f77118a) {
            j jVar = this.f77120c.get(a2Var);
            Objects.requireNonNull(jVar);
            a2Var.d(jVar, null, null, a2Var.m(true, this.f77122e));
        }
    }

    i1.l u() {
        return new a(this);
    }

    s1.d x(n0 n0Var, n0 n0Var2, int i11, boolean z11) {
        g1 g1Var = (g1) n7.g.g(H());
        return s1.d.c(t(g1Var, this.f77128k, this.f77123f, n0Var, i11, z11, false), t(g1Var, this.f77128k, this.f77124g, n0Var2, i11, z11, false));
    }
}
