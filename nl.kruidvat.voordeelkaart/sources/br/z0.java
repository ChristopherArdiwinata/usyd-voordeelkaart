package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class z0 {
    static int a(int i11) {
        return (i11 < 32 ? 4 : 2) * (i11 + 1);
    }

    static int b(Object obj, Object obj2, int i11, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i12;
        int i13;
        int iA = a1.a(obj);
        int i14 = iA & i11;
        int iC = c(obj3, i14);
        if (iC != 0) {
            int i15 = ~i11;
            int i16 = iA & i15;
            int i17 = -1;
            while (true) {
                i12 = iC - 1;
                int i18 = iArr[i12];
                i13 = i18 & i11;
                if ((i18 & i15) != i16 || !r.a(obj, objArr[i12]) || (objArr2 != null && !r.a(obj2, objArr2[i12]))) {
                    if (i13 == 0) {
                        break;
                    }
                    i17 = i12;
                    iC = i13;
                } else {
                    break;
                }
            }
            if (i17 == -1) {
                e(obj3, i14, i13);
                return i12;
            }
            iArr[i17] = (iArr[i17] & i15) | (i13 & i11);
            return i12;
        }
        return -1;
    }

    static int c(Object obj, int i11) {
        return obj instanceof byte[] ? ((byte[]) obj)[i11] & 255 : obj instanceof short[] ? (char) ((short[]) obj)[i11] : ((int[]) obj)[i11];
    }

    static Object d(int i11) {
        if (i11 >= 2 && i11 <= 1073741824 && Integer.highestOneBit(i11) == i11) {
            return i11 <= 256 ? new byte[i11] : i11 <= 65536 ? new short[i11] : new int[i11];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i11);
    }

    static void e(Object obj, int i11, int i12) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i11] = (byte) i12;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i11] = (short) i12;
        } else {
            ((int[]) obj)[i11] = i12;
        }
    }
}
