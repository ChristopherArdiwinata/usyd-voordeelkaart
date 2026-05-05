package u0;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import t0.a;
import u0.x;

/* JADX INFO: compiled from: FocusMeteringControl.java */
/* JADX INFO: loaded from: classes.dex */
class z3 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final MeteringRectangle[] f74907x = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f74908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f74909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f74910c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y0.m f74913f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture<?> f74916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ScheduledFuture<?> f74917j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MeteringRectangle[] f74924q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MeteringRectangle[] f74925r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MeteringRectangle[] f74926s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    c.a<Object> f74927t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c.a<Void> f74928u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f74929v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private x.c f74930w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f74911d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Rational f74912e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f74914g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Integer f74915h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f74918k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f74919l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f74920m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f74921n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private x.c f74922o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private x.c f74923p = null;

    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class a extends i1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f74931a;

        a(c.a aVar) {
            this.f74931a = aVar;
        }

        @Override // i1.l
        public void a(int i11) {
            c.a aVar = this.f74931a;
            if (aVar != null) {
                aVar.f(new CameraControl$OperationCanceledException("Camera is closed"));
            }
        }

        @Override // i1.l
        public void b(int i11, i1.v vVar) {
            c.a aVar = this.f74931a;
            if (aVar != null) {
                aVar.c(vVar);
            }
        }

        @Override // i1.l
        public void c(int i11, i1.n nVar) {
            c.a aVar = this.f74931a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(nVar));
            }
        }
    }

    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class b extends i1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f74933a;

        b(c.a aVar) {
            this.f74933a = aVar;
        }

        @Override // i1.l
        public void a(int i11) {
            c.a aVar = this.f74933a;
            if (aVar != null) {
                aVar.f(new CameraControl$OperationCanceledException("Camera is closed"));
            }
        }

        @Override // i1.l
        public void b(int i11, i1.v vVar) {
            if (this.f74933a != null) {
                b1.y0.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f74933a.c(null);
            }
        }

        @Override // i1.l
        public void c(int i11, i1.n nVar) {
            c.a aVar = this.f74933a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(nVar));
            }
        }
    }

    z3(x xVar, ScheduledExecutorService scheduledExecutorService, Executor executor, i1.d2 d2Var) {
        MeteringRectangle[] meteringRectangleArr = f74907x;
        this.f74924q = meteringRectangleArr;
        this.f74925r = meteringRectangleArr;
        this.f74926s = meteringRectangleArr;
        this.f74927t = null;
        this.f74928u = null;
        this.f74929v = false;
        this.f74930w = null;
        this.f74908a = xVar;
        this.f74909b = executor;
        this.f74910c = scheduledExecutorService;
        this.f74913f = new y0.m(d2Var);
    }

    public static /* synthetic */ boolean a(z3 z3Var, int i11, long j11, TotalCaptureResult totalCaptureResult) {
        z3Var.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i11 || !x.R(totalCaptureResult, j11)) {
            return false;
        }
        z3Var.l();
        return true;
    }

    public static /* synthetic */ void b(z3 z3Var, boolean z11, c.a aVar) {
        z3Var.f74908a.T(z3Var.f74930w);
        z3Var.f74929v = z11;
        z3Var.o(aVar);
    }

    public static /* synthetic */ Object c(final z3 z3Var, final boolean z11, final c.a aVar) {
        z3Var.f74909b.execute(new Runnable() { // from class: u0.w3
            @Override // java.lang.Runnable
            public final void run() {
                z3.b(this.f74780a, z11, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    public static /* synthetic */ boolean e(z3 z3Var, long j11, c.a aVar, TotalCaptureResult totalCaptureResult) {
        z3Var.getClass();
        boolean z11 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        b1.y0.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z11);
        if (z11 != z3Var.f74929v || !x.R(totalCaptureResult, j11)) {
            return false;
        }
        b1.y0.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z11);
        if (aVar != null) {
            aVar.c(null);
        }
        return true;
    }

    public static /* synthetic */ Object f(final z3 z3Var, final c.a aVar) {
        z3Var.f74909b.execute(new Runnable() { // from class: u0.x3
            @Override // java.lang.Runnable
            public final void run() {
                this.f74832a.y(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    private void k() {
        ScheduledFuture<?> scheduledFuture = this.f74917j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f74917j = null;
        }
    }

    private void l() {
        c.a<Void> aVar = this.f74928u;
        if (aVar != null) {
            aVar.c(null);
            this.f74928u = null;
        }
    }

    private void m() {
        ScheduledFuture<?> scheduledFuture = this.f74916i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f74916i = null;
        }
    }

    private void o(final c.a<Void> aVar) {
        if (!this.f74911d) {
            if (aVar != null) {
                aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
            }
        } else {
            final long jF0 = this.f74908a.f0();
            x.c cVar = new x.c() { // from class: u0.y3
                @Override // u0.x.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return z3.e(this.f74862a, jF0, aVar, totalCaptureResult);
                }
            };
            this.f74930w = cVar;
            this.f74908a.t(cVar);
        }
    }

    private void p(String str) {
        this.f74908a.T(this.f74922o);
        c.a<Object> aVar = this.f74927t;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException(str));
            this.f74927t = null;
        }
    }

    private void q(String str) {
        this.f74908a.T(this.f74923p);
        c.a<Void> aVar = this.f74928u;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException(str));
            this.f74928u = null;
        }
    }

    private boolean w() {
        return this.f74924q.length > 0;
    }

    void g(a.C1072a c1072a) {
        int iR = this.f74914g ? 1 : r();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer numValueOf = Integer.valueOf(this.f74908a.G(iR));
        k.c cVar = k.c.REQUIRED;
        c1072a.g(key, numValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f74924q;
        if (meteringRectangleArr.length != 0) {
            c1072a.g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f74925r;
        if (meteringRectangleArr2.length != 0) {
            c1072a.g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f74926s;
        if (meteringRectangleArr3.length != 0) {
            c1072a.g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    void h(boolean z11, boolean z12) {
        if (this.f74911d) {
            i.a aVar = new i.a();
            aVar.v(true);
            aVar.u(this.f74921n);
            a.C1072a c1072a = new a.C1072a();
            if (z11) {
                c1072a.f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z12) {
                c1072a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(c1072a.c());
            this.f74908a.d0(Collections.singletonList(aVar.h()));
        }
    }

    void i(c.a<Void> aVar) {
        q("Cancelled by another cancelFocusAndMetering()");
        p("Cancelled by cancelFocusAndMetering()");
        this.f74928u = aVar;
        m();
        k();
        if (w()) {
            h(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f74907x;
        this.f74924q = meteringRectangleArr;
        this.f74925r = meteringRectangleArr;
        this.f74926s = meteringRectangleArr;
        this.f74914g = false;
        final long jF0 = this.f74908a.f0();
        if (this.f74928u != null) {
            final int iG = this.f74908a.G(r());
            x.c cVar = new x.c() { // from class: u0.t3
                @Override // u0.x.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return z3.a(this.f74751a, iG, jF0, totalCaptureResult);
                }
            };
            this.f74923p = cVar;
            this.f74908a.t(cVar);
        }
    }

    void j() {
        i(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> n(final boolean z11) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i11);
            return l1.n.p(null);
        }
        if (this.f74908a.E(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return l1.n.p(null);
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.u3
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return z3.c(this.f74760a, z11, aVar);
            }
        });
    }

    int r() {
        return this.f74921n != 3 ? 4 : 3;
    }

    boolean s() {
        return this.f74929v;
    }

    void t(boolean z11) {
        if (z11 == this.f74911d) {
            return;
        }
        this.f74911d = z11;
        if (this.f74911d) {
            return;
        }
        j();
    }

    public void u(Rational rational) {
        this.f74912e = rational;
    }

    void v(int i11) {
        this.f74921n = i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> x() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: u0.v3
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return z3.f(this.f74773a, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(c.a<Void> aVar) {
        b1.y0.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f74911d) {
            if (aVar != null) {
                aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        i.a aVar2 = new i.a();
        aVar2.u(this.f74921n);
        aVar2.v(true);
        a.C1072a c1072a = new a.C1072a();
        c1072a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c1072a.c());
        aVar2.c(new b(aVar));
        this.f74908a.d0(Collections.singletonList(aVar2.h()));
    }

    void z(c.a<i1.v> aVar, boolean z11) {
        if (!this.f74911d) {
            if (aVar != null) {
                aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        i.a aVar2 = new i.a();
        aVar2.u(this.f74921n);
        aVar2.v(true);
        a.C1072a c1072a = new a.C1072a();
        c1072a.f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z11) {
            c1072a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f74908a.E(1)), k.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.e(c1072a.c());
        aVar2.c(new a(aVar));
        this.f74908a.d0(Collections.singletonList(aVar2.h()));
    }
}
