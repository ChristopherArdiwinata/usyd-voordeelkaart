package mo;

/* JADX INFO: compiled from: DoubleToDecimal.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49982a = 24;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f49983b = new byte[24];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f49984c;

    private a() {
    }

    private void a(int i11) {
        byte[] bArr = this.f49983b;
        int i12 = this.f49984c + 1;
        this.f49984c = i12;
        bArr[i12] = (byte) i11;
    }

    private void b(int i11) {
        int iQ = q(i11);
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = iQ * 10;
            c(i13 >>> 28);
            iQ = i13 & 268435455;
        }
    }

    private void c(int i11) {
        byte[] bArr = this.f49983b;
        int i12 = this.f49984c + 1;
        this.f49984c = i12;
        bArr[i12] = (byte) (i11 + 48);
    }

    private String d() {
        return new String(this.f49983b, 0, 0, this.f49984c + 1);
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
        if (i11 >= 100) {
            int i12 = (i11 * 1311) >>> 17;
            c(i12);
            i11 -= i12 * 100;
        }
        int i13 = (i11 * 103) >>> 10;
        c(i13);
        c(i11 - (i13 * 10));
    }

    private void f(int i11) {
        if (i11 != 0) {
            b(i11);
        }
        g();
    }

    private void g() {
        int i11;
        byte b11;
        while (true) {
            byte[] bArr = this.f49983b;
            i11 = this.f49984c;
            b11 = bArr[i11];
            if (b11 != 48) {
                break;
            } else {
                this.f49984c = i11 - 1;
            }
        }
        if (b11 == 46) {
            this.f49984c = i11 + 1;
        }
    }

    private static long h(long j11, long j12, long j13) {
        long jF = c.f(j12, j13);
        long j14 = j11 * j13;
        long jF2 = c.f(j11, j13);
        long j15 = (j14 >>> 1) + jF;
        return (jF2 + (j15 >>> 63)) | (((j15 & Long.MAX_VALUE) + Long.MAX_VALUE) >>> 63);
    }

    private int i(long j11, int i11) {
        int iA = c.a(64 - Long.numberOfLeadingZeros(j11));
        if (j11 >= c.g(iA)) {
            iA++;
        }
        long jG = j11 * c.g(17 - iA);
        int i12 = i11 + iA;
        long jF = c.f(jG, 193428131138340668L) >>> 20;
        int i13 = (int) (jG - (100000000 * jF));
        int i14 = (int) ((1441151881 * jF) >>> 57);
        int i15 = (int) (jF - ((long) (100000000 * i14)));
        return (i12 <= 0 || i12 > 7) ? (-3 >= i12 || i12 > 0) ? l(i14, i15, i13, i12) : k(i14, i15, i13, i12) : j(i14, i15, i13, i12);
    }

    private int j(int i11, int i12, int i13, int i14) {
        c(i11);
        int iQ = q(i12);
        int i15 = 1;
        while (i15 < i14) {
            int i16 = iQ * 10;
            c(i16 >>> 28);
            iQ = i16 & 268435455;
            i15++;
        }
        a(46);
        while (i15 <= 8) {
            int i17 = iQ * 10;
            c(i17 >>> 28);
            iQ = i17 & 268435455;
            i15++;
        }
        f(i13);
        return 0;
    }

    private int k(int i11, int i12, int i13, int i14) {
        c(0);
        a(46);
        while (i14 < 0) {
            c(0);
            i14++;
        }
        c(i11);
        b(i12);
        f(i13);
        return 0;
    }

    private int l(int i11, int i12, int i13, int i14) {
        c(i11);
        a(46);
        b(i12);
        f(i13);
        e(i14 - 1);
        return 0;
    }

    private int m(double d11) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d11);
        long j11 = 4503599627370495L & jDoubleToRawLongBits;
        int i11 = ((int) (jDoubleToRawLongBits >>> 52)) & 2047;
        if (i11 >= 2047) {
            if (j11 != 0) {
                return 5;
            }
            return jDoubleToRawLongBits > 0 ? 3 : 4;
        }
        this.f49984c = -1;
        if (jDoubleToRawLongBits < 0) {
            a(45);
        }
        if (i11 == 0) {
            return j11 != 0 ? j11 < 3 ? n(-1074, j11 * 10, -1) : n(-1074, j11, 0) : jDoubleToRawLongBits == 0 ? 1 : 2;
        }
        int i12 = 1075 - i11;
        long j12 = j11 | 4503599627370496L;
        if ((i12 < 53) & (i12 > 0)) {
            long j13 = j12 >> i12;
            if ((j13 << i12) == j12) {
                return i(j13, 0);
            }
        }
        return n(-i12, j12, 0);
    }

    private int n(int i11, long j11, int i12) {
        long j12;
        int iB;
        char c11;
        long j13;
        int i13 = ((int) j11) & 1;
        long j14 = j11 << 2;
        long j15 = j14 + 2;
        if ((j11 != 4503599627370496L) || (i11 == -1074)) {
            j12 = j14 - 2;
            iB = c.a(i11);
        } else {
            j12 = j14 - 1;
            iB = c.b(i11);
        }
        int iC = i11 + c.c(-iB) + 2;
        long jE = c.e(iB);
        long jD = c.d(iB);
        long jH = h(jE, jD, j14 << iC);
        long jH2 = h(jE, jD, j12 << iC);
        long jH3 = h(jE, jD, j15 << iC);
        long j16 = jH >> 2;
        if (j16 >= 100) {
            j13 = 1;
            long jF = c.f(j16, 1844674407370955168L) * 10;
            long j17 = jF + 10;
            c11 = 1;
            int i14 = iB;
            long j18 = i13;
            boolean z11 = jH2 + j18 <= (jF << 2);
            if (z11 != ((j17 << 2) + j18 <= jH3)) {
                if (!z11) {
                    jF = j17;
                }
                return i(jF, i14);
            }
            iB = i14;
        } else {
            c11 = 1;
            j13 = 1;
        }
        long j19 = j16 + j13;
        long j21 = i13;
        char c12 = jH2 + j21 <= (j16 << 2) ? c11 : (char) 0;
        if (c12 != ((j19 << 2) + j21 <= jH3 ? c11 : (char) 0)) {
            if (c12 == 0) {
                j16 = j19;
            }
            return i(j16, iB + i12);
        }
        long j22 = jH - ((j16 + j19) << c11);
        if (j22 >= 0 && (j22 != 0 || (j16 & j13) != 0)) {
            j16 = j19;
        }
        return i(j16, iB + i12);
    }

    private String o(double d11) {
        int iM = m(d11);
        return iM != 0 ? iM != 1 ? iM != 2 ? iM != 3 ? iM != 4 ? "NaN" : "-Infinity" : "Infinity" : "-0.0" : "0.0" : d();
    }

    public static String p(double d11) {
        return new a().o(d11);
    }

    private int q(int i11) {
        return ((int) (c.f(((long) (i11 + 1)) << 28, 193428131138340668L) >>> 20)) - 1;
    }
}
