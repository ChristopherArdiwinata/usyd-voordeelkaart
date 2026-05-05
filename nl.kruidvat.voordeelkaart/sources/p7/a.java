package p7;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: PathInterpolatorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: p7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PathInterpolatorCompat.java */
    static class C0935a {
        static Interpolator a(float f11, float f12, float f13, float f14) {
            return new PathInterpolator(f11, f12, f13, f14);
        }
    }

    public static Interpolator a(float f11, float f12, float f13, float f14) {
        return C0935a.a(f11, f12, f13, f14);
    }
}
