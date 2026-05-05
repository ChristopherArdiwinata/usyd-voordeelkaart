package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import i1.z1;
import v0.b0;

/* JADX INFO: loaded from: classes.dex */
public class ConfigureSurfaceToSecondarySessionFailQuirk implements z1 {
    static boolean d(b0 b0Var) {
        Integer num = (Integer) b0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
