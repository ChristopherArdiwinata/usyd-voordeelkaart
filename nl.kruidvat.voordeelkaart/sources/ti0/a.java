package ti0;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: ti0.a$a, reason: collision with other inner class name */
    public static class C1112a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T[] f73825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f73826b = 0;

        public C1112a(T[] tArr) {
            this.f73825a = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f73826b < this.f73825a.length;
        }

        @Override // java.util.Iterator
        public T next() {
            int i11 = this.f73826b;
            T[] tArr = this.f73825a;
            if (i11 != tArr.length) {
                this.f73826b = i11 + 1;
                return tArr[i11];
            }
            throw new NoSuchElementException("Out of elements: " + this.f73826b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    public static byte[] a(byte[] bArr, byte b11) {
        if (bArr == null) {
            return new byte[]{b11};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        bArr2[length] = b11;
        return bArr2;
    }

    public static boolean b(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14) {
        int i15 = i12 - i11;
        if (i15 != i14 - i13) {
            return false;
        }
        for (int i16 = 0; i16 < i15; i16++) {
            if (bArr[i11 + i16] != bArr2[i13 + i16]) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static boolean d(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    public static boolean e(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    public static byte[] f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static short[] g(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return f(bArr2);
        }
        if (bArr2 == null) {
            return f(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] i(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return h(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return h(bArr, bArr3);
        }
        if (bArr3 == null) {
            return h(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] j(byte[][] bArr) {
        int length = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            length += bArr[i11].length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (int i12 = 0; i12 != bArr.length; i12++) {
            byte[] bArr3 = bArr[i12];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr[i12].length;
        }
        return bArr2;
    }

    public static boolean k(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (bArr == bArr2) {
                return true;
            }
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            int length2 = bArr.length ^ bArr2.length;
            for (int i11 = 0; i11 != length; i11++) {
                length2 |= bArr[i11] ^ bArr2[i11];
            }
            while (length < bArr2.length) {
                byte b11 = bArr2[length];
                length2 |= b11 ^ (~b11);
                length++;
            }
            if (length2 == 0) {
                return true;
            }
        }
        return false;
    }

    public static byte[] l(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i11));
        return bArr2;
    }

    public static byte[] m(byte[] bArr, int i11, int i12) {
        int iQ = q(i11, i12);
        byte[] bArr2 = new byte[iQ];
        System.arraycopy(bArr, i11, bArr2, 0, Math.min(bArr.length - i11, iQ));
        return bArr2;
    }

    public static int[] n(int[] iArr, int i11, int i12) {
        int iQ = q(i11, i12);
        int[] iArr2 = new int[iQ];
        System.arraycopy(iArr, i11, iArr2, 0, Math.min(iArr.length - i11, iQ));
        return iArr2;
    }

    public static void o(byte[] bArr, byte b11) {
        Arrays.fill(bArr, b11);
    }

    public static void p(byte[] bArr, int i11, int i12, byte b11) {
        Arrays.fill(bArr, i11, i12, b11);
    }

    private static int q(int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 >= 0) {
            return i13;
        }
        throw new IllegalArgumentException(i11 + " > " + i12);
    }

    public static int r(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ bArr[length];
        }
    }

    public static int s(byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            return 0;
        }
        int i13 = i12 + 1;
        while (true) {
            i12--;
            if (i12 < 0) {
                return i13;
            }
            i13 = (i13 * 257) ^ bArr[i11 + i12];
        }
    }

    public static int t(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ cArr[length];
        }
    }

    public static int u(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ iArr[length];
        }
    }

    public static int v(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ (sArr[length] & 255);
        }
    }

    public static boolean w(Object[] objArr) {
        if (objArr == null) {
            return true;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                return true;
            }
        }
        return false;
    }

    public static byte[] x(byte[] bArr, byte b11) {
        if (bArr == null) {
            return new byte[]{b11};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = b11;
        return bArr2;
    }
}
