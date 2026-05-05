package dh0;

/* JADX INFO: loaded from: classes6.dex */
class l {
    static short a(short s11, int i11) {
        short s12 = (short) (((s11 & 65280) >> 8) | ((s11 & 255) << 8));
        short s13 = (short) (((s12 & 61680) >> 4) | ((s12 & 3855) << 4));
        short s14 = (short) (((s13 & 52428) >> 2) | ((s13 & 13107) << 2));
        short s15 = (short) (((s14 & 43690) >> 1) | ((s14 & 21845) << 1));
        return (short) (i11 == 12 ? s15 >> 4 : s15 >> 3);
    }

    static int b(byte[] bArr, int i11) {
        return ti0.g.e(bArr, i11);
    }

    static long c(byte[] bArr, int i11) {
        return ti0.g.f(bArr, i11);
    }

    static short d(byte[] bArr, int i11, int i12) {
        return (short) (ti0.g.g(bArr, i11) & i12);
    }

    static void e(byte[] bArr, int i11, long j11) {
        bArr[i11] = (byte) (j11 & 255);
        bArr[i11 + 1] = (byte) ((j11 >> 8) & 255);
        bArr[i11 + 2] = (byte) ((j11 >> 16) & 255);
        bArr[i11 + 3] = (byte) ((j11 >> 24) & 255);
        bArr[i11 + 4] = (byte) ((j11 >> 32) & 255);
        bArr[i11 + 5] = (byte) ((j11 >> 40) & 255);
        bArr[i11 + 6] = (byte) ((j11 >> 48) & 255);
        bArr[i11 + 7] = (byte) ((j11 >> 56) & 255);
    }
}
