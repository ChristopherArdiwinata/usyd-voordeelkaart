package a;

import android.os.SystemClock;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f210a;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f210a = CircleProgressBar.h("443\"\u001c\u0005\u0001\u001a\u000e\f\u00113+\u0015\u000e\u000e\u001b\u0015\u0015\u0006\u0002\u0010\r\u0017\u001f\u0000");
    }

    public static String b() {
        int i11;
        int i12;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 1; i15 < 1000000; i15++) {
                if (((4508713 % i15) * 11) % i15 == 0) {
                    i13++;
                }
                if (i15 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis > 2) {
                    break;
                }
                i14++;
            }
            int i16 = i14 / 100;
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            float f11 = 33.34f;
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 1; i19 < 1000000; i19++) {
                f11 += i19;
                if ((19.239f * f11) / 3.56f < 10000.0f) {
                    i17++;
                }
                if (i19 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis2 > 2) {
                    break;
                }
                i18++;
            }
            int i21 = i18 / 100;
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i22 = 0;
            int i23 = 0;
            for (double d11 = 1.0d; d11 < 1000000; d11 += 1.0d) {
                if (Math.sqrt(d11) > 30.0d) {
                    i22++;
                }
                if (((int) d11) % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis3 > 2) {
                    break;
                }
                i23++;
            }
            int i24 = i22;
            int i25 = i23 / 100;
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            int i26 = 1;
            int i27 = 0;
            int i28 = 0;
            while (true) {
                if (i26 >= 1000000) {
                    i11 = i13;
                    i12 = i17;
                    break;
                }
                i12 = i17;
                i11 = i13;
                if (Math.acos(i26 / 1000000) + Math.asin(i26 / 1000000) + Math.atan(i26 / 1000000) > 1.5d) {
                    i27++;
                }
                if (i26 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis4 > 2) {
                    break;
                }
                i28++;
                i26++;
                i17 = i12;
                i13 = i11;
            }
            int i29 = i28 / 100;
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            int i31 = 0;
            for (int i32 = 1; i32 < 1000000 && SystemClock.uptimeMillis() - jUptimeMillis5 <= 2; i32++) {
                i31++;
            }
            return i11 + "," + i16 + "," + i12 + "," + i21 + "," + i24 + "," + i25 + "," + i27 + "," + i29 + "," + i31;
        } catch (Exception e11) {
            e0.c(e11);
            return f210a;
        }
    }
}
