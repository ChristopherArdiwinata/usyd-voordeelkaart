package ks;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MathUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static boolean a(@NonNull float[] fArr) {
        if (fArr.length <= 1) {
            return true;
        }
        float f11 = fArr[0];
        for (int i11 = 1; i11 < fArr.length; i11++) {
            if (fArr[i11] != f11) {
                return false;
            }
        }
        return true;
    }

    public static float b(float f11, float f12, float f13, float f14) {
        return (float) Math.hypot(f13 - f11, f14 - f12);
    }

    public static float c(float f11, float f12, float f13, float f14, float f15, float f16) {
        return f(b(f11, f12, f13, f14), b(f11, f12, f15, f14), b(f11, f12, f15, f16), b(f11, f12, f13, f16));
    }

    public static boolean d(float f11, float f12, float f13) {
        return f11 + f13 >= f12;
    }

    public static float e(float f11, float f12, float f13) {
        return ((1.0f - f13) * f11) + (f13 * f12);
    }

    private static float f(float f11, float f12, float f13, float f14) {
        return (f11 <= f12 || f11 <= f13 || f11 <= f14) ? (f12 <= f13 || f12 <= f14) ? f13 > f14 ? f13 : f14 : f12 : f11;
    }
}
