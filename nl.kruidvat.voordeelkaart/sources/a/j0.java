package a;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f211a = 5362;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static char[] f215e;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f212b = b("r|JAlAYTLqR~S");
        f213c = b("r|JAlAYTLqR~Syp}tpl?Saxc),");
        f214d = b("Yj");
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String b(String str) {
        if (f215e == null) {
            f215e = new char[32767];
            int i11 = 3;
            int i12 = 0;
            while (i12 < 32767) {
                i11 = ((i11 + (i11 ^ i12)) + 46) % 63;
                f215e[i12] = (char) i11;
                i12++;
                if ((f211a ^ 5362) != 0) {
                    while (f211a + 39 != 52) {
                    }
                    while (true) {
                        f211a = ((f211a * 28) >> 60) * 19;
                    }
                }
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i13 = 0; i13 < str.length(); i13++) {
            cArr[i13] = (char) (cArr[i13] + ((char) (charArray[i13] ^ f215e[i13])));
        }
        return new String(cArr);
    }

    public static long c(long j11, int i11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i12 = (int) j11;
        int i13 = (int) (j11 >> 32);
        int i14 = 0;
        while (i14 < 16) {
            int iD = i13 ^ d(i12, i11, i14);
            i14++;
            int i15 = i12;
            i12 = iD;
            i13 = i15;
        }
        long j12 = (((long) i13) << 32) | (((long) i12) & 4294967295L);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        x.f(f212b, f213c + jUptimeMillis2 + f214d, new Throwable[0]);
        return j12;
    }

    private static int d(int i11, int i12, int i13) {
        return i11 ^ ((i12 >>> (32 - i13)) | (i12 << i13));
    }
}
