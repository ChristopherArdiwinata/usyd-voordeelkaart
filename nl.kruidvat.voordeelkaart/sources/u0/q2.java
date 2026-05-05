package u0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import i1.e2;
import i1.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import u0.j3;

/* JADX INFO: compiled from: Camera2RequestProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class q2 implements i1.e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j3 f74617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<i1.i2> f74618c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile androidx.camera.core.impl.w f74620e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f74616a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f74619d = false;

    /* JADX INFO: compiled from: Camera2RequestProcessor.java */
    private class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e2.a f74621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e2.b f74622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f74623c;

        a(e2.b bVar, e2.a aVar, boolean z11) {
            this.f74621a = aVar;
            this.f74622b = bVar;
            this.f74623c = z11;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j11) {
            this.f74621a.onCaptureBufferLost(this.f74622b, j11, q2.this.h(surface));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f74621a.onCaptureCompleted(this.f74622b, new i(totalCaptureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f74621a.onCaptureFailed(this.f74622b, new h(n.a.ERROR, captureFailure));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f74621a.onCaptureProgressed(this.f74622b, new i(captureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i11) {
            if (this.f74623c) {
                this.f74621a.onCaptureSequenceAborted(i11);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i11, long j11) {
            if (this.f74623c) {
                this.f74621a.onCaptureSequenceCompleted(i11, j11);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j11, long j12) {
            this.f74621a.onCaptureStarted(this.f74622b, j12, j11);
        }
    }

    public q2(j3 j3Var, List<i1.i2> list) {
        n7.g.b(j3Var.f74476j == j3.c.OPENED, "CaptureSession state must be OPENED. Current state:" + j3Var.f74476j);
        this.f74617b = j3Var;
        this.f74618c = Collections.unmodifiableList(new ArrayList(list));
    }

    private boolean f(List<e2.b> list) {
        Iterator<e2.b> it = list.iterator();
        while (it.hasNext()) {
            if (!j(it.next())) {
                return false;
            }
        }
        return true;
    }

    private DeferrableSurface i(int i11) {
        synchronized (this.f74616a) {
            try {
                List<i1.i2> list = this.f74618c;
                if (list == null) {
                    return null;
                }
                for (i1.i2 i2Var : list) {
                    if (i2Var.q() == i11) {
                        return i2Var;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean j(e2.b bVar) {
        if (bVar.getTargetOutputConfigIds().isEmpty()) {
            b1.y0.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds");
            return false;
        }
        for (Integer num : bVar.getTargetOutputConfigIds()) {
            if (i(num.intValue()) == null) {
                b1.y0.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + num + ") is not a valid id");
                return false;
            }
        }
        return true;
    }

    @Override // i1.e2
    public void a() {
        j3 j3Var;
        synchronized (this.f74616a) {
            try {
                if (!this.f74619d && (j3Var = this.f74617b) != null) {
                    j3Var.C();
                }
            } finally {
            }
        }
    }

    @Override // i1.e2
    public void b() {
        j3 j3Var;
        synchronized (this.f74616a) {
            try {
                if (!this.f74619d && (j3Var = this.f74617b) != null) {
                    j3Var.n();
                }
            } finally {
            }
        }
    }

    @Override // i1.e2
    public int c(e2.b bVar, e2.a aVar) {
        synchronized (this.f74616a) {
            try {
                if (!this.f74619d && j(bVar) && this.f74617b != null) {
                    w.b bVar2 = new w.b();
                    bVar2.y(bVar.getTemplateId());
                    bVar2.t(bVar.getParameters());
                    bVar2.e(b3.f(new a(bVar, aVar, true)));
                    if (this.f74620e != null) {
                        Iterator<i1.l> it = this.f74620e.k().iterator();
                        while (it.hasNext()) {
                            bVar2.e(it.next());
                        }
                        i1.p2 p2VarJ = this.f74620e.l().j();
                        for (String str : p2VarJ.e()) {
                            bVar2.o(str, p2VarJ.d(str));
                        }
                    }
                    Iterator<Integer> it2 = bVar.getTargetOutputConfigIds().iterator();
                    while (it2.hasNext()) {
                        bVar2.l(i(it2.next().intValue()));
                    }
                    return this.f74617b.z(bVar2.p());
                }
                return -1;
            } finally {
            }
        }
    }

    @Override // i1.e2
    public int d(e2.b bVar, e2.a aVar) {
        return e(Arrays.asList(bVar), aVar);
    }

    @Override // i1.e2
    public int e(List<e2.b> list, e2.a aVar) {
        synchronized (this.f74616a) {
            try {
                if (!this.f74619d && f(list) && this.f74617b != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z11 = true;
                    for (e2.b bVar : list) {
                        i.a aVar2 = new i.a();
                        aVar2.u(bVar.getTemplateId());
                        aVar2.r(bVar.getParameters());
                        aVar2.c(b3.f(new a(bVar, aVar, z11)));
                        Iterator<Integer> it = bVar.getTargetOutputConfigIds().iterator();
                        while (it.hasNext()) {
                            aVar2.f(i(it.next().intValue()));
                        }
                        arrayList.add(aVar2.h());
                        z11 = false;
                    }
                    return this.f74617b.x(arrayList);
                }
                return -1;
            } finally {
            }
        }
    }

    public void g() {
        synchronized (this.f74616a) {
            this.f74619d = true;
            this.f74617b = null;
            this.f74620e = null;
            this.f74618c = null;
        }
    }

    int h(Surface surface) {
        synchronized (this.f74616a) {
            try {
                List<i1.i2> list = this.f74618c;
                if (list == null) {
                    return -1;
                }
                for (i1.i2 i2Var : list) {
                    try {
                        if (i2Var.j().get() == surface) {
                            return i2Var.q();
                        }
                        continue;
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(androidx.camera.core.impl.w wVar) {
        synchronized (this.f74616a) {
            this.f74620e = wVar;
        }
    }
}
