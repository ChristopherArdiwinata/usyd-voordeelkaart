package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import i1.z1;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements z1 {
    private Size[] e() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }

    private static boolean f() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    static boolean g() {
        return f();
    }

    public Size[] d(int i11) {
        return (i11 == 34 && f()) ? e() : new Size[0];
    }
}
