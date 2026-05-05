package a;

import com.adyen.threeds2.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f132a = 8610;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f135d;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f133b = s.a("\txu\u007fA{\b");
        f134c = s.a("\tsmcY+");
        f135d = s.a("\u00043*i");
    }

    public static long b(long j11) {
        if (j11 == 0) {
            return 0L;
        }
        long j12 = j11 | (j11 >>> 1);
        long j13 = j12 | (j12 >>> 2);
        long j14 = j13 | (j13 >>> 4);
        long j15 = j14 | (j14 >>> 8);
        long j16 = j15 | (j15 >>> 16);
        return j16 - (j16 >>> 1);
    }

    private static char c(char c11) {
        if (c11 == '\\') {
            return com.modiface.mfecommon.utils.h.f20778d;
        }
        if (c11 == '.') {
            return '\\';
        }
        return c11;
    }

    public static String d(float[] fArr, float f11, float f12, int i11, int i12) {
        int length = fArr.length;
        StringBuilder sb2 = new StringBuilder();
        float f13 = (f12 - f11) / i11;
        for (int i13 = 0; i13 < length; i13++) {
            char cFloor = (char) (((int) Math.floor((fArr[i13] - f11) / f13)) + i12);
            if (fArr[i13] == f12) {
                cFloor = (char) (i11 + i12);
            }
            sb2.append(c(cFloor));
        }
        return sb2.toString();
    }

    public static float e(float[] fArr, float f11) {
        int length = fArr.length;
        Float[] fArr2 = new Float[length];
        int i11 = 0;
        while (i11 < length) {
            fArr2[i11] = Float.valueOf(Math.abs(fArr[i11]));
            i11++;
            if (f132a <= 8609) {
                while (true) {
                    int i12 = f132a;
                    int i13 = i12 + 26;
                    if (i13 == 33) {
                        f132a = ((i12 * R.styleable.AppCompatTheme_windowMinWidthMinor) >> 65) % 71;
                    } else if (i13 != 67) {
                        if (i13 == 85) {
                            f132a = ((i12 % 50) % R.styleable.AppCompatTheme_toolbarStyle) + i12;
                        }
                    }
                    f132a ^= 379;
                }
            }
        }
        Arrays.sort(fArr2);
        float fFloatValue = fArr2[(int) Math.floor((length - 1) * f11)].floatValue();
        for (int i14 = 0; i14 < length; i14++) {
            if (Math.abs(fArr[i14]) < fFloatValue) {
                fArr[i14] = 0.0f;
            }
        }
        return fFloatValue;
    }
}
