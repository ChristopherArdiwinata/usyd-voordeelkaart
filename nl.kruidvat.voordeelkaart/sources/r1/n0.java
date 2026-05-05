package r1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.n1;
import b1.z1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import r1.n0;

/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: classes.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f64322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f64323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f64324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f64325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f64326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.camera.core.impl.x f64327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f64328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64329i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private z1 f64331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f64332l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f64330j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Runnable> f64333m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f64334n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<Consumer<z1.h>> f64335o = new ArrayList();

    /* JADX INFO: compiled from: SurfaceEdge.java */
    static class a extends DeferrableSurface {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final com.google.common.util.concurrent.f<Surface> f64336o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        c.a<Surface> f64337p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private DeferrableSurface f64338q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private q0 f64339r;

        a(Size size, int i11) {
            super(size, i11);
            this.f64336o = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: r1.l0
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return n0.a.r(this.f64317a, aVar);
                }
            });
        }

        public static /* synthetic */ void q(a aVar) {
            q0 q0Var = aVar.f64339r;
            if (q0Var != null) {
                q0Var.u();
            }
            if (aVar.f64338q == null) {
                aVar.f64337p.d();
            }
            aVar.f64338q = null;
        }

        public static /* synthetic */ Object r(a aVar, c.a aVar2) {
            aVar.f64337p = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public void d() {
            super.d();
            j1.v.e(new Runnable() { // from class: r1.k0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.a.q(this.f64314a);
                }
            });
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> o() {
            return this.f64336o;
        }

        boolean s() {
            j1.v.b();
            return this.f64338q == null && !m();
        }

        public void t(q0 q0Var) {
            n7.g.j(this.f64339r == null, "Consumer can only be linked once.");
            this.f64339r = q0Var;
        }

        public boolean u(final DeferrableSurface deferrableSurface, Runnable runnable) throws DeferrableSurface.SurfaceClosedException {
            j1.v.b();
            n7.g.g(deferrableSurface);
            DeferrableSurface deferrableSurface2 = this.f64338q;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            n7.g.j(deferrableSurface2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            n7.g.b(h().equals(deferrableSurface.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), deferrableSurface.h()));
            n7.g.b(i() == deferrableSurface.i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(deferrableSurface.i())));
            n7.g.j(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f64338q = deferrableSurface;
            l1.n.t(deferrableSurface.j(), this.f64337p);
            deferrableSurface.l();
            k().h(new Runnable() { // from class: r1.m0
                @Override // java.lang.Runnable
                public final void run() {
                    deferrableSurface.e();
                }
            }, k1.a.a());
            deferrableSurface.f().h(runnable, k1.a.d());
            return true;
        }
    }

    public n0(int i11, int i12, androidx.camera.core.impl.x xVar, Matrix matrix, boolean z11, Rect rect, int i13, int i14, boolean z12) {
        this.f64326f = i11;
        this.f64321a = i12;
        this.f64327g = xVar;
        this.f64322b = matrix;
        this.f64323c = z11;
        this.f64324d = rect;
        this.f64329i = i13;
        this.f64328h = i14;
        this.f64325e = z12;
        this.f64332l = new a(xVar.f(), i12);
    }

    public static /* synthetic */ void a(final n0 n0Var) {
        n0Var.getClass();
        k1.a.d().execute(new Runnable() { // from class: r1.i0
            @Override // java.lang.Runnable
            public final void run() {
                n0.b(this.f64309a);
            }
        });
    }

    public static /* synthetic */ void b(n0 n0Var) {
        if (n0Var.f64334n) {
            return;
        }
        n0Var.v();
    }

    public static /* synthetic */ void c(n0 n0Var, int i11, int i12) {
        boolean z11;
        boolean z12 = true;
        if (n0Var.f64329i != i11) {
            n0Var.f64329i = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        if (n0Var.f64328h != i12) {
            n0Var.f64328h = i12;
        } else {
            z12 = z11;
        }
        if (z12) {
            n0Var.x();
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f d(n0 n0Var, final a aVar, int i11, n1.a aVar2, n1.a aVar3, Surface surface) {
        n0Var.getClass();
        n7.g.g(surface);
        try {
            aVar.l();
            q0 q0Var = new q0(surface, n0Var.t(), i11, n0Var.f64327g.f(), aVar2, aVar3, n0Var.f64322b);
            q0Var.s().h(new Runnable() { // from class: r1.j0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.e();
                }
            }, k1.a.a());
            aVar.t(q0Var);
            return l1.n.p(q0Var);
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            return l1.n.n(e11);
        }
    }

    private void g() {
        n7.g.j(!this.f64330j, "Consumer can only be linked once.");
        this.f64330j = true;
    }

    private void h() {
        n7.g.j(!this.f64334n, "Edge is already closed.");
    }

    private void x() {
        j1.v.b();
        z1.h hVarG = z1.h.g(this.f64324d, this.f64329i, this.f64328h, u(), this.f64322b, this.f64325e);
        z1 z1Var = this.f64331k;
        if (z1Var != null) {
            z1Var.v(hVarG);
        }
        Iterator<Consumer<z1.h>> it = this.f64335o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarG);
        }
    }

    public void e(Runnable runnable) {
        j1.v.b();
        h();
        this.f64333m.add(runnable);
    }

    public void f(Consumer<z1.h> consumer) {
        n7.g.g(consumer);
        this.f64335o.add(consumer);
    }

    public final void i() {
        j1.v.b();
        this.f64332l.d();
        this.f64334n = true;
        this.f64335o.clear();
        this.f64333m.clear();
    }

    public com.google.common.util.concurrent.f<n1> j(final int i11, final n1.a aVar, final n1.a aVar2) {
        j1.v.b();
        h();
        g();
        final a aVar3 = this.f64332l;
        return l1.n.y(aVar3.j(), new l1.a() { // from class: r1.g0
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return n0.d(this.f64298a, aVar3, i11, aVar, aVar2, (Surface) obj);
            }
        }, k1.a.d());
    }

    public z1 k(i1.e0 e0Var) {
        return l(e0Var, true);
    }

    public z1 l(i1.e0 e0Var, boolean z11) {
        j1.v.b();
        h();
        z1 z1Var = new z1(this.f64327g.f(), e0Var, z11, this.f64327g.b(), this.f64327g.g(), this.f64327g.c(), new Runnable() { // from class: r1.d0
            @Override // java.lang.Runnable
            public final void run() {
                n0.a(this.f64289a);
            }
        });
        try {
            final DeferrableSurface deferrableSurfaceN = z1Var.n();
            a aVar = this.f64332l;
            Objects.requireNonNull(aVar);
            if (aVar.u(deferrableSurfaceN, new e0(aVar))) {
                com.google.common.util.concurrent.f<Void> fVarK = aVar.k();
                Objects.requireNonNull(deferrableSurfaceN);
                fVarK.h(new Runnable() { // from class: r1.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        deferrableSurfaceN.d();
                    }
                }, k1.a.a());
            }
            this.f64331k = z1Var;
            x();
            return z1Var;
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            throw new AssertionError("Surface is somehow already closed", e11);
        } catch (RuntimeException e12) {
            z1Var.w();
            throw e12;
        }
    }

    public final void m() {
        j1.v.b();
        h();
        this.f64332l.d();
    }

    public Rect n() {
        return this.f64324d;
    }

    public DeferrableSurface o() {
        j1.v.b();
        h();
        g();
        return this.f64332l;
    }

    public int p() {
        return this.f64321a;
    }

    public int q() {
        return this.f64329i;
    }

    public Matrix r() {
        return this.f64322b;
    }

    public androidx.camera.core.impl.x s() {
        return this.f64327g;
    }

    public int t() {
        return this.f64326f;
    }

    public String toString() {
        return "SurfaceEdge{targets=" + this.f64326f + ", format=" + this.f64321a + ", resolution=" + this.f64327g.f() + ", cropRect=" + this.f64324d + ", rotationDegrees=" + this.f64329i + ", mirroring=" + this.f64325e + ", sensorToBufferTransform= " + this.f64322b + ", rotationInTransform= " + j1.w.g(this.f64322b) + ", isMirrorInTransform= " + j1.w.l(this.f64322b) + ", isClosed=" + this.f64334n + '}';
    }

    public boolean u() {
        return this.f64323c;
    }

    public void v() {
        j1.v.b();
        h();
        if (this.f64332l.s()) {
            return;
        }
        this.f64330j = false;
        this.f64332l.d();
        this.f64332l = new a(this.f64327g.f(), this.f64321a);
        Iterator<Runnable> it = this.f64333m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public boolean w() {
        return this.f64325e;
    }

    public void y(DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        j1.v.b();
        h();
        a aVar = this.f64332l;
        Objects.requireNonNull(aVar);
        aVar.u(deferrableSurface, new e0(aVar));
    }

    public void z(final int i11, final int i12) {
        j1.v.e(new Runnable() { // from class: r1.h0
            @Override // java.lang.Runnable
            public final void run() {
                n0.c(this.f64305a, i11, i12);
            }
        });
    }
}
