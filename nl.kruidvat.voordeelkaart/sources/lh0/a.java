package lh0;

/* JADX INFO: loaded from: classes6.dex */
final class a {
    private static long a(byte[] bArr, int i11) {
        return (((long) (bArr[i11 + 2] & 255)) << 16) | ((long) (bArr[i11] & 255)) | (((long) (bArr[i11 + 1] & 255)) << 8);
    }

    private static long b(byte[] bArr, int i11) {
        return (((long) (bArr[i11 + 3] & 255)) << 24) | ((long) (bArr[i11] & 255)) | (((long) (bArr[i11 + 1] & 255)) << 8) | (((long) (bArr[i11 + 2] & 255)) << 16);
    }

    public static void c(i iVar, byte[] bArr, int i11) {
        if (i11 != 3) {
            for (int i12 = 0; i12 < 32; i12++) {
                long jB = b(bArr, i12 * 4);
                long j11 = (jB & 1431655765) + ((jB >> 1) & 1431655765);
                for (int i13 = 0; i13 < 8; i13++) {
                    int i14 = i13 * 4;
                    iVar.j((i12 * 8) + i13, (short) (((short) ((j11 >> i14) & 3)) - ((short) (3 & (j11 >> (i14 + i11))))));
                }
            }
            return;
        }
        for (int i15 = 0; i15 < 64; i15++) {
            long jA = a(bArr, i15 * 3);
            long j12 = (jA & 2396745) + ((jA >> 1) & 2396745) + ((jA >> 2) & 2396745);
            for (int i16 = 0; i16 < 4; i16++) {
                int i17 = i16 * 6;
                iVar.j((i15 * 4) + i16, (short) (((short) ((j12 >> i17) & 7)) - ((short) (7 & (j12 >> (i17 + 3))))));
            }
        }
    }
}
