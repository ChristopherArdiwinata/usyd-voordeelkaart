package b1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import r1.v0;
import u1.c;

/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends a2 {
    public static final b A = new b();
    private static final Executor B = k1.a.d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f9421s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Executor f9422t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    w.b f9423u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeferrableSurface f9424v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r1.n0 f9425w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    z1 f9426x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r1.v0 f9427y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private w.c f9428z;

    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements d0.b<g1, androidx.camera.core.impl.u, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.s f9429a;

        public a() {
            this(androidx.camera.core.impl.s.k0());
        }

        static a d(androidx.camera.core.impl.k kVar) {
            return new a(androidx.camera.core.impl.s.l0(kVar));
        }

        @Override // b1.g0
        public androidx.camera.core.impl.r a() {
            return this.f9429a;
        }

        public g1 c() {
            androidx.camera.core.impl.u uVarB = b();
            androidx.camera.core.impl.q.z(uVarB);
            return new g1(uVarB);
        }

        @Override // androidx.camera.core.impl.d0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.u b() {
            return new androidx.camera.core.impl.u(androidx.camera.core.impl.t.j0(this.f9429a));
        }

        public a f(e0.b bVar) {
            a().t(androidx.camera.core.impl.d0.G, bVar);
            return this;
        }

        public a g(f0 f0Var) {
            a().t(androidx.camera.core.impl.p.f3992l, f0Var);
            return this;
        }

        public a h(boolean z11) {
            a().t(androidx.camera.core.impl.d0.F, Boolean.valueOf(z11));
            return this;
        }

        public a i(u1.c cVar) {
            a().t(androidx.camera.core.impl.q.f4001u, cVar);
            return this;
        }

        public a j(int i11) {
            a().t(androidx.camera.core.impl.d0.A, Integer.valueOf(i11));
            return this;
        }

        @Deprecated
        public a k(int i11) {
            if (i11 == -1) {
                i11 = 0;
            }
            a().t(androidx.camera.core.impl.q.f3993m, Integer.valueOf(i11));
            return this;
        }

        public a l(Class<g1> cls) {
            a().t(m1.n.N, cls);
            if (a().g(m1.n.M, null) == null) {
                m(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a m(String str) {
            a().t(m1.n.M, str);
            return this;
        }

        private a(androidx.camera.core.impl.s sVar) {
            this.f9429a = sVar;
            Class cls = (Class) sVar.g(m1.n.N, null);
            if (cls != null && !cls.equals(g1.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            f(e0.b.PREVIEW);
            l(g1.class);
            k.a<Integer> aVar = androidx.camera.core.impl.q.f3996p;
            if (((Integer) sVar.g(aVar, -1)).intValue() == -1) {
                sVar.t(aVar, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final u1.c f9430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final androidx.camera.core.impl.u f9431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f0 f9432c;

        static {
            u1.c cVarA = new c.a().d(u1.a.f74953c).f(u1.d.f74965c).a();
            f9430a = cVarA;
            f0 f0Var = f0.f9408c;
            f9432c = f0Var;
            f9431b = new a().j(2).k(0).i(cVarA).h(true).g(f0Var).b();
        }

        public androidx.camera.core.impl.u a() {
            return f9431b;
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void a(z1 z1Var);
    }

    g1(androidx.camera.core.impl.u uVar) {
        super(uVar);
        this.f9422t = B;
    }

    public static /* synthetic */ void d0(g1 g1Var, androidx.camera.core.impl.w wVar, w.g gVar) {
        if (g1Var.i() == null) {
            return;
        }
        g1Var.q0((androidx.camera.core.impl.u) g1Var.l(), g1Var.g());
        g1Var.K();
    }

    private void g0(w.b bVar, androidx.camera.core.impl.x xVar) {
        if (this.f9421s != null) {
            bVar.n(this.f9424v, xVar.b(), s(), q());
        }
        w.c cVar = this.f9428z;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: b1.f1
            @Override // androidx.camera.core.impl.w.d
            public final void a(androidx.camera.core.impl.w wVar, w.g gVar) {
                g1.d0(this.f9418a, wVar, gVar);
            }
        });
        this.f9428z = cVar2;
        bVar.r(cVar2);
    }

    private void h0() {
        w.c cVar = this.f9428z;
        if (cVar != null) {
            cVar.b();
            this.f9428z = null;
        }
        DeferrableSurface deferrableSurface = this.f9424v;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f9424v = null;
        }
        r1.v0 v0Var = this.f9427y;
        if (v0Var != null) {
            v0Var.f();
            this.f9427y = null;
        }
        r1.n0 n0Var = this.f9425w;
        if (n0Var != null) {
            n0Var.i();
            this.f9425w = null;
        }
        z1 z1Var = this.f9426x;
        if (z1Var != null) {
            z1Var.l();
        }
        this.f9426x = null;
    }

    private w.b i0(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.x xVar) {
        j1.v.b();
        i1.e0 e0VarI = i();
        Objects.requireNonNull(e0VarI);
        final i1.e0 e0Var = e0VarI;
        h0();
        n7.g.i(this.f9425w == null);
        Matrix matrixY = y();
        boolean zQ = e0Var.q();
        Rect rectJ0 = j0(xVar.f());
        Objects.requireNonNull(rectJ0);
        this.f9425w = new r1.n0(1, 34, xVar, matrixY, zQ, rectJ0, u(e0Var, G(e0Var)), f(), p0(e0Var));
        j jVarN = n();
        if (jVarN != null) {
            this.f9427y = new r1.v0(e0Var, jVarN.a());
            this.f9425w.e(new Runnable() { // from class: b1.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9383a.K();
                }
            });
            t1.f fVarJ = t1.f.j(this.f9425w);
            r1.n0 n0Var = this.f9427y.j(v0.b.c(this.f9425w, Collections.singletonList(fVarJ))).get(fVarJ);
            Objects.requireNonNull(n0Var);
            n0Var.e(new Runnable() { // from class: b1.d1
                @Override // java.lang.Runnable
                public final void run() {
                    g1 g1Var = this.f9390a;
                    g1Var.k0(g1Var.f9425w, e0Var);
                }
            });
            this.f9426x = n0Var.k(e0Var);
            this.f9424v = this.f9425w.o();
        } else {
            this.f9425w.e(new Runnable() { // from class: b1.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9383a.K();
                }
            });
            z1 z1VarK = this.f9425w.k(e0Var);
            this.f9426x = z1VarK;
            this.f9424v = z1VarK.n();
        }
        if (this.f9421s != null) {
            l0();
        }
        w.b bVarQ = w.b.q(uVar, xVar.f());
        bVarQ.x(xVar.g());
        b(bVarQ, xVar);
        bVarQ.w(uVar.G());
        if (xVar.d() != null) {
            bVarQ.g(xVar.d());
        }
        g0(bVarQ, xVar);
        return bVarQ;
    }

    private Rect j0(Size size) {
        if (E() != null) {
            return E();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(r1.n0 n0Var, i1.e0 e0Var) {
        j1.v.b();
        if (e0Var == i()) {
            n0Var.v();
        }
    }

    private void l0() {
        m0();
        final c cVar = (c) n7.g.g(this.f9421s);
        final z1 z1Var = (z1) n7.g.g(this.f9426x);
        this.f9422t.execute(new Runnable() { // from class: b1.e1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(z1Var);
            }
        });
    }

    private void m0() {
        i1.e0 e0VarI = i();
        r1.n0 n0Var = this.f9425w;
        if (e0VarI == null || n0Var == null) {
            return;
        }
        n0Var.z(u(e0VarI, G(e0VarI)), f());
    }

    private boolean p0(i1.e0 e0Var) {
        return e0Var.q() && G(e0Var);
    }

    private void q0(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.x xVar) {
        w.b bVarI0 = i0(uVar, xVar);
        this.f9423u = bVarI0;
        a0(i0.a(new Object[]{bVarI0.p()}));
    }

    @Override // b1.a2
    public Set<Integer> B() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // b1.a2
    public d0.b<?, ?, ?> D(androidx.camera.core.impl.k kVar) {
        return a.d(kVar);
    }

    @Override // b1.a2
    protected androidx.camera.core.impl.d0<?> O(i1.d0 d0Var, d0.b<?, ?, ?> bVar) {
        bVar.a().t(androidx.camera.core.impl.p.f3990j, 34);
        return bVar.b();
    }

    @Override // b1.a2
    protected androidx.camera.core.impl.x R(androidx.camera.core.impl.k kVar) {
        this.f9423u.g(kVar);
        a0(i0.a(new Object[]{this.f9423u.p()}));
        return g().i().d(kVar).a();
    }

    @Override // b1.a2
    protected androidx.camera.core.impl.x S(androidx.camera.core.impl.x xVar, androidx.camera.core.impl.x xVar2) {
        y0.a("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + xVar + ", secondaryStreamSpec " + xVar2);
        q0((androidx.camera.core.impl.u) l(), xVar);
        return xVar;
    }

    @Override // b1.a2
    public void T() {
        h0();
    }

    @Override // b1.a2
    public void Y(Rect rect) {
        super.Y(rect);
        m0();
    }

    @Override // b1.a2
    public androidx.camera.core.impl.d0<?> m(boolean z11, androidx.camera.core.impl.e0 e0Var) {
        b bVar = A;
        androidx.camera.core.impl.k kVarA = e0Var.a(bVar.a().W(), 1);
        if (z11) {
            kVarA = androidx.camera.core.impl.k.X(kVarA, bVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return D(kVarA).b();
    }

    public void n0(c cVar) {
        o0(B, cVar);
    }

    public void o0(Executor executor, c cVar) {
        j1.v.b();
        if (cVar == null) {
            this.f9421s = null;
            J();
            return;
        }
        this.f9421s = cVar;
        this.f9422t = executor;
        if (h() != null) {
            q0((androidx.camera.core.impl.u) l(), g());
            K();
        }
        I();
    }

    public String toString() {
        return "Preview:" + r();
    }
}
