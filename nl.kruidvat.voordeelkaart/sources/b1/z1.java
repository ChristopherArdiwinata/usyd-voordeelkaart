package b1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import androidx.core.util.Consumer;
import b1.z1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class z1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Range<Integer> f9550q = androidx.camera.core.impl.x.f4032a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9551a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f9552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f9553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f9554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i1.e0 f9555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final com.google.common.util.concurrent.f<Surface> f9558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c.a<Surface> f9559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f9560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c.a<Void> f9561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c.a<Void> f9562l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final DeferrableSurface f9563m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private h f9564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f9565o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Executor f9566p;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class a implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f9567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f9568b;

        a(c.a aVar, com.google.common.util.concurrent.f fVar) {
            this.f9567a = aVar;
            this.f9568b = fVar;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (th2 instanceof f) {
                n7.g.i(this.f9568b.cancel(false));
            } else {
                n7.g.i(this.f9567a.c(null));
            }
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            n7.g.i(this.f9567a.c(null));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class b extends DeferrableSurface {
        b(Size size, int i11) {
            super(size, i11);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> o() {
            return z1.this.f9558h;
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class c implements l1.c<Surface> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f9571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a f9572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9573c;

        c(com.google.common.util.concurrent.f fVar, c.a aVar, String str) {
            this.f9571a = fVar;
            this.f9572b = aVar;
            this.f9573c = str;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (!(th2 instanceof CancellationException)) {
                this.f9572b.c(null);
                return;
            }
            n7.g.i(this.f9572b.f(new f(this.f9573c + " cancelled.", th2)));
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Surface surface) {
            l1.n.t(this.f9571a, this.f9572b);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class d implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Consumer f9575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Surface f9576b;

        d(Consumer consumer, Surface surface) {
            this.f9575a = consumer;
            this.f9576b = surface;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            n7.g.j(th2 instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f9575a.accept(g.c(1, this.f9576b));
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r32) {
            this.f9575a.accept(g.c(0, this.f9576b));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    private static final class f extends RuntimeException {
        f(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class g {
        g() {
        }

        static g c(int i11, Surface surface) {
            return new b1.g(i11, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class h {
        h() {
        }

        public static h g(Rect rect, int i11, int i12, boolean z11, Matrix matrix, boolean z12) {
            return new b1.h(rect, i11, i12, z11, matrix, z12);
        }

        public abstract Rect a();

        public abstract int b();

        public abstract Matrix c();

        public abstract int d();

        public abstract boolean e();

        public abstract boolean f();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public interface i {
        void a(h hVar);
    }

    public z1(Size size, i1.e0 e0Var, boolean z11, f0 f0Var, int i11, Range<Integer> range, Runnable runnable) {
        this.f9552b = size;
        this.f9555e = e0Var;
        this.f9556f = z11;
        n7.g.b(f0Var.e(), "SurfaceRequest's DynamicRange must always be fully specified.");
        this.f9553c = f0Var;
        this.f9557g = i11;
        this.f9554d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        com.google.common.util.concurrent.f fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: b1.q1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return z1.a(atomicReference, str, aVar);
            }
        });
        c.a<Void> aVar = (c.a) n7.g.g((c.a) atomicReference.get());
        this.f9562l = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Void> fVarA2 = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: b1.r1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar2) {
                return z1.j(atomicReference2, str, aVar2);
            }
        });
        this.f9560j = fVarA2;
        l1.n.j(fVarA2, new a(aVar, fVarA), k1.a.a());
        c.a aVar2 = (c.a) n7.g.g((c.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Surface> fVarA3 = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: b1.s1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar3) {
                return z1.c(atomicReference3, str, aVar3);
            }
        });
        this.f9558h = fVarA3;
        this.f9559i = (c.a) n7.g.g((c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f9563m = bVar;
        com.google.common.util.concurrent.f<Void> fVarK = bVar.k();
        l1.n.j(fVarA3, new c(fVarK, aVar2, str), k1.a.a());
        fVarK.h(new Runnable() { // from class: b1.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.f9521a.f9558h.cancel(true);
            }
        }, k1.a.a());
        this.f9561k = q(k1.a.a(), runnable);
    }

    public static /* synthetic */ Object a(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    public static /* synthetic */ Object c(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    public static /* synthetic */ Object g(z1 z1Var, AtomicReference atomicReference, c.a aVar) {
        z1Var.getClass();
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + z1Var.hashCode() + ")";
    }

    public static /* synthetic */ Object j(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    private c.a<Void> q(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        l1.n.j(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: b1.v1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return z1.g(this.f9528a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (c.a) n7.g.g((c.a) atomicReference.get());
    }

    public void k(Executor executor, Runnable runnable) {
        this.f9562l.a(runnable, executor);
    }

    public void l() {
        synchronized (this.f9551a) {
            this.f9565o = null;
            this.f9566p = null;
        }
    }

    public i1.e0 m() {
        return this.f9555e;
    }

    public DeferrableSurface n() {
        return this.f9563m;
    }

    public f0 o() {
        return this.f9553c;
    }

    public Size p() {
        return this.f9552b;
    }

    public boolean r() {
        w();
        return this.f9561k.c(null);
    }

    public boolean s() {
        return this.f9556f;
    }

    public void t(final Surface surface, Executor executor, final Consumer<g> consumer) {
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: b1.w1
                @Override // java.lang.Runnable
                public final void run() {
                    consumer.accept(z1.g.c(2, surface));
                }
            });
            return;
        }
        if (this.f9559i.c(surface) || this.f9558h.isCancelled()) {
            l1.n.j(this.f9560j, new d(consumer, surface), executor);
            return;
        }
        n7.g.i(this.f9558h.isDone());
        try {
            this.f9558h.get();
            executor.execute(new Runnable() { // from class: b1.x1
                @Override // java.lang.Runnable
                public final void run() {
                    consumer.accept(z1.g.c(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: b1.y1
                @Override // java.lang.Runnable
                public final void run() {
                    consumer.accept(z1.g.c(4, surface));
                }
            });
        }
    }

    public void u(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f9551a) {
            this.f9565o = iVar;
            this.f9566p = executor;
            hVar = this.f9564n;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: b1.u1
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.a(hVar);
                }
            });
        }
    }

    public void v(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f9551a) {
            this.f9564n = hVar;
            iVar = this.f9565o;
            executor = this.f9566p;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: b1.p1
            @Override // java.lang.Runnable
            public final void run() {
                iVar.a(hVar);
            }
        });
    }

    public boolean w() {
        return this.f9559i.f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class e implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f9578a;

        e(Runnable runnable) {
            this.f9578a = runnable;
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
            this.f9578a.run();
        }

        @Override // l1.c
        public void b(Throwable th2) {
        }
    }
}
