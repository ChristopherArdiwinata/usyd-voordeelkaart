package ui0;

import com.adyen.threeds2.R;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final short[] f76212a = new short[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f76213b;

    static {
        byte[] bArr = new byte[R.styleable.AppCompatTheme_toolbarNavigationButtonStyle];
        f76213b = bArr;
        byte[] bArr2 = new byte[128];
        a(bArr2, 0, 15, (byte) 1);
        a(bArr2, 16, 31, (byte) 2);
        a(bArr2, 32, 63, (byte) 3);
        a(bArr2, 64, 65, (byte) 0);
        a(bArr2, 66, 95, (byte) 4);
        a(bArr2, 96, 96, (byte) 5);
        a(bArr2, 97, 108, (byte) 6);
        a(bArr2, 109, 109, (byte) 7);
        a(bArr2, 110, 111, (byte) 6);
        a(bArr2, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, (byte) 8);
        a(bArr2, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_tooltipFrameBackground, (byte) 9);
        a(bArr2, R.styleable.AppCompatTheme_viewInflaterClass, R.styleable.AppCompatTheme_viewInflaterClass, (byte) 10);
        a(bArr2, R.styleable.AppCompatTheme_windowActionBar, 127, (byte) 0);
        a(bArr, 0, bArr.length - 1, (byte) -2);
        a(bArr, 8, 11, (byte) -1);
        a(bArr, 24, 27, (byte) 0);
        a(bArr, 40, 43, (byte) 16);
        a(bArr, 58, 59, (byte) 0);
        a(bArr, 72, 73, (byte) 0);
        a(bArr, 89, 91, (byte) 16);
        a(bArr, 104, 104, (byte) 16);
        byte[] bArr3 = {0, 0, 0, 0, 31, 15, 15, 15, 7, 7, 7};
        byte[] bArr4 = {-2, -2, -2, -2, 0, 48, 16, 64, 80, 32, 96};
        for (int i11 = 0; i11 < 128; i11++) {
            byte b11 = bArr2[i11];
            f76212a[i11] = (short) (bArr4[b11] | ((bArr3[b11] & i11) << 8));
        }
    }

    private static void a(byte[] bArr, int i11, int i12, byte b11) {
        while (i11 <= i12) {
            bArr[i11] = b11;
            i11++;
        }
    }

    public static int b(byte[] bArr, int i11, int i12, char[] cArr) {
        int i13 = i12 + i11;
        int i14 = 0;
        while (i11 < i13) {
            int i15 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 < 0) {
                short s11 = f76212a[b11 & 127];
                int i16 = s11 >>> 8;
                byte b12 = (byte) s11;
                while (b12 >= 0) {
                    if (i15 >= i13) {
                        return -1;
                    }
                    int i17 = i15 + 1;
                    byte b13 = bArr[i15];
                    i16 = (i16 << 6) | (b13 & 63);
                    b12 = f76213b[b12 + ((b13 & 255) >>> 4)];
                    i15 = i17;
                }
                if (b12 == -2) {
                    return -1;
                }
                if (i16 <= 65535) {
                    if (i14 >= cArr.length) {
                        return -1;
                    }
                    cArr[i14] = (char) i16;
                    i14++;
                } else {
                    if (i14 >= cArr.length - 1) {
                        return -1;
                    }
                    int i18 = i14 + 1;
                    cArr[i14] = (char) ((i16 >>> 10) + 55232);
                    i14 += 2;
                    cArr[i18] = (char) ((i16 & 1023) | 56320);
                }
                i11 = i15;
            } else {
                if (i14 >= cArr.length) {
                    return -1;
                }
                cArr[i14] = (char) b11;
                i11 = i15;
                i14++;
            }
        }
        return i14;
    }

    public static int c(byte[] bArr, char[] cArr) {
        return b(bArr, 0, bArr.length, cArr);
    }
}
