package y0;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import i1.d2;

/* JADX INFO: compiled from: AutoFlashAEModeDisabler.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f88515b;

    public a(d2 d2Var) {
        this.f88514a = d2Var.a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f88515b = androidx.camera.camera2.internal.compat.quirk.b.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int a(int i11) {
        if ((this.f88514a || this.f88515b) && i11 == 2) {
            return 1;
        }
        return i11;
    }
}
