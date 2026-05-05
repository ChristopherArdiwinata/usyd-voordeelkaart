package u0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import y0.h;

/* JADX INFO: compiled from: SynchronizedCaptureSessionImpl.java */
/* JADX INFO: loaded from: classes.dex */
class j5 extends f5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ScheduledExecutorService f74491o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f74492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<DeferrableSurface> f74493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    com.google.common.util.concurrent.f<List<Void>> f74494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final y0.i f74495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final y0.h f74496t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final y0.t f74497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final y0.v f74498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f74499w;

    j5(i1.d2 d2Var, i1.d2 d2Var2, n3 n3Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(n3Var, executor, scheduledExecutorService, handler);
        this.f74492p = new Object();
        this.f74499w = new AtomicBoolean(false);
        this.f74495s = new y0.i(d2Var, d2Var2);
        this.f74497u = new y0.t(d2Var.a(CaptureSessionStuckQuirk.class) || d2Var.a(IncorrectCaptureStateQuirk.class));
        this.f74496t = new y0.h(d2Var2);
        this.f74498v = new y0.v(d2Var2);
        this.f74491o = scheduledExecutorService;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f I(j5 j5Var, CameraDevice cameraDevice, w0.o oVar, List list, List list2) {
        if (j5Var.f74498v.a()) {
            j5Var.K();
        }
        j5Var.L("start openCaptureSession");
        return super.k(cameraDevice, oVar, list);
    }

    public static /* synthetic */ void J(j5 j5Var) {
        j5Var.L("Session call super.close()");
        super.close();
    }

    private void K() {
        Iterator<z4> it = this.f74413b.d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    void L(String str) {
        b1.y0.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // u0.f5, u0.z4
    public void close() {
        if (!this.f74499w.compareAndSet(false, true)) {
            L("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f74498v.a()) {
            try {
                L("Call abortCaptures() before closing session.");
                b();
            } catch (Exception e11) {
                L("Exception when calling abortCaptures()" + e11);
            }
        }
        L("Session call close()");
        this.f74497u.e().h(new Runnable() { // from class: u0.h5
            @Override // java.lang.Runnable
            public final void run() {
                j5.J(this.f74440a);
            }
        }, c());
    }

    @Override // u0.f5, u0.z4
    public void e() {
        super.e();
        this.f74497u.g();
    }

    @Override // u0.f5, u0.z4
    public void f(int i11) {
        super.f(i11);
        if (i11 == 5) {
            synchronized (this.f74492p) {
                try {
                    if (F() && this.f74493q != null) {
                        L("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<DeferrableSurface> it = this.f74493q.iterator();
                        while (it.hasNext()) {
                            it.next().d();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // u0.f5, u0.z4
    public int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.h(captureRequest, this.f74497u.d(captureCallback));
    }

    @Override // u0.f5, u0.z4.a
    public com.google.common.util.concurrent.f<List<Surface>> j(List<DeferrableSurface> list, long j11) {
        com.google.common.util.concurrent.f<List<Surface>> fVarJ;
        synchronized (this.f74492p) {
            this.f74493q = list;
            fVarJ = super.j(list, j11);
        }
        return fVarJ;
    }

    @Override // u0.f5, u0.z4.a
    public com.google.common.util.concurrent.f<Void> k(final CameraDevice cameraDevice, final w0.o oVar, final List<DeferrableSurface> list) {
        com.google.common.util.concurrent.f<Void> fVarS;
        synchronized (this.f74492p) {
            try {
                List<z4> listD = this.f74413b.d();
                ArrayList arrayList = new ArrayList();
                Iterator<z4> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().p());
                }
                com.google.common.util.concurrent.f<List<Void>> fVarW = l1.n.w(arrayList);
                this.f74494r = fVarW;
                fVarS = l1.n.s(l1.d.a(fVarW).e(new l1.a() { // from class: u0.i5
                    @Override // l1.a
                    public final com.google.common.util.concurrent.f apply(Object obj) {
                        return j5.I(this.f74460a, cameraDevice, oVar, list, (List) obj);
                    }
                }, c()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVarS;
    }

    @Override // u0.f5, u0.z4
    public int m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.m(list, this.f74497u.d(captureCallback));
    }

    @Override // u0.z4
    public com.google.common.util.concurrent.f<Void> p() {
        return l1.n.q(1500L, this.f74491o, this.f74497u.e());
    }

    @Override // u0.f5, u0.z4.c
    public void s(z4 z4Var) {
        synchronized (this.f74492p) {
            this.f74495s.a(this.f74493q);
        }
        L("onClosed()");
        super.s(z4Var);
    }

    @Override // u0.f5, u0.z4.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f74492p) {
            try {
                if (F()) {
                    this.f74495s.a(this.f74493q);
                } else {
                    com.google.common.util.concurrent.f<List<Void>> fVar = this.f74494r;
                    if (fVar != null) {
                        fVar.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zStop;
    }

    @Override // u0.f5, u0.z4.c
    public void u(z4 z4Var) {
        L("Session onConfigured()");
        this.f74496t.c(z4Var, this.f74413b.e(), this.f74413b.d(), new h.a() { // from class: u0.g5
            @Override // y0.h.a
            public final void a(z4 z4Var2) {
                super/*u0.f5*/.u(z4Var2);
            }
        });
    }
}
