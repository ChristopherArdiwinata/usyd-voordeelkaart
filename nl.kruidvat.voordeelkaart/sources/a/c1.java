package a;

import JbE.Iqe.TmH;
import NXF.Ltn.FpA.QfN;
import TUd.PBz.EOR.JGk;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import androidx.biometric.BiometricManager;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f88a = 8214;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static QfN f89b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f90c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f91d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f92e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static String f93f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static String f94g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static String f95h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f96i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static JGk f97j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static String f98k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static TmH f99l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f100m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f101n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f102o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f103p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f104q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static String f105r;

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String f106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String f107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static String f108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static String f109v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static String f110w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static String f111x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static String f112y;

    static {
        a(false);
    }

    c1() {
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f89b = CircleProgressBar.h("xf|jAL^DODTzt{PL^XL^AS");
        f90c = CircleProgressBar.h("xk{}B@HtKE");
        f91d = CircleProgressBar.h("pci");
        f92e = CircleProgressBar.h("}`ynXEX\u0006CSCw");
        f93f = CircleProgressBar.h("pj1iA\\X_GS\u000eojQEJDJ\u0016pKSYISEUKfYATsGZbZ@\u007f\u007fp`nJ");
        f94g = CircleProgressBar.h("{dk{H[UFCOAxcV");
        f95h = CircleProgressBar.h("xw|gD]IHVTRz");
        f96i = CircleProgressBar.h("xw|gD]IHVTRz<\u0004");
        f97j = CircleProgressBar.h("zdk/\u0002Y^DA\u000eCosMLEE");
        f98k = CircleProgressBar.h("xk{}B@HS\fCIpkAVQCZ\u0016uGRQ^FCYL{TZR}Lz");
        f99l = CircleProgressBar.h("\u007flqhH[\\YKOT");
        f100m = CircleProgressBar.h("impaH");
        f101n = CircleProgressBar.h("5p~jCM\u0000");
        f102o = CircleProgressBar.h("Xn~bL@\fioqs[M\u000b\u0016\r\u001a\u0017\f\u0017\u0006|R_@^YK\r\u0015");
        f103p = CircleProgressBar.h("^`k{DGK\u000bQXSkcI\u0002JD_WEC\\HR]_");
        f104q = CircleProgressBar.h("J|l{HDeEDNlvuPGMOK");
        f105r = CircleProgressBar.h("xuoYH[_BMO\u0000");
        f106s = CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE");
        f107t = CircleProgressBar.h("vwx!LYMHJD\u000e|iVFL\\X\u0016tAOXTDP`CCR]]");
        f108u = CircleProgressBar.h("xa}PHGMINDD");
        f109v = CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016b}xcy{~}jbg}p");
        f110w = CircleProgressBar.h("44");
        f111x = CircleProgressBar.h("zjr!LBMFCH\u000emcEAW\u0004kvvE\\QZ[S]_{ZPFvL");
        f112y = CircleProgressBar.h("\"%");
    }

    private Pair<Boolean, Integer> b(Application application) {
        BatteryManager batteryManager = (BatteryManager) application.getSystemService(f94g);
        return new Pair<>(Boolean.valueOf(batteryManager.isCharging()), Integer.valueOf(batteryManager.getIntProperty(4)));
    }

    private boolean c(Context context) {
        return context.getResources().getConfiguration().keyboard != 1;
    }

    private int d(Application application) {
        ContentResolver contentResolver = application.getContentResolver();
        QfN qfN = f89b;
        if (f88a > 8213) {
            return Settings.System.getInt(contentResolver, qfN, 0) == 1 ? 1 : 0;
        }
        while (f88a + 26 != 35) {
        }
        while (true) {
            f88a = (f88a ^ 3383) % 15;
        }
    }

    static int e(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), f108u, 0);
    }

    private int f(Application application) {
        if (application.getResources().getConfiguration().orientation == 1) {
            return 1;
        }
        return application.getResources().getConfiguration().orientation == 2 ? 2 : -1;
    }

    static String g(Application application) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Settings.Secure.getString(application.getContentResolver(), f90c);
        }
        SharedPreferences sharedPreferences = application.getSharedPreferences(f106s, 0);
        String string = sharedPreferences.getString(f91d, f110w);
        if (string != f110w) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(f91d, string2);
        editorEdit.commit();
        return string2;
    }

    static String n() {
        return f102o + Build.VERSION.RELEASE + f112y + Build.MANUFACTURER + f112y + Build.MODEL + f112y + Locale.getDefault().getLanguage() + ")";
    }

    public String h(Application application) {
        String str = f110w;
        try {
            PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
            str = packageInfo.versionName + " " + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        x.f(f104q, f105r + str, new Throwable[0]);
        return str;
    }

    public String i() {
        String line;
        try {
            Process processExec = Runtime.getRuntime().exec((String) f97j);
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return line;
                }
            } while (!line.contains(f95h));
            return line.split(f96i)[1];
        } catch (Exception e11) {
            e0.c(e11);
            return f92e;
        }
    }

    public String j(Application application) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        x.f(f104q, f103p, new Throwable[0]);
        String str14 = f110w;
        if (application == null) {
            return str14;
        }
        application.getPackageManager();
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        int i11 = displayMetrics.heightPixels;
        int i12 = displayMetrics.widthPixels;
        Pair<Boolean, Integer> pairB = b(application);
        int iF = f(application);
        String language = Locale.getDefault().getLanguage();
        String str15 = Build.VERSION.RELEASE;
        int iD = d(application);
        String str16 = Build.MODEL;
        String str17 = Build.BOOTLOADER;
        int i13 = Build.VERSION.SDK_INT;
        String str18 = Build.HARDWARE;
        String str19 = f110w;
        String packageName = application.getPackageName();
        String str20 = f110w;
        String strG = g(application);
        boolean zC = c(application);
        int iE = e(application);
        String str21 = f110w;
        try {
            str = Build.VERSION.CODENAME;
            try {
                str2 = Build.VERSION.INCREMENTAL;
                try {
                    str3 = Build.MANUFACTURER;
                } catch (Exception unused) {
                    str3 = str21;
                    str4 = str3;
                }
            } catch (Exception unused2) {
                str2 = str21;
                str3 = str2;
                str4 = str3;
                str5 = str4;
                str6 = str5;
                str7 = str6;
                str8 = str7;
                str9 = str8;
                str10 = str9;
                str11 = str10;
                str12 = str11;
                str13 = str12;
                i13 = -1;
            }
        } catch (Exception unused3) {
            str = str21;
            str2 = str;
        }
        try {
            str4 = Build.PRODUCT;
            try {
                str5 = Build.TAGS;
            } catch (Exception unused4) {
                str5 = str21;
                str6 = str5;
                str7 = str6;
                str8 = str7;
                str9 = str8;
                str10 = str9;
                str11 = str10;
                str12 = str11;
                str13 = str12;
                return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
            }
            try {
                str6 = Build.TYPE;
                try {
                    str7 = Build.USER;
                    try {
                        str8 = Build.DISPLAY;
                    } catch (Exception unused5) {
                        str8 = str21;
                        str9 = str8;
                        str10 = str9;
                        str11 = str10;
                        str12 = str11;
                        str13 = str12;
                        return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
                    }
                    try {
                        str9 = Build.BOARD;
                    } catch (Exception unused6) {
                        str9 = str21;
                        str10 = str9;
                        str11 = str10;
                        str12 = str11;
                        str13 = str12;
                        return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
                    }
                } catch (Exception unused7) {
                    str7 = str21;
                    str8 = str7;
                    str9 = str8;
                    str10 = str9;
                    str11 = str10;
                    str12 = str11;
                    str13 = str12;
                    return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
                }
            } catch (Exception unused8) {
                str6 = str21;
                str7 = str6;
                str8 = str7;
                str9 = str8;
                str10 = str9;
                str11 = str10;
                str12 = str11;
                str13 = str12;
                return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
            }
            try {
                str10 = Build.BRAND;
                try {
                    str11 = Build.DEVICE;
                } catch (Exception unused9) {
                    str11 = str21;
                    str12 = str11;
                    str13 = str12;
                    return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
                }
                try {
                    str12 = Build.FINGERPRINT;
                    try {
                        str13 = Build.HOST;
                        try {
                            str21 = Build.ID;
                        } catch (Exception unused10) {
                        }
                    } catch (Exception unused11) {
                        str13 = str21;
                    }
                } catch (Exception unused12) {
                    str12 = str21;
                    str13 = str12;
                }
            } catch (Exception unused13) {
                str10 = str21;
                str11 = str10;
                str12 = str11;
                str13 = str12;
                return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
            }
        } catch (Exception unused14) {
            str4 = str21;
            str5 = str4;
            str6 = str5;
            str7 = str6;
            str8 = str7;
            str9 = str8;
            str10 = str9;
            str11 = str10;
            str12 = str11;
            str13 = str12;
            return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
        }
        return str14 + f101n + "-1," + i11 + "," + i12 + "," + (((Boolean) pairB.first).booleanValue() ? 1 : 0) + "," + pairB.second + "," + iF + "," + u.a(language) + "," + u.a(str15) + "," + iD + "," + u.a(str16) + "," + u.a(str17) + "," + u.a(str18) + "," + u.a(str19) + "," + packageName + "," + u.a(str20) + ",-1," + strG + ",-1," + (zC ? 1 : 0) + "," + iE + "," + u.a(str) + "," + u.a(str2) + "," + i13 + "," + u.a(str3) + "," + u.a(str4) + "," + u.a(str5) + "," + u.a(str6) + "," + u.a(str7) + "," + u.a(str8) + "," + u.a(str9) + "," + u.a(str10) + "," + u.a(str11) + "," + u.a(str12) + "," + u.a(str13) + "," + u.a(str21);
    }

    public String k() {
        String str = f111x;
        String str2 = f93f;
        String str3 = f107t;
        try {
            try {
                try {
                    Class.forName(str);
                    return "4";
                } catch (Exception unused) {
                    Class.forName(str2);
                    return "3";
                }
            } catch (Exception unused2) {
                return com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
            }
        } catch (Exception unused3) {
            Class.forName(str3);
            return "2";
        }
    }

    public String l(Application application) {
        new y0();
        return TextUtils.join("+", y0.b(application, application.getPackageName()));
    }

    public String m(Application application) {
        return ((TelephonyManager) application.getSystemService(f100m)).getSimOperatorName();
    }

    public boolean o(Context context) {
        try {
            Class.forName(f98k);
            if (Build.VERSION.SDK_INT >= 28 && b7.a.a(context, f109v) == 0) {
                return BiometricManager.from(context).canAuthenticate() == 0;
            }
        } catch (Exception e11) {
            e0.c(e11);
        }
        return false;
    }

    public boolean p(Context context) {
        FingerprintManager fingerprintManager;
        return b7.a.a(context, f109v) == 0 && (fingerprintManager = (FingerprintManager) context.getSystemService((String) f99l)) != null && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints();
    }
}
