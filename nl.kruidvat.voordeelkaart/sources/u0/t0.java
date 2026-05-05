package u0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import androidx.concurrent.futures.c;
import b1.t;
import com.adjust.sdk.Constants;
import i1.e0;
import i1.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import u0.t0;
import u0.z4;

/* JADX INFO: compiled from: Camera2CameraImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class t0 implements i1.e0 {
    final c1.a A;
    final i1.t0 B;
    private final b1.c0 C;
    private final boolean D;
    private final boolean E;
    private boolean F;
    private boolean H;
    private boolean L;
    private l4 M;
    private final n3 N;
    private final z4.b Q;
    private final w0.e W1;
    private final Set<String> X;
    private final y4 X1;
    private androidx.camera.core.impl.f Y;
    private final h Y1;
    final Object Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.c0 f74696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0.o0 f74697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f74698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f74699d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private i1.h2 f74700d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile i f74701e = i.INITIALIZED;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i1.r1<e0.a> f74702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y2 f74703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x f74704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f74705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final y0 f74706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    CameraDevice f74707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f74708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    k3 f74709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final AtomicInteger f74710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f74711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    c.a<Void> f74712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Map<k3, com.google.common.util.concurrent.f<Void>> f74713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f74714r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    boolean f74715s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final e f74716x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final p3 f74717x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final f f74718y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final v0.b0 f74719y1;

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class a implements u0.g {
        a() {
        }

        @Override // u0.g
        public CamcorderProfile a(int i11, int i12) {
            return CamcorderProfile.get(i11, i12);
        }

        @Override // u0.g
        public boolean b(int i11, int i12) {
            return CamcorderProfile.hasProfile(i11, i12);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f74721a;

        b(c.a aVar) {
            this.f74721a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            t0.this.Z("openCameraConfigAndClose camera closed");
            this.f74721a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            t0.this.Z("openCameraConfigAndClose camera disconnected");
            this.f74721a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) {
            t0.this.Z("openCameraConfigAndClose camera error " + i11);
            this.f74721a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            t0.this.Z("openCameraConfigAndClose camera opened");
            com.google.common.util.concurrent.f fVarW = t0.this.W(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            fVarW.h(new Runnable() { // from class: u0.u0
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, t0.this.f74698c);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class d implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k3 f74725a;

        d(k3 k3Var) {
            this.f74725a = k3Var;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (th2 instanceof DeferrableSurface.SurfaceClosedException) {
                androidx.camera.core.impl.w wVarB0 = t0.this.b0(((DeferrableSurface.SurfaceClosedException) th2).a());
                if (wVarB0 != null) {
                    t0.this.w0(wVarB0);
                    return;
                }
                return;
            }
            if (th2 instanceof CancellationException) {
                t0.this.Z("Unable to configure camera cancelled");
                return;
            }
            i iVar = t0.this.f74701e;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                t0.this.D0(iVar2, t.a.b(4, th2));
            }
            b1.y0.d("Camera2CameraImpl", "Unable to configure camera " + t0.this, th2);
            t0 t0Var = t0.this;
            if (t0Var.f74709m == this.f74725a) {
                t0Var.A0(false);
            }
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            if (t0.this.A.e() == 2 && t0.this.f74701e == i.OPENED) {
                t0.this.C0(i.CONFIGURED);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class e extends CameraManager.AvailabilityCallback implements t0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f74727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f74728b = true;

        e(String str) {
            this.f74727a = str;
        }

        @Override // i1.t0.c
        public void a() {
            if (t0.this.f74701e == i.PENDING_OPEN || t0.this.f74701e == i.OPENING_WITH_ERROR) {
                t0.this.L0(false);
            }
        }

        boolean b() {
            return this.f74728b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f74727a.equals(str)) {
                this.f74728b = true;
                if (t0.this.f74701e == i.PENDING_OPEN || t0.this.f74701e == i.OPENING_WITH_ERROR) {
                    t0.this.L0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f74727a.equals(str)) {
                this.f74728b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class f implements t0.b {
        f() {
        }

        @Override // i1.t0.b
        public void a() {
            if (t0.this.f74701e == i.OPENED) {
                t0.this.u0();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class g implements CameraControlInternal.c {
        g() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void a() {
            t0.this.M0();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void b(List<androidx.camera.core.impl.i> list) {
            t0.this.F0((List) n7.g.g(list));
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    enum i {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        OPENING_WITH_ERROR,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f74737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f74738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f74739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ScheduledFuture<?> f74740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f74741e;

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f74743a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f74744b = -1;

            a(long j11) {
                this.f74743a = j11;
            }

            boolean a() {
                if (b() < d()) {
                    return true;
                }
                e();
                return false;
            }

            long b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f74744b == -1) {
                    this.f74744b = jUptimeMillis;
                }
                return jUptimeMillis - this.f74744b;
            }

            int c() {
                if (!j.this.f()) {
                    return 700;
                }
                long jB = b();
                if (jB <= 120000) {
                    return 1000;
                }
                return jB <= 300000 ? 2000 : 4000;
            }

            int d() {
                if (j.this.f()) {
                    long j11 = this.f74743a;
                    return j11 > 0 ? Math.min((int) j11, Constants.THIRTY_MINUTES) : Constants.THIRTY_MINUTES;
                }
                long j12 = this.f74743a;
                if (j12 > 0) {
                    return Math.min((int) j12, 10000);
                }
                return 10000;
            }

            void e() {
                this.f74744b = -1L;
            }
        }

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Executor f74746a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f74747b = false;

            b(Executor executor) {
                this.f74746a = executor;
            }

            public static /* synthetic */ void a(b bVar) {
                if (bVar.f74747b) {
                    return;
                }
                n7.g.i(t0.this.f74701e == i.REOPENING || t0.this.f74701e == i.REOPENING_QUIRK);
                if (j.this.f()) {
                    t0.this.K0(true);
                } else {
                    t0.this.L0(true);
                }
            }

            void b() {
                this.f74747b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f74746a.execute(new Runnable() { // from class: u0.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        t0.j.b.a(this.f74829a);
                    }
                });
            }
        }

        j(Executor executor, ScheduledExecutorService scheduledExecutorService, long j11) {
            this.f74737a = executor;
            this.f74738b = scheduledExecutorService;
            this.f74741e = new a(j11);
        }

        private void b(CameraDevice cameraDevice, int i11) {
            n7.g.j(t0.this.f74701e == i.OPENING || t0.this.f74701e == i.OPENED || t0.this.f74701e == i.CONFIGURED || t0.this.f74701e == i.REOPENING || t0.this.f74701e == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + t0.this.f74701e);
            if (i11 == 1 || i11 == 2 || i11 == 4) {
                b1.y0.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), t0.f0(i11)));
                c(i11);
                return;
            }
            b1.y0.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + t0.f0(i11) + " closing camera.");
            t0.this.D0(i.CLOSING, t.a.a(i11 == 3 ? 5 : 6));
            t0.this.U(false);
        }

        private void c(int i11) {
            int i12 = 1;
            n7.g.j(t0.this.f74708l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i11 == 1) {
                i12 = 2;
            } else if (i11 != 2) {
                i12 = 3;
            }
            t0.this.D0(i.REOPENING, t.a.a(i12));
            t0.this.U(false);
        }

        boolean a() {
            if (this.f74740d == null) {
                return false;
            }
            t0.this.Z("Cancelling scheduled re-open: " + this.f74739c);
            this.f74739c.b();
            this.f74739c = null;
            this.f74740d.cancel(false);
            this.f74740d = null;
            return true;
        }

        void d() {
            this.f74741e.e();
        }

        void e() {
            n7.g.i(this.f74739c == null);
            n7.g.i(this.f74740d == null);
            if (!this.f74741e.a()) {
                b1.y0.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f74741e.d() + "ms without success.");
                t0.this.E0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f74739c = new b(this.f74737a);
            t0.this.Z("Attempting camera re-open in " + this.f74741e.c() + "ms: " + this.f74739c + " activeResuming = " + t0.this.f74715s1);
            this.f74740d = this.f74738b.schedule(this.f74739c, (long) this.f74741e.c(), TimeUnit.MILLISECONDS);
        }

        boolean f() {
            t0 t0Var = t0.this;
            if (!t0Var.f74715s1) {
                return false;
            }
            int i11 = t0Var.f74708l;
            return i11 == 1 || i11 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            t0.this.Z("CameraDevice.onClosed()");
            n7.g.j(t0.this.f74707k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = t0.this.f74701e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 5) {
                n7.g.i(t0.this.n0());
                t0.this.X();
                return;
            }
            if (iOrdinal != 6 && iOrdinal != 7) {
                throw new IllegalStateException("Camera closed while in state: " + t0.this.f74701e);
            }
            t0 t0Var = t0.this;
            if (t0Var.f74708l == 0) {
                t0Var.L0(false);
                return;
            }
            t0Var.Z("Camera closed due to error: " + t0.f0(t0.this.f74708l));
            e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            t0.this.Z("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) {
            t0 t0Var = t0.this;
            t0Var.f74707k = cameraDevice;
            t0Var.f74708l = i11;
            t0Var.Y1.b();
            int iOrdinal = t0.this.f74701e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        b1.y0.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), t0.f0(i11), t0.this.f74701e.name()));
                        b(cameraDevice, i11);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + t0.this.f74701e);
                }
            }
            b1.y0.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), t0.f0(i11), t0.this.f74701e.name()));
            t0.this.U(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            t0.this.Z("CameraDevice.onOpened()");
            t0 t0Var = t0.this;
            t0Var.f74707k = cameraDevice;
            t0Var.f74708l = 0;
            d();
            int iOrdinal = t0.this.f74701e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 5) {
                n7.g.i(t0.this.n0());
                t0.this.f74707k.close();
                t0.this.f74707k = null;
            } else {
                if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + t0.this.f74701e);
                }
                t0.this.C0(i.OPENED);
                i1.t0 t0Var2 = t0.this.B;
                String id2 = cameraDevice.getId();
                t0 t0Var3 = t0.this;
                if (t0Var2.j(id2, t0Var3.A.c(t0Var3.f74707k.getId()))) {
                    t0.this.u0();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    static abstract class k {
        k() {
        }

        static k a(String str, Class<?> cls, androidx.camera.core.impl.w wVar, androidx.camera.core.impl.d0<?> d0Var, Size size, androidx.camera.core.impl.x xVar, List<e0.b> list) {
            return new u0.d(str, cls, wVar, d0Var, size, xVar, list);
        }

        static k b(b1.a2 a2Var, boolean z11) {
            return a(t0.i0(a2Var), a2Var.getClass(), z11 ? a2Var.z() : a2Var.x(), a2Var.l(), a2Var.h(), a2Var.g(), t0.e0(a2Var));
        }

        abstract List<e0.b> c();

        abstract androidx.camera.core.impl.w d();

        abstract androidx.camera.core.impl.x e();

        abstract Size f();

        abstract androidx.camera.core.impl.d0<?> g();

        abstract String h();

        abstract Class<?> i();
    }

    t0(Context context, v0.o0 o0Var, String str, y0 y0Var, c1.a aVar, i1.t0 t0Var, Executor executor, Handler handler, p3 p3Var, long j11, b1.c0 c0Var) throws CameraUnavailableException {
        i1.r1<e0.a> r1Var = new i1.r1<>();
        this.f74702f = r1Var;
        this.f74708l = 0;
        this.f74710n = new AtomicInteger(0);
        this.f74713q = new LinkedHashMap();
        this.f74714r = 0;
        this.F = false;
        this.H = false;
        this.L = true;
        this.X = new HashSet();
        this.Y = i1.a0.a();
        this.Z = new Object();
        this.f74715s1 = false;
        this.Y1 = new h(this, null);
        this.f74697b = o0Var;
        this.A = aVar;
        this.B = t0Var;
        ScheduledExecutorService scheduledExecutorServiceE = k1.a.e(handler);
        this.f74699d = scheduledExecutorServiceE;
        Executor executorF = k1.a.f(executor);
        this.f74698c = executorF;
        this.f74705i = new j(executorF, scheduledExecutorServiceE, j11);
        this.f74696a = new androidx.camera.core.impl.c0(str);
        r1Var.m(e0.a.CLOSED);
        y2 y2Var = new y2(t0Var);
        this.f74703g = y2Var;
        n3 n3Var = new n3(executorF);
        this.N = n3Var;
        this.f74717x1 = p3Var;
        this.C = c0Var;
        try {
            v0.b0 b0VarC = o0Var.c(str);
            this.f74719y1 = b0VarC;
            x xVar = new x(b0VarC, scheduledExecutorServiceE, executorF, new g(), y0Var.k());
            this.f74704h = xVar;
            this.f74706j = y0Var;
            y0Var.x(xVar);
            y0Var.A(y2Var.a());
            this.W1 = w0.e.a(b0VarC);
            this.f74709m = p0();
            this.Q = new z4.b(executorF, scheduledExecutorServiceE, handler, n3Var, y0Var.k(), androidx.camera.camera2.internal.compat.quirk.b.c());
            this.D = y0.c.a(y0Var.k());
            this.E = y0Var.k().a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f74716x = eVar;
            f fVar = new f();
            this.f74718y = fVar;
            t0Var.g(this, executorF, fVar, eVar);
            o0Var.g(executorF, eVar);
            this.X1 = new y4(context, str, o0Var, new a(), e1.a.f24626b);
        } catch (CameraAccessExceptionCompat e11) {
            throw z2.a(e11);
        }
    }

    public static /* synthetic */ void A(t0 t0Var, boolean z11) {
        t0Var.f74715s1 = z11;
        if (z11) {
            if (t0Var.f74701e == i.PENDING_OPEN || t0Var.f74701e == i.OPENING_WITH_ERROR) {
                t0Var.K0(false);
            }
        }
    }

    private void B0(final String str, final androidx.camera.core.impl.w wVar, final androidx.camera.core.impl.d0<?> d0Var, final androidx.camera.core.impl.x xVar, final List<e0.b> list) {
        this.f74698c.execute(new Runnable() { // from class: u0.r0
            @Override // java.lang.Runnable
            public final void run() {
                t0.E(this.f74639a, str, wVar, d0Var, xVar, list);
            }
        });
    }

    public static /* synthetic */ void D(t0 t0Var, String str, androidx.camera.core.impl.w wVar, androidx.camera.core.impl.d0 d0Var, androidx.camera.core.impl.x xVar, List list) {
        t0Var.getClass();
        t0Var.Z("Use case " + str + " ACTIVE");
        t0Var.f74696a.q(str, wVar, d0Var, xVar, list);
        t0Var.f74696a.u(str, wVar, d0Var, xVar, list);
        t0Var.M0();
    }

    public static /* synthetic */ void E(t0 t0Var, String str, androidx.camera.core.impl.w wVar, androidx.camera.core.impl.d0 d0Var, androidx.camera.core.impl.x xVar, List list) {
        t0Var.getClass();
        t0Var.Z("Use case " + str + " RESET");
        t0Var.f74696a.u(str, wVar, d0Var, xVar, list);
        t0Var.S();
        t0Var.A0(false);
        t0Var.M0();
        if (t0Var.f74701e == i.OPENED) {
            t0Var.u0();
        }
    }

    public static /* synthetic */ Object F(final t0 t0Var, final c.a aVar) {
        t0Var.f74698c.execute(new Runnable() { // from class: u0.e0
            @Override // java.lang.Runnable
            public final void run() {
                l1.n.t(this.f74337a.x0(), aVar);
            }
        });
        return "Release[request=" + t0Var.f74710n.getAndIncrement() + "]";
    }

    private Collection<k> G0(Collection<b1.a2> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<b1.a2> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.b(it.next(), this.L));
        }
        return arrayList;
    }

    public static /* synthetic */ void H(t0 t0Var) {
        t0Var.Z("Camera is removed. Updating state and cleaning up.");
        i iVar = t0Var.f74701e;
        i iVar2 = i.RELEASING;
        if (iVar == iVar2 || t0Var.f74701e == i.RELEASED) {
            return;
        }
        t.a aVarA = t.a.a(8);
        t0Var.f74703g.c(e0.a.CLOSED, aVarA);
        t0Var.D0(iVar2, aVarA);
        t0Var.f74705i.a();
        t0Var.Y1.a();
        if (t0Var.f74707k != null) {
            t0Var.U(false);
        } else {
            t0Var.c0();
        }
    }

    private void I0(Collection<k> collection) {
        Size sizeF;
        boolean zIsEmpty = this.f74696a.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f74696a.o(kVar.h())) {
                this.f74696a.r(kVar.h(), kVar.d(), kVar.g(), kVar.e(), kVar.c());
                arrayList.add(kVar.h());
                if (kVar.i() == b1.g1.class && (sizeF = kVar.f()) != null) {
                    rational = new Rational(sizeF.getWidth(), sizeF.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Z("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.f74704h.X(true);
            this.f74704h.M();
        }
        S();
        O0();
        N0();
        M0();
        A0(false);
        if (this.f74701e == i.OPENED) {
            u0();
        } else {
            v0();
        }
        if (rational != null) {
            this.f74704h.a0(rational);
        }
    }

    public static /* synthetic */ void J(t0 t0Var, List list) {
        t0Var.getClass();
        try {
            t0Var.I0(list);
        } finally {
            t0Var.f74704h.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (k kVar : collection) {
            if (this.f74696a.o(kVar.h())) {
                this.f74696a.p(kVar.h());
                arrayList.add(kVar.h());
                if (kVar.i() == b1.g1.class) {
                    z11 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Z("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z11) {
            this.f74704h.a0(null);
        }
        S();
        if (this.f74696a.i().isEmpty()) {
            this.f74704h.c0(false);
            this.f74704h.Z(false);
        } else {
            O0();
            N0();
        }
        if (this.f74696a.h().isEmpty()) {
            this.f74704h.v();
            A0(false);
            this.f74704h.X(false);
            this.f74709m = p0();
            V();
            return;
        }
        M0();
        A0(false);
        if (this.f74701e == i.OPENED) {
            u0();
        }
    }

    public static /* synthetic */ Object K(t0 t0Var, c.a aVar) {
        n7.g.j(t0Var.f74712p == null, "Camera can only be released once, so release completer should be null on creation.");
        t0Var.f74712p = aVar;
        return "Release[camera=" + t0Var + "]";
    }

    private void N0() {
        if (this.f74706j.w()) {
            w.h hVarE = this.f74696a.e();
            if (hVarE.g()) {
                if (((Integer) hVarE.c().e().getUpper()).intValue() > 30) {
                    this.f74704h.Z(true);
                } else {
                    this.f74704h.Z(false);
                }
            }
        }
    }

    private void O0() {
        Iterator<androidx.camera.core.impl.d0<?>> it = this.f74696a.i().iterator();
        boolean zS = false;
        while (it.hasNext()) {
            zS |= it.next().S(false);
        }
        this.f74704h.c0(zS);
    }

    private void R() {
        l4 l4Var = this.M;
        if (l4Var != null) {
            String strG0 = g0(l4Var);
            androidx.camera.core.impl.c0 c0Var = this.f74696a;
            androidx.camera.core.impl.w wVarH = this.M.h();
            androidx.camera.core.impl.d0<?> d0VarI = this.M.i();
            e0.b bVar = e0.b.METERING_REPEATING;
            c0Var.r(strG0, wVarH, d0VarI, null, Collections.singletonList(bVar));
            this.f74696a.q(strG0, this.M.h(), this.M.i(), null, Collections.singletonList(bVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void S() {
        /*
            r6 = this;
            androidx.camera.core.impl.c0 r0 = r6.f74696a
            androidx.camera.core.impl.w$h r0 = r0.g()
            androidx.camera.core.impl.w r0 = r0.c()
            androidx.camera.core.impl.i r1 = r0.l()
            java.util.List r1 = r1.i()
            int r1 = r1.size()
            java.util.List r0 = r0.p()
            int r0 = r0.size()
            boolean r2 = r6.k0()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r1 != r4) goto L2d
            if (r0 != r4) goto L2b
            goto L2d
        L2b:
            r0 = r3
            goto L2e
        L2d:
            r0 = r4
        L2e:
            if (r0 != 0) goto L38
            u0.l4 r1 = r6.M
            boolean r1 = r6.m0(r1)
            if (r1 == 0) goto L66
        L38:
            r6.z0()
            if (r0 != 0) goto L66
            goto L67
        L3e:
            if (r1 != 0) goto L66
            if (r0 <= 0) goto L66
            u0.l4 r0 = r6.M
            if (r0 != 0) goto L5a
            u0.l4 r0 = new u0.l4
            u0.y0 r1 = r6.f74706j
            v0.b0 r1 = r1.t()
            u0.p3 r2 = r6.f74717x1
            u0.d0 r5 = new u0.d0
            r5.<init>()
            r0.<init>(r1, r2, r5)
            r6.M = r0
        L5a:
            u0.l4 r0 = r6.M
            boolean r0 = r6.m0(r0)
            if (r0 == 0) goto L63
            goto L67
        L63:
            r6.R()
        L66:
            r3 = r4
        L67:
            u0.x r0 = r6.f74704h
            r0.Y(r3)
            if (r3 != 0) goto L75
            java.lang.String r0 = "Camera2CameraImpl"
            java.lang.String r1 = "The repeating surface is missing, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly."
            b1.y0.c(r0, r1)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.t0.S():void");
    }

    private boolean T(i.a aVar) {
        if (!aVar.m().isEmpty()) {
            b1.y0.l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<androidx.camera.core.impl.w> it = this.f74696a.f().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.i iVarL = it.next().l();
            List<DeferrableSurface> listI = iVarL.i();
            if (!listI.isEmpty()) {
                if (iVarL.h() != 0) {
                    aVar.t(iVarL.h());
                }
                if (iVarL.l() != 0) {
                    aVar.w(iVarL.l());
                }
                Iterator<DeferrableSurface> it2 = listI.iterator();
                while (it2.hasNext()) {
                    aVar.f(it2.next());
                }
            }
        }
        if (!aVar.m().isEmpty()) {
            return true;
        }
        b1.y0.l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    private void V() {
        Z("Closing camera.");
        switch (this.f74701e.ordinal()) {
            case 3:
            case 4:
                n7.g.i(this.f74707k == null);
                C0(i.INITIALIZED);
                break;
            case 5:
            default:
                Z("close() ignored due to being in state: " + this.f74701e);
                break;
            case 6:
            case 7:
            case 8:
                if (!this.f74705i.a() && !this.Y1.c()) {
                    z = false;
                }
                this.Y1.a();
                C0(i.CLOSING);
                if (z) {
                    n7.g.i(n0());
                    X();
                }
                break;
            case 9:
            case 10:
                C0(i.CLOSING);
                U(false);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.f<Void> W(CameraDevice cameraDevice) {
        final j3 j3Var = new j3(this.W1);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final i1.h1 h1Var = new i1.h1(surface);
        h1Var.k().h(new Runnable() { // from class: u0.h0
            @Override // java.lang.Runnable
            public final void run() {
                t0.w(surface, surfaceTexture);
            }
        }, k1.a.a());
        w.b bVar = new w.b();
        bVar.h(h1Var);
        bVar.y(1);
        Z("Start configAndClose.");
        return l1.d.a(l1.n.z(j3Var.c(bVar.p(), cameraDevice, this.Q.a()))).e(new l1.a() { // from class: u0.i0
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return t0.z(j3Var, h1Var, (Void) obj);
            }
        }, this.f74698c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        n7.g.i(this.f74701e == i.RELEASING || this.f74701e == i.CLOSING);
        n7.g.i(this.f74713q.isEmpty());
        if (!this.F) {
            c0();
            return;
        }
        if (this.H) {
            Z("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f74716x.b()) {
            this.F = false;
            c0();
            Z("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            Z("Open camera to configAndClose");
            com.google.common.util.concurrent.f<Void> fVarS0 = s0();
            this.H = true;
            fVarS0.h(new Runnable() { // from class: u0.a0
                @Override // java.lang.Runnable
                public final void run() {
                    t0.v(this.f74294a);
                }
            }, this.f74698c);
        }
    }

    private CameraDevice.StateCallback Y() {
        ArrayList arrayList = new ArrayList(this.f74696a.g().c().c());
        arrayList.add(this.N.c());
        arrayList.add(this.f74705i);
        return v2.a(arrayList);
    }

    private void a0(String str, Throwable th2) {
        b1.y0.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th2);
    }

    private int d0() {
        synchronized (this.Z) {
            try {
                return this.A.e() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static List<e0.b> e0(b1.a2 a2Var) {
        if (a2Var.i() == null) {
            return null;
        }
        return v1.g.n0(a2Var);
    }

    static String f0(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    static String g0(l4 l4Var) {
        return l4Var.f() + l4Var.hashCode();
    }

    private com.google.common.util.concurrent.f<Void> h0() {
        if (this.f74711o == null) {
            if (this.f74701e != i.RELEASED) {
                this.f74711o = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.f0
                    @Override // androidx.concurrent.futures.c.InterfaceC0062c
                    public final Object a(c.a aVar) {
                        return t0.K(this.f74360a, aVar);
                    }
                });
            } else {
                this.f74711o = l1.n.p(null);
            }
        }
        return this.f74711o;
    }

    static String i0(b1.a2 a2Var) {
        return a2Var.r() + a2Var.hashCode();
    }

    private boolean k0() {
        l4 l4Var = this.M;
        if (l4Var == null) {
            return false;
        }
        return this.f74696a.o(g0(l4Var));
    }

    private boolean l0() {
        b1.c0 c0Var = this.C;
        return (c0Var == null || c0Var.r0()) ? false : true;
    }

    private boolean m0(l4 l4Var) {
        n7.g.g(l4Var);
        return !o0(l4Var) || l0();
    }

    private boolean o0(l4 l4Var) {
        ArrayList arrayList = new ArrayList();
        int iD0 = d0();
        for (c0.b bVar : this.f74696a.j()) {
            if (bVar.c() == null || bVar.c().get(0) != e0.b.METERING_REPEATING) {
                if (bVar.e() == null || bVar.c() == null) {
                    b1.y0.l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                androidx.camera.core.impl.w wVarD = bVar.d();
                androidx.camera.core.impl.d0<?> d0VarF = bVar.f();
                for (DeferrableSurface deferrableSurface : wVarD.p()) {
                    arrayList.add(androidx.camera.core.impl.a.a(this.X1.a0(iD0, d0VarF.o(), deferrableSurface.h(), d0VarF.V()), d0VarF.o(), deferrableSurface.h(), bVar.e().b(), bVar.c(), bVar.e().d(), bVar.e().g(), bVar.e().c(), d0VarF.I()));
                }
            }
        }
        n7.g.g(l4Var);
        HashMap map = new HashMap();
        map.put(l4Var.i(), Collections.singletonList(l4Var.e()));
        try {
            this.X1.K(iD0, arrayList, map, false, false, false, false);
            Z("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e11) {
            a0("Surface combination with metering repeating  not supported!", e11);
            return false;
        }
    }

    private k3 p0() {
        synchronized (this.Z) {
            try {
                b1.c0 c0Var = this.C;
                a1.i iVarA = c0Var == null ? null : a1.j.a(c0Var);
                if (this.f74700d1 == null) {
                    return new j3(this.W1, this.f74706j.k(), iVarA);
                }
                return new r4(this.f74700d1, this.f74706j, this.W1, this.f74698c, this.f74699d, iVarA);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void q0(List<b1.a2> list) {
        for (b1.a2 a2Var : list) {
            String strI0 = i0(a2Var);
            if (!this.X.contains(strI0)) {
                this.X.add(strI0);
                a2Var.P();
                a2Var.N();
            }
        }
    }

    private void r0(List<b1.a2> list) {
        for (b1.a2 a2Var : list) {
            String strI0 = i0(a2Var);
            if (this.X.contains(strI0)) {
                a2Var.Q();
                this.X.remove(strI0);
            }
        }
    }

    public static /* synthetic */ Object s(t0 t0Var, c.a aVar) {
        t0Var.getClass();
        try {
            ArrayList arrayList = new ArrayList(t0Var.f74696a.g().c().c());
            arrayList.add(t0Var.N.c());
            arrayList.add(t0Var.new b(aVar));
            t0Var.f74697b.f(t0Var.f74706j.f(), t0Var.f74698c, v2.a(arrayList));
            return "configAndCloseTask";
        } catch (CameraAccessExceptionCompat | RuntimeException e11) {
            t0Var.a0("Unable to open camera for configAndClose: " + e11.getMessage(), e11);
            aVar.f(e11);
            return "configAndCloseTask";
        }
    }

    private com.google.common.util.concurrent.f<Void> s0() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.c0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return t0.s(this.f74314a, aVar);
            }
        });
    }

    public static /* synthetic */ Object t(final t0 t0Var, final c.a aVar) {
        t0Var.getClass();
        try {
            t0Var.f74698c.execute(new Runnable() { // from class: u0.j0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.c(Boolean.valueOf(this.f74464a.k0()));
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    private void t0(boolean z11) {
        if (!z11) {
            this.f74705i.d();
        }
        this.f74705i.a();
        this.Y1.a();
        Z("Opening camera.");
        C0(i.OPENING);
        try {
            this.f74697b.f(this.f74706j.f(), this.f74698c, Y());
        } catch (CameraAccessExceptionCompat e11) {
            Z("Unable to open camera due to " + e11.getMessage());
            if (e11.d() != 10001) {
                this.Y1.d();
            } else {
                D0(i.INITIALIZED, t.a.b(7, e11));
            }
        } catch (SecurityException e12) {
            Z("Unable to open camera due to " + e12.getMessage());
            C0(i.REOPENING);
            this.f74705i.e();
        } catch (RuntimeException e13) {
            a0("Unexpected error occurred when opening camera.", e13);
            D0(i.OPENING_WITH_ERROR, t.a.a(6));
        }
    }

    public static /* synthetic */ void u(t0 t0Var) {
        if (t0Var.j0()) {
            t0Var.B0(g0(t0Var.M), t0Var.M.h(), t0Var.M.i(), null, Collections.singletonList(e0.b.METERING_REPEATING));
        }
    }

    public static /* synthetic */ void v(t0 t0Var) {
        t0Var.H = false;
        t0Var.F = false;
        t0Var.Z("OpenCameraConfigAndClose is done, state: " + t0Var.f74701e);
        int iOrdinal = t0Var.f74701e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            n7.g.i(t0Var.n0());
            t0Var.c0();
            return;
        }
        if (iOrdinal != 7) {
            t0Var.Z("OpenCameraConfigAndClose finished while in state: " + t0Var.f74701e);
            return;
        }
        if (t0Var.f74708l == 0) {
            t0Var.L0(false);
            return;
        }
        t0Var.Z("OpenCameraConfigAndClose in error: " + f0(t0Var.f74708l));
        t0Var.f74705i.e();
    }

    private void v0() {
        int iOrdinal = this.f74701e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            K0(false);
            return;
        }
        if (iOrdinal != 5) {
            Z("open() ignored due to being in state: " + this.f74701e);
            return;
        }
        C0(i.REOPENING);
        if (n0() || this.H || this.f74708l != 0) {
            return;
        }
        n7.g.j(this.f74707k != null, "Camera Device should be open if session close is not complete");
        C0(i.OPENED);
        u0();
    }

    public static /* synthetic */ void w(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    public static /* synthetic */ void x(t0 t0Var, String str) {
        t0Var.getClass();
        t0Var.Z("Use case " + str + " INACTIVE");
        t0Var.f74696a.t(str);
        t0Var.M0();
    }

    private com.google.common.util.concurrent.f<Void> x0() {
        com.google.common.util.concurrent.f<Void> fVarH0 = h0();
        switch (this.f74701e.ordinal()) {
            case 1:
            case 5:
            case 6:
            case 7:
            case 8:
                if (!this.f74705i.a() && !this.Y1.c()) {
                    z = false;
                }
                this.Y1.a();
                C0(i.RELEASING);
                if (z) {
                    n7.g.i(n0());
                    X();
                }
                break;
            case 2:
            case 3:
            case 4:
                n7.g.i(this.f74707k == null);
                C0(i.RELEASING);
                n7.g.i(n0());
                X();
                break;
            case 9:
            case 10:
                C0(i.RELEASING);
                U(false);
                break;
            default:
                Z("release() ignored due to being in state: " + this.f74701e);
                break;
        }
        return fVarH0;
    }

    public static /* synthetic */ void y(t0 t0Var, String str, androidx.camera.core.impl.w wVar, androidx.camera.core.impl.d0 d0Var, androidx.camera.core.impl.x xVar, List list) {
        t0Var.getClass();
        t0Var.Z("Use case " + str + " UPDATED");
        t0Var.f74696a.u(str, wVar, d0Var, xVar, list);
        t0Var.M0();
    }

    public static /* synthetic */ com.google.common.util.concurrent.f z(j3 j3Var, DeferrableSurface deferrableSurface, Void r22) {
        j3Var.close();
        deferrableSurface.d();
        return j3Var.e(false);
    }

    private void z0() {
        if (this.M != null) {
            this.f74696a.s(this.M.f() + this.M.hashCode());
            this.f74696a.t(this.M.f() + this.M.hashCode());
            this.M.c();
            this.M = null;
        }
    }

    void A0(boolean z11) {
        n7.g.i(this.f74709m != null);
        Z("Resetting Capture Session");
        k3 k3Var = this.f74709m;
        androidx.camera.core.impl.w wVarG = k3Var.g();
        List<androidx.camera.core.impl.i> listF = k3Var.f();
        k3 k3VarP0 = p0();
        this.f74709m = k3VarP0;
        k3VarP0.h(wVarG);
        this.f74709m.a(listF);
        if (this.f74701e.ordinal() != 9) {
            Z("Skipping Capture Session state check due to current camera state: " + this.f74701e + " and previous session status: " + k3Var.b());
        } else if (this.D && k3Var.b()) {
            Z("Close camera before creating new session");
            C0(i.REOPENING_QUIRK);
        }
        if (this.E && k3Var.b()) {
            Z("ConfigAndClose is required when close the camera.");
            this.F = true;
        }
        y0(k3Var, z11);
    }

    void C0(i iVar) {
        D0(iVar, null);
    }

    void D0(i iVar, t.a aVar) {
        E0(iVar, aVar, true);
    }

    void E0(i iVar, t.a aVar, boolean z11) {
        e0.a aVar2;
        Z("Transitioning camera internal state: " + this.f74701e + " --> " + iVar);
        H0(iVar, aVar);
        this.f74701e = iVar;
        switch (iVar) {
            case RELEASED:
                aVar2 = e0.a.RELEASED;
                break;
            case RELEASING:
                aVar2 = e0.a.RELEASING;
                break;
            case INITIALIZED:
                aVar2 = e0.a.CLOSED;
                break;
            case PENDING_OPEN:
                aVar2 = e0.a.PENDING_OPEN;
                break;
            case OPENING_WITH_ERROR:
            case CLOSING:
            case REOPENING_QUIRK:
                aVar2 = e0.a.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                aVar2 = e0.a.OPENING;
                break;
            case OPENED:
                aVar2 = e0.a.OPEN;
                break;
            case CONFIGURED:
                aVar2 = e0.a.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + iVar);
        }
        this.B.e(this, aVar2, z11);
        this.f74702f.m(aVar2);
        this.f74703g.c(aVar2, aVar);
    }

    void F0(List<androidx.camera.core.impl.i> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.i iVar : list) {
            i.a aVarK = i.a.k(iVar);
            if (iVar.k() == 5 && iVar.d() != null) {
                aVarK.o(iVar.d());
            }
            if (!iVar.i().isEmpty() || !iVar.n() || T(aVarK)) {
                arrayList.add(aVarK.h());
            }
        }
        Z("Issue capture request");
        this.f74709m.a(arrayList);
    }

    void H0(i iVar, t.a aVar) {
        if (ka.a.h()) {
            ka.a.j("CX:C2State[" + this + "]", iVar.ordinal());
            if (aVar != null) {
                this.f74714r++;
            }
            if (this.f74714r > 0) {
                ka.a.j("CX:C2StateErrorCode[" + this + "]", aVar != null ? aVar.d() : 0);
            }
        }
    }

    void K0(boolean z11) {
        Z("Attempting to force open the camera.");
        if (this.B.i(this)) {
            t0(z11);
        } else {
            Z("No cameras available. Waiting for available camera before opening camera.");
            C0(i.PENDING_OPEN);
        }
    }

    void L0(boolean z11) {
        Z("Attempting to open the camera.");
        if (this.f74716x.b() && this.B.i(this)) {
            t0(z11);
        } else {
            Z("No cameras available. Waiting for available camera before opening camera.");
            C0(i.PENDING_OPEN);
        }
    }

    void M0() {
        w.h hVarE = this.f74696a.e();
        if (!hVarE.g()) {
            this.f74704h.W();
            this.f74709m.h(this.f74704h.C());
            return;
        }
        this.f74704h.b0(hVarE.c().q());
        hVarE.b(this.f74704h.C());
        this.f74709m.h(hVarE.c());
    }

    void U(boolean z11) {
        n7.g.j(this.f74701e == i.CLOSING || this.f74701e == i.RELEASING || (this.f74701e == i.REOPENING && this.f74708l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f74701e + " (error: " + f0(this.f74708l) + ")");
        A0(z11);
        this.f74709m.d();
    }

    void Z(String str) {
        a0(str, null);
    }

    @Override // i1.e0
    public com.google.common.util.concurrent.f<Void> a() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.o0
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return t0.F(this.f74582a, aVar);
            }
        });
    }

    androidx.camera.core.impl.w b0(DeferrableSurface deferrableSurface) {
        for (androidx.camera.core.impl.w wVar : this.f74696a.h()) {
            if (wVar.p().contains(deferrableSurface)) {
                return wVar;
            }
        }
        return null;
    }

    @Override // i1.e0
    public i1.v1<e0.a> c() {
        return this.f74702f;
    }

    void c0() {
        n7.g.i(this.f74701e == i.RELEASING || this.f74701e == i.CLOSING);
        n7.g.i(this.f74713q.isEmpty());
        this.f74707k = null;
        if (this.f74701e == i.CLOSING) {
            C0(i.INITIALIZED);
            return;
        }
        this.f74697b.h(this.f74716x);
        C0(i.RELEASED);
        c.a<Void> aVar = this.f74712p;
        if (aVar != null) {
            aVar.c(null);
            this.f74712p = null;
        }
    }

    @Override // i1.e0
    public void d() {
        this.f74698c.execute(new Runnable() { // from class: u0.b0
            @Override // java.lang.Runnable
            public final void run() {
                t0.H(this.f74301a);
            }
        });
    }

    @Override // b1.a2.c
    public void e(b1.a2 a2Var) {
        n7.g.g(a2Var);
        final String strI0 = i0(a2Var);
        final androidx.camera.core.impl.w wVarZ = this.L ? a2Var.z() : a2Var.x();
        final androidx.camera.core.impl.d0<?> d0VarL = a2Var.l();
        final androidx.camera.core.impl.x xVarG = a2Var.g();
        final List<e0.b> listE0 = e0(a2Var);
        this.f74698c.execute(new Runnable() { // from class: u0.n0
            @Override // java.lang.Runnable
            public final void run() {
                t0.D(this.f74550a, strI0, wVarZ, d0VarL, xVarG, listE0);
            }
        });
    }

    @Override // b1.a2.c
    public void f(b1.a2 a2Var) {
        n7.g.g(a2Var);
        final String strI0 = i0(a2Var);
        final androidx.camera.core.impl.w wVarZ = this.L ? a2Var.z() : a2Var.x();
        final androidx.camera.core.impl.d0<?> d0VarL = a2Var.l();
        final androidx.camera.core.impl.x xVarG = a2Var.g();
        final List<e0.b> listE0 = e0(a2Var);
        this.f74698c.execute(new Runnable() { // from class: u0.l0
            @Override // java.lang.Runnable
            public final void run() {
                t0.y(this.f74518a, strI0, wVarZ, d0VarL, xVarG, listE0);
            }
        });
    }

    @Override // b1.a2.c
    public void g(b1.a2 a2Var) {
        n7.g.g(a2Var);
        B0(i0(a2Var), this.L ? a2Var.z() : a2Var.x(), a2Var.l(), a2Var.g(), e0(a2Var));
    }

    @Override // i1.e0
    public CameraControlInternal h() {
        return this.f74704h;
    }

    @Override // i1.e0
    public androidx.camera.core.impl.f i() {
        return this.Y;
    }

    @Override // i1.e0
    public void j(final boolean z11) {
        this.f74698c.execute(new Runnable() { // from class: u0.s0
            @Override // java.lang.Runnable
            public final void run() {
                t0.A(this.f74680a, z11);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean j0() {
        try {
            return ((Boolean) androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.g0
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return t0.t(this.f74428a, aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e11) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e11);
        }
    }

    @Override // i1.e0
    public void k(Collection<b1.a2> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f74704h.M();
        q0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(G0(arrayList));
        try {
            this.f74698c.execute(new Runnable() { // from class: u0.k0
                @Override // java.lang.Runnable
                public final void run() {
                    t0.J(this.f74504a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e11) {
            a0("Unable to attach use cases.", e11);
            this.f74704h.v();
        }
    }

    @Override // i1.e0
    public void l(Collection<b1.a2> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(G0(arrayList));
        r0(new ArrayList(arrayList));
        this.f74698c.execute(new Runnable() { // from class: u0.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f74614a.J0(arrayList2);
            }
        });
    }

    @Override // i1.e0
    public i1.d0 m() {
        return this.f74706j;
    }

    @Override // b1.a2.c
    public void n(b1.a2 a2Var) {
        n7.g.g(a2Var);
        final String strI0 = i0(a2Var);
        this.f74698c.execute(new Runnable() { // from class: u0.m0
            @Override // java.lang.Runnable
            public final void run() {
                t0.x(this.f74543a, strI0);
            }
        });
    }

    boolean n0() {
        return this.f74713q.isEmpty();
    }

    @Override // i1.e0
    public void p(androidx.camera.core.impl.f fVar) {
        if (fVar == null) {
            fVar = i1.a0.a();
        }
        i1.h2 h2VarH = fVar.H(null);
        this.Y = fVar;
        synchronized (this.Z) {
            this.f74700d1 = h2VarH;
        }
    }

    @Override // i1.e0
    public void r(boolean z11) {
        this.L = z11;
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f74706j.f());
    }

    void u0() {
        n7.g.i(this.f74701e == i.OPENED);
        w.h hVarG = this.f74696a.g();
        if (!hVarG.g()) {
            Z("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.B.j(this.f74707k.getId(), this.A.c(this.f74707k.getId()))) {
            Z("Unable to create capture session in camera operating mode = " + this.A.e());
            return;
        }
        HashMap map = new HashMap();
        u4.m(this.f74696a.h(), this.f74696a.i(), map);
        this.f74709m.i(map);
        k3 k3Var = this.f74709m;
        l1.n.j(k3Var.c(hVarG.c(), (CameraDevice) n7.g.g(this.f74707k), this.Q.a()), new d(k3Var), this.f74698c);
    }

    void w0(final androidx.camera.core.impl.w wVar) {
        ScheduledExecutorService scheduledExecutorServiceD = k1.a.d();
        final w.d dVarD = wVar.d();
        if (dVarD != null) {
            a0("Posting surface closed", new Throwable());
            scheduledExecutorServiceD.execute(new Runnable() { // from class: u0.p0
                @Override // java.lang.Runnable
                public final void run() {
                    dVarD.a(wVar, w.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    com.google.common.util.concurrent.f<Void> y0(k3 k3Var, boolean z11) {
        k3Var.close();
        com.google.common.util.concurrent.f<Void> fVarE = k3Var.e(z11);
        Z("Releasing session in state " + this.f74701e.name());
        this.f74713q.put(k3Var, fVarE);
        l1.n.j(fVarE, new c(k3Var), k1.a.a());
        return fVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f74732a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ScheduledFuture<?> f74734a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicBoolean f74735b = new AtomicBoolean(false);

            a() {
                this.f74734a = t0.this.f74699d.schedule(new Runnable() { // from class: u0.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74770a.d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                if (this.f74735b.getAndSet(true)) {
                    return;
                }
                t0.this.f74698c.execute(new Runnable() { // from class: u0.w0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74778a.e();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                if (t0.this.f74701e == i.OPENING) {
                    t0.this.Z("Camera onError timeout, reopen it.");
                    t0.this.C0(i.REOPENING);
                    t0.this.f74705i.e();
                } else {
                    t0.this.Z("Camera skip reopen at state: " + t0.this.f74701e);
                }
            }

            public void c() {
                this.f74735b.set(true);
                this.f74734a.cancel(true);
            }

            public boolean f() {
                return this.f74735b.get();
            }
        }

        private h() {
            this.f74732a = null;
        }

        public void a() {
            a aVar = this.f74732a;
            if (aVar != null) {
                aVar.c();
            }
            this.f74732a = null;
        }

        public void b() {
            t0.this.Z("Camera receive onErrorCallback");
            a();
        }

        public boolean c() {
            a aVar = this.f74732a;
            return (aVar == null || aVar.f()) ? false : true;
        }

        public void d() {
            if (t0.this.f74701e != i.OPENING) {
                t0.this.Z("Don't need the onError timeout handler.");
                return;
            }
            t0.this.Z("Camera waiting for onError.");
            a();
            this.f74732a = new a();
        }

        /* synthetic */ h(t0 t0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class c implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k3 f74723a;

        c(k3 k3Var) {
            this.f74723a = k3Var;
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            t0.this.f74713q.remove(this.f74723a);
            int iOrdinal = t0.this.f74701e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 5) {
                if (iOrdinal != 6 && (iOrdinal != 7 || t0.this.f74708l == 0)) {
                    return;
                } else {
                    t0.this.Z("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (t0.this.n0()) {
                t0 t0Var = t0.this;
                if (t0Var.f74707k != null) {
                    t0Var.Z("closing camera");
                    v0.a.a(t0.this.f74707k);
                    t0.this.f74707k = null;
                }
            }
        }

        @Override // l1.c
        public void b(Throwable th2) {
        }
    }
}
