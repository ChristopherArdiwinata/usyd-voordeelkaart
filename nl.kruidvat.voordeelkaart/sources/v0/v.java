package v0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Executor;
import v0.f;

/* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class v implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraCaptureSession f77077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f77078b;

    /* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f77079a;

        a(Handler handler) {
            this.f77079a = handler;
        }
    }

    v(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f77077a = (CameraCaptureSession) n7.g.g(cameraCaptureSession);
        this.f77078b = obj;
    }

    static f.a e(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new v(cameraCaptureSession, new a(handler));
    }

    @Override // v0.f.a
    public CameraCaptureSession a() {
        return this.f77077a;
    }

    @Override // v0.f.a
    public int b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77077a.captureBurst(list, new f.b(executor, captureCallback), ((a) this.f77078b).f77079a);
    }

    @Override // v0.f.a
    public int c(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77077a.setRepeatingBurst(list, new f.b(executor, captureCallback), ((a) this.f77078b).f77079a);
    }

    @Override // v0.f.a
    public int d(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77077a.setRepeatingRequest(captureRequest, new f.b(executor, captureCallback), ((a) this.f77078b).f77079a);
    }
}
