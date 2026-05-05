package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: ITFWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f45658a = {1, 1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f45659b = {3, 1, 1};

    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.ITF) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iB = o.b(zArr, 0, f45658a, true);
        for (int i11 = 0; i11 < length; i11 += 2) {
            int iDigit = Character.digit(str.charAt(i11), 10);
            int iDigit2 = Character.digit(str.charAt(i11 + 1), 10);
            int[] iArr = new int[18];
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = i12 * 2;
                int[][] iArr2 = l.f45657d;
                iArr[i13] = iArr2[iDigit][i12];
                iArr[i13 + 1] = iArr2[iDigit2][i12];
            }
            iB += o.b(zArr, iB, iArr, true);
        }
        o.b(zArr, iB, f45659b, true);
        return zArr;
    }
}
