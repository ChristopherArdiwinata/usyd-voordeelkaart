package yg0;

import java.math.BigInteger;
import ti0.e;
import ti0.g;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static int[] a(int i11) {
        return new int[i11];
    }

    public static int[] b(int i11, BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i11) {
            throw new IllegalArgumentException();
        }
        int i12 = (i11 + 31) >> 5;
        int[] iArrA = a(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            iArrA[i13] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrA;
    }

    public static int c(int i11, int[] iArr) {
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            int i13 = iArr[i12];
            if (i13 != 0) {
                return ((i12 * 32) + 32) - e.a(i13);
            }
        }
        return 0;
    }

    public static BigInteger d(int i11, int[] iArr) {
        byte[] bArr = new byte[i11 << 2];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i13 != 0) {
                g.c(i13, bArr, ((i11 - 1) - i12) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }
}
