package y0;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import i1.d2;

/* JADX INFO: compiled from: CloseCameraBeforeCreateNewSession.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static boolean a(d2 d2Var) {
        return d2Var.a(LegacyCameraOutputConfigNullPointerQuirk.class) || d2Var.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
    }
}
