package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import i1.z1;
import v0.b0;

/* JADX INFO: loaded from: classes.dex */
public class CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk implements z1 {
    static boolean d(b0 b0Var) {
        return e(b0Var);
    }

    private static boolean e(b0 b0Var) {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && b0Var.b().equals("1");
    }
}
