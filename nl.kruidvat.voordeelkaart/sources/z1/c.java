package z1;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: Camera2CameraDeviceSetupCompatProvider.java */
/* JADX INFO: loaded from: classes.dex */
class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraManager f91323a;

    c(Context context) {
        this.f91323a = (CameraManager) context.getSystemService(CameraManager.class);
    }

    @Override // z1.f
    public d a(String str) throws CameraAccessException {
        return new b(this.f91323a, str);
    }
}
