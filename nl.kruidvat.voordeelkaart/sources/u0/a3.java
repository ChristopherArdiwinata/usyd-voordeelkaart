package u0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import i1.n;

/* JADX INFO: compiled from: CaptureCallbackAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class a3 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1.l f74298a;

    a3(i1.l lVar) {
        if (lVar == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f74298a = lVar;
    }

    private int a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof i1.p2) && (num = (Integer) ((i1.p2) captureRequest.getTag()).d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        i1.p2 p2VarB;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            n7.g.b(tag instanceof i1.p2, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            p2VarB = (i1.p2) tag;
        } else {
            p2VarB = i1.p2.b();
        }
        this.f74298a.b(a(captureRequest), new i(p2VarB, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f74298a.c(a(captureRequest), new i1.n(n.a.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j11, long j12) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j11, j12);
        this.f74298a.e(a(captureRequest));
    }
}
