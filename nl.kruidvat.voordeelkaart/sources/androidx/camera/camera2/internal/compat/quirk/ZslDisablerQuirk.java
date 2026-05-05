package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import com.adjust.sdk.Constants;
import i1.z1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ZslDisablerQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3817a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1", "SM-F721U1", "SM-S928U1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f3818b = Arrays.asList("MI 8");

    private static boolean d(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean e() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && d(f3817a);
    }

    private static boolean f() {
        return Constants.REFERRER_API_XIAOMI.equalsIgnoreCase(Build.BRAND) && d(f3818b);
    }

    static boolean g() {
        return e() || f();
    }
}
