package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import i1.z1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3809a = Arrays.asList("NEXUS 4");

    static boolean e() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int d() {
        return 2;
    }
}
