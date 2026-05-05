package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: Code93Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends o {
    protected static int b(boolean[] zArr, int i11, int[] iArr, boolean z11) {
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i11 + 1;
            zArr[i11] = iArr[i12] != 0;
            i12++;
            i11 = i13;
        }
        return 9;
    }

    private static int f(String str, int i11) {
        int iIndexOf = 0;
        int i12 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i12;
            i12++;
            if (i12 > i11) {
                i12 = 1;
            }
        }
        return iIndexOf % 47;
    }

    private static void g(int i11, int[] iArr) {
        for (int i12 = 0; i12 < 9; i12++) {
            int i13 = 1;
            if (((1 << (8 - i12)) & i11) == 0) {
                i13 = 0;
            }
            iArr[i12] = i13;
        }
    }

    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.CODE_93) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        int[] iArr = new int[9];
        boolean[] zArr = new boolean[((str.length() + 4) * 9) + 1];
        g(g.f45651b[47], iArr);
        int iB = b(zArr, 0, iArr, true);
        for (int i11 = 0; i11 < length; i11++) {
            g(g.f45651b["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i11))], iArr);
            iB += b(zArr, iB, iArr, true);
        }
        int iF = f(str, 20);
        int[] iArr2 = g.f45651b;
        g(iArr2[iF], iArr);
        int iB2 = iB + b(zArr, iB, iArr, true);
        g(iArr2[f(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iF), 15)], iArr);
        int iB3 = iB2 + b(zArr, iB2, iArr, true);
        g(iArr2[47], iArr);
        zArr[iB3 + b(zArr, iB3, iArr, true)] = true;
        return zArr;
    }
}
