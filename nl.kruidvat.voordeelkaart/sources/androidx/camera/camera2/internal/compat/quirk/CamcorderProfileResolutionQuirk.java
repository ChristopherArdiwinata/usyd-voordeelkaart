package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import i1.z1;
import java.util.List;
import v0.b0;
import v0.t0;

/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f3785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Size> f3786b = null;

    public CamcorderProfileResolutionQuirk(b0 b0Var) {
        this.f3785a = b0Var.e();
    }

    static boolean d(b0 b0Var) {
        Integer num = (Integer) b0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
