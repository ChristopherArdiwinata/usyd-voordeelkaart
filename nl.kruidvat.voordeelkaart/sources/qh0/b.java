package qh0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[][] f63213a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 256, 256);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final byte[] f63214b = new byte[256];

    static {
        long j11;
        int i11 = 1;
        long j12 = 72340172838076673L;
        while (true) {
            j11 = 506097522914230528L;
            if (i11 > 255) {
                break;
            }
            for (int i12 = 0; i12 < 256; i12 += 8) {
                ti0.g.i(f(j12, j11), f63213a[i11], i12);
                j11 += 578721382704613384L;
            }
            j12 += 72340172838076673L;
            i11++;
        }
        for (int i13 = 0; i13 < 256; i13 += 8) {
            ti0.g.i(e(j11), f63214b, i13);
            j11 += 578721382704613384L;
        }
    }

    public static short a(short s11, short s12) {
        return (short) (s11 ^ s12);
    }

    private static long b(long j11) {
        long j12 = 3689348814741910323L & j11;
        long j13 = j11 & (-3689348814741910324L);
        long j14 = (j12 << 2) ^ j13;
        long j15 = j13 >>> 2;
        return j15 ^ h(j14 ^ j15);
    }

    private static long c(long j11, long j12) {
        long jI = i(j11, j12);
        long j13 = 3689348814741910323L & jI;
        return (i(((j11 ^ (j11 << 2)) & (-3689348814741910324L)) ^ ((jI & (-3689348814741910324L)) >>> 2), ((j12 ^ (j12 << 2)) & (-3689348814741910324L)) ^ 2459565876494606882L) ^ (j13 << 2)) ^ j13;
    }

    private static long d(long j11) {
        long j12 = j(j11);
        return j12 ^ (h((-3689348814741910324L) & j12) >>> 2);
    }

    private static long e(long j11) {
        long jG = g(j11);
        long jG2 = g(jG);
        long jF = f(f(jG2, jG), g(jG2));
        return f(jG, g(f(g(g(g(jF))), jF)));
    }

    private static long f(long j11, long j12) {
        long jC = c(j11, j12);
        long j13 = 1085102592571150095L & jC;
        return (c(((j11 ^ (j11 << 4)) & (-1085102592571150096L)) ^ ((jC & (-1085102592571150096L)) >>> 4), ((j12 ^ (j12 << 4)) & (-1085102592571150096L)) ^ 578721382704613384L) ^ (j13 << 4)) ^ j13;
    }

    private static long g(long j11) {
        long jD = d(j11);
        return jD ^ (b((-1085102592571150096L) & jD) >>> 4);
    }

    private static long h(long j11) {
        long j12 = 6148914691236517205L & j11;
        long j13 = j11 & (-6148914691236517206L);
        return (j13 >>> 1) ^ ((j12 << 1) ^ j13);
    }

    private static long i(long j11, long j12) {
        long j13 = (((j11 << 1) & j12) ^ ((j12 << 1) & j11)) & (-6148914691236517206L);
        long j14 = j11 & j12;
        return ((j14 & (-6148914691236517206L)) >>> 1) ^ (j14 ^ j13);
    }

    private static long j(long j11) {
        return j11 ^ (((-6148914691236517206L) & j11) >>> 1);
    }

    public static short k(short s11, short s12) {
        return (short) (f63213a[s11][s12] & 255);
    }
}
