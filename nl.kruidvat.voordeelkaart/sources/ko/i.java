package ko;

/* JADX INFO: compiled from: NumberOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f45014a = 1000000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f45015b = 1000000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f45016c = 1000000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f45017d = -2147483648L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f45018e = 2147483647L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f45019f = String.valueOf(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f45020g = String.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f45021h = new int[1000];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f45022i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f45023j;

    static {
        int i11 = 0;
        for (int i12 = 0; i12 < 10; i12++) {
            for (int i13 = 0; i13 < 10; i13++) {
                int i14 = 0;
                while (i14 < 10) {
                    f45021h[i11] = ((i12 + 48) << 16) | ((i13 + 48) << 8) | (i14 + 48);
                    i14++;
                    i11++;
                }
            }
        }
        f45022i = new String[]{com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2, "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        f45023j = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    private static int a(int i11, char[] cArr, int i12) {
        int i13 = f45021h[i11];
        cArr[i12] = (char) (i13 >> 16);
        int i14 = i12 + 2;
        cArr[i12 + 1] = (char) ((i13 >> 8) & 127);
        int i15 = i12 + 3;
        cArr[i14] = (char) (i13 & 127);
        return i15;
    }

    private static int b(int i11, char[] cArr, int i12) {
        int i13 = f45021h[i11];
        if (i11 > 9) {
            if (i11 > 99) {
                cArr[i12] = (char) (i13 >> 16);
                i12++;
            }
            cArr[i12] = (char) ((i13 >> 8) & 127);
            i12++;
        }
        int i14 = i12 + 1;
        cArr[i12] = (char) (i13 & 127);
        return i14;
    }

    private static int c(int i11, char[] cArr, int i12) {
        int i13 = i11 / 1000;
        int i14 = i11 - (i13 * 1000);
        int i15 = i13 / 1000;
        int[] iArr = f45021h;
        int i16 = iArr[i15];
        cArr[i12] = (char) (i16 >> 16);
        cArr[i12 + 1] = (char) ((i16 >> 8) & 127);
        cArr[i12 + 2] = (char) (i16 & 127);
        int i17 = iArr[i13 - (i15 * 1000)];
        cArr[i12 + 3] = (char) (i17 >> 16);
        cArr[i12 + 4] = (char) ((i17 >> 8) & 127);
        cArr[i12 + 5] = (char) (i17 & 127);
        int i18 = iArr[i14];
        cArr[i12 + 6] = (char) (i18 >> 16);
        int i19 = i12 + 8;
        cArr[i12 + 7] = (char) ((i18 >> 8) & 127);
        int i21 = i12 + 9;
        cArr[i19] = (char) (i18 & 127);
        return i21;
    }

    private static int d(char[] cArr, int i11) {
        String str = f45019f;
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        return i11 + length;
    }

    private static int e(char[] cArr, int i11) {
        String str = f45020g;
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        return i11 + length;
    }

    private static int f(int i11, char[] cArr, int i12) {
        if (i11 < f45014a) {
            if (i11 < 1000) {
                return b(i11, cArr, i12);
            }
            int i13 = i11 / 1000;
            return g(cArr, i12, i13, i11 - (i13 * 1000));
        }
        int i14 = i11 / 1000;
        int i15 = i11 - (i14 * 1000);
        int i16 = i14 / 1000;
        int i17 = i14 - (i16 * 1000);
        int iB = b(i16, cArr, i12);
        int[] iArr = f45021h;
        int i18 = iArr[i17];
        cArr[iB] = (char) (i18 >> 16);
        cArr[iB + 1] = (char) ((i18 >> 8) & 127);
        cArr[iB + 2] = (char) (i18 & 127);
        int i19 = iArr[i15];
        cArr[iB + 3] = (char) (i19 >> 16);
        int i21 = iB + 5;
        cArr[iB + 4] = (char) ((i19 >> 8) & 127);
        int i22 = iB + 6;
        cArr[i21] = (char) (i19 & 127);
        return i22;
    }

    private static int g(char[] cArr, int i11, int i12, int i13) {
        int[] iArr = f45021h;
        int i14 = iArr[i12];
        if (i12 > 9) {
            if (i12 > 99) {
                cArr[i11] = (char) (i14 >> 16);
                i11++;
            }
            cArr[i11] = (char) ((i14 >> 8) & 127);
            i11++;
        }
        cArr[i11] = (char) (i14 & 127);
        int i15 = iArr[i13];
        cArr[i11 + 1] = (char) (i15 >> 16);
        int i16 = i11 + 3;
        cArr[i11 + 2] = (char) ((i15 >> 8) & 127);
        int i17 = i11 + 4;
        cArr[i16] = (char) (i15 & 127);
        return i17;
    }

    public static boolean h(double d11) {
        return !Double.isFinite(d11);
    }

    public static boolean i(float f11) {
        return !Float.isFinite(f11);
    }

    public static int j(int i11, char[] cArr, int i12) {
        int i13;
        if (i11 < 0) {
            if (i11 == Integer.MIN_VALUE) {
                return d(cArr, i12);
            }
            cArr[i12] = '-';
            i11 = -i11;
            i12++;
        }
        if (i11 < f45014a) {
            if (i11 >= 1000) {
                int i14 = i11 / 1000;
                return a(i11 - (i14 * 1000), cArr, b(i14, cArr, i12));
            }
            if (i11 >= 10) {
                return b(i11, cArr, i12);
            }
            cArr[i12] = (char) (i11 + 48);
            return i12 + 1;
        }
        int i15 = f45015b;
        if (i11 < i15) {
            int i16 = i11 / 1000;
            int i17 = i16 / 1000;
            return a(i11 - (i16 * 1000), cArr, a(i16 - (i17 * 1000), cArr, b(i17, cArr, i12)));
        }
        int i18 = i11 - i15;
        if (i18 >= i15) {
            i18 -= i15;
            i13 = i12 + 1;
            cArr[i12] = '2';
        } else {
            i13 = i12 + 1;
            cArr[i12] = '1';
        }
        return c(i18, cArr, i13);
    }

    public static int k(long j11, char[] cArr, int i11) {
        int iC;
        if (j11 < 0) {
            if (j11 > f45017d) {
                return j((int) j11, cArr, i11);
            }
            if (j11 == Long.MIN_VALUE) {
                return e(cArr, i11);
            }
            cArr[i11] = '-';
            j11 = -j11;
            i11++;
        } else if (j11 <= f45018e) {
            return j((int) j11, cArr, i11);
        }
        long j12 = f45016c;
        long j13 = j11 / j12;
        long j14 = j11 - (j13 * j12);
        if (j13 < j12) {
            iC = f((int) j13, cArr, i11);
        } else {
            long j15 = j13 / j12;
            int iB = b((int) j15, cArr, i11);
            iC = c((int) (j13 - (j12 * j15)), cArr, iB);
        }
        return c((int) j14, cArr, iC);
    }

    public static String l(double d11, boolean z11) {
        return z11 ? mo.a.p(d11) : Double.toString(d11);
    }

    public static String m(float f11, boolean z11) {
        return z11 ? mo.b.o(f11) : Float.toString(f11);
    }
}
