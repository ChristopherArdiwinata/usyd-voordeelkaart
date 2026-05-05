package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;

/* JADX INFO: compiled from: VideoStabilizationUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class o5 {
    public static boolean a(v0.b0 b0Var) {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) b0Var.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length != 0) {
            for (int i11 : iArr) {
                if (i11 == 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
