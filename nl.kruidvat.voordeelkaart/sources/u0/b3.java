package u0;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: CaptureCallbackContainer.java */
/* JADX INFO: loaded from: classes.dex */
final class b3 extends i1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f74304a;

    private b3(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f74304a = captureCallback;
    }

    static b3 f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new b3(captureCallback);
    }

    CameraCaptureSession.CaptureCallback g() {
        return this.f74304a;
    }
}
