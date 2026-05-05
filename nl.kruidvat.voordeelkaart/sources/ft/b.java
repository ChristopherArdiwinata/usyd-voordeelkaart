package ft;

import ct.o;

/* JADX INFO: compiled from: DoubleUtils.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {
    static long a(double d11) {
        o.e(b(d11), "not a normal value");
        int exponent = Math.getExponent(d11);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d11) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    static boolean b(double d11) {
        return Math.getExponent(d11) <= 1023;
    }
}
