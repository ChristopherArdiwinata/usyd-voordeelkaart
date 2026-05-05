package v0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraCaptureSessionCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class u extends v {
    u(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // v0.v, v0.f.a
    public int b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77077a.captureBurstRequests(list, executor, captureCallback);
    }

    @Override // v0.v, v0.f.a
    public int c(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77077a.setRepeatingBurstRequests(list, executor, captureCallback);
    }

    @Override // v0.v, v0.f.a
    public int d(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77077a.setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
