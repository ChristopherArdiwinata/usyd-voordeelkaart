package ko;

import java.util.Arrays;

/* JADX INFO: compiled from: CharTypes.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final char[] f44981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final char[] f44982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final byte[] f44983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final byte[] f44984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final int[] f44985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final int[] f44986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final int[] f44987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final int[] f44988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final int[] f44989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final int[] f44990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final int[] f44991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final int[] f44992l;

    /* JADX INFO: compiled from: CharTypes.java */
    private static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f44993b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[][] f44994a = new int[128][];

        private a() {
        }

        public int[] a(int i11) {
            int[] iArrCopyOf = this.f44994a[i11];
            if (iArrCopyOf == null) {
                iArrCopyOf = Arrays.copyOf(c.f44991k, 128);
                if (iArrCopyOf[i11] == 0) {
                    iArrCopyOf[i11] = -1;
                }
                this.f44994a[i11] = iArrCopyOf;
            }
            return iArrCopyOf;
        }
    }

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        f44981a = charArray;
        f44982b = "0123456789abcdef".toCharArray();
        int length = charArray.length;
        f44983c = new byte[length];
        f44984d = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            f44983c[i11] = (byte) f44981a[i11];
            f44984d[i11] = (byte) f44982b[i11];
        }
        int[] iArr = new int[256];
        for (int i12 = 0; i12 < 32; i12++) {
            iArr[i12] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f44985e = iArr;
        int length2 = iArr.length;
        int[] iArr2 = new int[length2];
        System.arraycopy(iArr, 0, iArr2, 0, length2);
        for (int i13 = 128; i13 < 256; i13++) {
            iArr2[i13] = (i13 & 224) == 192 ? 2 : (i13 & 240) == 224 ? 3 : (i13 & 248) == 240 ? 4 : -1;
        }
        f44986f = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i14 = 33; i14 < 256; i14++) {
            if (Character.isJavaIdentifierPart((char) i14)) {
                iArr3[i14] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f44987g = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, 256);
        Arrays.fill(iArr4, 128, 128, 0);
        f44988h = iArr4;
        int[] iArr5 = new int[256];
        int[] iArr6 = f44986f;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f44989i = iArr5;
        int[] iArr7 = new int[256];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        f44990j = iArr7;
        int[] iArr8 = new int[128];
        for (int i15 = 0; i15 < 32; i15++) {
            iArr8[i15] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f44991k = iArr8;
        int[] iArr9 = new int[256];
        f44992l = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i16 = 0; i16 < 10; i16++) {
            f44992l[i16 + 48] = i16;
        }
        for (int i17 = 0; i17 < 6; i17++) {
            int[] iArr10 = f44992l;
            int i18 = i17 + 10;
            iArr10[i17 + 97] = i18;
            iArr10[i17 + 65] = i18;
        }
    }

    public static void a(StringBuilder sb2, String str) {
        int[] iArr = f44991k;
        int length = iArr.length;
        int length2 = str.length();
        for (int i11 = 0; i11 < length2; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= length || iArr[cCharAt] == 0) {
                sb2.append(cCharAt);
            } else {
                sb2.append('\\');
                int i12 = iArr[cCharAt];
                if (i12 < 0) {
                    sb2.append('u');
                    sb2.append('0');
                    sb2.append('0');
                    char[] cArr = f44981a;
                    sb2.append(cArr[cCharAt >> 4]);
                    sb2.append(cArr[cCharAt & 15]);
                } else {
                    sb2.append((char) i12);
                }
            }
        }
    }

    public static int b(int i11) {
        return f44992l[i11 & 255];
    }

    public static byte[] c(boolean z11) {
        return (byte[]) (z11 ? f44983c.clone() : f44984d.clone());
    }

    public static char[] d(boolean z11) {
        return (char[]) (z11 ? f44981a.clone() : f44982b.clone());
    }

    public static int[] e() {
        return f44991k;
    }

    public static int[] f(int i11) {
        return i11 == 34 ? f44991k : a.f44993b.a(i11);
    }

    public static int[] g() {
        return f44985e;
    }

    public static int[] h() {
        return f44987g;
    }

    public static char i(int i11) {
        return f44981a[i11];
    }
}
