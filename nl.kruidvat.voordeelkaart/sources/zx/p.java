package zx;

/* JADX INFO: compiled from: Unicode.java */
/* JADX INFO: loaded from: classes4.dex */
class p {
    private static boolean a(int[][] iArr, int i11) {
        if (i11 > 255) {
            return iArr.length > 0 && i11 >= iArr[0][0] && b(iArr, i11);
        }
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                break;
            }
            int[] iArr2 = iArr[i12];
            if (i11 > iArr2[1]) {
                i12++;
            } else {
                int i13 = iArr2[0];
                if (i11 >= i13 && (i11 - i13) % iArr2[2] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean b(int[][] iArr, int i11) {
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = ((length - i12) / 2) + i12;
            int[] iArr2 = iArr[i13];
            int i14 = iArr2[0];
            if (i14 <= i11 && i11 <= iArr2[1]) {
                return (i11 - i14) % iArr2[2] == 0;
            }
            if (i11 < i14) {
                length = i13;
            } else {
                i12 = i13 + 1;
            }
        }
        return false;
    }

    static boolean c(int i11) {
        return i11 <= 255 ? (i11 >= 32 && i11 < 127) || (i11 >= 161 && i11 != 173) : a(q.I, i11) || a(q.J, i11) || a(q.K, i11) || a(q.E, i11) || a(q.F, i11);
    }

    static int d(int i11) {
        char c11;
        char[] cArr = q.f93800a;
        if (i11 < cArr.length && (c11 = cArr[i11]) != 0) {
            return c11;
        }
        int iA = c.a(i11);
        return iA != i11 ? iA : c.b(i11);
    }
}
