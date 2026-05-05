package u0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: SynchronizedCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
public interface z4 {

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public interface a {
        Executor c();

        com.google.common.util.concurrent.f<List<Surface>> j(List<DeferrableSurface> list, long j11);

        com.google.common.util.concurrent.f<Void> k(CameraDevice cameraDevice, w0.o oVar, List<DeferrableSurface> list);

        w0.o o(int i11, List<w0.i> list, c cVar);

        boolean stop();
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f74935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f74936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f74937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n3 f74938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i1.d2 f74939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final i1.d2 f74940f;

        b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, n3 n3Var, i1.d2 d2Var, i1.d2 d2Var2) {
            this.f74935a = executor;
            this.f74936b = scheduledExecutorService;
            this.f74937c = handler;
            this.f74938d = n3Var;
            this.f74939e = d2Var;
            this.f74940f = d2Var2;
        }

        a a() {
            return new j5(this.f74939e, this.f74940f, this.f74938d, this.f74935a, this.f74936b, this.f74937c);
        }
    }

    void a() throws CameraAccessException;

    void b() throws CameraAccessException;

    void close();

    c d();

    void e();

    void f(int i11);

    CameraDevice g();

    int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    List<CaptureRequest> i(CaptureRequest captureRequest) throws CameraAccessException;

    int l(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int m(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    v0.f n();

    com.google.common.util.concurrent.f<Void> p();

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static abstract class c {
        void q(z4 z4Var) {
        }

        void r(z4 z4Var) {
        }

        public void s(z4 z4Var) {
        }

        public void t(z4 z4Var) {
        }

        void u(z4 z4Var) {
        }

        void v(z4 z4Var) {
        }

        void w(z4 z4Var) {
        }

        void x(z4 z4Var, Surface surface) {
        }
    }
}
