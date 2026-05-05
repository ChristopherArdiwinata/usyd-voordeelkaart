package mo;

/* JADX INFO: compiled from: FloatToDecimal.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49985a = 15;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f49986b = new byte[15];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f49987c;

    private b() {
    }

    private void a(int i11) {
        byte[] bArr = this.f49986b;
        int i12 = this.f49987c + 1;
        this.f49987c = i12;
        bArr[i12] = (byte) i11;
    }

    private void b(int i11) {
        int iP = p(i11);
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = iP * 10;
            c(i13 >>> 28);
            iP = i13 & 268435455;
        }
    }

    private void c(int i11) {
        byte[] bArr = this.f49986b;
        int i12 = this.f49987c + 1;
        this.f49987c = i12;
        bArr[i12] = (byte) (i11 + 48);
    }

    private String d() {
        return new String(this.f49986b, 0, 0, this.f49987c + 1);
    }

    private void e(int i11) {
        a(69);
        if (i11 < 0) {
            a(45);
            i11 = -i11;
        }
        if (i11 < 10) {
            c(i11);
            return;
        }
        int i12 = (i11 * 103) >>> 10;
        c(i12);
        c(i11 - (i12 * 10));
    }

    private void f() {
        int i11;
        byte b11;
        while (true) {
            byte[] bArr = this.f49986b;
            i11 = this.f49987c;
            b11 = bArr[i11];
            if (b11 != 48) {
                break;
            } else {
                this.f49987c = i11 - 1;
            }
        }
        if (b11 == 46) {
            this.f49987c = i11 + 1;
        }
    }

    private static int g(long j11, long j12) {
        long jF = c.f(j11, j12);
        return (int) ((((jF & 4294967295L) + 4294967295L) >>> 32) | (jF >>> 31));
    }

    private int h(int i11, int i12) {
        int iA = c.a(32 - Integer.numberOfLeadingZeros(i11));
        long j11 = i11;
        if (j11 >= c.g(iA)) {
            iA++;
        }
        int iG = (int) (j11 * c.g(9 - iA));
        int i13 = i12 + iA;
        int i14 = (int) ((((long) iG) * 1441151881) >>> 57);
        int i15 = iG - (100000000 * i14);
        return (i13 <= 0 || i13 > 7) ? (-3 >= i13 || i13 > 0) ? k(i14, i15, i13) : j(i14, i15, i13) : i(i14, i15, i13);
    }

    private int i(int i11, int i12, int i13) {
        c(i11);
        int iP = p(i12);
        int i14 = 1;
        while (i14 < i13) {
            int i15 = iP * 10;
            c(i15 >>> 28);
            iP = i15 & 268435455;
            i14++;
        }
        a(46);
        while (i14 <= 8) {
            int i16 = iP * 10;
            c(i16 >>> 28);
            iP = i16 & 268435455;
            i14++;
        }
        f();
        return 0;
    }

    private int j(int i11, int i12, int i13) {
        c(0);
        a(46);
        while (i13 < 0) {
            c(0);
            i13++;
        }
        c(i11);
        b(i12);
        f();
        return 0;
    }

    private int k(int i11, int i12, int i13) {
        c(i11);
        a(46);
        b(i12);
        f();
        e(i13 - 1);
        return 0;
    }

    private int l(float f11) {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f11);
        int i11 = 8388607 & iFloatToRawIntBits;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        if (i12 >= 255) {
            if (i11 != 0) {
                return 5;
            }
            return iFloatToRawIntBits > 0 ? 3 : 4;
        }
        this.f49987c = -1;
        if (iFloatToRawIntBits < 0) {
            a(45);
        }
        if (i12 == 0) {
            return i11 != 0 ? i11 < 8 ? m(-149, i11 * 10, -1) : m(-149, i11, 0) : iFloatToRawIntBits == 0 ? 1 : 2;
        }
        int i13 = 150 - i12;
        int i14 = i11 | 8388608;
        if ((i13 > 0) & (i13 < 24)) {
            int i15 = i14 >> i13;
            if ((i15 << i13) == i14) {
                return h(i15, 0);
            }
        }
        return m(-i13, i14, 0);
    }

    private int m(int i11, int i12, int i13) {
        long j11;
        int iB;
        int i14 = i12 & 1;
        long j12 = i12 << 2;
        long j13 = j12 + 2;
        if ((i12 != 8388608) || (i11 == -149)) {
            j11 = j12 - 2;
            iB = c.a(i11);
        } else {
            j11 = j12 - 1;
            iB = c.b(i11);
        }
        int iC = i11 + c.c(-iB) + 33;
        long jE = 1 + c.e(iB);
        int iG = g(jE, j12 << iC);
        int iG2 = g(jE, j11 << iC);
        int iG3 = g(jE, j13 << iC);
        int i15 = iG >> 2;
        if (i15 >= 100) {
            int i16 = ((int) ((((long) i15) * 1717986919) >>> 34)) * 10;
            int i17 = i16 + 10;
            boolean z11 = iG2 + i14 <= (i16 << 2);
            if (z11 != ((i17 << 2) + i14 <= iG3)) {
                if (!z11) {
                    i16 = i17;
                }
                return h(i16, iB);
            }
        }
        int i18 = i15 + 1;
        boolean z12 = iG2 + i14 <= (i15 << 2);
        if (z12 != ((i18 << 2) + i14 <= iG3)) {
            if (!z12) {
                i15 = i18;
            }
            return h(i15, iB + i13);
        }
        int i19 = iG - ((i15 + i18) << 1);
        if (i19 >= 0 && (i19 != 0 || (i15 & 1) != 0)) {
            i15 = i18;
        }
        return h(i15, iB + i13);
    }

    private String n(float f11) {
        int iL = l(f11);
        return iL != 0 ? iL != 1 ? iL != 2 ? iL != 3 ? iL != 4 ? "NaN" : "-Infinity" : "Infinity" : "-0.0" : "0.0" : d();
    }

    public static String o(float f11) {
        return new b().n(f11);
    }

    private int p(int i11) {
        return ((int) (c.f(((long) (i11 + 1)) << 28, 193428131138340668L) >>> 20)) - 1;
    }
}
