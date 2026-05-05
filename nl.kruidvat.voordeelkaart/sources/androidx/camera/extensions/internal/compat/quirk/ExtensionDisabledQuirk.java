package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import com.adjust.sdk.Constants;
import i1.z1;

/* JADX INFO: loaded from: classes.dex */
public class ExtensionDisabledQuirk implements z1 {
    private static boolean d() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean e() {
        return "google".equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean f() {
        return "realme".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean g() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "a52sxq".equalsIgnoreCase(Build.DEVICE);
    }

    static boolean h() {
        return e() || d() || f() || g();
    }
}
