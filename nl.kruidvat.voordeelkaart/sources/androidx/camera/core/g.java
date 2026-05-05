package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import b1.a2;
import b1.f0;
import b1.i0;
import b1.y0;
import i1.h1;
import j1.v;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import u1.c;

/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a2 {
    public static final d B = new d();
    private static final Boolean C = null;
    private w.c A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f3848s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    j f3849t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Executor f3850u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f3851v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Rect f3852w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Matrix f3853x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    w.b f3854y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeferrableSurface f3855z;

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public interface a {
        default Size a() {
            return null;
        }

        void b(o oVar);
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class c implements d0.b<g, androidx.camera.core.impl.n, c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.s f3856a;

        public c() {
            this(androidx.camera.core.impl.s.k0());
        }

        static c d(androidx.camera.core.impl.k kVar) {
            return new c(androidx.camera.core.impl.s.l0(kVar));
        }

        @Override // b1.g0
        public androidx.camera.core.impl.r a() {
            return this.f3856a;
        }

        public g c() {
            androidx.camera.core.impl.n nVarB = b();
            androidx.camera.core.impl.q.z(nVarB);
            return new g(nVarB);
        }

        @Override // androidx.camera.core.impl.d0.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.n b() {
            return new androidx.camera.core.impl.n(androidx.camera.core.impl.t.j0(this.f3856a));
        }

        public c f(e0.b bVar) {
            a().t(d0.G, bVar);
            return this;
        }

        public c g(Size size) {
            a().t(androidx.camera.core.impl.q.f3998r, size);
            return this;
        }

        public c h(f0 f0Var) {
            if (!Objects.equals(f0.f9409d, f0Var)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            a().t(androidx.camera.core.impl.p.f3992l, f0Var);
            return this;
        }

        public c i(u1.c cVar) {
            a().t(androidx.camera.core.impl.q.f4001u, cVar);
            return this;
        }

        public c j(int i11) {
            a().t(d0.A, Integer.valueOf(i11));
            return this;
        }

        @Deprecated
        public c k(int i11) {
            if (i11 == -1) {
                i11 = 0;
            }
            a().t(androidx.camera.core.impl.q.f3993m, Integer.valueOf(i11));
            return this;
        }

        public c l(Class<g> cls) {
            a().t(m1.n.N, cls);
            if (a().g(m1.n.M, null) == null) {
                m(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c m(String str) {
            a().t(m1.n.M, str);
            return this;
        }

        private c(androidx.camera.core.impl.s sVar) {
            this.f3856a = sVar;
            Class cls = (Class) sVar.g(m1.n.N, null);
            if (cls == null || cls.equals(g.class)) {
                f(e0.b.IMAGE_ANALYSIS);
                l(g.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Size f3857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f0 f3858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final u1.c f3859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final androidx.camera.core.impl.n f3860d;

        static {
            Size size = new Size(640, 480);
            f3857a = size;
            f0 f0Var = f0.f9409d;
            f3858b = f0Var;
            u1.c cVarA = new c.a().d(u1.a.f74953c).f(new u1.d(q1.c.f62309c, 1)).a();
            f3859c = cVarA;
            f3860d = new c().g(size).j(1).k(0).i(cVarA).h(f0Var).b();
        }

        public androidx.camera.core.impl.n a() {
            return f3860d;
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    g(androidx.camera.core.impl.n nVar) {
        super(nVar);
        this.f3848s = new Object();
    }

    public static /* synthetic */ void d0(r rVar, r rVar2) {
        rVar.l();
        if (rVar2 != null) {
            rVar2.l();
        }
    }

    public static /* synthetic */ void e0(g gVar, j jVar, w wVar, w.g gVar2) {
        if (gVar.i() == null) {
            return;
        }
        gVar.h0();
        jVar.f();
        w.b bVarI0 = gVar.i0(gVar.k(), (androidx.camera.core.impl.n) gVar.l(), (x) n7.g.g(gVar.g()));
        gVar.f3854y = bVarI0;
        gVar.a0(i0.a(new Object[]{bVarI0.p()}));
        gVar.K();
    }

    public static /* synthetic */ List g0(Size size, List list, int i11) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private boolean n0(i1.e0 e0Var) {
        return o0() && t(e0Var) % 180 != 0;
    }

    private void p0() {
        a aVar;
        synchronized (this.f3848s) {
            try {
                androidx.camera.core.impl.n nVar = (androidx.camera.core.impl.n) l();
                if (nVar.h0(0) == 1) {
                    this.f3849t = new k();
                } else {
                    this.f3849t = new l(nVar.d0(k1.a.b()));
                }
                this.f3849t.q(m0());
                this.f3849t.r(o0());
                i1.e0 e0VarI = i();
                Boolean boolL0 = l0();
                boolean zA = e0VarI != null ? e0VarI.m().k().a(OnePixelShiftQuirk.class) : false;
                j jVar = this.f3849t;
                if (boolL0 != null) {
                    zA = boolL0.booleanValue();
                }
                jVar.p(zA);
                if (e0VarI != null) {
                    this.f3849t.t(t(e0VarI));
                }
                Rect rect = this.f3852w;
                if (rect != null) {
                    this.f3849t.v(rect);
                }
                Matrix matrix = this.f3853x;
                if (matrix != null) {
                    this.f3849t.u(matrix);
                }
                Executor executor = this.f3850u;
                if (executor != null && (aVar = this.f3851v) != null) {
                    this.f3849t.o(executor, aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void r0() {
        synchronized (this.f3848s) {
            try {
                i1.e0 e0VarI = i();
                if (e0VarI != null) {
                    this.f3849t.t(t(e0VarI));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // b1.a2
    public d0.b<?, ?, ?> D(androidx.camera.core.impl.k kVar) {
        return c.d(kVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b1.a2
    protected d0<?> O(i1.d0 d0Var, d0.b<?, ?, ?> bVar) {
        final Size sizeA;
        synchronized (this.f3848s) {
            try {
                a aVar = this.f3851v;
                sizeA = aVar != null ? aVar.a() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (sizeA == null) {
            return bVar.b();
        }
        if (d0Var.r(((Integer) bVar.a().g(androidx.camera.core.impl.q.f3994n, 0)).intValue()) % 180 == 90) {
            sizeA = new Size(sizeA.getHeight(), sizeA.getWidth());
        }
        d0 d0VarB = bVar.b();
        k.a<Size> aVar2 = androidx.camera.core.impl.q.f3997q;
        if (!d0VarB.b(aVar2)) {
            bVar.a().t(aVar2, sizeA);
        }
        d0 d0VarB2 = bVar.b();
        k.a aVar3 = androidx.camera.core.impl.q.f4001u;
        if (d0VarB2.b(aVar3)) {
            u1.c cVar = (u1.c) e().g(aVar3, null);
            c.a aVar4 = cVar == null ? new c.a() : c.a.b(cVar);
            if (cVar == null || cVar.d() == null) {
                aVar4.f(new u1.d(sizeA, 1));
            }
            if (cVar == null) {
                aVar4.e(new u1.b() { // from class: b1.j0
                    @Override // u1.b
                    public final List a(List list, int i11) {
                        return androidx.camera.core.g.g0(sizeA, list, i11);
                    }
                });
            }
            bVar.a().t(aVar3, aVar4.a());
        }
        return bVar.b();
    }

    @Override // b1.a2
    protected x R(androidx.camera.core.impl.k kVar) {
        this.f3854y.g(kVar);
        a0(i0.a(new Object[]{this.f3854y.p()}));
        return g().i().d(kVar).a();
    }

    @Override // b1.a2
    protected x S(x xVar, x xVar2) {
        y0.a("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + xVar + ", secondaryStreamSpec " + xVar2);
        w.b bVarI0 = i0(k(), (androidx.camera.core.impl.n) l(), xVar);
        this.f3854y = bVarI0;
        a0(i0.a(new Object[]{bVarI0.p()}));
        return xVar;
    }

    @Override // b1.a2
    public void T() {
        h0();
        synchronized (this.f3848s) {
            this.f3849t.i();
            this.f3849t = null;
        }
    }

    @Override // b1.a2
    public void X(Matrix matrix) {
        super.X(matrix);
        synchronized (this.f3848s) {
            try {
                j jVar = this.f3849t;
                if (jVar != null) {
                    jVar.u(matrix);
                }
                this.f3853x = matrix;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // b1.a2
    public void Y(Rect rect) {
        super.Y(rect);
        synchronized (this.f3848s) {
            try {
                j jVar = this.f3849t;
                if (jVar != null) {
                    jVar.v(rect);
                }
                this.f3852w = rect;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void h0() {
        v.b();
        w.c cVar = this.A;
        if (cVar != null) {
            cVar.b();
            this.A = null;
        }
        DeferrableSurface deferrableSurface = this.f3855z;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f3855z = null;
        }
    }

    w.b i0(String str, androidx.camera.core.impl.n nVar, x xVar) {
        final j jVar;
        v.b();
        Size sizeF = xVar.f();
        Executor executor = (Executor) n7.g.g(nVar.d0(k1.a.b()));
        boolean z11 = true;
        int iK0 = j0() == 1 ? k0() : 4;
        final r rVar = nVar.j0() != null ? new r(nVar.j0().a(sizeF.getWidth(), sizeF.getHeight(), p(), iK0, 0L)) : new r(p.a(sizeF.getWidth(), sizeF.getHeight(), p(), iK0));
        synchronized (this.f3848s) {
            p0();
            jVar = this.f3849t;
        }
        boolean zN0 = i() != null ? n0(i()) : false;
        int height = zN0 ? sizeF.getHeight() : sizeF.getWidth();
        int width = zN0 ? sizeF.getWidth() : sizeF.getHeight();
        int i11 = m0() == 2 ? 1 : 35;
        boolean z12 = p() == 35 && m0() == 2;
        boolean z13 = p() == 35 && m0() == 3;
        if (p() != 35 || ((i() == null || t(i()) == 0) && !Boolean.TRUE.equals(l0()))) {
            z11 = false;
        }
        final r rVar2 = (z12 || (z11 && !z13)) ? new r(p.a(height, width, i11, rVar.g())) : null;
        if (rVar2 != null) {
            jVar.s(rVar2);
        }
        r0();
        rVar.h(jVar, executor);
        w.b bVarQ = w.b.q(nVar, xVar.f());
        if (xVar.d() != null) {
            bVarQ.g(xVar.d());
        }
        DeferrableSurface deferrableSurface = this.f3855z;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        h1 h1Var = new h1(rVar.getSurface(), sizeF, p());
        this.f3855z = h1Var;
        h1Var.k().h(new Runnable() { // from class: b1.k0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.camera.core.g.d0(rVar, rVar2);
            }
        }, k1.a.d());
        bVarQ.x(xVar.g());
        b(bVarQ, xVar);
        bVarQ.n(this.f3855z, xVar.b(), null, -1);
        w.c cVar = this.A;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: androidx.camera.core.f
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                g.e0(this.f3846a, jVar, wVar, gVar);
            }
        });
        this.A = cVar2;
        bVarQ.r(cVar2);
        return bVarQ;
    }

    public int j0() {
        return ((androidx.camera.core.impl.n) l()).h0(0);
    }

    public int k0() {
        return ((androidx.camera.core.impl.n) l()).i0(6);
    }

    public Boolean l0() {
        return ((androidx.camera.core.impl.n) l()).k0(C);
    }

    @Override // b1.a2
    public d0<?> m(boolean z11, e0 e0Var) {
        d dVar = B;
        androidx.camera.core.impl.k kVarA = e0Var.a(dVar.a().W(), 1);
        if (z11) {
            kVarA = androidx.camera.core.impl.k.X(kVarA, dVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return D(kVarA).b();
    }

    public int m0() {
        return ((androidx.camera.core.impl.n) l()).l0(1);
    }

    public boolean o0() {
        return ((androidx.camera.core.impl.n) l()).m0(Boolean.FALSE).booleanValue();
    }

    public void q0(Executor executor, final a aVar) {
        synchronized (this.f3848s) {
            try {
                j jVar = this.f3849t;
                if (jVar != null) {
                    jVar.o(executor, new a() { // from class: b1.l0
                        @Override // androidx.camera.core.g.a
                        public final void b(androidx.camera.core.o oVar) {
                            aVar.b(oVar);
                        }
                    });
                }
                if (this.f3851v == null) {
                    I();
                }
                this.f3850u = executor;
                this.f3851v = aVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return "ImageAnalysis:" + r();
    }
}
