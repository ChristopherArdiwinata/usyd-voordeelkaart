package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import v0.b0;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3799a = Arrays.asList("itel w6004");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f3800b = Arrays.asList("sm-j700f", "sm-j710f");

    static boolean d(b0 b0Var) {
        List<String> list = f3800b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || f3799a.contains(str.toLowerCase(locale));
    }
}
