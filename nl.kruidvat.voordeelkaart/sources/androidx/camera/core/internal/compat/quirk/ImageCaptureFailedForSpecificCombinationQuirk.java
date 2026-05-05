package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import b1.a2;
import b1.g1;
import b1.p0;
import i1.z1;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4068a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    private static boolean d() {
        return "oneplus".equalsIgnoreCase(Build.BRAND) && "cph2583".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean e() {
        return "google".equalsIgnoreCase(Build.BRAND) && f4068a.contains(Build.MODEL.toLowerCase());
    }

    private boolean f(Collection<a2> collection) {
        if (collection.size() != 3) {
            return false;
        }
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (a2 a2Var : collection) {
            if (a2Var instanceof g1) {
                z11 = true;
            } else if (a2Var instanceof p0) {
                z13 = true;
            } else if (a2Var.l().b(d0.G)) {
                z12 = a2Var.l().W() == e0.b.VIDEO_CAPTURE;
            }
        }
        return z11 && z12 && z13;
    }

    static boolean g() {
        return d() || e();
    }

    private boolean i(String str, Collection<a2> collection) {
        return str.equals("1") && f(collection);
    }

    private boolean j(String str, Collection<a2> collection) {
        return str.equals("1") && f(collection);
    }

    public boolean h(String str, Collection<a2> collection) {
        if (d()) {
            return i(str, collection);
        }
        if (e()) {
            return j(str, collection);
        }
        return false;
    }
}
