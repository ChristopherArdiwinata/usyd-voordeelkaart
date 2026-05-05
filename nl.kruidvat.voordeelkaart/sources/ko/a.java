package ko;

import java.math.BigDecimal;
import lo.o;

/* JADX INFO: compiled from: BigDecimalParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static int a(int i11, long j11) {
        long j12 = ((long) i11) - j11;
        if (j12 <= 2147483647L && j12 >= -2147483648L) {
            return (int) j12;
        }
        throw new NumberFormatException("Scale out of range: " + j12 + " while adjusting scale " + i11 + " to exponent " + j11);
    }

    public static BigDecimal b(String str) {
        return c(str.toCharArray());
    }

    public static BigDecimal c(char[] cArr) {
        return d(cArr, 0, cArr.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.math.BigDecimal d(char[] r3, int r4, int r5) {
        /*
            r0 = 500(0x1f4, float:7.0E-43)
            if (r5 >= r0) goto Le
            java.math.BigDecimal r0 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> La java.lang.ArithmeticException -> Lc
            r0.<init>(r3, r4, r5)     // Catch: java.lang.NumberFormatException -> La java.lang.ArithmeticException -> Lc
            return r0
        La:
            r0 = move-exception
            goto L15
        Lc:
            r0 = move-exception
            goto L15
        Le:
            int r0 = r5 / 10
            java.math.BigDecimal r3 = e(r3, r4, r5, r0)     // Catch: java.lang.NumberFormatException -> La java.lang.ArithmeticException -> Lc
            return r3
        L15:
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L1d
            java.lang.String r0 = "Not a valid number representation"
        L1d:
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r5 > r1) goto L27
            java.lang.String r1 = new java.lang.String
            r1.<init>(r3, r4, r5)
            goto L4a
        L27:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r2 = new java.lang.String
            char[] r4 = java.util.Arrays.copyOfRange(r3, r4, r1)
            r2.<init>(r4)
            r5.append(r2)
            java.lang.String r4 = "(truncated, full length is "
            r5.append(r4)
            int r3 = r3.length
            r5.append(r3)
            java.lang.String r3 = " chars)"
            r5.append(r3)
            java.lang.String r1 = r5.toString()
        L4a:
            java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Value \""
            r4.append(r5)
            r4.append(r1)
            java.lang.String r5 = "\" can not be represented as `java.math.BigDecimal`, reason: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ko.a.d(char[], int, int):java.math.BigDecimal");
    }

    private static BigDecimal e(char[] cArr, int i11, int i12, int i13) {
        int i14;
        BigDecimal bigDecimalG;
        int i15;
        int i16 = i11 + i12;
        int i17 = i11;
        int i18 = i17;
        int i19 = -1;
        int i21 = -1;
        int iA = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i17 < i16) {
            char c11 = cArr[i17];
            if (c11 != '+') {
                if (c11 == 'E' || c11 == 'e') {
                    if (i19 >= 0) {
                        throw new NumberFormatException("Multiple exponent markers");
                    }
                    i19 = i17;
                } else if (c11 != '-') {
                    if (c11 != '.') {
                        if (i21 >= 0 && i19 == -1) {
                            iA++;
                        }
                    } else {
                        if (i21 >= 0) {
                            throw new NumberFormatException("Multiple decimal points");
                        }
                        i21 = i17;
                    }
                } else if (i19 >= 0) {
                    if (z12) {
                        throw new NumberFormatException("Multiple signs in exponent");
                    }
                    z12 = true;
                } else {
                    if (z11) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    i15 = i17 + 1;
                    z11 = true;
                    z13 = true;
                    i18 = i15;
                }
            } else if (i19 >= 0) {
                if (z12) {
                    throw new NumberFormatException("Multiple signs in exponent");
                }
                z12 = true;
            } else {
                if (z11) {
                    throw new NumberFormatException("Multiple signs in number");
                }
                i15 = i17 + 1;
                z11 = true;
                i18 = i15;
            }
            i17++;
        }
        if (i19 >= 0) {
            i14 = Integer.parseInt(new String(cArr, i19 + 1, (i16 - i19) - 1));
            iA = a(iA, i14);
            i16 = i19;
        } else {
            i14 = 0;
        }
        if (i21 >= 0) {
            int i22 = (i16 - i21) - 1;
            bigDecimalG = g(cArr, i18, i21 - i18, i14, i13).add(g(cArr, i21 + 1, i22, i14 - i22, i13));
        } else {
            bigDecimalG = g(cArr, i18, i16 - i18, i14, i13);
        }
        if (iA != 0) {
            bigDecimalG = bigDecimalG.setScale(iA);
        }
        return z13 ? bigDecimalG.negate() : bigDecimalG;
    }

    public static BigDecimal f(String str) {
        try {
            return o.a(str);
        } catch (NumberFormatException e11) {
            if (str.length() > 1000) {
                str = str.substring(0, 1000) + " [truncated]";
            }
            throw new NumberFormatException("Value \"" + str + "\" can not be represented as `java.math.BigDecimal`, reason: " + e11.getMessage());
        }
    }

    private static BigDecimal g(char[] cArr, int i11, int i12, int i13, int i14) {
        if (i12 <= i14) {
            return i12 == 0 ? BigDecimal.ZERO : new BigDecimal(cArr, i11, i12).scaleByPowerOfTen(i13);
        }
        int i15 = i12 / 2;
        return g(cArr, i11, i15, (i13 + i12) - i15, i14).add(g(cArr, i11 + i15, i12 - i15, i13, i14));
    }
}
