package u0;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: ZslUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class y5 {
    public static boolean a(v0.b0 b0Var, int i11) {
        int[] iArr = (int[]) b0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i12 : iArr) {
                if (i12 == i11) {
                    return true;
                }
            }
        }
        return false;
    }
}
