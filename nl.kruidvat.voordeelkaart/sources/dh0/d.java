package dh0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f24276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f24277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f24278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f24279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24282q;

    public d(int i11, int i12, int i13, int[] iArr, boolean z11, int i14) {
        c bVar;
        this.f24282q = z11;
        this.f24266a = i12;
        this.f24267b = i13;
        this.f24268c = i11;
        this.f24276k = iArr;
        this.f24277l = i14;
        this.f24269d = i13 * 2;
        this.f24270e = (1 << (i11 - 4)) * ((i11 * 2) - 1);
        int i15 = i13 * i11;
        this.f24271f = i15;
        int i16 = i12 - i15;
        this.f24272g = i16;
        this.f24273h = (i16 + 7) / 8;
        this.f24274i = (i15 + 7) / 8;
        this.f24275j = (1 << i11) - 1;
        if (i11 == 12) {
            this.f24278m = new i();
            bVar = new a(this.f24266a, this.f24267b, this.f24268c);
        } else {
            this.f24278m = new j();
            bVar = new b(this.f24266a, this.f24267b, this.f24268c);
        }
        this.f24279n = bVar;
        this.f24280o = this.f24267b % 8 != 0;
        this.f24281p = (1 << this.f24268c) > this.f24266a;
    }

    private static int a(long j11) {
        long j12 = ~j11;
        long j13 = 72340172838076673L;
        long j14 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            j13 &= j12 >>> i11;
            j14 += j13;
        }
        long j15 = 578721382704613384L & j14;
        long j16 = j15 | (j15 >>> 1);
        long j17 = j16 | (j16 >>> 2);
        long j18 = j14 >>> 8;
        long j19 = j14 + (j18 & j17);
        for (int i12 = 2; i12 < 8; i12++) {
            j17 &= j17 >>> 8;
            j18 >>>= 8;
            j19 += j18 & j17;
        }
        return ((int) j19) & 255;
    }

    private short b(short[] sArr, short s11) {
        int i11 = this.f24267b;
        short sB = sArr[i11];
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            sB = (short) (this.f24278m.b(sB, s11) ^ sArr[i12]);
        }
        return sB;
    }

    private int e(byte[][] bArr, short[] sArr, long[] jArr) {
        long jC;
        int i11 = 64;
        long[] jArr2 = new long[64];
        int i12 = 32;
        long[] jArr3 = new long[32];
        byte[] bArr2 = new byte[9];
        int i13 = this.f24271f - 32;
        int i14 = i13 / 8;
        int i15 = i13 % 8;
        char c11 = 0;
        if (this.f24280o) {
            for (int i16 = 0; i16 < 32; i16++) {
                for (int i17 = 0; i17 < 9; i17++) {
                    bArr2[i17] = bArr[i13 + i16][i14 + i17];
                }
                int i18 = 0;
                while (i18 < 8) {
                    int i19 = i18 + 1;
                    bArr2[i18] = (byte) (((bArr2[i18] & 255) >> i15) | (bArr2[i19] << (8 - i15)));
                    i18 = i19;
                }
                jArr2[i16] = l.c(bArr2, 0);
            }
        } else {
            for (int i21 = 0; i21 < 32; i21++) {
                jArr2[i21] = l.c(bArr[i13 + i21], i14);
            }
        }
        long j11 = 0;
        jArr[0] = 0;
        int i22 = 0;
        while (true) {
            long j12 = 1;
            if (i22 >= 32) {
                int i23 = 0;
                while (i23 < i12) {
                    int i24 = i23 + 1;
                    int i25 = i24;
                    while (i25 < i11) {
                        int i26 = i13 + i23;
                        int i27 = i13 + i25;
                        long jH = ((long) (sArr[i26] ^ sArr[i27])) & h((short) i25, (short) r19[i23]);
                        sArr[i26] = (short) (((long) sArr[i26]) ^ jH);
                        sArr[i27] = (short) (jH ^ ((long) sArr[i27]));
                        i25++;
                        i24 = i24;
                        jArr3 = jArr3;
                        i11 = 64;
                        i12 = 32;
                    }
                    i23 = i24;
                }
                long[] jArr4 = jArr3;
                for (int i28 = 0; i28 < this.f24271f; i28++) {
                    if (this.f24280o) {
                        for (int i29 = 0; i29 < 9; i29++) {
                            bArr2[i29] = bArr[i28][i14 + i29];
                        }
                        int i31 = 0;
                        while (i31 < 8) {
                            int i32 = i31 + 1;
                            bArr2[i31] = (byte) (((bArr2[i31] & 255) >> i15) | (bArr2[i32] << (8 - i15)));
                            i31 = i32;
                        }
                        jC = l.c(bArr2, 0);
                    } else {
                        jC = l.c(bArr[i28], i14);
                    }
                    for (int i33 = 0; i33 < 32; i33++) {
                        long j13 = jArr4[i33];
                        long j14 = ((jC >> i33) ^ (jC >> ((int) j13))) & 1;
                        jC = (jC ^ (j14 << ((int) j13))) ^ (j14 << i33);
                    }
                    if (this.f24280o) {
                        l.e(bArr2, 0, jC);
                        byte[] bArr3 = bArr[i28];
                        int i34 = i14 + 8;
                        int i35 = 8 - i15;
                        bArr3[i34] = (byte) ((((bArr3[i34] & 255) >>> i15) << i15) | ((bArr2[7] & 255) >>> i35));
                        bArr3[i14] = (byte) (((bArr2[0] & 255) << i15) | (((bArr3[i14] & 255) << i35) >>> i35));
                        for (int i36 = 7; i36 >= 1; i36--) {
                            bArr[i28][i14 + i36] = (byte) (((bArr2[i36] & 255) << i15) | ((bArr2[i36 - 1] & 255) >>> i35));
                        }
                    } else {
                        l.e(bArr[i28], i14, jC);
                    }
                }
                return 0;
            }
            long j15 = jArr2[i22];
            int i37 = i22 + 1;
            long j16 = j11;
            for (int i38 = i37; i38 < 32; i38++) {
                j15 |= jArr2[i38];
            }
            if (j15 == j16) {
                return -1;
            }
            int iA = a(j15);
            char c12 = c11;
            long j17 = iA;
            jArr3[i22] = j17;
            jArr[c12] = jArr[c12] | (1 << ((int) j17));
            for (int i39 = i37; i39 < 32; i39++) {
                long j18 = jArr2[i22];
                jArr2[i22] = j18 ^ (jArr2[i39] & (((j18 >> iA) & 1) - 1));
            }
            int i41 = i37;
            while (i41 < 32) {
                long j19 = jArr2[i41];
                long j21 = j12;
                jArr2[i41] = j19 ^ (jArr2[i22] & (-((j19 >> iA) & j21)));
                i41++;
                j12 = j21;
                c12 = 0;
            }
            c11 = c12;
            i22 = i37;
            j11 = j16;
        }
    }

    private int f(byte[] bArr, byte[] bArr2, int[] iArr, short[] sArr, long[] jArr) {
        int i11;
        int i12;
        int i13 = this.f24267b;
        short[] sArr2 = new short[i13 + 1];
        byte b11 = 1;
        sArr2[i13] = 1;
        for (int i14 = 0; i14 < this.f24267b; i14++) {
            sArr2[i14] = l.d(bArr2, (i14 * 2) + 40, this.f24275j);
        }
        int i15 = 1 << this.f24268c;
        long[] jArr2 = new long[i15];
        for (int i16 = 0; i16 < (1 << this.f24268c); i16++) {
            long j11 = iArr[i16];
            jArr2[i16] = j11;
            long j12 = j11 << 31;
            jArr2[i16] = j12;
            long j13 = j12 | ((long) i16);
            jArr2[i16] = j13;
            jArr2[i16] = j13 & Long.MAX_VALUE;
        }
        i(jArr2, 0, i15);
        for (int i17 = 1; i17 < (1 << this.f24268c); i17++) {
            if ((jArr2[i17 - 1] >> 31) == (jArr2[i17] >> 31)) {
                return -1;
            }
        }
        short[] sArr3 = new short[this.f24266a];
        for (int i18 = 0; i18 < (1 << this.f24268c); i18++) {
            sArr[i18] = (short) (jArr2[i18] & ((long) this.f24275j));
        }
        int i19 = 0;
        while (true) {
            i11 = this.f24266a;
            if (i19 >= i11) {
                break;
            }
            sArr3[i19] = l.a(sArr[i19], this.f24268c);
            i19++;
        }
        short[] sArr4 = new short[i11];
        g(sArr4, sArr2, sArr3);
        int i21 = 0;
        while (true) {
            i12 = this.f24266a;
            if (i21 >= i12) {
                break;
            }
            sArr4[i21] = this.f24278m.a(sArr4[i21]);
            i21++;
        }
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f24271f, i12 / 8);
        for (int i22 = 0; i22 < this.f24271f; i22++) {
            for (int i23 = 0; i23 < this.f24266a / 8; i23++) {
                bArr3[i22][i23] = 0;
            }
        }
        int i24 = 0;
        while (i24 < this.f24267b) {
            for (int i25 = 0; i25 < this.f24266a; i25 += 8) {
                int i26 = 0;
                while (true) {
                    int i27 = this.f24268c;
                    if (i26 < i27) {
                        bArr3[(i27 * i24) + i26][i25 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr4[i25 + 7] >>> i26) & 1)) << 1)) | ((sArr4[i25 + 6] >>> i26) & 1))) << 1)) | ((sArr4[i25 + 5] >>> i26) & 1))) << 1)) | ((sArr4[i25 + 4] >>> i26) & 1))) << 1)) | ((sArr4[i25 + 3] >>> i26) & 1))) << 1)) | ((sArr4[i25 + 2] >>> i26) & 1))) << 1)) | ((sArr4[i25 + 1] >>> i26) & 1))) << 1)) | ((sArr4[i25] >>> i26) & 1));
                        i26++;
                    }
                }
            }
            for (int i28 = 0; i28 < this.f24266a; i28++) {
                sArr4[i28] = this.f24278m.b(sArr4[i28], sArr3[i28]);
            }
            i24++;
        }
        int i29 = 0;
        while (true) {
            int i31 = this.f24271f;
            if (i29 >= i31) {
                if (bArr != null) {
                    if (!this.f24280o) {
                        int i32 = ((this.f24266a - i31) + 7) / 8;
                        int i33 = 0;
                        while (true) {
                            int i34 = this.f24271f;
                            if (i33 >= i34) {
                                break;
                            }
                            System.arraycopy(bArr3[i33], i34 / 8, bArr, i32 * i33, i32);
                            i33++;
                        }
                    } else {
                        int i35 = i31 % 8;
                        if (i35 != 0) {
                            int i36 = 0;
                            int i37 = 0;
                            while (true) {
                                int i38 = this.f24271f;
                                if (i36 >= i38) {
                                    break;
                                }
                                int i39 = (i38 - 1) / 8;
                                while (i39 < (this.f24266a / 8) - 1) {
                                    byte[] bArr4 = bArr3[i36];
                                    int i41 = (bArr4[i39] & 255) >>> i35;
                                    i39++;
                                    bArr[i37] = (byte) ((bArr4[i39] << (8 - i35)) | i41);
                                    i37++;
                                }
                                bArr[i37] = (byte) ((bArr3[i36][i39] & 255) >>> i35);
                                i36++;
                                i37++;
                            }
                        } else {
                            System.arraycopy(bArr3[i24], (i31 - 1) / 8, bArr, 0, this.f24266a / 8);
                        }
                    }
                }
                return 0;
            }
            i24 = i29 >>> 3;
            int i42 = i29 & 7;
            if (this.f24282q && i29 == i31 - 32) {
                if (e(bArr3, sArr, jArr) != 0) {
                    return -1;
                }
            }
            int i43 = i29 + 1;
            for (int i44 = i43; i44 < this.f24271f; i44++) {
                byte b12 = (byte) (-((byte) (((byte) (((byte) (bArr3[i29][i24] ^ bArr3[i44][i24])) >> i42)) & b11)));
                int i45 = 0;
                while (i45 < this.f24266a / 8) {
                    byte[] bArr5 = bArr3[i29];
                    bArr5[i45] = (byte) (bArr5[i45] ^ (bArr3[i44][i45] & b12));
                    i45++;
                    b11 = b11;
                }
            }
            byte b13 = b11;
            if (((bArr3[i29][i24] >> i42) & 1) == 0) {
                return -1;
            }
            for (int i46 = 0; i46 < this.f24271f; i46++) {
                if (i46 != i29) {
                    byte b14 = (byte) (-((byte) (((byte) (bArr3[i46][i24] >> i42)) & 1)));
                    for (int i47 = 0; i47 < this.f24266a / 8; i47++) {
                        byte[] bArr6 = bArr3[i46];
                        bArr6[i47] = (byte) (bArr6[i47] ^ (bArr3[i29][i47] & b14));
                    }
                }
            }
            i29 = i43;
            b11 = b13;
        }
    }

    private void g(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i11 = 0; i11 < this.f24266a; i11++) {
            sArr[i11] = b(sArr2, sArr3[i11]);
        }
    }

    private static long h(short s11, short s12) {
        return -((((long) (s11 ^ s12)) - 1) >>> 63);
    }

    private static void i(long[] jArr, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 < 2) {
            return;
        }
        int i14 = 1;
        while (i14 < i13 - i14) {
            i14 += i14;
        }
        for (int i15 = i14; i15 > 0; i15 >>>= 1) {
            int i16 = 0;
            for (int i17 = 0; i17 < i13 - i15; i17++) {
                if ((i17 & i15) == 0) {
                    int i18 = i11 + i17;
                    int i19 = i18 + i15;
                    long j11 = jArr[i19];
                    long j12 = jArr[i18];
                    long j13 = (j11 ^ j12) & (-((j11 - j12) >>> 63));
                    jArr[i18] = j12 ^ j13;
                    jArr[i19] = jArr[i19] ^ j13;
                }
            }
            for (int i21 = i14; i21 > i15; i21 >>>= 1) {
                while (i16 < i13 - i21) {
                    if ((i16 & i15) == 0) {
                        int i22 = i11 + i16;
                        int i23 = i22 + i15;
                        long j14 = jArr[i23];
                        for (int i24 = i21; i24 > i15; i24 >>>= 1) {
                            int i25 = i22 + i24;
                            long j15 = jArr[i25];
                            long j16 = (-((j15 - j14) >>> 63)) & (j14 ^ j15);
                            j14 ^= j16;
                            jArr[i25] = j15 ^ j16;
                        }
                        jArr[i23] = j14;
                    }
                    i16++;
                }
            }
        }
    }

    public byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[d()];
        int i11 = this.f24268c;
        short[] sArr = new short[1 << i11];
        long[] jArr = {0};
        int[] iArr = new int[1 << i11];
        int i12 = (this.f24266a / 8) + ((1 << i11) * 4);
        byte[] bArr3 = new byte[i12];
        int i13 = ((i12 - 32) - this.f24269d) - ((1 << i11) * 4);
        eg0.l lVar = new eg0.l(256);
        lVar.b((byte) 64);
        lVar.update(bArr, 0, 32);
        lVar.e(bArr3, 0, i12);
        for (int i14 = 0; i14 < (1 << this.f24268c); i14++) {
            iArr[i14] = l.b(bArr3, (i14 * 4) + i13);
        }
        f(bArr2, bArr, iArr, sArr, jArr);
        return bArr2;
    }

    public int d() {
        if (!this.f24280o) {
            return (this.f24271f * this.f24272g) / 8;
        }
        int i11 = this.f24271f;
        return i11 * ((this.f24266a / 8) - ((i11 - 1) / 8));
    }
}
