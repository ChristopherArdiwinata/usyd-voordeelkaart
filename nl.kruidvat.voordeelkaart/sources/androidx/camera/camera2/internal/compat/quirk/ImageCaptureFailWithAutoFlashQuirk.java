package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import i1.z1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import v0.b0;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3797a = Arrays.asList("sm-j700f", "sm-j710f");

    static boolean d(b0 b0Var) {
        return f3797a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
