package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SpringEstimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\u001a7\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0015\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0011\u001aG\u0010\u0017\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "stiffness", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "", "b", "(FFFFF)J", "", "a", "(DDDDD)J", "firstRootReal", "firstRootImaginary", "p0", "v0", "g", "(DDDDD)D", "c", "(DDDD)D", "secondRootReal", "e", "initialPosition", "d", "(DDDDDDD)J", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k1 {
    public static final long a(double d11, double d12, double d13, double d14, double d15) {
        double dSqrt = 2.0d * d12 * Math.sqrt(d11);
        double d16 = (dSqrt * dSqrt) - (4.0d * d11);
        double dSqrt2 = d16 < 0.0d ? 0.0d : Math.sqrt(d16);
        double d17 = -dSqrt;
        return d((d17 + dSqrt2) * 0.5d, (d16 < 0.0d ? Math.sqrt(Math.abs(d16)) : 0.0d) * 0.5d, (d17 - dSqrt2) * 0.5d, d12, d13, d14, d15);
    }

    public static final long b(float f11, float f12, float f13, float f14, float f15) {
        if (f12 == 0.0f) {
            return 9223372036854L;
        }
        return a(f11, f12, f13, f14, f15);
    }

    private static final double c(double d11, double d12, double d13, double d14) {
        double d15 = d14;
        double d16 = d11 * d12;
        double d17 = d13 - d16;
        double dLog = Math.log(Math.abs(d15 / d12)) / d11;
        double dLog2 = Math.log(Math.abs(d15 / d17));
        int i11 = 0;
        double dLog3 = dLog2;
        for (int i12 = 0; i12 < 6; i12++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / d11));
        }
        double d18 = dLog3 / d11;
        if (!((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) < 9218868437227405312L)) {
            dLog = d18;
        } else if ((Double.doubleToRawLongBits(d18) & Long.MAX_VALUE) < 9218868437227405312L) {
            dLog = Math.max(dLog, d18);
        }
        double d19 = (-(d16 + d17)) / (d11 * d17);
        double d21 = d11 * d19;
        double dExp = (Math.exp(d21) * d12) + (d17 * d19 * Math.exp(d21));
        if (Double.isNaN(d19) || d19 <= 0.0d) {
            d15 = -d15;
        } else if (d19 <= 0.0d || (-dExp) >= d15) {
            dLog = (-(2.0d / d11)) - (d12 / d17);
        } else {
            if (d17 < 0.0d && d12 > 0.0d) {
                dLog = 0.0d;
            }
            d15 = -d15;
        }
        double dAbs = Double.MAX_VALUE;
        while (dAbs > 0.001d && i11 < 100) {
            i11++;
            double d22 = d11 * dLog;
            double d23 = d15;
            double dExp2 = dLog - ((((d12 + (d17 * dLog)) * Math.exp(d22)) + d15) / ((((((double) 1) + d22) * d17) + d16) * Math.exp(d22)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d15 = d23;
        }
        return dLog;
    }

    private static final long d(double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        double d18 = d15;
        if (d16 == 0.0d && d18 == 0.0d) {
            return 0L;
        }
        if (d16 < 0.0d) {
            d18 = -d18;
        }
        double d19 = d18;
        double dAbs = Math.abs(d16);
        return (long) ((d14 > 1.0d ? e(d11, d13, dAbs, d19, d17) : d14 < 1.0d ? g(d11, d12, dAbs, d19, d17) : c(d11, dAbs, d19, d17)) * 1000.0d);
    }

    private static final double e(double d11, double d12, double d13, double d14, double d15) {
        double d16 = d15;
        double d17 = d11 - d12;
        double d18 = ((d11 * d13) - d14) / d17;
        double d19 = d13 - d18;
        double dLog = Math.log(Math.abs(d16 / d19)) / d11;
        double dLog2 = Math.log(Math.abs(d16 / d18)) / d12;
        if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) < 9218868437227405312L) {
            if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                dLog = Math.max(dLog, dLog2);
            }
        } else {
            dLog = dLog2;
        }
        double d21 = d19 * d11;
        double dLog3 = Math.log(d21 / ((-d18) * d12)) / (d12 - d11);
        if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
            d16 = -d16;
        } else if (dLog3 <= 0.0d || (-f(d19, d11, dLog3, d18, d12)) >= d16) {
            dLog = Math.log((-((d18 * d12) * d12)) / (d21 * d11)) / d17;
        } else {
            if (d18 > 0.0d && d19 < 0.0d) {
                dLog = 0.0d;
            }
            d16 = -d16;
        }
        double d22 = d18 * d12;
        if (Math.abs((Math.exp(d11 * dLog) * d21) + (Math.exp(d12 * dLog) * d22)) < 1.0E-4d) {
            return dLog;
        }
        double dAbs = Double.MAX_VALUE;
        int i11 = 0;
        while (dAbs > 0.001d && i11 < 100) {
            i11++;
            double d23 = d11 * dLog;
            double d24 = d12 * dLog;
            double dExp = dLog - ((((Math.exp(d23) * d19) + (Math.exp(d24) * d18)) + d16) / ((Math.exp(d23) * d21) + (Math.exp(d24) * d22)));
            dAbs = Math.abs(dLog - dExp);
            dLog = dExp;
        }
        return dLog;
    }

    private static final double f(double d11, double d12, double d13, double d14, double d15) {
        return (d11 * Math.exp(d12 * d13)) + (d14 * Math.exp(d15 * d13));
    }

    private static final double g(double d11, double d12, double d13, double d14, double d15) {
        double d16 = (d14 - (d11 * d13)) / d12;
        return Math.log(d15 / Math.sqrt((d13 * d13) + (d16 * d16))) / d11;
    }
}
