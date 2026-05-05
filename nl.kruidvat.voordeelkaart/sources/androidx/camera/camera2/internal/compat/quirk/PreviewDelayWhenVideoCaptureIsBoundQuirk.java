package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import i1.z1;

/* JADX INFO: loaded from: classes.dex */
public class PreviewDelayWhenVideoCaptureIsBoundQuirk implements CaptureIntentPreviewQuirk, z1 {
    static boolean d() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER);
    }
}
