package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import i1.z1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import u0.x;
import v0.b0;

/* JADX INFO: loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements z1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f3814b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f3815a;

    public TorchFlashRequiredFor3aUpdateQuirk(b0 b0Var) {
        this.f3815a = b0Var;
    }

    private static boolean d(b0 b0Var) {
        return e() && h(b0Var);
    }

    private static boolean e() {
        Iterator<String> it = f3814b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(b0 b0Var) {
        return Build.VERSION.SDK_INT >= 28 && x.F(b0Var, 5) == 5;
    }

    private static boolean h(b0 b0Var) {
        return ((Integer) b0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    static boolean i(b0 b0Var) {
        return d(b0Var);
    }

    public boolean g() {
        return !f(this.f3815a);
    }
}
