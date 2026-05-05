package com.onetrust.otpublishers.headless.Internal.Log;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import c.b;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import m20.a;

/* JADX INFO: loaded from: classes4.dex */
public class OTLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f21209a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f21210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static File f21211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static BufferedWriter f21212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f21213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f21214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f21215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f21216h;

    public static int a(int i11, @NonNull String str, @NonNull String str2) {
        int i12 = f21209a;
        int iV = -1;
        if (i12 != -1 && i12 <= i11) {
            switch (i11) {
                case 2:
                    iV = Log.v(str, str2);
                    break;
                case 3:
                    iV = Log.d(str, str2);
                    break;
                case 4:
                    iV = Log.i(str, str2);
                    break;
                case 5:
                    iV = Log.w(str, str2);
                    break;
                case 6:
                    iV = Log.e(str, str2);
                    break;
                case 7:
                    iV = Log.wtf(str, str2);
                    break;
            }
        }
        if ((f21216h && f21215g) || (f21215g && i11 > 3)) {
            d(i11, str, str2, null);
        }
        return iV;
    }

    public static int b(@NonNull String str, @NonNull String str2) {
        if (!b.n(str2)) {
            a(4, "OTLogger", "device : " + str + " - " + str2);
        }
        d(4, str, str2, null);
        return Log.v(str, str2);
    }

    public static String c(@NonNull String str, @NonNull String str2, String str3) {
        String str4;
        try {
            str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        } catch (Exception e11) {
            Log.e("OTLogger", "Error : " + e11.getMessage());
            str4 = null;
        }
        return String.format("%s: /%s %s - %s", str4, str, str2, str3);
    }

    public static void d(int i11, @NonNull String str, String str2, Throwable th2) {
        if (i11 >= f21213e && f21212d != null) {
            try {
                if (e()) {
                    f21212d = new BufferedWriter(new FileWriter(f21211c, true));
                }
                f21212d.write(c(i11 == 2 ? "V" : i11 == 3 ? a.f49006c : i11 == 4 ? "I" : i11 == 5 ? "W" : i11 == 6 ? "E" : i11 == 7 ? "A" : "", str, str2));
                f21212d.newLine();
                f21212d.flush();
            } catch (IOException e11) {
                Log.e("OTLogger", "Error : " + e11.getMessage());
            }
        }
        if (f21212d == null) {
            Log.e("OTLogger", "You have to call OTLogger.open(...) before starting to log");
        }
    }

    public static boolean e() {
        try {
            if (f21211c.length() <= f21214f) {
                return false;
            }
            File file = new File(f21210b + ".old");
            if (file.exists()) {
                Log.v("OTLogger", "file deleted : " + file.delete());
            }
            Log.v("OTLogger", "file renamed : " + f21211c.renameTo(file));
            File file2 = new File(f21210b);
            f21211c = file2;
            Log.v("OTLogger", "file created  : " + file2.createNewFile());
            return true;
        } catch (IOException e11) {
            Log.e("OTLogger", "Error : " + e11.getMessage());
            return false;
        }
    }

    public static int f(@NonNull String str, @NonNull String str2) {
        return a(6, str, str2);
    }

    public static int g(@NonNull String str, @NonNull String str2) {
        return a(4, str, str2);
    }

    @Keep
    public static void open(@NonNull String str, int i11, int i12) {
        f21210b = str;
        f21213e = i11;
        f21214f = i12;
        File file = new File(f21210b);
        f21211c = file;
        if (!file.exists()) {
            try {
                Log.v("OTLogger", "file deleted in open method : " + f21211c.createNewFile());
                f21212d = new BufferedWriter(new FileWriter(f21211c, true));
                b("***********************************", "DEVICE LOGS -***********************************");
                b("MODEL", Build.MODEL);
                b("Manufacture", Build.MANUFACTURER);
                b("SDK", Build.VERSION.SDK);
                b("BRAND", Build.BRAND);
                b("Version Code", Build.VERSION.RELEASE);
                b("***********************************", "SDK LOGS -***********************************");
            } catch (IOException e11) {
                Log.e("OTLogger", "Error : " + e11.getMessage());
            }
        }
        e();
        try {
            f21212d = new BufferedWriter(new FileWriter(f21211c, true));
        } catch (IOException e12) {
            Log.e("OTLogger", Log.getStackTraceString(e12));
        }
    }
}
