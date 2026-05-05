package u0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import u0.z4;

/* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class f5 extends z4.c implements z4, z4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n3 f74413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f74414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f74415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f74416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    z4.c f74417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    v0.f f74418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f74419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c.a<Void> f74420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.common.util.concurrent.f<List<Surface>> f74421j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f74412a = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DeferrableSurface> f74422k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f74423l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f74424m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f74425n = false;

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            f5.this.D(cameraCaptureSession);
            f5 f5Var = f5.this;
            f5Var.q(f5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            f5.this.D(cameraCaptureSession);
            f5 f5Var = f5.this;
            f5Var.r(f5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            f5.this.D(cameraCaptureSession);
            f5 f5Var = f5.this;
            f5Var.s(f5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                f5.this.D(cameraCaptureSession);
                f5 f5Var = f5.this;
                f5Var.t(f5Var);
                synchronized (f5.this.f74412a) {
                    n7.g.h(f5.this.f74420i, "OpenCaptureSession completer should not null");
                    f5 f5Var2 = f5.this;
                    aVar = f5Var2.f74420i;
                    f5Var2.f74420i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th2) {
                synchronized (f5.this.f74412a) {
                    n7.g.h(f5.this.f74420i, "OpenCaptureSession completer should not null");
                    f5 f5Var3 = f5.this;
                    c.a<Void> aVar2 = f5Var3.f74420i;
                    f5Var3.f74420i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th2;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                f5.this.D(cameraCaptureSession);
                f5 f5Var = f5.this;
                f5Var.u(f5Var);
                synchronized (f5.this.f74412a) {
                    n7.g.h(f5.this.f74420i, "OpenCaptureSession completer should not null");
                    f5 f5Var2 = f5.this;
                    aVar = f5Var2.f74420i;
                    f5Var2.f74420i = null;
                }
                aVar.c(null);
            } catch (Throwable th2) {
                synchronized (f5.this.f74412a) {
                    n7.g.h(f5.this.f74420i, "OpenCaptureSession completer should not null");
                    f5 f5Var3 = f5.this;
                    c.a<Void> aVar2 = f5Var3.f74420i;
                    f5Var3.f74420i = null;
                    aVar2.c(null);
                    throw th2;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            f5.this.D(cameraCaptureSession);
            f5 f5Var = f5.this;
            f5Var.v(f5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            f5.this.D(cameraCaptureSession);
            f5 f5Var = f5.this;
            f5Var.x(f5Var, surface);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    private static class c {
        static List<CaptureRequest> a(CameraConstrainedHighSpeedCaptureSession cameraConstrainedHighSpeedCaptureSession, CaptureRequest captureRequest) throws CameraAccessException {
            return cameraConstrainedHighSpeedCaptureSession.createHighSpeedRequestList(captureRequest);
        }
    }

    f5(n3 n3Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f74413b = n3Var;
        this.f74414c = handler;
        this.f74415d = executor;
        this.f74416e = scheduledExecutorService;
    }

    public static /* synthetic */ void A(f5 f5Var, z4 z4Var) {
        Objects.requireNonNull(f5Var.f74417f);
        f5Var.f74417f.C(z4Var);
    }

    public static /* synthetic */ com.google.common.util.concurrent.f B(f5 f5Var, List list, List list2) {
        f5Var.getClass();
        b1.y0.a("SyncCaptureSessionBase", "[" + f5Var + "] getSurface done with results: " + list2);
        return list2.isEmpty() ? l1.n.n(new IllegalArgumentException("Unable to open capture session without surfaces")) : list2.contains(null) ? l1.n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf(null)))) : l1.n.p(list2);
    }

    public static /* synthetic */ void y(f5 f5Var, z4 z4Var) {
        f5Var.f74413b.g(f5Var);
        f5Var.C(z4Var);
        if (f5Var.f74418g != null) {
            Objects.requireNonNull(f5Var.f74417f);
            f5Var.f74417f.s(z4Var);
            return;
        }
        b1.y0.l("SyncCaptureSessionBase", "[" + f5Var + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    public static /* synthetic */ Object z(f5 f5Var, List list, v0.c0 c0Var, w0.o oVar, c.a aVar) {
        String str;
        synchronized (f5Var.f74412a) {
            f5Var.E(list);
            n7.g.j(f5Var.f74420i == null, "The openCaptureSessionCompleter can only set once!");
            f5Var.f74420i = aVar;
            c0Var.a(oVar);
            str = "openCaptureSession[session=" + f5Var + "]";
        }
        return str;
    }

    void D(CameraCaptureSession cameraCaptureSession) {
        if (this.f74418g == null) {
            this.f74418g = v0.f.e(cameraCaptureSession, this.f74414c);
        }
    }

    void E(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        synchronized (this.f74412a) {
            G();
            androidx.camera.core.impl.l.d(list);
            this.f74422k = list;
        }
    }

    boolean F() {
        boolean z11;
        synchronized (this.f74412a) {
            z11 = this.f74419h != null;
        }
        return z11;
    }

    void G() {
        synchronized (this.f74412a) {
            try {
                List<DeferrableSurface> list = this.f74422k;
                if (list != null) {
                    androidx.camera.core.impl.l.c(list);
                    this.f74422k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // u0.z4
    public void a() throws CameraAccessException {
        n7.g.h(this.f74418g, "Need to call openCaptureSession before using this API.");
        this.f74418g.d().stopRepeating();
    }

    @Override // u0.z4
    public void b() throws CameraAccessException {
        n7.g.h(this.f74418g, "Need to call openCaptureSession before using this API.");
        this.f74418g.d().abortCaptures();
    }

    @Override // u0.z4.a
    public Executor c() {
        return this.f74415d;
    }

    @Override // u0.z4
    public void close() {
        n7.g.h(this.f74418g, "Need to call openCaptureSession before using this API.");
        this.f74413b.h(this);
        this.f74418g.d().close();
        c().execute(new Runnable() { // from class: u0.d5
            @Override // java.lang.Runnable
            public final void run() {
                f5 f5Var = this.f74331a;
                f5Var.C(f5Var);
            }
        });
    }

    @Override // u0.z4
    public void e() {
        G();
    }

    @Override // u0.z4
    public CameraDevice g() {
        n7.g.g(this.f74418g);
        return this.f74418g.d().getDevice();
    }

    @Override // u0.z4
    public int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        n7.g.h(this.f74418g, "Need to call openCaptureSession before using this API.");
        return this.f74418g.c(captureRequest, c(), captureCallback);
    }

    @Override // u0.z4
    public List<CaptureRequest> i(CaptureRequest captureRequest) throws CameraAccessException {
        CameraCaptureSession cameraCaptureSessionD = ((v0.f) n7.g.g(this.f74418g)).d();
        return cameraCaptureSessionD instanceof CameraConstrainedHighSpeedCaptureSession ? c.a((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSessionD, captureRequest) : Collections.EMPTY_LIST;
    }

    @Override // u0.z4.a
    public com.google.common.util.concurrent.f<List<Surface>> j(final List<DeferrableSurface> list, long j11) {
        synchronized (this.f74412a) {
            try {
                if (this.f74424m) {
                    return l1.n.n(new CancellationException("Opener is disabled"));
                }
                l1.d dVarE = l1.d.a(androidx.camera.core.impl.l.e(list, false, j11, c(), this.f74416e)).e(new l1.a() { // from class: u0.b5
                    @Override // l1.a
                    public final com.google.common.util.concurrent.f apply(Object obj) {
                        return f5.B(this.f74306a, list, (List) obj);
                    }
                }, c());
                this.f74421j = dVarE;
                return l1.n.s(dVarE);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // u0.z4.a
    public com.google.common.util.concurrent.f<Void> k(CameraDevice cameraDevice, final w0.o oVar, final List<DeferrableSurface> list) {
        synchronized (this.f74412a) {
            try {
                if (this.f74424m) {
                    return l1.n.n(new CancellationException("Opener is disabled"));
                }
                this.f74413b.k(this);
                final v0.c0 c0VarB = v0.c0.b(cameraDevice, this.f74414c);
                com.google.common.util.concurrent.f<Void> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.e5
                    @Override // androidx.concurrent.futures.c.InterfaceC0062c
                    public final Object a(c.a aVar) {
                        return f5.z(this.f74346a, list, c0VarB, oVar, aVar);
                    }
                });
                this.f74419h = fVarA;
                l1.n.j(fVarA, new a(), k1.a.a());
                return l1.n.s(this.f74419h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // u0.z4
    public int l(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        n7.g.h(this.f74418g, "Need to call openCaptureSession before using this API.");
        return this.f74418g.b(list, c(), captureCallback);
    }

    @Override // u0.z4
    public int m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        n7.g.h(this.f74418g, "Need to call openCaptureSession before using this API.");
        return this.f74418g.a(list, c(), captureCallback);
    }

    @Override // u0.z4
    public v0.f n() {
        n7.g.g(this.f74418g);
        return this.f74418g;
    }

    @Override // u0.z4.a
    public w0.o o(int i11, List<w0.i> list, z4.c cVar) {
        this.f74417f = cVar;
        return new w0.o(i11, list, c(), new b());
    }

    @Override // u0.z4.c
    public void q(z4 z4Var) {
        Objects.requireNonNull(this.f74417f);
        this.f74417f.q(z4Var);
    }

    @Override // u0.z4.c
    public void r(z4 z4Var) {
        Objects.requireNonNull(this.f74417f);
        this.f74417f.r(z4Var);
    }

    @Override // u0.z4.c
    public void s(final z4 z4Var) {
        com.google.common.util.concurrent.f<Void> fVar;
        synchronized (this.f74412a) {
            try {
                if (this.f74423l) {
                    fVar = null;
                } else {
                    this.f74423l = true;
                    n7.g.h(this.f74419h, "Need to call openCaptureSession before using this API.");
                    fVar = this.f74419h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        e();
        if (fVar != null) {
            fVar.h(new Runnable() { // from class: u0.a5
                @Override // java.lang.Runnable
                public final void run() {
                    f5.y(this.f74299a, z4Var);
                }
            }, k1.a.a());
        }
    }

    @Override // u0.z4.a
    public boolean stop() {
        boolean z11;
        try {
            synchronized (this.f74412a) {
                try {
                    if (!this.f74424m) {
                        com.google.common.util.concurrent.f<List<Surface>> fVar = this.f74421j;
                        fVar = fVar != null ? fVar : null;
                        this.f74424m = true;
                    }
                    z11 = !F();
                } finally {
                }
            }
            return z11;
        } finally {
            if (fVar != null) {
                fVar.cancel(true);
            }
        }
    }

    @Override // u0.z4.c
    public void t(z4 z4Var) {
        Objects.requireNonNull(this.f74417f);
        e();
        this.f74413b.i(this);
        this.f74417f.t(z4Var);
    }

    @Override // u0.z4.c
    public void u(z4 z4Var) {
        Objects.requireNonNull(this.f74417f);
        this.f74413b.j(this);
        this.f74417f.u(z4Var);
    }

    @Override // u0.z4.c
    public void v(z4 z4Var) {
        Objects.requireNonNull(this.f74417f);
        this.f74417f.v(z4Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // u0.z4.c
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void C(final z4 z4Var) {
        com.google.common.util.concurrent.f<Void> fVar;
        synchronized (this.f74412a) {
            try {
                if (this.f74425n) {
                    fVar = null;
                } else {
                    this.f74425n = true;
                    n7.g.h(this.f74419h, "Need to call openCaptureSession before using this API.");
                    fVar = this.f74419h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (fVar != null) {
            fVar.h(new Runnable() { // from class: u0.c5
                @Override // java.lang.Runnable
                public final void run() {
                    f5.A(this.f74319a, z4Var);
                }
            }, k1.a.a());
        }
    }

    @Override // u0.z4.c
    public void x(z4 z4Var, Surface surface) {
        Objects.requireNonNull(this.f74417f);
        this.f74417f.x(z4Var, surface);
    }

    @Override // u0.z4
    public z4.c d() {
        return this;
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class a implements l1.c<Void> {
        a() {
        }

        @Override // l1.c
        public void b(Throwable th2) {
            f5.this.e();
            f5 f5Var = f5.this;
            f5Var.f74413b.i(f5Var);
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
        }
    }

    @Override // u0.z4
    public void f(int i11) {
    }
}
