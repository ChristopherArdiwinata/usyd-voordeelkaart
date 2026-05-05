package b1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import f1.DynamicRangeFeature;
import f1.FpsRangeFeature;
import f1.VideoStabilizationFeature;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: UseCase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.camera.core.impl.d0<?> f9332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.camera.core.impl.d0<?> f9333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<d1.b> f9334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.camera.core.impl.d0<?> f9335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.camera.core.impl.x f9336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.camera.core.impl.d0<?> f9337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f9338k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i1.e0 f9340m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i1.e0 f9341n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j f9342o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f9343p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9328a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<c> f9329b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9330c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f9331d = b.INACTIVE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Matrix f9339l = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.camera.core.impl.w f9344q = androidx.camera.core.impl.w.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.camera.core.impl.w f9345r = androidx.camera.core.impl.w.b();

    /* JADX INFO: compiled from: UseCase.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9346a;

        static {
            int[] iArr = new int[VideoStabilizationFeature.b.values().length];
            f9346a = iArr;
            try {
                iArr[VideoStabilizationFeature.b.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9346a[VideoStabilizationFeature.b.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9346a[VideoStabilizationFeature.b.PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: UseCase.java */
    enum b {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: compiled from: UseCase.java */
    public interface c {
        void e(a2 a2Var);

        void f(a2 a2Var);

        void g(a2 a2Var);

        void n(a2 a2Var);
    }

    protected a2(androidx.camera.core.impl.d0<?> d0Var) {
        this.f9333f = d0Var;
        this.f9335h = d0Var;
    }

    private void U(c cVar) {
        this.f9329b.remove(cVar);
    }

    private void a(c cVar) {
        this.f9329b.add(cVar);
    }

    private void c(androidx.camera.core.impl.s sVar) {
        y0.a("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.f9334g + ", this = " + this);
        Set<d1.b> set = this.f9334g;
        if (set == null) {
            return;
        }
        f0 f0VarF = DynamicRangeFeature.f26851j;
        Range<Integer> range = androidx.camera.core.impl.x.f4032a;
        VideoStabilizationFeature.b bVarF = VideoStabilizationFeature.f26863j;
        for (d1.b bVar : set) {
            if (bVar instanceof DynamicRangeFeature) {
                f0VarF = ((DynamicRangeFeature) bVar).getDynamicRange();
            } else if (bVar instanceof FpsRangeFeature) {
                FpsRangeFeature cVar = (FpsRangeFeature) bVar;
                range = new Range<>(Integer.valueOf(cVar.getMinFps()), Integer.valueOf(cVar.getMaxFps()));
            } else if (bVar instanceof VideoStabilizationFeature) {
                bVarF = ((VideoStabilizationFeature) bVar).getMode();
            }
        }
        if ((this instanceof g1) || CameraUseCaseAdapter.d0(this)) {
            sVar.t(androidx.camera.core.impl.p.f3992l, f0VarF);
        }
        sVar.t(androidx.camera.core.impl.d0.C, range);
        int i11 = a.f9346a[bVarF.ordinal()];
        if (i11 == 1) {
            sVar.t(androidx.camera.core.impl.d0.H, 1);
            sVar.t(androidx.camera.core.impl.d0.I, 1);
        } else if (i11 == 2) {
            sVar.t(androidx.camera.core.impl.d0.H, 0);
            sVar.t(androidx.camera.core.impl.d0.I, 2);
        } else {
            if (i11 != 3) {
                return;
            }
            sVar.t(androidx.camera.core.impl.d0.H, 2);
            sVar.t(androidx.camera.core.impl.d0.I, 0);
        }
    }

    public Set<f0> A(i1.d0 d0Var) {
        return null;
    }

    protected Set<Integer> B() {
        return Collections.EMPTY_SET;
    }

    protected int C() {
        return ((androidx.camera.core.impl.q) this.f9335h).K(0);
    }

    public abstract d0.b<?, ?, ?> D(androidx.camera.core.impl.k kVar);

    public Rect E() {
        return this.f9338k;
    }

    public boolean F(int i11) {
        Iterator<Integer> it = B().iterator();
        while (it.hasNext()) {
            if (r1.z0.c(i11, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean G(i1.e0 e0Var) {
        int iQ = q();
        if (iQ == -1 || iQ == 0) {
            return false;
        }
        if (iQ == 1) {
            return true;
        }
        if (iQ == 2) {
            return e0Var.o();
        }
        throw new AssertionError("Unknown mirrorMode: " + iQ);
    }

    public androidx.camera.core.impl.d0<?> H(i1.d0 d0Var, androidx.camera.core.impl.d0<?> d0Var2, androidx.camera.core.impl.d0<?> d0Var3) {
        androidx.camera.core.impl.s sVarK0;
        if (d0Var3 != null) {
            sVarK0 = androidx.camera.core.impl.s.l0(d0Var3);
            sVarK0.m0(m1.n.M);
        } else {
            sVarK0 = androidx.camera.core.impl.s.k0();
        }
        if (this.f9333f.b(androidx.camera.core.impl.q.f3993m) || this.f9333f.b(androidx.camera.core.impl.q.f3997q)) {
            k.a<u1.c> aVar = androidx.camera.core.impl.q.f4001u;
            if (sVarK0.b(aVar)) {
                sVarK0.m0(aVar);
            }
        }
        androidx.camera.core.impl.d0<?> d0Var4 = this.f9333f;
        k.a<u1.c> aVar2 = androidx.camera.core.impl.q.f4001u;
        if (d0Var4.b(aVar2)) {
            k.a<Size> aVar3 = androidx.camera.core.impl.q.f3999s;
            if (sVarK0.b(aVar3) && ((u1.c) this.f9333f.a(aVar2)).d() != null) {
                sVarK0.m0(aVar3);
            }
        }
        Iterator<k.a<?>> it = this.f9333f.e().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.k.L(sVarK0, sVarK0, this.f9333f, it.next());
        }
        if (d0Var2 != null) {
            for (k.a<?> aVar4 : d0Var2.e()) {
                if (!aVar4.c().equals(m1.n.M.c())) {
                    androidx.camera.core.impl.k.L(sVarK0, sVarK0, d0Var2, aVar4);
                }
            }
        }
        if (sVarK0.b(androidx.camera.core.impl.q.f3997q)) {
            k.a<Integer> aVar5 = androidx.camera.core.impl.q.f3993m;
            if (sVarK0.b(aVar5)) {
                sVarK0.m0(aVar5);
            }
        }
        k.a<u1.c> aVar6 = androidx.camera.core.impl.q.f4001u;
        if (sVarK0.b(aVar6) && ((u1.c) sVarK0.a(aVar6)).a() != 0) {
            sVarK0.t(androidx.camera.core.impl.d0.E, Boolean.TRUE);
        }
        c(sVarK0);
        return O(d0Var, D(sVarK0));
    }

    protected final void I() {
        this.f9331d = b.ACTIVE;
        L();
    }

    protected final void J() {
        this.f9331d = b.INACTIVE;
        L();
    }

    protected final void K() {
        Iterator<c> it = this.f9329b.iterator();
        while (it.hasNext()) {
            it.next().g(this);
        }
    }

    public final void L() {
        int iOrdinal = this.f9331d.ordinal();
        if (iOrdinal == 0) {
            Iterator<c> it = this.f9329b.iterator();
            while (it.hasNext()) {
                it.next().e(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<c> it2 = this.f9329b.iterator();
            while (it2.hasNext()) {
                it2.next().n(this);
            }
        }
    }

    protected androidx.camera.core.impl.d0<?> O(i1.d0 d0Var, d0.b<?, ?, ?> bVar) {
        return bVar.b();
    }

    public void P() {
        this.f9328a = true;
    }

    public void Q() {
        this.f9328a = false;
    }

    protected androidx.camera.core.impl.x R(androidx.camera.core.impl.k kVar) {
        androidx.camera.core.impl.x xVar = this.f9336i;
        if (xVar != null) {
            return xVar.i().d(kVar).a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    public void V(j jVar) {
        n7.g.a(jVar == null || F(jVar.g()));
        this.f9342o = jVar;
    }

    public void W(Set<d1.b> set) {
        this.f9334g = set != null ? new HashSet(set) : null;
    }

    public void X(Matrix matrix) {
        this.f9339l = new Matrix(matrix);
    }

    public void Y(Rect rect) {
        this.f9338k = rect;
    }

    public final void Z(i1.e0 e0Var) {
        T();
        synchronized (this.f9330c) {
            try {
                i1.e0 e0Var2 = this.f9340m;
                if (e0Var == e0Var2) {
                    U(e0Var2);
                    this.f9340m = null;
                }
                i1.e0 e0Var3 = this.f9341n;
                if (e0Var == e0Var3) {
                    U(e0Var3);
                    this.f9341n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f9336i = null;
        this.f9338k = null;
        this.f9335h = this.f9333f;
        this.f9332e = null;
        this.f9337j = null;
    }

    protected void a0(List<androidx.camera.core.impl.w> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f9344q = list.get(0);
        if (list.size() > 1) {
            this.f9345r = list.get(1);
        }
        Iterator<androidx.camera.core.impl.w> it = list.iterator();
        while (it.hasNext()) {
            for (DeferrableSurface deferrableSurface : it.next().p()) {
                if (deferrableSurface.g() == null) {
                    deferrableSurface.p(getClass());
                }
            }
        }
    }

    protected void b(w.b bVar, androidx.camera.core.impl.x xVar) {
        if (!androidx.camera.core.impl.x.f4032a.equals(xVar.c())) {
            bVar.s(xVar.c());
            return;
        }
        synchronized (this.f9330c) {
            try {
                List listC = ((i1.e0) n7.g.g(this.f9340m)).m().k().c(AeFpsRangeQuirk.class);
                boolean z11 = true;
                if (listC.size() > 1) {
                    z11 = false;
                }
                n7.g.b(z11, "There should not have more than one AeFpsRangeQuirk.");
                if (!listC.isEmpty()) {
                    bVar.s(((AeFpsRangeQuirk) listC.get(0)).a());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b0(androidx.camera.core.impl.x xVar, androidx.camera.core.impl.x xVar2) {
        this.f9336i = S(xVar, xVar2);
    }

    public void c0(androidx.camera.core.impl.k kVar) {
        this.f9336i = R(kVar);
    }

    public final void d(i1.e0 e0Var, i1.e0 e0Var2, androidx.camera.core.impl.d0<?> d0Var, androidx.camera.core.impl.d0<?> d0Var2) {
        synchronized (this.f9330c) {
            try {
                this.f9340m = e0Var;
                this.f9341n = e0Var2;
                a(e0Var);
                if (e0Var2 != null) {
                    a(e0Var2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f9332e = d0Var;
        this.f9337j = d0Var2;
        this.f9335h = H(e0Var.m(), this.f9332e, this.f9337j);
        M();
    }

    public androidx.camera.core.impl.d0<?> e() {
        return this.f9333f;
    }

    protected int f() {
        return ((androidx.camera.core.impl.q) this.f9335h).v(-1);
    }

    public androidx.camera.core.impl.x g() {
        return this.f9336i;
    }

    public Size h() {
        androidx.camera.core.impl.x xVar = this.f9336i;
        if (xVar != null) {
            return xVar.f();
        }
        return null;
    }

    public i1.e0 i() {
        i1.e0 e0Var;
        synchronized (this.f9330c) {
            e0Var = this.f9340m;
        }
        return e0Var;
    }

    protected CameraControlInternal j() {
        synchronized (this.f9330c) {
            try {
                i1.e0 e0Var = this.f9340m;
                if (e0Var == null) {
                    return CameraControlInternal.f3875a;
                }
                return e0Var.h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected String k() {
        return ((i1.e0) n7.g.h(i(), "No camera attached to use case: " + this)).m().f();
    }

    public androidx.camera.core.impl.d0<?> l() {
        return this.f9335h;
    }

    public abstract androidx.camera.core.impl.d0<?> m(boolean z11, androidx.camera.core.impl.e0 e0Var);

    public j n() {
        return this.f9342o;
    }

    public Set<d1.b> o() {
        return this.f9334g;
    }

    public int p() {
        return this.f9335h.o();
    }

    protected int q() {
        return ((androidx.camera.core.impl.q) this.f9335h).g0(-1);
    }

    public String r() {
        String strW = this.f9335h.w("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strW);
        return strW;
    }

    public String s() {
        return this.f9343p;
    }

    protected int t(i1.e0 e0Var) {
        return u(e0Var, false);
    }

    protected int u(i1.e0 e0Var, boolean z11) {
        int iR = e0Var.m().r(C());
        return (e0Var.q() || !z11) ? iR : j1.w.u(-iR);
    }

    public i1.e0 v() {
        i1.e0 e0Var;
        synchronized (this.f9330c) {
            e0Var = this.f9341n;
        }
        return e0Var;
    }

    protected String w() {
        if (v() == null) {
            return null;
        }
        return v().m().f();
    }

    public androidx.camera.core.impl.w x() {
        return this.f9345r;
    }

    public Matrix y() {
        return this.f9339l;
    }

    public androidx.camera.core.impl.w z() {
        return this.f9344q;
    }

    public void M() {
    }

    public void N() {
    }

    public void T() {
    }

    protected androidx.camera.core.impl.x S(androidx.camera.core.impl.x xVar, androidx.camera.core.impl.x xVar2) {
        return xVar;
    }
}
