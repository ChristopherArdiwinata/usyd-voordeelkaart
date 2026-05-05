package mm;

import android.content.Context;
import vm.m;

/* JADX INFO: compiled from: SystemReducedMotionOption.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements b {
    @Override // mm.b
    public a a(Context context) {
        return (context == null || m.f(context) != 0.0f) ? a.STANDARD_MOTION : a.REDUCED_MOTION;
    }
}
