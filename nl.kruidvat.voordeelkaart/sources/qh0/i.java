package qh0;

import java.lang.reflect.Array;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
class i {
    public static short[][] a(short[][] sArr) {
        short[][] sArr2 = new short[sArr.length][];
        for (int i11 = 0; i11 < sArr.length; i11++) {
            sArr2[i11] = ti0.a.g(sArr[i11]);
        }
        return sArr2;
    }

    public static short[][][] b(short[][][] sArr) {
        short[][][] sArr2 = (short[][][]) Array.newInstance((Class<?>) short[].class, sArr.length, sArr[0].length);
        for (int i11 = 0; i11 < sArr.length; i11++) {
            for (int i12 = 0; i12 < sArr[0].length; i12++) {
                sArr2[i11][i12] = ti0.a.g(sArr[i11][i12]);
            }
        }
        return sArr2;
    }

    public static short[][][] c(SecureRandom secureRandom, int i11, int i12, int i13, boolean z11) {
        byte[] bArr = new byte[z11 ? (((i12 + 1) * i12) / 2) * i11 : i11 * i12 * i13];
        secureRandom.nextBytes(bArr);
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, i11, i12, i13);
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            for (int i16 = 0; i16 < i13; i16++) {
                for (int i17 = 0; i17 < i11; i17++) {
                    if (!z11 || i15 <= i16) {
                        sArr[i17][i15][i16] = (short) (bArr[i14] & 255);
                        i14++;
                    }
                }
            }
        }
        return sArr;
    }

    public static short[][] d(SecureRandom secureRandom, int i11, int i12) {
        byte[] bArr = new byte[i11 * i12];
        secureRandom.nextBytes(bArr);
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i11, i12);
        for (int i13 = 0; i13 < i12; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                sArr[i14][i13] = (short) (bArr[(i13 * i11) + i14] & 255);
            }
        }
        return sArr;
    }

    public static byte[] e(short[][] sArr) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        byte[] bArr = new byte[length * length2];
        for (int i11 = 0; i11 < length2; i11++) {
            for (int i12 = 0; i12 < length; i12++) {
                bArr[(i11 * length) + i12] = (byte) sArr[i12][i11];
            }
        }
        return bArr;
    }

    public static byte[] f(short[][][] sArr, boolean z11) {
        int length = sArr.length;
        short[][] sArr2 = sArr[0];
        int length2 = sArr2.length;
        int length3 = sArr2[0].length;
        byte[] bArr = new byte[z11 ? (((length2 + 1) * length2) / 2) * length : length * length2 * length3];
        int i11 = 0;
        for (int i12 = 0; i12 < length2; i12++) {
            for (int i13 = 0; i13 < length3; i13++) {
                for (short[][] sArr3 : sArr) {
                    if (!z11 || i12 <= i13) {
                        bArr[i11] = (byte) sArr3[i12][i13];
                        i11++;
                    }
                }
            }
        }
        return bArr;
    }

    public static byte[] g(cg0.j jVar, byte[] bArr, int i11) {
        int iD = jVar.d();
        jVar.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[iD];
        jVar.a(bArr2, 0);
        if (i11 == iD) {
            return bArr2;
        }
        if (i11 < iD) {
            return ti0.a.l(bArr2, i11);
        }
        byte[] bArrL = ti0.a.l(bArr2, iD);
        while (true) {
            i11 -= iD;
            if (i11 < iD) {
                break;
            }
            jVar.update(bArr2, 0, iD);
            bArr2 = new byte[iD];
            jVar.a(bArr2, 0);
            bArrL = ti0.a.h(bArrL, bArr2);
        }
        if (i11 <= 0) {
            return bArrL;
        }
        jVar.update(bArr2, 0, iD);
        byte[] bArr3 = new byte[iD];
        jVar.a(bArr3, 0);
        int length = bArrL.length;
        byte[] bArrL2 = ti0.a.l(bArrL, length + i11);
        System.arraycopy(bArr3, 0, bArrL2, length, i11);
        return bArrL2;
    }

    public static int h(short[][] sArr, byte[] bArr, int i11) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        for (int i12 = 0; i12 < length2; i12++) {
            for (int i13 = 0; i13 < length; i13++) {
                sArr[i13][i12] = (short) (bArr[(i12 * length) + i11 + i13] & 255);
            }
        }
        return length * length2;
    }

    public static int i(short[][][] sArr, byte[] bArr, int i11, boolean z11) {
        short[][] sArr2 = sArr[0];
        int length = sArr2.length;
        int length2 = sArr2[0].length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            for (int i14 = 0; i14 < length2; i14++) {
                for (short[][] sArr3 : sArr) {
                    if (!z11 || i13 <= i14) {
                        sArr3[i13][i14] = (short) (bArr[i12 + i11] & 255);
                        i12++;
                    }
                }
            }
        }
        return i12;
    }
}
