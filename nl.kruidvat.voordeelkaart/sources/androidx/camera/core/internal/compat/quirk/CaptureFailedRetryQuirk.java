package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import i1.z1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CaptureFailedRetryQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Pair<String, String>> f4067a = new HashSet(Collections.singletonList(Pair.create("SAMSUNG", "SM-G981U1")));

    static boolean e() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return f4067a.contains(Pair.create(str.toUpperCase(locale), Build.MODEL.toUpperCase(locale)));
    }

    public int d() {
        return 1;
    }
}
