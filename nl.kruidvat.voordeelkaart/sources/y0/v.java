package y0;

import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import i1.d2;

/* JADX INFO: compiled from: SessionResetPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88543a;

    public v(d2 d2Var) {
        this.f88543a = d2Var.a(Preview3AThreadCrashQuirk.class);
    }

    public boolean a() {
        return this.f88543a;
    }
}
