package ky;

import com.google.zxing.FormatException;

/* JADX INFO: compiled from: UPCEANReader.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f45661a = {1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f45662b = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f45663c = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[][] f45664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[][] f45665e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f45664d = iArr;
        int[][] iArr2 = new int[20][];
        f45665e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i11 = 10; i11 < 20; i11++) {
            int[] iArr3 = f45664d[i11 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i12 = 0; i12 < iArr3.length; i12++) {
                iArr4[i12] = iArr3[(iArr3.length - i12) - 1];
            }
            f45665e[i11] = iArr4;
        }
    }

    static boolean a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i11 = 0;
        for (int i12 = length - 2; i12 >= 0; i12 -= 2) {
            int iCharAt = charSequence.charAt(i12) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.a();
            }
            i11 += iCharAt;
        }
        int i13 = i11 * 3;
        for (int i14 = length - 1; i14 >= 0; i14 -= 2) {
            int iCharAt2 = charSequence.charAt(i14) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.a();
            }
            i13 += iCharAt2;
        }
        return i13 % 10 == 0;
    }
}
