package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import i1.z1;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Pair<String, String>> f3795a = new HashSet();

    static {
        d("sprd", "lemp");
        d("sprd", "DM20C");
    }

    private static void d(String str, String str2) {
        Set<Pair<String, String>> set = f3795a;
        Locale locale = Locale.US;
        set.add(new Pair<>(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    static boolean e() {
        Set<Pair<String, String>> set = f3795a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
