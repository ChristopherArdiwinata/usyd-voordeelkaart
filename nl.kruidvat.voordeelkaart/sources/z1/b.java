package z1;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;
import z1.d;

/* JADX INFO: compiled from: Camera2CameraDeviceSetupCompat.java */
/* JADX INFO: loaded from: classes.dex */
class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraDevice.CameraDeviceSetup f91322a;

    b(CameraManager cameraManager, String str) throws CameraAccessException {
        this.f91322a = cameraManager.getCameraDeviceSetup(str);
    }

    public static long b() {
        String property = System.getProperty("ro.build.date.utc");
        if (property == null) {
            return 0L;
        }
        try {
            return Long.parseLong(property) * 1000;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // z1.d
    public d.a a(SessionConfiguration sessionConfiguration) throws CameraAccessException {
        return new d.a(this.f91322a.isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2, 2, b());
    }
}
