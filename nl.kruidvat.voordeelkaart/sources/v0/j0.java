package v0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: compiled from: CameraDeviceCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class j0 extends i0 {
    j0(CameraDevice cameraDevice) {
        super((CameraDevice) n7.g.g(cameraDevice), null);
    }

    @Override // v0.i0, v0.c0.a
    public void a(w0.o oVar) throws CameraAccessExceptionCompat {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) oVar.j();
        n7.g.g(sessionConfiguration);
        try {
            this.f77031a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        }
    }
}
