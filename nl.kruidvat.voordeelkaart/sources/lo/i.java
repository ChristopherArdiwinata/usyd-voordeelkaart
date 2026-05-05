package lo;

/* JADX INFO: compiled from: FastFloatMath.java */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f48721a = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    static float a(boolean z11, long j11, int i11, boolean z12, int i12) {
        if (j11 == 0) {
            return z11 ? -0.0f : 0.0f;
        }
        if (!z12) {
            if (-45 > i11 || i11 > 38) {
                return Float.NaN;
            }
            return c(z11, j11, i11);
        }
        if (-45 <= i12 && i12 <= 38) {
            float fC = c(z11, j11, i12);
            float fC2 = c(z11, j11 + 1, i12);
            if (!Float.isNaN(fC) && fC2 == fC) {
                return fC;
            }
        }
        return Float.NaN;
    }

    static float b(boolean z11, long j11, int i11, boolean z12, int i12) {
        if (z12) {
            i11 = i12;
        }
        if (-126 > i11 || i11 > 127) {
            return Float.NaN;
        }
        float fAbs = Math.abs(j11) * Math.scalb(1.0f, i11);
        return z11 ? -fAbs : fAbs;
    }

    static float c(boolean z11, long j11, int i11) {
        if (-10 <= i11 && i11 <= 10 && Long.compare(j11 ^ Long.MIN_VALUE, 16777215 ^ Long.MIN_VALUE) <= 0) {
            float f11 = j11;
            float f12 = i11 < 0 ? f11 / f48721a[-i11] : f11 * f48721a[i11];
            return z11 ? -f12 : f12;
        }
        long j12 = g.f48718a[i11 + 325];
        long j13 = ((((long) i11) * 217706) >> 16) + 191;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j11);
        long j14 = j.g(j11 << iNumberOfLeadingZeros, j12).f48726a;
        long j15 = j14 >>> 63;
        long j16 = j14 >>> ((int) (38 + j15));
        int i12 = iNumberOfLeadingZeros + ((int) (j15 ^ 1));
        long j17 = j14 & 274877906943L;
        if (j17 != 274877906943L) {
            if (j17 != 0 || (3 & j16) != 1) {
                long j18 = (j16 + 1) >>> 1;
                if (j18 >= 16777216) {
                    i12--;
                    j18 = 8388608;
                }
                long j19 = j18 & (-8388609);
                long j21 = j13 - ((long) i12);
                if (j21 >= 1 && j21 <= 254) {
                    return Float.intBitsToFloat((int) (j19 | (j21 << 23) | (z11 ? 2147483648L : 0L)));
                }
            }
        }
        return Float.NaN;
    }
}
