package h1;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.e;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.core.util.Consumer;
import h1.b1;
import h1.u0;
import h1.x;
import i1.g1;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: classes.dex */
class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.camera.core.r f33551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    androidx.camera.core.r f33552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.camera.core.r f33553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u0.a f33554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f33555f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    v0 f33550a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j0 f33556g = null;

    /* JADX INFO: compiled from: CaptureNode.java */
    class a extends i1.l {
        a() {
        }

        public static /* synthetic */ void f(a aVar) {
            v0 v0Var = x.this.f33550a;
            if (v0Var != null) {
                v0Var.p();
            }
        }

        public static /* synthetic */ void g(a aVar, int i11) {
            v0 v0Var = x.this.f33550a;
            if (v0Var != null) {
                v0Var.o(i11);
            }
        }

        @Override // i1.l
        public void d(int i11, final int i12) {
            k1.a.d().execute(new Runnable() { // from class: h1.v
                @Override // java.lang.Runnable
                public final void run() {
                    x.a.g(this.f33533a, i12);
                }
            });
        }

        @Override // i1.l
        public void e(int i11) {
            k1.a.d().execute(new Runnable() { // from class: h1.w
                @Override // java.lang.Runnable
                public final void run() {
                    x.a.f(this.f33548a);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CaptureNode.java */
    static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i1.l f33561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DeferrableSurface f33562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DeferrableSurface f33563d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i1.l f33560a = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DeferrableSurface f33564e = null;

        /* JADX INFO: compiled from: CaptureNode.java */
        class a extends i1.l {
            a() {
            }
        }

        c() {
        }

        static c n(Size size, int i11, List<Integer> list, boolean z11, b1.v0 v0Var, k0 k0Var) {
            return new h1.b(size, i11, list, z11, v0Var, k0Var, new r1.u(), new r1.u());
        }

        i1.l a() {
            return this.f33560a;
        }

        abstract r1.u<b1.a> b();

        abstract b1.v0 c();

        abstract int d();

        abstract List<Integer> e();

        abstract k0 f();

        DeferrableSurface g() {
            return this.f33564e;
        }

        abstract r1.u<v0> h();

        i1.l i() {
            return this.f33561b;
        }

        DeferrableSurface j() {
            return this.f33563d;
        }

        abstract Size k();

        DeferrableSurface l() {
            DeferrableSurface deferrableSurface = this.f33562c;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        abstract boolean m();

        void o(i1.l lVar) {
            this.f33560a = lVar;
        }

        void p(Surface surface, Size size, int i11) {
            this.f33564e = new i1.h1(surface, size, i11);
        }

        void q(i1.l lVar) {
            this.f33561b = lVar;
        }

        void r(Surface surface) {
            n7.g.j(this.f33563d == null, "The secondary surface is already set.");
            this.f33563d = new i1.h1(surface, k(), d());
        }

        void s(Surface surface) {
            n7.g.j(this.f33562c == null, "The surface is already set.");
            this.f33562c = new i1.h1(surface, k(), d());
        }
    }

    x() {
    }

    public static /* synthetic */ void a(x xVar, i1.g1 g1Var) {
        xVar.getClass();
        try {
            androidx.camera.core.o oVarA = g1Var.a();
            if (oVarA != null) {
                xVar.k(oVarA);
                return;
            }
            v0 v0Var = xVar.f33550a;
            if (v0Var != null) {
                xVar.p(b1.a.c(v0Var.e(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e11) {
            v0 v0Var2 = xVar.f33550a;
            if (v0Var2 != null) {
                xVar.p(b1.a.c(v0Var2.e(), new ImageCaptureException(2, "Failed to acquire latest image", e11)));
            }
        }
    }

    public static /* synthetic */ void b(x xVar, v0 v0Var) {
        xVar.l(v0Var);
        xVar.f33556g.j(v0Var);
    }

    public static /* synthetic */ void d(androidx.camera.core.r rVar) {
        if (rVar != null) {
            rVar.l();
        }
    }

    public static /* synthetic */ void e(x xVar, i1.g1 g1Var) {
        xVar.getClass();
        try {
            androidx.camera.core.o oVarA = g1Var.a();
            if (oVarA != null) {
                xVar.m(oVarA);
            }
        } catch (IllegalStateException e11) {
            b1.y0.d("CaptureNode", "Failed to acquire latest image of postview", e11);
        }
    }

    public static /* synthetic */ void f(androidx.camera.core.r rVar) {
        if (rVar != null) {
            rVar.l();
        }
    }

    private static i1.g1 h(b1.v0 v0Var, int i11, int i12, int i13) {
        return v0Var != null ? v0Var.a(i11, i12, i13, 4, 0L) : androidx.camera.core.p.a(i11, i12, i13, 4);
    }

    private void j(androidx.camera.core.o oVar) {
        v0 v0Var;
        v0 v0Var2;
        j1.v.b();
        u0.a aVar = this.f33554e;
        Objects.requireNonNull(aVar);
        aVar.a().accept(u0.b.c(this.f33550a, oVar));
        v0 v0Var3 = this.f33550a;
        c cVar = this.f33555f;
        boolean z11 = cVar != null && cVar.e().size() > 1;
        if (z11 && (v0Var2 = this.f33550a) != null) {
            v0Var2.k().t(oVar.getFormat(), true);
        }
        if (!z11 || ((v0Var = this.f33550a) != null && v0Var.k().r())) {
            this.f33550a = null;
        }
        v0Var3.s();
    }

    private void m(androidx.camera.core.o oVar) {
        if (this.f33550a == null) {
            b1.y0.l("CaptureNode", "Postview image is closed due to request completed or aborted");
            oVar.close();
        } else {
            u0.a aVar = this.f33554e;
            Objects.requireNonNull(aVar);
            aVar.d().accept(u0.b.c(this.f33550a, oVar));
        }
    }

    private void o(c cVar, final androidx.camera.core.r rVar, final androidx.camera.core.r rVar2, final androidx.camera.core.r rVar3) {
        cVar.l().d();
        cVar.l().k().h(new Runnable() { // from class: h1.r
            @Override // java.lang.Runnable
            public final void run() {
                rVar.l();
            }
        }, k1.a.d());
        if (cVar.g() != null) {
            cVar.g().d();
            cVar.g().k().h(new Runnable() { // from class: h1.s
                @Override // java.lang.Runnable
                public final void run() {
                    x.f(rVar3);
                }
            }, k1.a.d());
        }
        if (cVar.e().size() <= 1 || cVar.j() == null) {
            return;
        }
        cVar.j().d();
        cVar.j().k().h(new Runnable() { // from class: h1.t
            @Override // java.lang.Runnable
            public final void run() {
                x.d(rVar2);
            }
        }, k1.a.d());
    }

    private void q(i1.g1 g1Var) {
        g1Var.h(new g1.a() { // from class: h1.u
            @Override // i1.g1.a
            public final void a(i1.g1 g1Var2) {
                x.a(this.f33516a, g1Var2);
            }
        }, k1.a.d());
    }

    public int i() {
        j1.v.b();
        n7.g.j(this.f33551b != null, "The ImageReader is not initialized.");
        return this.f33551b.k();
    }

    void k(androidx.camera.core.o oVar) {
        j1.v.b();
        if (this.f33550a == null) {
            b1.y0.l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + oVar);
            oVar.close();
            return;
        }
        if (((Integer) oVar.v1().c().d(this.f33550a.j())) != null) {
            j(oVar);
        } else {
            b1.y0.l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            oVar.close();
        }
    }

    void l(v0 v0Var) {
        j1.v.b();
        n7.g.j(v0Var.i().size() == 1, "only one capture stage is supported.");
        n7.g.j(i() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f33550a = v0Var;
        l1.n.j(v0Var.a(), new b(v0Var), k1.a.a());
    }

    public void n() {
        j1.v.b();
        c cVar = this.f33555f;
        Objects.requireNonNull(cVar);
        androidx.camera.core.r rVar = this.f33551b;
        Objects.requireNonNull(rVar);
        o(cVar, rVar, this.f33552c, this.f33553d);
    }

    void p(b1.a aVar) {
        j1.v.b();
        v0 v0Var = this.f33550a;
        if (v0Var == null || v0Var.e() != aVar.b()) {
            return;
        }
        this.f33550a.n(aVar.a());
    }

    public void r(e.a aVar) {
        j1.v.b();
        n7.g.j(this.f33551b != null, "The ImageReader is not initialized.");
        this.f33551b.m(aVar);
    }

    public u0.a s(c cVar) {
        Consumer<v0> consumer;
        i1.g1 g1Var;
        androidx.camera.core.q qVar;
        i1.g1 g1Var2;
        n7.g.j(this.f33555f == null && this.f33551b == null, "CaptureNode does not support recreation yet.");
        this.f33555f = cVar;
        Size sizeK = cVar.k();
        int iD = cVar.d();
        boolean zM = cVar.m();
        i1.l aVar = new a();
        boolean z11 = cVar.e().size() > 1;
        i1.l lVarB = null;
        if (zM || cVar.c() != null) {
            j0 j0Var = new j0(h(cVar.c(), sizeK.getWidth(), sizeK.getHeight(), iD));
            this.f33556g = j0Var;
            consumer = new Consumer() { // from class: h1.o
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    x.b(this.f33498a, (v0) obj);
                }
            };
            g1Var = j0Var;
            qVar = null;
        } else {
            if (z11) {
                androidx.camera.core.q qVar2 = new androidx.camera.core.q(sizeK.getWidth(), sizeK.getHeight(), 256, 4);
                i1.l lVarB2 = i1.m.b(aVar, qVar2.o());
                qVar = new androidx.camera.core.q(sizeK.getWidth(), sizeK.getHeight(), 32, 4);
                i1.l[] lVarArr = {aVar, qVar.o()};
                aVar = lVarB2;
                lVarB = i1.m.b(lVarArr);
                g1Var2 = qVar2;
            } else {
                androidx.camera.core.q qVar3 = new androidx.camera.core.q(sizeK.getWidth(), sizeK.getHeight(), iD, 4);
                aVar = i1.m.b(aVar, qVar3.o());
                g1Var2 = qVar3;
                qVar = null;
            }
            consumer = new Consumer() { // from class: h1.n
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    this.f33496a.l((v0) obj);
                }
            };
            g1Var = g1Var2;
        }
        cVar.o(aVar);
        if (z11 && lVarB != null) {
            cVar.q(lVarB);
        }
        Surface surface = g1Var.getSurface();
        Objects.requireNonNull(surface);
        cVar.s(surface);
        this.f33551b = new androidx.camera.core.r(g1Var);
        q(g1Var);
        k0 k0VarF = cVar.f();
        if (k0VarF != null) {
            i1.g1 g1VarH = h(cVar.c(), k0VarF.c().getWidth(), k0VarF.c().getHeight(), k0VarF.b());
            g1VarH.h(new g1.a() { // from class: h1.p
                @Override // i1.g1.a
                public final void a(i1.g1 g1Var3) {
                    x.e(this.f33501a, g1Var3);
                }
            }, k1.a.d());
            this.f33553d = new androidx.camera.core.r(g1VarH);
            cVar.p(g1VarH.getSurface(), k0VarF.c(), k0VarF.b());
        }
        if (z11 && qVar != null) {
            cVar.r(qVar.getSurface());
            this.f33552c = new androidx.camera.core.r(qVar);
            q(qVar);
        }
        cVar.h().a(consumer);
        cVar.b().a(new Consumer() { // from class: h1.q
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f33504a.p((b1.a) obj);
            }
        });
        u0.a aVarE = u0.a.e(cVar.d(), cVar.e());
        this.f33554e = aVarE;
        return aVarE;
    }

    /* JADX INFO: compiled from: CaptureNode.java */
    class b implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v0 f33558a;

        b(v0 v0Var) {
            this.f33558a = v0Var;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            j1.v.b();
            if (this.f33558a == x.this.f33550a) {
                b1.y0.l("CaptureNode", "request aborted, id=" + x.this.f33550a.e());
                if (x.this.f33556g != null) {
                    x.this.f33556g.k();
                }
                x.this.f33550a = null;
            }
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
        }
    }
}
