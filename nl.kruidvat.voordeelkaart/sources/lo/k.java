package lo;

import java.math.BigInteger;

/* JADX INFO: compiled from: FftMultiplier.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f48728a = Math.cos(0.7853981633974483d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f48729b = Math.sin(0.7853981633974483d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a[] f48730c = new a[20];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a[] f48731d = new a[20];

    /* JADX INFO: compiled from: FftMultiplier.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f48735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f48736b;

        b() {
        }

        void a(a aVar, int i11) {
            this.f48735a += aVar.s(i11);
            this.f48736b += aVar.h(i11);
        }

        void b(b bVar) {
            this.f48735a += bVar.f48735a;
            this.f48736b += bVar.f48736b;
        }

        void c(b bVar, b bVar2) {
            bVar2.f48735a = this.f48735a + bVar.f48735a;
            bVar2.f48736b = this.f48736b + bVar.f48736b;
        }

        void d(a aVar, int i11) {
            this.f48735a -= aVar.h(i11);
            this.f48736b += aVar.s(i11);
        }

        void e(b bVar) {
            this.f48735a -= bVar.f48736b;
            this.f48736b += bVar.f48735a;
        }

        void f(b bVar, b bVar2) {
            bVar2.f48735a = this.f48735a - bVar.f48736b;
            bVar2.f48736b = this.f48736b + bVar.f48735a;
        }

        void g(a aVar, int i11) {
            aVar.t(i11, this.f48735a);
            aVar.i(i11, this.f48736b);
        }

        void h(b bVar) {
            double d11 = this.f48735a;
            this.f48735a = h.a(d11, bVar.f48735a, (-this.f48736b) * bVar.f48736b);
            this.f48736b = h.a(d11, bVar.f48736b, this.f48736b * bVar.f48735a);
        }

        void i(b bVar) {
            double d11 = this.f48735a;
            this.f48735a = h.a(d11, bVar.f48735a, this.f48736b * bVar.f48736b);
            this.f48736b = h.a(-d11, bVar.f48736b, this.f48736b * bVar.f48735a);
        }

        void j(a aVar, int i11) {
            this.f48735a = aVar.s(i11);
            this.f48736b = aVar.h(i11);
        }

        void k(b bVar) {
            double d11 = this.f48735a;
            double d12 = this.f48736b;
            bVar.f48735a = h.a(d11, d11, (-d12) * d12);
            bVar.f48736b = this.f48735a * 2.0d * this.f48736b;
        }

        void l(a aVar, int i11) {
            this.f48735a -= aVar.s(i11);
            this.f48736b -= aVar.h(i11);
        }

        void m(b bVar) {
            this.f48735a -= bVar.f48735a;
            this.f48736b -= bVar.f48736b;
        }

        void n(b bVar, a aVar, int i11) {
            aVar.t(i11, this.f48735a - bVar.f48735a);
            aVar.i(i11, this.f48736b - bVar.f48736b);
        }

        void o(b bVar, b bVar2) {
            bVar2.f48735a = this.f48735a - bVar.f48735a;
            bVar2.f48736b = this.f48736b - bVar.f48736b;
        }

        void p(a aVar, int i11) {
            this.f48735a += aVar.h(i11);
            this.f48736b -= aVar.s(i11);
        }

        void q(b bVar) {
            this.f48735a += bVar.f48736b;
            this.f48736b -= bVar.f48735a;
        }

        void r(b bVar, b bVar2) {
            bVar2.f48735a = this.f48735a + bVar.f48736b;
            bVar2.f48736b = this.f48736b - bVar.f48735a;
        }
    }

    static int a(int i11) {
        if (i11 <= 9728) {
            return 19;
        }
        if (i11 <= 18432) {
            return 18;
        }
        if (i11 <= 69632) {
            return 17;
        }
        if (i11 <= 262144) {
            return 16;
        }
        if (i11 <= 983040) {
            return 15;
        }
        if (i11 <= 3670016) {
            return 14;
        }
        if (i11 <= 13631488) {
            return 13;
        }
        if (i11 <= 25165824) {
            return 12;
        }
        if (i11 <= 92274688) {
            return 11;
        }
        if (i11 <= 335544320) {
            return 10;
        }
        return i11 <= 1207959552 ? 9 : 8;
    }

    private static a b(int i11) {
        if (i11 == 1) {
            a aVar = new a(1);
            aVar.t(0, 1.0d);
            aVar.i(0, 0.0d);
            return aVar;
        }
        a aVar2 = new a(i11);
        aVar2.v(0, 1.0d, 0.0d);
        int i12 = i11 / 2;
        aVar2.v(i12, f48728a, f48729b);
        double d11 = 1.5707963267948966d / ((double) i11);
        int i13 = 1;
        while (i13 < i12) {
            double d12 = ((double) i13) * d11;
            double dCos = Math.cos(d12);
            double dSin = Math.sin(d12);
            aVar2.v(i13, dCos, dSin);
            int i14 = i13;
            aVar2.v(i11 - i14, dSin, dCos);
            i13 = i14 + 1;
        }
        return aVar2;
    }

    private static void c(a aVar, a[] aVarArr) {
        int i11 = aVar.f48733b;
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i11);
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        b bVar5 = new b();
        b bVar6 = new b();
        while (iNumberOfLeadingZeros >= 2) {
            a aVar2 = aVarArr[iNumberOfLeadingZeros - 2];
            int i12 = 1 << iNumberOfLeadingZeros;
            for (int i13 = 0; i13 < i11; i13 += i12) {
                int i14 = 0;
                while (true) {
                    int i15 = i12 / 4;
                    if (i14 < i15) {
                        bVar5.j(aVar2, i14);
                        bVar5.k(bVar6);
                        int i16 = i13 + i14;
                        int i17 = i15 + i16;
                        int i18 = i16 + (i12 / 2);
                        int i19 = iNumberOfLeadingZeros;
                        int i21 = i16 + ((i12 * 3) / 4);
                        aVar.c(i16, aVar, i17, bVar);
                        bVar.a(aVar, i18);
                        bVar.a(aVar, i21);
                        aVar.y(i16, aVar, i17, bVar2);
                        bVar2.l(aVar, i18);
                        bVar2.d(aVar, i21);
                        bVar2.i(bVar5);
                        aVar.x(i16, aVar, i17, bVar3);
                        bVar3.a(aVar, i18);
                        bVar3.l(aVar, i21);
                        bVar3.i(bVar6);
                        aVar.d(i16, aVar, i17, bVar4);
                        bVar4.l(aVar, i18);
                        bVar4.p(aVar, i21);
                        bVar4.h(bVar5);
                        bVar.g(aVar, i16);
                        bVar2.g(aVar, i17);
                        bVar3.g(aVar, i18);
                        bVar4.g(aVar, i21);
                        i14++;
                        iNumberOfLeadingZeros = i19;
                    }
                }
            }
            iNumberOfLeadingZeros -= 2;
        }
        if (iNumberOfLeadingZeros > 0) {
            for (int i22 = 0; i22 < i11; i22 += 2) {
                aVar.g(i22, bVar);
                int i23 = i22 + 1;
                aVar.g(i23, bVar2);
                aVar.b(i22, bVar2);
                bVar.n(bVar2, aVar, i23);
            }
        }
    }

    private static void d(a aVar, a aVar2, a aVar3, int i11, double d11) {
        double dSqrt = ((double) i11) * (-0.5d) * Math.sqrt(3.0d);
        for (int i12 = 0; i12 < aVar.f48733b; i12++) {
            double dS = aVar.s(i12) + aVar2.s(i12) + aVar3.s(i12);
            double dH = aVar.h(i12) + aVar2.h(i12) + aVar3.h(i12);
            double dH2 = (aVar3.h(i12) - aVar2.h(i12)) * dSqrt;
            double dS2 = (aVar2.s(i12) - aVar3.s(i12)) * dSqrt;
            double dS3 = (aVar2.s(i12) + aVar3.s(i12)) * 0.5d;
            double dH3 = (aVar2.h(i12) + aVar3.h(i12)) * 0.5d;
            double dS4 = (aVar.s(i12) - dS3) + dH2;
            double dH4 = (aVar.h(i12) + dS2) - dH3;
            double dS5 = (aVar.s(i12) - dS3) - dH2;
            double dH5 = (aVar.h(i12) - dS2) - dH3;
            aVar.t(i12, dS * d11);
            aVar.i(i12, dH * d11);
            aVar2.t(i12, dS4 * d11);
            aVar2.i(i12, dH4 * d11);
            aVar3.t(i12, dS5 * d11);
            aVar3.i(i12, dH5 * d11);
        }
    }

    private static void e(a aVar, a[] aVarArr, a aVar2) {
        int i11 = aVar.f48733b / 3;
        a aVar3 = new a(aVar, 0, i11);
        int i12 = i11 * 2;
        a aVar4 = new a(aVar, i11, i12);
        a aVar5 = new a(aVar, i12, aVar.f48733b);
        d(aVar3, aVar4, aVar5, 1, 1.0d);
        b bVar = new b();
        for (int i13 = 0; i13 < aVar.f48733b / 4; i13++) {
            bVar.j(aVar2, i13);
            aVar4.m(i13, bVar);
            aVar5.m(i13, bVar);
            aVar5.m(i13, bVar);
        }
        for (int i14 = aVar.f48733b / 4; i14 < i11; i14++) {
            bVar.j(aVar2, i14 - (aVar.f48733b / 4));
            aVar4.o(i14, bVar);
            aVar5.o(i14, bVar);
            aVar5.o(i14, bVar);
        }
        c(aVar3, aVarArr);
        c(aVar4, aVarArr);
        c(aVar5, aVarArr);
    }

    static BigInteger f(a aVar, int i11, int i12) {
        int i13 = i12;
        long j11 = i13;
        int iMin = (int) Math.min(aVar.f48733b, (2147483648L / j11) + 1);
        int i14 = (int) ((((((long) iMin) * j11) + 31) * 8) / 32);
        byte[] bArr = new byte[i14];
        int i15 = 1;
        int i16 = (1 << i13) - 1;
        int i17 = 32 - i13;
        int i18 = (i14 * 8) - i13;
        int i19 = 0;
        int i21 = i14 - 4;
        int iMin2 = Math.min(Math.max(0, i18 >> 3), i21);
        long j12 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i22 <= i15) {
            int i24 = i19;
            while (i24 < iMin) {
                long jRound = Math.round(aVar.r(i24, i22)) + j12;
                long j13 = jRound >> i13;
                int iMin3 = Math.min(Math.max(i19, i18 >> 3), i21);
                i23 = (int) (((jRound & ((long) i16)) << ((i17 - i18) + (iMin3 << 3))) | ((long) (i23 >>> ((iMin2 - iMin3) << 3))));
                h.n(bArr, iMin3, i23);
                i18 -= i12;
                i24++;
                i13 = i12;
                iMin2 = iMin3;
                j12 = j13;
                iMin = iMin;
                i19 = 0;
            }
            i22++;
            i13 = i12;
            i15 = 1;
            i19 = 0;
        }
        return new BigInteger(i11, bArr);
    }

    private static a[] g(int i11) {
        a[] aVarArr = new a[i11 + 1];
        while (i11 >= 0) {
            if (i11 < 20) {
                if (f48730c[i11] == null) {
                    f48730c[i11] = b(1 << i11);
                }
                aVarArr[i11] = f48730c[i11];
            } else {
                aVarArr[i11] = b(1 << i11);
            }
            i11 -= 2;
        }
        return aVarArr;
    }

    private static a h(int i11) {
        if (i11 >= 20) {
            return b(3 << i11);
        }
        if (f48731d[i11] == null) {
            f48731d[i11] = b(3 << i11);
        }
        return f48731d[i11];
    }

    private static void i(a aVar, a[] aVarArr) {
        int i11;
        int i12;
        int i13 = aVar.f48733b;
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i13);
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        b bVar5 = new b();
        b bVar6 = new b();
        b bVar7 = new b();
        b bVar8 = new b();
        int i14 = 1;
        if (iNumberOfLeadingZeros % 2 != 0) {
            for (int i15 = 0; i15 < i13; i15 += 2) {
                int i16 = i15 + 1;
                aVar.g(i16, bVar3);
                aVar.g(i15, bVar);
                aVar.b(i15, bVar3);
                bVar.n(bVar3, aVar, i16);
            }
            i11 = 2;
        } else {
            i11 = 1;
        }
        b bVar9 = new b();
        b bVar10 = new b();
        while (i11 <= iNumberOfLeadingZeros) {
            a aVar2 = aVarArr[i11 - 1];
            int i17 = i14 << (i11 + 1);
            int i18 = 0;
            while (i18 < i13) {
                int i19 = i11;
                int i21 = 0;
                while (true) {
                    i12 = i18;
                    int i22 = i17 / 4;
                    if (i21 < i22) {
                        bVar9.j(aVar2, i21);
                        bVar9.k(bVar10);
                        int i23 = i21;
                        int i24 = i12 + i23;
                        int i25 = i22 + i24;
                        a aVar3 = aVar2;
                        int i26 = i24 + (i17 / 2);
                        int i27 = iNumberOfLeadingZeros;
                        int i28 = i24 + ((i17 * 3) / 4);
                        aVar.g(i24, bVar);
                        aVar.p(i25, bVar9, bVar2);
                        aVar.p(i26, bVar10, bVar3);
                        aVar.n(i28, bVar9, bVar4);
                        bVar.c(bVar2, bVar5);
                        bVar5.b(bVar3);
                        bVar5.b(bVar4);
                        bVar.f(bVar2, bVar6);
                        bVar6.m(bVar3);
                        bVar6.q(bVar4);
                        bVar.o(bVar2, bVar7);
                        bVar7.b(bVar3);
                        bVar7.m(bVar4);
                        bVar.r(bVar2, bVar8);
                        bVar8.m(bVar3);
                        bVar8.e(bVar4);
                        bVar5.g(aVar, i24);
                        bVar6.g(aVar, i25);
                        bVar7.g(aVar, i26);
                        bVar8.g(aVar, i28);
                        i21 = i23 + 1;
                        i18 = i12;
                        aVar2 = aVar3;
                        iNumberOfLeadingZeros = i27;
                    }
                }
                i18 = i12 + i17;
                i11 = i19;
            }
            i11 += 2;
            i14 = 1;
        }
        int i29 = iNumberOfLeadingZeros;
        for (int i31 = 0; i31 < i13; i31++) {
            aVar.z(i31, -i29);
        }
    }

    private static void j(a aVar, a[] aVarArr, a aVar2) {
        int i11 = aVar.f48733b / 3;
        a aVar3 = new a(aVar, 0, i11);
        int i12 = i11 * 2;
        a aVar4 = new a(aVar, i11, i12);
        a aVar5 = new a(aVar, i12, aVar.f48733b);
        i(aVar3, aVarArr);
        i(aVar4, aVarArr);
        i(aVar5, aVarArr);
        b bVar = new b();
        for (int i13 = 0; i13 < aVar.f48733b / 4; i13++) {
            bVar.j(aVar2, i13);
            aVar4.k(i13, bVar);
            aVar5.k(i13, bVar);
            aVar5.k(i13, bVar);
        }
        for (int i14 = aVar.f48733b / 4; i14 < i11; i14++) {
            bVar.j(aVar2, i14 - (aVar.f48733b / 4));
            aVar4.l(i14, bVar);
            aVar5.l(i14, bVar);
            aVar5.l(i14, bVar);
        }
        d(aVar3, aVar4, aVar5, -1, 0.3333333333333333d);
    }

    static BigInteger k(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() == 0 || bigInteger.signum() == 0) {
            return BigInteger.ZERO;
        }
        if (bigInteger2 == bigInteger) {
            return m(bigInteger2);
        }
        int iBitLength = bigInteger.bitLength();
        int iBitLength2 = bigInteger2.bitLength();
        if (((long) iBitLength) + ((long) iBitLength2) <= 2147483648L) {
            return (iBitLength <= 1920 || iBitLength2 <= 1920 || (iBitLength <= 33220 && iBitLength2 <= 33220)) ? bigInteger.multiply(bigInteger2) : l(bigInteger, bigInteger2);
        }
        throw new ArithmeticException("BigInteger would overflow supported range");
    }

    static BigInteger l(BigInteger bigInteger, BigInteger bigInteger2) {
        int iSignum = bigInteger.signum() * bigInteger2.signum();
        if (bigInteger.signum() < 0) {
            bigInteger = bigInteger.negate();
        }
        byte[] byteArray = bigInteger.toByteArray();
        if (bigInteger2.signum() < 0) {
            bigInteger2 = bigInteger2.negate();
        }
        byte[] byteArray2 = bigInteger2.toByteArray();
        int iMax = Math.max(byteArray.length, byteArray2.length) * 8;
        int iA = a(iMax);
        int i11 = ((iMax + iA) - 1) / iA;
        int i12 = i11 + 1;
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11);
        int i13 = 32 - iNumberOfLeadingZeros;
        int i14 = 1 << i13;
        int i15 = (i14 * 3) / 4;
        if (i12 >= i15 || i13 <= 3) {
            a[] aVarArrG = g(i13);
            a aVarO = o(byteArray, i14, iA);
            aVarO.f(aVarArrG[i13]);
            c(aVarO, aVarArrG);
            a aVarO2 = o(byteArray2, i14, iA);
            aVarO2.f(aVarArrG[i13]);
            c(aVarO2, aVarArrG);
            aVarO.q(aVarO2);
            i(aVarO, aVarArrG);
            aVarO.e(aVarArrG[i13]);
            return f(aVarO, iSignum, iA);
        }
        int i16 = 30 - iNumberOfLeadingZeros;
        a[] aVarArrG2 = g(i16);
        a aVarH = h(i16);
        a aVarH2 = h(28 - iNumberOfLeadingZeros);
        a aVarO3 = o(byteArray, i15, iA);
        aVarO3.f(aVarH);
        e(aVarO3, aVarArrG2, aVarH2);
        a aVarO4 = o(byteArray2, i15, iA);
        aVarO4.f(aVarH);
        e(aVarO4, aVarArrG2, aVarH2);
        aVarO3.q(aVarO4);
        j(aVarO3, aVarArrG2, aVarH2);
        aVarO3.e(aVarH);
        return f(aVarO3, iSignum, iA);
    }

    static BigInteger m(BigInteger bigInteger) {
        return bigInteger.signum() == 0 ? BigInteger.ZERO : bigInteger.bitLength() < 33220 ? bigInteger.multiply(bigInteger) : n(bigInteger);
    }

    static BigInteger n(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length * 8;
        int iA = a(length);
        int i11 = ((length + iA) - 1) / iA;
        int i12 = i11 + 1;
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11);
        int i13 = 32 - iNumberOfLeadingZeros;
        int i14 = 1 << i13;
        int i15 = (i14 * 3) / 4;
        if (i12 >= i15) {
            a aVarO = o(byteArray, i14, iA);
            a[] aVarArrG = g(i13);
            aVarO.f(aVarArrG[i13]);
            c(aVarO, aVarArrG);
            aVarO.w();
            i(aVarO, aVarArrG);
            aVarO.e(aVarArrG[i13]);
            return f(aVarO, 1, iA);
        }
        a aVarO2 = o(byteArray, i15, iA);
        int i16 = 30 - iNumberOfLeadingZeros;
        a[] aVarArrG2 = g(i16);
        a aVarH = h(i16);
        a aVarH2 = h(28 - iNumberOfLeadingZeros);
        aVarO2.f(aVarH);
        e(aVarO2, aVarArrG2, aVarH2);
        aVarO2.w();
        j(aVarO2, aVarArrG2, aVarH2);
        aVarO2.e(aVarH);
        return f(aVarO2, 1, iA);
    }

    static a o(byte[] bArr, int i11, int i12) {
        a aVar = new a(i11);
        if (bArr.length < 4) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 4 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        int i13 = 1 << i12;
        int i14 = i13 / 2;
        int i15 = i13 - 1;
        int i16 = 32 - i12;
        int length = (bArr.length * 8) - i12;
        int iE = 0;
        int i17 = 0;
        while (length > (-i12)) {
            int iMin = Math.min(Math.max(0, length >> 3), bArr.length - 4);
            iE = (i14 - (((h.e(bArr, iMin) >>> ((i16 - length) + (iMin << 3))) & i15) + iE)) >>> 31;
            aVar.t(i17, r9 - ((-iE) & i13));
            i17++;
            length -= i12;
        }
        if (iE > 0) {
            aVar.t(i17, iE);
        }
        return aVar;
    }

    /* JADX INFO: compiled from: FftMultiplier.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double[] f48732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f48733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f48734c;

        a(int i11) {
            this.f48732a = new double[i11 << 1];
            this.f48733b = i11;
            this.f48734c = 0;
        }

        private int j(int i11) {
            return (i11 << 1) + this.f48734c + 1;
        }

        private int u(int i11) {
            return (i11 << 1) + this.f48734c;
        }

        void b(int i11, b bVar) {
            double[] dArr = this.f48732a;
            int iU = u(i11);
            dArr[iU] = dArr[iU] + bVar.f48735a;
            double[] dArr2 = this.f48732a;
            int iJ = j(i11);
            dArr2[iJ] = dArr2[iJ] + bVar.f48736b;
        }

        void c(int i11, a aVar, int i12, b bVar) {
            bVar.f48735a = this.f48732a[u(i11)] + aVar.s(i12);
            bVar.f48736b = this.f48732a[j(i11)] + aVar.h(i12);
        }

        void d(int i11, a aVar, int i12, b bVar) {
            bVar.f48735a = this.f48732a[u(i11)] - aVar.h(i12);
            bVar.f48736b = this.f48732a[j(i11)] + aVar.s(i12);
        }

        void e(a aVar) {
            int i11 = this.f48734c;
            int i12 = aVar.f48734c;
            double[] dArr = aVar.f48732a;
            for (int i13 = 0; i13 < this.f48733b; i13++) {
                double[] dArr2 = this.f48732a;
                double d11 = dArr2[i11];
                int i14 = i11 + 1;
                double d12 = dArr2[i14];
                int i15 = i12 + 1;
                dArr2[i11] = h.a(d11, dArr[i12], dArr[i15] * d12);
                this.f48732a[i14] = h.a(-d11, dArr[i15], d12 * dArr[i12]);
                i11 += 2;
                i12 += 2;
            }
        }

        void f(a aVar) {
            int i11 = aVar.f48734c;
            double[] dArr = aVar.f48732a;
            int i12 = this.f48734c;
            int i13 = (this.f48733b + i12) << 1;
            while (i12 < i13) {
                double[] dArr2 = this.f48732a;
                double d11 = dArr2[i12];
                dArr2[i12] = dArr[i11] * d11;
                dArr2[i12 + 1] = d11 * dArr[i11 + 1];
                i11 += 2;
                i12 += 2;
            }
        }

        void g(int i11, b bVar) {
            bVar.f48735a = this.f48732a[u(i11)];
            bVar.f48736b = this.f48732a[j(i11)];
        }

        double h(int i11) {
            return this.f48732a[(i11 << 1) + this.f48734c + 1];
        }

        void i(int i11, double d11) {
            this.f48732a[(i11 << 1) + this.f48734c + 1] = d11;
        }

        void k(int i11, b bVar) {
            int iU = u(i11);
            int iJ = j(i11);
            double[] dArr = this.f48732a;
            double d11 = dArr[iU];
            double d12 = dArr[iJ];
            dArr[iU] = h.a(d11, bVar.f48735a, (-d12) * bVar.f48736b);
            this.f48732a[iJ] = h.a(d11, bVar.f48736b, bVar.f48735a * d12);
        }

        void l(int i11, b bVar) {
            int iU = u(i11);
            int iJ = j(i11);
            double[] dArr = this.f48732a;
            double d11 = dArr[iU];
            double d12 = -dArr[iJ];
            dArr[iU] = h.a(-d11, bVar.f48736b, bVar.f48735a * d12);
            this.f48732a[iJ] = h.a(d11, bVar.f48735a, d12 * bVar.f48736b);
        }

        void m(int i11, b bVar) {
            int iU = u(i11);
            int iJ = j(i11);
            double[] dArr = this.f48732a;
            double d11 = dArr[iU];
            double d12 = dArr[iJ];
            dArr[iU] = h.a(d11, bVar.f48735a, bVar.f48736b * d12);
            this.f48732a[iJ] = h.a(-d11, bVar.f48736b, d12 * bVar.f48735a);
        }

        void n(int i11, b bVar, b bVar2) {
            double d11 = this.f48732a[u(i11)];
            double d12 = this.f48732a[j(i11)];
            bVar2.f48735a = h.a(d11, bVar.f48735a, d12 * bVar.f48736b);
            bVar2.f48736b = h.a(-d11, bVar.f48736b, d12 * bVar.f48735a);
        }

        void o(int i11, b bVar) {
            int iU = u(i11);
            int iJ = j(i11);
            double[] dArr = this.f48732a;
            double d11 = dArr[iU];
            double d12 = dArr[iJ];
            double d13 = -d11;
            dArr[iU] = h.a(d13, bVar.f48736b, d12 * bVar.f48735a);
            this.f48732a[iJ] = h.a(d13, bVar.f48735a, (-d12) * bVar.f48736b);
        }

        void p(int i11, b bVar, b bVar2) {
            double d11 = this.f48732a[u(i11)];
            double d12 = this.f48732a[j(i11)];
            bVar2.f48735a = h.a(d11, bVar.f48735a, bVar.f48736b * (-d12));
            bVar2.f48736b = h.a(d11, bVar.f48736b, d12 * bVar.f48735a);
        }

        void q(a aVar) {
            int i11 = aVar.f48734c;
            double[] dArr = aVar.f48732a;
            int i12 = this.f48734c;
            int i13 = (this.f48733b + i12) << 1;
            while (i12 < i13) {
                double[] dArr2 = this.f48732a;
                double d11 = dArr2[i12];
                int i14 = i12 + 1;
                double d12 = dArr2[i14];
                double d13 = dArr[i11];
                double d14 = dArr[i11 + 1];
                dArr2[i12] = h.a(d11, d13, (-d12) * d14);
                this.f48732a[i14] = h.a(d11, d14, d12 * d13);
                i11 += 2;
                i12 += 2;
            }
        }

        double r(int i11, int i12) {
            return this.f48732a[(i11 << 1) + i12];
        }

        double s(int i11) {
            return this.f48732a[(i11 << 1) + this.f48734c];
        }

        void t(int i11, double d11) {
            this.f48732a[(i11 << 1) + this.f48734c] = d11;
        }

        void v(int i11, double d11, double d12) {
            int iU = u(i11);
            double[] dArr = this.f48732a;
            dArr[iU] = d11;
            dArr[iU + 1] = d12;
        }

        void w() {
            int i11 = this.f48734c;
            int i12 = (this.f48733b + i11) << 1;
            while (i11 < i12) {
                double[] dArr = this.f48732a;
                double d11 = dArr[i11];
                int i13 = i11 + 1;
                double d12 = dArr[i13];
                dArr[i11] = h.a(d11, d11, (-d12) * d12);
                this.f48732a[i13] = d11 * 2.0d * d12;
                i11 += 2;
            }
        }

        void x(int i11, a aVar, int i12, b bVar) {
            bVar.f48735a = this.f48732a[u(i11)] - aVar.s(i12);
            bVar.f48736b = this.f48732a[j(i11)] - aVar.h(i12);
        }

        void y(int i11, a aVar, int i12, b bVar) {
            bVar.f48735a = this.f48732a[u(i11)] + aVar.h(i12);
            bVar.f48736b = this.f48732a[j(i11)] - aVar.s(i12);
        }

        void z(int i11, int i12) {
            int iU = u(i11);
            int iJ = j(i11);
            double[] dArr = this.f48732a;
            double d11 = dArr[iU];
            double d12 = dArr[iJ];
            dArr[iU] = Math.scalb(d11, i12);
            this.f48732a[iJ] = Math.scalb(d12, i12);
        }

        a(a aVar, int i11, int i12) {
            this.f48733b = i12 - i11;
            this.f48732a = aVar.f48732a;
            this.f48734c = i11 << 1;
        }
    }
}
