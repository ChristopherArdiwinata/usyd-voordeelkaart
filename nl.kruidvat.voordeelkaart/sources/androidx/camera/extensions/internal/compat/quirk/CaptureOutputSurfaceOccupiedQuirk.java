package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import i1.z1;

/* JADX INFO: loaded from: classes.dex */
public class CaptureOutputSurfaceOccupiedQuirk implements z1 {
    static boolean d() {
        return Build.BRAND.equalsIgnoreCase("Xiaomi");
    }
}
