package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: Code39Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends o {
    private static void f(int i11, int[] iArr) {
        for (int i12 = 0; i12 < 9; i12++) {
            int i13 = 1;
            if (((1 << (8 - i12)) & i11) != 0) {
                i13 = 2;
            }
            iArr[i12] = i13;
        }
    }

    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.CODE_39) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        int[] iArr = new int[9];
        int i11 = length + 25;
        for (int i12 = 0; i12 < length; i12++) {
            int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".indexOf(str.charAt(i12));
            if (iIndexOf < 0) {
                throw new IllegalArgumentException("Bad contents: " + str);
            }
            f(e.f45648a[iIndexOf], iArr);
            for (int i13 = 0; i13 < 9; i13++) {
                i11 += iArr[i13];
            }
        }
        boolean[] zArr = new boolean[i11];
        f(e.f45649b, iArr);
        int iB = o.b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iB2 = iB + o.b(zArr, iB, iArr2, false);
        for (int i14 = 0; i14 < length; i14++) {
            f(e.f45648a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".indexOf(str.charAt(i14))], iArr);
            int iB3 = iB2 + o.b(zArr, iB2, iArr, true);
            iB2 = iB3 + o.b(zArr, iB3, iArr2, false);
        }
        f(e.f45649b, iArr);
        o.b(zArr, iB2, iArr, true);
        return zArr;
    }
}
