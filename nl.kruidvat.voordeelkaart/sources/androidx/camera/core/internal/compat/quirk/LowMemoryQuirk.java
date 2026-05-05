package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import i1.z1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LowMemoryQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4072a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    static boolean d() {
        return f4072a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
