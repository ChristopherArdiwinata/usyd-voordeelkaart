package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import i1.z1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PreviewPixelHDRnetQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3810a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    static boolean d() {
        return "Google".equals(Build.MANUFACTURER) && f3810a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
