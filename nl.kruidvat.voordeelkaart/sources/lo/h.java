package lo;

/* JADX INFO: compiled from: FastDoubleSwar.java */
/* JADX INFO: loaded from: classes.dex */
class h {
    public static double a(double d11, double d12, double d13) {
        return (d11 * d12) + d13;
    }

    protected static boolean b(char c11) {
        return ((char) (c11 + 65488)) < '\n';
    }

    public static boolean c(CharSequence charSequence, int i11) {
        boolean zB = true;
        for (int i12 = 0; i12 < 8; i12++) {
            zB &= b(charSequence.charAt(i12 + i11));
        }
        return zB;
    }

    public static boolean d(CharSequence charSequence, int i11) {
        boolean z11 = true;
        for (int i12 = 0; i12 < 8; i12++) {
            z11 &= '0' == charSequence.charAt(i12 + i11);
        }
        return z11;
    }

    public static int e(byte[] bArr, int i11) {
        return (bArr[i11 + 3] & 255) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    public static int f(CharSequence charSequence, int i11) {
        return g(((long) charSequence.charAt(i11)) | (((long) charSequence.charAt(i11 + 1)) << 16) | (((long) charSequence.charAt(i11 + 2)) << 32) | (((long) charSequence.charAt(i11 + 3)) << 48), (((long) charSequence.charAt(i11 + 7)) << 48) | ((long) charSequence.charAt(i11 + 4)) | (((long) charSequence.charAt(i11 + 5)) << 16) | (((long) charSequence.charAt(i11 + 6)) << 32));
    }

    public static int g(long j11, long j12) {
        long j13 = j11 - 13511005043687472L;
        long j14 = j12 - 13511005043687472L;
        if ((((j11 + 19703549022044230L) | j13 | (j12 + 19703549022044230L) | j14) & (-35747867511423104L)) != 0) {
            return -1;
        }
        return ((int) ((j14 * 281475406208040961L) >>> 48)) + (((int) ((j13 * 281475406208040961L) >>> 48)) * 10000);
    }

    public static long h(CharSequence charSequence, int i11) {
        return i((((long) charSequence.charAt(i11)) << 48) | (((long) charSequence.charAt(i11 + 1)) << 32) | (((long) charSequence.charAt(i11 + 2)) << 16) | ((long) charSequence.charAt(i11 + 3)), ((long) charSequence.charAt(i11 + 7)) | (((long) charSequence.charAt(i11 + 4)) << 48) | (((long) charSequence.charAt(i11 + 5)) << 32) | (((long) charSequence.charAt(i11 + 6)) << 16));
    }

    public static long i(long j11, long j12) {
        return (l(j11) << 16) | l(j12);
    }

    public static int j(CharSequence charSequence, int i11) {
        return k((((long) charSequence.charAt(i11 + 3)) << 48) | ((long) charSequence.charAt(i11)) | (((long) charSequence.charAt(i11 + 1)) << 16) | (((long) charSequence.charAt(i11 + 2)) << 32));
    }

    public static int k(long j11) {
        long j12 = j11 - 13511005043687472L;
        if ((((j11 + 19703549022044230L) | j12) & (-35747867511423104L)) != 0) {
            return -1;
        }
        return (int) ((j12 * 281475406208040961L) >>> 48);
    }

    public static long l(long j11) {
        long j12 = j11 - 13511005043687472L;
        long j13 = (j11 - (-9207186978729525190L)) & (-9223231297218904064L);
        if (j13 != ((j11 - (-9196209287131529119L)) & (-9223231297218904064L) & ((9223231297218904063L ^ j12) + 15481359945891895L))) {
            return -1L;
        }
        long j14 = (j13 >>> 15) * 65535;
        long j15 = ((~j14) & j12) | (j12 - (j14 & 10977691597996071L));
        long j16 = j15 | (j15 >>> 12);
        return (j16 | (j16 >>> 24)) & 65535;
    }

    public static int m(CharSequence charSequence, int i11, int i12) {
        int i13 = 0;
        boolean zB = true;
        while (i11 < i12) {
            char cCharAt = charSequence.charAt(i11);
            zB &= b(cCharAt);
            i13 = ((i13 * 10) + cCharAt) - 48;
            i11++;
        }
        if (zB) {
            return i13;
        }
        return -1;
    }

    public static void n(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >>> 24);
        bArr[i11 + 1] = (byte) (i12 >>> 16);
        bArr[i11 + 2] = (byte) (i12 >>> 8);
        bArr[i11 + 3] = (byte) i12;
    }
}
