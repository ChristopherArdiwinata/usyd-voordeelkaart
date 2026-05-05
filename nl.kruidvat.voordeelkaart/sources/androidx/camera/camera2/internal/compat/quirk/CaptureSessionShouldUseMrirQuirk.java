package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import i1.z1;

/* JADX INFO: loaded from: classes.dex */
public class CaptureSessionShouldUseMrirQuirk implements z1 {
    static boolean d() {
        return "google".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT >= 35;
    }
}
