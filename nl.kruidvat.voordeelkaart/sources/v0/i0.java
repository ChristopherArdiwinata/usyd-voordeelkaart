package v0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.List;
import v0.f;
import v0.k0;

/* JADX INFO: compiled from: CameraDeviceCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
class i0 extends h0 {
    i0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    static i0 e(CameraDevice cameraDevice, Handler handler) {
        return new i0(cameraDevice, new k0.a(handler));
    }

    @Override // v0.c0.a
    public void a(w0.o oVar) throws CameraAccessExceptionCompat {
        k0.c(this.f77031a, oVar);
        f.c cVar = new f.c(oVar.a(), oVar.e());
        List<w0.i> listC = oVar.c();
        Handler handler = ((k0.a) n7.g.g((k0.a) this.f77032b)).f77033a;
        w0.h hVarB = oVar.b();
        try {
            if (hVarB != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) hVarB.a();
                n7.g.g(inputConfiguration);
                this.f77031a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, w0.o.h(listC), cVar, handler);
            } else if (oVar.d() == 1) {
                this.f77031a.createConstrainedHighSpeedCaptureSession(k0.d(listC), cVar, handler);
            } else {
                this.f77031a.createCaptureSessionByOutputConfigurations(w0.o.h(listC), cVar, handler);
            }
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        }
    }
}
