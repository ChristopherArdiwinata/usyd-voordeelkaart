package v0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class p0 extends s0 {
    p0(Context context) {
        super(context, null);
    }

    static p0 j(Context context) {
        return new p0(context);
    }

    private boolean k(Throwable th2) {
        return Build.VERSION.SDK_INT == 28 && l(th2);
    }

    private static boolean l(Throwable th2) {
        StackTraceElement[] stackTrace;
        if (!th2.getClass().equals(RuntimeException.class) || (stackTrace = th2.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    private void m(Throwable th2) throws CameraAccessExceptionCompat {
        throw new CameraAccessExceptionCompat(10001, th2);
    }

    @Override // v0.s0, v0.o0.b
    public void b(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f77066a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // v0.s0, v0.o0.b
    public CameraCharacteristics c(String str) throws CameraAccessExceptionCompat {
        try {
            return super.c(str);
        } catch (RuntimeException e11) {
            if (k(e11)) {
                m(e11);
            }
            throw e11;
        }
    }

    @Override // v0.s0, v0.o0.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        try {
            this.f77066a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        } catch (IllegalArgumentException e12) {
        } catch (SecurityException e13) {
            throw e13;
        } catch (RuntimeException e14) {
            if (k(e14)) {
                m(e14);
            }
            throw e14;
        }
    }

    @Override // v0.s0, v0.o0.b
    public void g(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f77066a.unregisterAvailabilityCallback(availabilityCallback);
    }
}
