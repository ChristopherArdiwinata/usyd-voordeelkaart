package lo;

import java.math.BigInteger;

/* JADX INFO: compiled from: JavaBigIntegerFromCharSequence.java */
/* JADX INFO: loaded from: classes.dex */
class r extends e {
    r() {
    }

    private BigInteger d(CharSequence charSequence, int i11, int i12, boolean z11) {
        int i13 = i12 - i11;
        if (i13 > 18) {
            return f(charSequence, i11, i12, z11);
        }
        int i14 = (i13 & 7) + i11;
        long jM = h.m(charSequence, i11, i14);
        boolean z12 = jM >= 0;
        while (i14 < i12) {
            int iF = h.f(charSequence, i14);
            z12 &= iF >= 0;
            jM = (jM * 100000000) + ((long) iF);
            i14 += 8;
        }
        if (!z12) {
            throw new NumberFormatException("illegal syntax");
        }
        if (z11) {
            jM = -jM;
        }
        return BigInteger.valueOf(jM);
    }

    private BigInteger e(CharSequence charSequence, int i11, int i12, boolean z11) {
        int i13;
        boolean z12;
        int iG = g(charSequence, i11, i12);
        int i14 = i12 - iG;
        if (i14 <= 0) {
            return BigInteger.ZERO;
        }
        if (i14 > 536870912) {
            throw new NumberFormatException("value exceeds limits");
        }
        byte[] bArr = new byte[((i14 + 1) >> 1) + 1];
        if ((i14 & 1) != 0) {
            int i15 = iG + 1;
            int iB = e.b(charSequence.charAt(iG));
            bArr[1] = (byte) iB;
            i13 = 2;
            z12 = iB < 0;
            iG = i15;
        } else {
            i13 = 1;
            z12 = false;
        }
        int i16 = ((i12 - iG) & 7) + iG;
        while (iG < i16) {
            char cCharAt = charSequence.charAt(iG);
            char cCharAt2 = charSequence.charAt(iG + 1);
            int iB2 = e.b(cCharAt);
            int iB3 = e.b(cCharAt2);
            int i17 = i13 + 1;
            bArr[i13] = (byte) ((iB2 << 4) | iB3);
            z12 |= iB3 < 0 || iB2 < 0;
            iG += 2;
            i13 = i17;
        }
        while (iG < i12) {
            long jH = h.h(charSequence, iG);
            h.n(bArr, i13, (int) jH);
            z12 |= jH < 0;
            iG += 8;
            i13 += 4;
        }
        if (z12) {
            throw new NumberFormatException("illegal syntax");
        }
        BigInteger bigInteger = new BigInteger(bArr);
        return z11 ? bigInteger.negate() : bigInteger;
    }

    private BigInteger f(CharSequence charSequence, int i11, int i12, boolean z11) {
        int iG = g(charSequence, i11, i12);
        if (i12 - iG > 646456993) {
            throw new NumberFormatException("value exceeds limits");
        }
        BigInteger bigIntegerB = b0.b(charSequence, iG, i12, j.e(iG, i12));
        return z11 ? bigIntegerB.negate() : bigIntegerB;
    }

    private int g(CharSequence charSequence, int i11, int i12) {
        while (i11 < i12 && charSequence.charAt(i11) == '0') {
            i11++;
        }
        return i11;
    }

    public BigInteger c(CharSequence charSequence, int i11, int i12, int i13) throws NumberFormatException {
        int i14;
        int i15 = i11 + i12;
        if (i11 >= 0 && i15 >= i11) {
            try {
                if (i15 <= charSequence.length() && i12 <= 1292782622) {
                    char cCharAt = charSequence.charAt(i11);
                    boolean z11 = cCharAt == '-';
                    if (z11 || cCharAt == '+') {
                        i14 = i11 + 1;
                        if (e.a(charSequence, i14, i15) == 0) {
                            throw new NumberFormatException("illegal syntax");
                        }
                    } else {
                        i14 = i11;
                    }
                    return i13 != 10 ? i13 != 16 ? new BigInteger(charSequence.subSequence(i11, i12).toString(), i13) : e(charSequence, i14, i15, z11) : d(charSequence, i14, i15, z11);
                }
            } catch (ArithmeticException e11) {
                NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
                numberFormatException.initCause(e11);
                throw numberFormatException;
            }
        }
        throw new IllegalArgumentException("offset < 0 or length > str.length");
    }
}
