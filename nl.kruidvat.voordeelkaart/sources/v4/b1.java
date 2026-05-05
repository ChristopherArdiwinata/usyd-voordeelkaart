package v4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Bezier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "p0", "p1", "p2", "p3", "t", "d", "(FFFFF)F", "c", "(FFF)F", "e", "(FFFF)F", "", "roots", "", "index", "f", "(FFF[FI)I", "p0y", "p1y", "p2y", "p3y", "Lf2/h;", "b", "(FFFF[FI)J", "r", "g", "(F[FI)I", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b1 {
    public static final long b(float f11, float f12, float f13, float f14, float[] fArr, int i11) {
        float f15 = (f12 - f11) * 3.0f;
        float f16 = (f13 - f12) * 3.0f;
        float f17 = (f14 - f13) * 3.0f;
        int iF = f(f15, f16, f17, fArr, i11);
        float f18 = (f16 - f15) * 2.0f;
        int iG = iF + g((-f18) / (((f17 - f16) * 2.0f) - f18), fArr, i11 + iF);
        float fMin = Math.min(f11, f14);
        float fMax = Math.max(f11, f14);
        for (int i12 = 0; i12 < iG; i12++) {
            float fD = d(f11, f12, f13, f14, fArr[i12]);
            fMin = Math.min(fMin, fD);
            fMax = Math.max(fMax, fD);
        }
        return f2.h.a(fMin, fMax);
    }

    public static final float c(float f11, float f12, float f13) {
        return ((((((f11 - f12) + 0.33333334f) * f13) + (f12 - (2.0f * f11))) * f13) + f11) * 3.0f * f13;
    }

    private static final float d(float f11, float f12, float f13, float f14, float f15) {
        float f16 = (f14 + ((f12 - f13) * 3.0f)) - f11;
        return (((((f16 * f15) + (((f13 - (2.0f * f12)) + f11) * 3.0f)) * f15) + ((f12 - f11) * 3.0f)) * f15) + f11;
    }

    public static final float e(float f11, float f12, float f13, float f14) {
        float f15;
        float f16;
        double d11 = f11;
        double d12 = ((d11 - (((double) f12) * 2.0d)) + ((double) f13)) * 3.0d;
        double d13 = ((double) (f12 - f11)) * 3.0d;
        double d14 = ((double) (-f11)) + (((double) (f12 - f13)) * 3.0d) + ((double) f14);
        if (Math.abs(d14 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d12 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d13 - 0.0d) < 1.0E-7d) {
                    return Float.NaN;
                }
                float f17 = (float) ((-d11) / d13);
                f15 = f17 >= 0.0f ? f17 : 0.0f;
                f16 = f15 <= 1.0f ? f15 : 1.0f;
                if (Math.abs(f16 - f17) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f16;
            }
            double dSqrt = Math.sqrt((d13 * d13) - ((4.0d * d12) * d11));
            double d15 = d12 * 2.0d;
            float f18 = (float) ((dSqrt - d13) / d15);
            float f19 = f18 < 0.0f ? 0.0f : f18;
            if (f19 > 1.0f) {
                f19 = 1.0f;
            }
            if (Math.abs(f19 - f18) > 1.05E-6f) {
                f19 = Float.NaN;
            }
            if (!Float.isNaN(f19)) {
                return f19;
            }
            float f21 = (float) (((-d13) - dSqrt) / d15);
            f15 = f21 >= 0.0f ? f21 : 0.0f;
            f16 = f15 <= 1.0f ? f15 : 1.0f;
            if (Math.abs(f16 - f21) > 1.05E-6f) {
                return Float.NaN;
            }
            return f16;
        }
        double d16 = d12 / d14;
        double d17 = d13 / d14;
        double d18 = d11 / d14;
        double d19 = ((d17 * 3.0d) - (d16 * d16)) / 9.0d;
        double d21 = (((((2.0d * d16) * d16) * d16) - ((9.0d * d16) * d17)) + (d18 * 27.0d)) / 54.0d;
        double d22 = d19 * d19 * d19;
        double d23 = (d21 * d21) + d22;
        double d24 = d16 / 3.0d;
        if (d23 >= 0.0d) {
            if (d23 != 0.0d) {
                double dSqrt2 = Math.sqrt(d23);
                float fA = (float) (((double) (n6.c.a((float) ((-d21) + dSqrt2)) - n6.c.a((float) (d21 + dSqrt2)))) - d24);
                f15 = fA >= 0.0f ? fA : 0.0f;
                f16 = f15 <= 1.0f ? f15 : 1.0f;
                if (Math.abs(f16 - fA) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f16;
            }
            float f22 = -n6.c.a((float) d21);
            float f23 = (float) d24;
            float f24 = (2.0f * f22) - f23;
            float f25 = f24 < 0.0f ? 0.0f : f24;
            if (f25 > 1.0f) {
                f25 = 1.0f;
            }
            if (Math.abs(f25 - f24) > 1.05E-6f) {
                f25 = Float.NaN;
            }
            if (!Float.isNaN(f25)) {
                return f25;
            }
            float f26 = (-f22) - f23;
            f15 = f26 >= 0.0f ? f26 : 0.0f;
            f16 = f15 <= 1.0f ? f15 : 1.0f;
            if (Math.abs(f16 - f26) > 1.05E-6f) {
                return Float.NaN;
            }
            return f16;
        }
        double dSqrt3 = Math.sqrt(-d22);
        double d25 = (-d21) / dSqrt3;
        if (d25 < -1.0d) {
            d25 = -1.0d;
        }
        if (d25 > 1.0d) {
            d25 = 1.0d;
        }
        double dAcos = Math.acos(d25);
        double dA = n6.c.a((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dA) - d24);
        float f27 = fCos < 0.0f ? 0.0f : fCos;
        if (f27 > 1.0f) {
            f27 = 1.0f;
        }
        if (Math.abs(f27 - fCos) > 1.05E-6f) {
            f27 = Float.NaN;
        }
        if (!Float.isNaN(f27)) {
            return f27;
        }
        float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dA) - d24);
        float f28 = fCos2 < 0.0f ? 0.0f : fCos2;
        if (f28 > 1.0f) {
            f28 = 1.0f;
        }
        if (Math.abs(f28 - fCos2) > 1.05E-6f) {
            f28 = Float.NaN;
        }
        if (!Float.isNaN(f28)) {
            return f28;
        }
        float fCos3 = (float) ((dA * Math.cos((dAcos + 12.566370614359172d) / 3.0d)) - d24);
        f15 = fCos3 >= 0.0f ? fCos3 : 0.0f;
        f16 = f15 <= 1.0f ? f15 : 1.0f;
        if (Math.abs(f16 - fCos3) > 1.05E-6f) {
            return Float.NaN;
        }
        return f16;
    }

    private static final int f(float f11, float f12, float f13, float[] fArr, int i11) {
        double d11 = f11;
        double d12 = f12;
        double d13 = f13;
        double d14 = d12 * 2.0d;
        double d15 = (d11 - d14) + d13;
        if (d15 == 0.0d) {
            if (d12 == d13) {
                return 0;
            }
            return g((float) ((d14 - d13) / (d14 - (d13 * 2.0d))), fArr, i11);
        }
        double d16 = -Math.sqrt((d12 * d12) - (d13 * d11));
        double d17 = (-d11) + d12;
        int iG = g((float) ((-(d16 + d17)) / d15), fArr, i11);
        int iG2 = iG + g((float) ((d16 - d17) / d15), fArr, i11 + iG);
        if (iG2 <= 1) {
            return iG2;
        }
        float f14 = fArr[i11];
        int i12 = i11 + 1;
        float f15 = fArr[i12];
        if (f14 <= f15) {
            return f14 == f15 ? iG2 - 1 : iG2;
        }
        fArr[i11] = f15;
        fArr[i12] = f14;
        return iG2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(float f11, float[] fArr, int i11) {
        float f12 = f11 >= 0.0f ? f11 : 0.0f;
        if (f12 > 1.0f) {
            f12 = 1.0f;
        }
        if (Math.abs(f12 - f11) > 1.05E-6f) {
            f12 = Float.NaN;
        }
        fArr[i11] = f12;
        return !Float.isNaN(f12) ? 1 : 0;
    }
}
