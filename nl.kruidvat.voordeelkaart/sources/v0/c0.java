package v0;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraDeviceCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f76993a;

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    interface a {
        void a(w0.o oVar) throws CameraAccessExceptionCompat;
    }

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    static final class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraDevice.StateCallback f76994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f76995b;

        b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f76995b = executor;
            this.f76994a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.f76995b.execute(new Runnable() { // from class: v0.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76996a.f76994a.onClosed(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.f76995b.execute(new Runnable() { // from class: v0.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77006a.f76994a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i11) {
            this.f76995b.execute(new Runnable() { // from class: v0.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76998a.f76994a.onError(cameraDevice, i11);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.f76995b.execute(new Runnable() { // from class: v0.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77013a.f76994a.onOpened(cameraDevice);
                }
            });
        }
    }

    private c0(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f76993a = new j0(cameraDevice);
        } else {
            this.f76993a = i0.e(cameraDevice, handler);
        }
    }

    public static c0 b(CameraDevice cameraDevice, Handler handler) {
        return new c0(cameraDevice, handler);
    }

    public void a(w0.o oVar) throws CameraAccessExceptionCompat {
        this.f76993a.a(oVar);
    }
}
