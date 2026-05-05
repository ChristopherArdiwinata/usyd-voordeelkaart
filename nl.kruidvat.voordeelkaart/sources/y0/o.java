package y0;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import i1.d2;

/* JADX INFO: compiled from: OverrideAeModeForStillCapture.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f88532b = false;

    public o(d2 d2Var) {
        this.f88531a = d2Var.b(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void a() {
        this.f88532b = false;
    }

    public void b() {
        this.f88532b = true;
    }

    public boolean c(int i11) {
        return this.f88532b && i11 == 0 && this.f88531a;
    }
}
