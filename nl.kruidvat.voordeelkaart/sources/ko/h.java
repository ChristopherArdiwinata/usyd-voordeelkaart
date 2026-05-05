package ko;

import java.math.BigDecimal;
import java.math.BigInteger;
import lo.a0;
import lo.w;

/* JADX INFO: compiled from: NumberInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f45012a = String.valueOf(Long.MIN_VALUE).substring(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f45013b = String.valueOf(Long.MAX_VALUE);

    public static boolean a(String str, boolean z11) {
        String str2 = z11 ? f45012a : f45013b;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - str2.charAt(i11);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static boolean b(char[] cArr, int i11, int i12, boolean z11) {
        String str = z11 ? f45012a : f45013b;
        int length = str.length();
        if (i12 < length) {
            return true;
        }
        if (i12 > length) {
            return false;
        }
        for (int i13 = 0; i13 < length; i13++) {
            int iCharAt = cArr[i11 + i13] - str.charAt(i13);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static int c(String str, int i11) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i11;
        }
        int i12 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i12 = 1;
        }
        while (i12 < length) {
            char cCharAt2 = strTrim.charAt(i12);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (int) i(strTrim, true);
                } catch (NumberFormatException unused) {
                    return i11;
                }
            }
            i12++;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return i11;
        }
    }

    public static long d(String str, long j11) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j11;
        }
        int i11 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i11 = 1;
        }
        while (i11 < length) {
            char cCharAt2 = strTrim.charAt(i11);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) i(strTrim, true);
                } catch (NumberFormatException unused) {
                    return j11;
                }
            }
            i11++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return j11;
        }
    }

    public static BigDecimal e(String str, boolean z11) throws NumberFormatException {
        return z11 ? a.f(str) : a.b(str);
    }

    public static BigInteger f(String str) throws NumberFormatException {
        return new BigInteger(str);
    }

    public static BigInteger g(String str, boolean z11) throws NumberFormatException {
        return z11 ? b.a(str) : f(str);
    }

    public static double h(String str) throws NumberFormatException {
        return i(str, false);
    }

    public static double i(String str, boolean z11) throws NumberFormatException {
        return z11 ? w.a(str) : Double.parseDouble(str);
    }

    public static float j(String str, boolean z11) throws NumberFormatException {
        return z11 ? a0.a(str) : Float.parseFloat(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0072, code lost:
    
        return java.lang.Integer.parseInt(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int k(java.lang.String r10) {
        /*
            r0 = 0
            char r1 = r10.charAt(r0)
            int r2 = r10.length()
            r3 = 45
            r4 = 1
            if (r1 != r3) goto Lf
            r0 = r4
        Lf:
            r3 = 2
            r5 = 10
            if (r0 == 0) goto L24
            if (r2 == r4) goto L1f
            if (r2 <= r5) goto L19
            goto L1f
        L19:
            char r1 = r10.charAt(r4)
            r4 = r3
            goto L2d
        L1f:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L24:
            r6 = 9
            if (r2 <= r6) goto L2d
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L2d:
            r6 = 57
            if (r1 > r6) goto L82
            r7 = 48
            if (r1 >= r7) goto L36
            goto L82
        L36:
            int r1 = r1 - r7
            if (r4 >= r2) goto L7d
            int r8 = r4 + 1
            char r9 = r10.charAt(r4)
            if (r9 > r6) goto L78
            if (r9 >= r7) goto L44
            goto L78
        L44:
            int r1 = r1 * 10
            int r9 = r9 - r7
            int r1 = r1 + r9
            if (r8 >= r2) goto L7d
            int r4 = r4 + r3
            char r3 = r10.charAt(r8)
            if (r3 > r6) goto L73
            if (r3 >= r7) goto L54
            goto L73
        L54:
            int r1 = r1 * 10
            int r3 = r3 - r7
            int r1 = r1 + r3
            if (r4 >= r2) goto L7d
        L5a:
            int r3 = r4 + 1
            char r4 = r10.charAt(r4)
            if (r4 > r6) goto L6e
            if (r4 >= r7) goto L65
            goto L6e
        L65:
            int r1 = r1 * r5
            int r4 = r4 + (-48)
            int r1 = r1 + r4
            if (r3 < r2) goto L6c
            goto L7d
        L6c:
            r4 = r3
            goto L5a
        L6e:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L73:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L78:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L7d:
            if (r0 == 0) goto L81
            int r10 = -r1
            return r10
        L81:
            return r1
        L82:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ko.h.k(java.lang.String):int");
    }

    public static int l(char[] cArr, int i11, int i12) {
        if (i12 > 0 && cArr[i11] == '+') {
            i11++;
            i12--;
        }
        int i13 = cArr[(i11 + i12) - 1] - '0';
        switch (i12) {
            case 9:
                i13 += (cArr[i11] - '0') * 100000000;
                i11++;
            case 8:
                i13 += (cArr[i11] - '0') * 10000000;
                i11++;
            case 7:
                i13 += (cArr[i11] - '0') * 1000000;
                i11++;
            case 6:
                i13 += (cArr[i11] - '0') * 100000;
                i11++;
            case 5:
                i13 += (cArr[i11] - '0') * 10000;
                i11++;
            case 4:
                i13 += (cArr[i11] - '0') * 1000;
                i11++;
            case 3:
                i13 += (cArr[i11] - '0') * 100;
                i11++;
            case 2:
                return i13 + ((cArr[i11] - '0') * 10);
            default:
                return i13;
        }
    }

    public static long m(String str) {
        return str.length() <= 9 ? k(str) : Long.parseLong(str);
    }

    public static long n(char[] cArr, int i11, int i12) {
        int i13 = i12 - 9;
        return (((long) l(cArr, i11, i13)) * 1000000000) + ((long) l(cArr, i11 + i13, 9));
    }

    public static long o(char[] cArr, int i11, boolean z11) {
        long j11 = 0;
        for (int i12 = 0; i12 < 19; i12++) {
            j11 = (j11 * 10) + ((long) (cArr[i11 + i12] - '0'));
        }
        return z11 ? -j11 : j11;
    }
}
