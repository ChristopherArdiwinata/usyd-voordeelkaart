package u0;

import a1.l;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import androidx.concurrent.futures.c;
import b1.p0;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import t0.a;
import u0.x;

/* JADX INFO: compiled from: Camera2CameraControlImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class x implements CameraControlInternal {
    private int A;
    private long B;
    private final a C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f74800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f74801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f74802d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v0.b0 f74803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraControlInternal.c f74804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w.b f74805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final z3 f74806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q5 f74807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n5 f74808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i4 f74809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final r3 f74810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    s5 f74811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a1.g f74812n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final f1 f74813o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p5 f74814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f74815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p0.j f74816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f74817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile int f74818t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile boolean f74819u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile int f74820v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final y0.a f74821w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f74822x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicLong f74823y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile com.google.common.util.concurrent.f<Void> f74824z;

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class a extends i1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set<i1.l> f74825a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<i1.l, Executor> f74826b = new ArrayMap();

        a() {
        }

        @Override // i1.l
        public void a(final int i11) {
            for (final i1.l lVar : this.f74825a) {
                try {
                    this.f74826b.get(lVar).execute(new Runnable() { // from class: u0.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            lVar.a(i11);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    b1.y0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e11);
                }
            }
        }

        @Override // i1.l
        public void b(final int i11, final i1.v vVar) {
            for (final i1.l lVar : this.f74825a) {
                try {
                    this.f74826b.get(lVar).execute(new Runnable() { // from class: u0.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            lVar.b(i11, vVar);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    b1.y0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e11);
                }
            }
        }

        @Override // i1.l
        public void c(final int i11, final i1.n nVar) {
            for (final i1.l lVar : this.f74825a) {
                try {
                    this.f74826b.get(lVar).execute(new Runnable() { // from class: u0.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            lVar.c(i11, nVar);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    b1.y0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e11);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(Executor executor, i1.l lVar) {
            this.f74825a.add(lVar);
            this.f74826b.put(lVar, executor);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void j(i1.l lVar) {
            this.f74825a.remove(lVar);
            this.f74826b.remove(lVar);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<c> f74827a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f74828b;

        b(Executor executor) {
            this.f74828b = executor;
        }

        public static /* synthetic */ void a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f74827a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f74827a.removeAll(hashSet);
        }

        void b(c cVar) {
            this.f74827a.add(cVar);
        }

        void c(c cVar) {
            this.f74827a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f74828b.execute(new Runnable() { // from class: u0.y
                @Override // java.lang.Runnable
                public final void run() {
                    x.b.a(this.f74841a, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    x(v0.b0 b0Var, ScheduledExecutorService scheduledExecutorService, Executor executor, CameraControlInternal.c cVar, i1.d2 d2Var) {
        w.b bVar = new w.b();
        this.f74805g = bVar;
        this.f74815q = 0;
        this.f74817s = 0;
        this.f74819u = false;
        this.f74820v = 2;
        this.f74822x = true;
        this.f74823y = new AtomicLong(0L);
        this.f74824z = l1.n.p(null);
        this.A = 1;
        this.B = 0L;
        a aVar = new a();
        this.C = aVar;
        this.f74803e = b0Var;
        this.f74804f = cVar;
        this.f74801c = executor;
        this.f74814p = new p5(executor);
        b bVar2 = new b(executor);
        this.f74800b = bVar2;
        bVar.y(this.A);
        bVar.j(b3.f(bVar2));
        bVar.j(aVar);
        this.f74810l = new r3(this, b0Var, executor);
        this.f74806h = new z3(this, scheduledExecutorService, executor, d2Var);
        this.f74807i = new q5(this, b0Var, executor);
        this.f74808j = new n5(this, b0Var, executor);
        this.f74818t = b0Var.c();
        this.f74809k = new i4(this, b0Var, executor);
        this.f74811m = new w5(b0Var, executor);
        this.f74821w = new y0.a(d2Var);
        this.f74812n = new a1.g(this, executor);
        this.f74813o = new f1(this, b0Var, d2Var, executor, scheduledExecutorService);
    }

    public static int F(v0.b0 b0Var, int i11) {
        int[] iArr = (int[]) b0Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return Q(i11, iArr) ? i11 : Q(1, iArr) ? 1 : 0;
    }

    private int H(int i11) {
        int[] iArr = (int[]) this.f74803e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return Q(i11, iArr) ? i11 : Q(1, iArr) ? 1 : 0;
    }

    private boolean N() {
        return J() > 0;
    }

    private static boolean Q(int i11, int[] iArr) {
        for (int i12 : iArr) {
            if (i11 == i12) {
                return true;
            }
        }
        return false;
    }

    static boolean R(TotalCaptureResult totalCaptureResult, long j11) {
        Long l11;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof i1.p2) && (l11 = (Long) ((i1.p2) tag).d("CameraControlSessionUpdateId")) != null && l11.longValue() >= j11;
    }

    private void V() {
        i.a aVar = new i.a();
        aVar.u(this.A);
        aVar.v(true);
        a.C1072a c1072a = new a.C1072a();
        c1072a.f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(E(1)));
        c1072a.f(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c1072a.c());
        d0(Collections.singletonList(aVar.h()));
    }

    private com.google.common.util.concurrent.f<Void> g0(final long j11) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.r
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return x.o(this.f74637a, j11, aVar);
            }
        });
    }

    public static /* synthetic */ Object o(x xVar, final long j11, final c.a aVar) {
        xVar.getClass();
        xVar.t(new c() { // from class: u0.s
            @Override // u0.x.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return x.s(j11, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j11;
    }

    public static /* synthetic */ Object p(final x xVar, final c.a aVar) {
        xVar.f74801c.execute(new Runnable() { // from class: u0.q
            @Override // java.lang.Runnable
            public final void run() {
                x xVar2 = this.f74612a;
                l1.n.t(xVar2.g0(xVar2.f0()), aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    public static /* synthetic */ boolean s(long j11, c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!R(totalCaptureResult, j11)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    public i4 A() {
        return this.f74809k;
    }

    public p0.j B() {
        return this.f74816r;
    }

    public androidx.camera.core.impl.w C() {
        this.f74805g.y(this.A);
        this.f74805g.t(D());
        this.f74805g.o("CameraControlSessionUpdateId", Long.valueOf(this.B));
        return this.f74805g.p();
    }

    androidx.camera.core.impl.k D() {
        a.C1072a c1072a = new a.C1072a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        k.c cVar = k.c.REQUIRED;
        c1072a.g(key, 1, cVar);
        this.f74806h.g(c1072a);
        this.f74807i.a(c1072a);
        int iA = this.f74806h.s() ? 5 : 1;
        if (this.f74819u) {
            iA = 6;
        } else if (S()) {
            c1072a.g(CaptureRequest.FLASH_MODE, 2, cVar);
            if (Build.VERSION.SDK_INT >= 35) {
                if (this.f74817s == 1) {
                    c1072a.g(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.f74818t), cVar);
                } else if (this.f74817s == 2) {
                    c1072a.g(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.f74803e.c()), cVar);
                }
            }
        } else {
            int i11 = this.f74820v;
            if (i11 == 0) {
                iA = this.f74821w.a(2);
            } else if (i11 == 1) {
                iA = 3;
            } else if (i11 == 2) {
                iA = 1;
            }
        }
        c1072a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(E(iA)), cVar);
        c1072a.g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(H(1)), cVar);
        this.f74810l.c(c1072a);
        this.f74812n.i(c1072a);
        return c1072a.c();
    }

    int E(int i11) {
        return F(this.f74803e, i11);
    }

    int G(int i11) {
        int[] iArr = (int[]) this.f74803e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (Q(i11, iArr)) {
            return i11;
        }
        if (Q(4, iArr)) {
            return 4;
        }
        return Q(1, iArr) ? 1 : 0;
    }

    public n5 I() {
        return this.f74808j;
    }

    int J() {
        int i11;
        synchronized (this.f74802d) {
            i11 = this.f74815q;
        }
        return i11;
    }

    public q5 K() {
        return this.f74807i;
    }

    public s5 L() {
        return this.f74811m;
    }

    void M() {
        synchronized (this.f74802d) {
            this.f74815q++;
        }
    }

    public boolean O() {
        int iA = this.f74814p.a();
        b1.y0.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iA);
        return iA > 0;
    }

    boolean P() {
        return this.f74819u;
    }

    boolean S() {
        return this.f74817s != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(c cVar) {
        this.f74800b.c(cVar);
    }

    void U(final i1.l lVar) {
        this.f74801c.execute(new Runnable() { // from class: u0.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f74580a.C.j(lVar);
            }
        });
    }

    void W() {
        b0(1);
    }

    void X(boolean z11) {
        b1.y0.a("Camera2CameraControlImp", "setActive: isActive = " + z11);
        this.f74806h.t(z11);
        this.f74807i.f(z11);
        this.f74809k.d(z11);
        this.f74808j.f(z11);
        this.f74810l.b(z11);
        this.f74812n.o(z11);
        if (z11) {
            return;
        }
        this.f74816r = null;
        this.f74814p.b();
    }

    void Y(boolean z11) {
        this.f74822x = z11;
    }

    public void Z(boolean z11) {
        this.f74809k.f(z11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a() {
        this.f74811m.a();
    }

    public void a0(Rational rational) {
        this.f74806h.u(rational);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void b(w.b bVar) {
        this.f74811m.b(bVar);
    }

    void b0(int i11) {
        this.A = i11;
        this.f74806h.v(i11);
        this.f74813o.g(this.A);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> c(final List<androidx.camera.core.impl.i> list, final int i11, final int i12) {
        if (N()) {
            final int iY = y();
            return l1.d.a(l1.n.s(this.f74824z)).e(new l1.a() { // from class: u0.t
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return this.f74691a.f74813o.h(list, i11, iY, i12);
                }
            }, this.f74801c);
        }
        b1.y0.l("Camera2CameraControlImp", "Camera is not active.");
        return l1.n.n(new CameraControl$OperationCanceledException("Camera is not active."));
    }

    public void c0(boolean z11) {
        this.f74811m.e(z11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void d(int i11) {
        if (!N()) {
            b1.y0.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f74820v = i11;
        b1.y0.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f74820v);
        s5 s5Var = this.f74811m;
        boolean z11 = true;
        if (this.f74820v != 1 && this.f74820v != 0) {
            z11 = false;
        }
        s5Var.d(z11);
        this.f74824z = e0();
    }

    void d0(List<androidx.camera.core.impl.i> list) {
        this.f74804f.b(list);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public androidx.camera.core.impl.k e() {
        return this.f74812n.n();
    }

    public com.google.common.util.concurrent.f<Void> e0() {
        return l1.n.s(androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.p
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return x.p(this.f74590a, aVar);
            }
        }));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void f(androidx.camera.core.impl.k kVar) {
        this.f74812n.g(l.a.e(kVar).d()).h(new Runnable() { // from class: u0.m
            @Override // java.lang.Runnable
            public final void run() {
                x.j();
            }
        }, k1.a.a());
    }

    long f0() {
        this.B = this.f74823y.getAndIncrement();
        this.f74804f.a();
        return this.B;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<h1.l> g(final int i11, final int i12) {
        if (N()) {
            final int iY = y();
            return l1.d.a(l1.n.s(this.f74824z)).e(new l1.a() { // from class: u0.k
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return l1.n.p(this.f74500a.f74813o.c(i11, iY, i12));
                }
            }, this.f74801c);
        }
        b1.y0.l("Camera2CameraControlImp", "Camera is not active.");
        return l1.n.n(new CameraControl$OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void h() {
        this.f74812n.j().h(new Runnable() { // from class: u0.n
            @Override // java.lang.Runnable
            public final void run() {
                x.k();
            }
        }, k1.a.a());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void i(p0.j jVar) {
        this.f74816r = jVar;
    }

    void t(c cVar) {
        this.f74800b.b(cVar);
    }

    void u(final Executor executor, final i1.l lVar) {
        this.f74801c.execute(new Runnable() { // from class: u0.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f74515a.C.i(executor, lVar);
            }
        });
    }

    void v() {
        synchronized (this.f74802d) {
            try {
                int i11 = this.f74815q;
                if (i11 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f74815q = i11 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void w(boolean z11) {
        if (this.f74819u == z11) {
            return;
        }
        if (z11 && S()) {
            V();
            this.f74817s = 0;
            this.f74808j.c();
        }
        this.f74819u = z11;
        f0();
    }

    void x(int i11) {
        if (this.f74819u) {
            return;
        }
        this.f74817s = i11;
        if (i11 == 0) {
            V();
        }
        f0();
    }

    public int y() {
        return this.f74820v;
    }

    public z3 z() {
        return this.f74806h;
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void k() {
    }
}
