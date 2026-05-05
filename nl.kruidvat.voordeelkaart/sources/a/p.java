package a;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import android.webkit.WebSettings;
import com.adyen.threeds2.R;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f284h = 3659;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f285i = 2390;

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f286j = p.class.toString();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TelephonyManager f288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Boolean f289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Boolean f290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f293g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.o(Boolean.FALSE);
            p pVar = p.this;
            Boolean bool = Boolean.TRUE;
            pVar.f289c = bool;
            p.this.z();
            p.this.f290d = bool;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.U();
            p.this.o(Boolean.TRUE);
        }
    }

    public p(Application application) {
        Boolean bool = Boolean.FALSE;
        this.f289c = bool;
        this.f290d = bool;
        this.f291e = null;
        this.f292f = null;
        this.f293g = CircleProgressBar.h("44");
        this.f287a = application;
        this.f288b = (TelephonyManager) application.getSystemService(CircleProgressBar.h("impaH"));
        S();
    }

    private String A() {
        try {
            return String.valueOf(Settings.Global.getFloat(this.f287a.getContentResolver(), CircleProgressBar.h("xkvbL]CY}EUmgPKLDfKTOQY"), 1.0f));
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String B() {
        int i11;
        try {
            if (Build.getRadioVersion() != null) {
                return Build.getRadioVersion();
            }
            if (f285i <= 2389) {
                while (true) {
                    i11 = f285i;
                    int i12 = i11 + 26;
                    if (i12 == 26) {
                        while (true) {
                            f285i = f285i + i11 + i11 + i11;
                        }
                    } else if (i12 == 120) {
                        f285i = (i11 * 106) % 48;
                    } else {
                        if (i12 == 274) {
                            f285i = i11 ^ 1421;
                            break;
                        }
                        if (i12 == 339) {
                            break;
                        }
                    }
                }
                do {
                    f285i = ((f285i ^ 1592) * 32) + i11;
                } while ((f284h ^ 3659) == 0);
                while (true) {
                    int i13 = f284h;
                    if (i13 + 91 == 23) {
                        f284h = (i13 % R.styleable.AppCompatTheme_windowFixedHeightMajor) + i13;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String C() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getNetworkCountryIso() != null && !this.f288b.getNetworkCountryIso().isEmpty()) {
                return this.f288b.getNetworkCountryIso();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String D() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getMmsUserAgent() != null && !this.f288b.getMmsUserAgent().isEmpty()) {
                return this.f288b.getMmsUserAgent();
            }
            if (f285i <= 2389) {
                while (f285i + 26 != 88) {
                }
                while (true) {
                    f285i = (f285i % 72) % 45;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String E() {
        String str;
        int i11;
        try {
            str = Build.ID;
        } catch (Exception unused) {
        }
        if (str != null) {
            return str;
        }
        if (f285i <= 2389) {
            if (f284h <= 3658) {
                while (true) {
                    int i12 = f284h;
                    int i13 = i12 + 39;
                    if (i13 != 32) {
                        if (i13 == 230) {
                            f284h = (i12 ^ 1611) >> 104;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    f284h = ((f284h * 42) % 44) % 110;
                }
            } else {
                while (true) {
                    i11 = f285i;
                    int i14 = i11 + 26;
                    if (i14 != 39) {
                        if (i14 == 170) {
                            f285i = (f285i ^ 1104) % 93;
                            break;
                        }
                        if (i14 == 275) {
                            f285i = ((i11 % 22) >> 46) ^ 1055;
                        } else if (i14 != 282) {
                        }
                        f285i *= 3350;
                    } else {
                        break;
                    }
                }
                while (true) {
                    f285i = ((f285i % 64) * 2) + i11;
                    f285i = (f285i ^ 1104) % 93;
                }
            }
        }
        return CircleProgressBar.h("44");
    }

    private String H() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getMmsUAProfUrl() != null && !this.f288b.getMmsUAProfUrl().isEmpty()) {
                return this.f288b.getMmsUAProfUrl();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String I() {
        try {
            if (this.f288b != null && this.f287a.checkSelfPermission(CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.getPhoneCount());
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String J() {
        String str;
        int i11;
        int i12;
        try {
            str = Build.VERSION.SECURITY_PATCH;
        } catch (Exception unused) {
        }
        if (str != null) {
            return str;
        }
        if (f284h <= 3658) {
            while (true) {
                i11 = f284h;
                int i13 = i11 + 26;
                if (i13 == 11) {
                    i12 = (i11 ^ 5061) % 56;
                } else if (i13 == 111) {
                    i12 = (i11 * 69) ^ 2106;
                } else if (i13 == 197) {
                    i12 = (i11 % 6) ^ 3465;
                } else if (i13 == 244) {
                    break;
                }
                f284h = i12;
            }
            while (true) {
                f284h = ((f284h >> 19) ^ 4915) + i11;
            }
        }
        return CircleProgressBar.h("44");
    }

    private String K() {
        try {
            return String.valueOf(Settings.Global.getInt(this.f287a.getContentResolver(), CircleProgressBar.h("xpk`r]EFG"), 0) == 1);
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String L() {
        try {
            return Locale.getDefault().getLanguage() + Locale.getDefault().getCountry();
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String M() {
        int i11;
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.isSmsCapable());
            }
            if (f284h <= 3658) {
                do {
                    i11 = f284h;
                } while (i11 + 26 != 83);
                f284h = ((i11 ^ 2819) % 74) ^ 3862;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String N() {
        BluetoothAdapter defaultAdapter;
        try {
            if (V(this.f287a) && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                return defaultAdapter.getName();
            }
            if (f285i <= 2389) {
                while (true) {
                    int i11 = f285i;
                    int i12 = i11 + 26;
                    if (i12 == 28) {
                        f285i = (i11 * 71) ^ 1135;
                        if ((f284h ^ 3659) != 0) {
                            while (true) {
                                int i13 = f284h;
                                int i14 = i13 + 39;
                                if (i14 == 9) {
                                    while (true) {
                                        f284h = ((f284h + i13) + i13) >> 60;
                                    }
                                } else if (i14 == 200) {
                                    f284h = (i13 + i13) >> 100;
                                } else if (i14 == 246) {
                                    while (true) {
                                        f284h = ((f284h >> 14) >> R.styleable.AppCompatTheme_windowFixedWidthMinor) % 23;
                                    }
                                }
                            }
                        }
                    } else if (i12 == 178) {
                        f285i = ((i11 % R.styleable.AppCompatTheme_windowActionBarOverlay) >> 21) + i11;
                        if (f284h <= 3658) {
                            while (true) {
                                int i15 = f284h;
                                int i16 = i15 + 78;
                                if (i16 != 82) {
                                    if (i16 == 174) {
                                        f284h = (i15 >> 20) + i15 + i15;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            while (true) {
                                f284h = (f284h * 62) ^ 3675;
                            }
                        }
                    } else {
                        if (i12 == 307) {
                            break;
                        }
                        if (i12 == 467) {
                            while (true) {
                                f285i = (f285i ^ 4169) >> 86;
                            }
                        }
                    }
                }
                f285i = (f285i % 107) ^ 3639;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String O() {
        try {
            return String.valueOf(TimeZone.getDefault().getRawOffset() / 60000);
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String P() {
        try {
            if (Build.SUPPORTED_32_BIT_ABIS.length > 0) {
                String str = "";
                int i11 = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                    if (i11 >= strArr.length) {
                        return str.substring(1);
                    }
                    str = str + "#" + strArr[i11];
                    i11++;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String Q() {
        try {
            return String.valueOf(Settings.Secure.getInt(this.f287a.getContentResolver(), CircleProgressBar.h("kqkPNH@GKOG@kKFF"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String R() {
        try {
            if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
                String str = "";
                int i11 = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                    if (i11 >= strArr.length) {
                        return str.substring(1);
                    }
                    str = str + "#" + strArr[i11];
                    i11++;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private void S() {
        try {
            new Thread(new a()).start();
        } catch (Exception unused) {
        }
    }

    private String T() {
        try {
            if (this.f288b != null && this.f287a.checkSelfPermission(CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getSimCountryIso() != null && !this.f288b.getSimCountryIso().isEmpty()) {
                return this.f288b.getSimCountryIso();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        try {
            this.f293g = WebSettings.getDefaultUserAgent(this.f287a);
        } catch (Exception unused) {
            this.f293g = CircleProgressBar.h("44");
        }
    }

    private boolean V(Context context) {
        if (b7.a.a(context, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ubhyo}~dg")) != 0) {
            return false;
        }
        if ((f284h ^ 3659) == 0) {
            return true;
        }
        while (f284h + 26 != 15) {
        }
        while (true) {
            f284h = ((f284h * 45) >> 69) ^ 3710;
        }
    }

    private String W() {
        int i11;
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getSubscriberId() != null && !this.f288b.getSubscriberId().isEmpty()) {
                return this.f288b.getSubscriberId();
            }
            if ((f285i ^ 2390) != 0) {
                while (true) {
                    int i12 = f285i;
                    int i13 = i12 + 26;
                    if (i13 != 73) {
                        if (i13 == 216) {
                            f285i = ((i12 >> 62) * 110) % R.styleable.AppCompatTheme_tooltipFrameBackground;
                        } else if (i13 != 292) {
                            if (i13 == 378) {
                                f285i = (i12 % 36) % 111;
                            }
                        }
                        f285i = (f285i >> 21) + i12;
                        if (f284h <= 3658) {
                            do {
                                int i14 = f284h;
                                i11 = i14 + 39;
                                if (i11 != 64) {
                                    if (i11 == 146) {
                                        f284h = (i14 >> 95) >> 11;
                                    } else if (i11 != 275) {
                                    }
                                    f284h = (f284h ^ 4581) >> 27;
                                } else {
                                    f284h = ((i14 * 63) + i14) * 73;
                                }
                            } while (i11 != 346);
                        } else {
                            continue;
                        }
                    }
                    f285i = ((f285i * 28) + i12) ^ 3904;
                }
                while (true) {
                    f284h ^= 3987;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String X() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(Build.VERSION.SDK_INT >= 28 ? ((TelecomManager) this.f287a.getSystemService(CircleProgressBar.h("m`sjNFA"))).isTtySupported() : this.f288b.isTtyModeSupported());
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String Y() {
        try {
            return Formatter.formatIpAddress(((WifiManager) this.f287a.getSystemService(CircleProgressBar.h("nlyf"))).getConnectionInfo().getIpAddress());
        } catch (Exception unused) {
            return CircleProgressBar.h(")+/!\u001d\u0007\u001c");
        }
    }

    private String Z() {
        try {
            return Build.VERSION.SDK_INT >= 26 ? String.valueOf(this.f287a.getPackageManager().canRequestPackageInstalls()) : String.valueOf(Settings.Global.getInt(this.f287a.getContentResolver(), CircleProgressBar.h("pkl{LE@tLNN@kEPHOMgV^MO"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String a() {
        try {
            if (V(this.f287a)) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                String str = "";
                if (defaultAdapter != null) {
                    Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
                    if (bondedDevices.size() > 0) {
                        Iterator<BluetoothDevice> it = bondedDevices.iterator();
                        while (it.hasNext()) {
                            str = str + "#" + it.next().getAddress();
                        }
                        return str.substring(1);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String a0(Boolean bool) {
        try {
            if (!bool.booleanValue()) {
                U();
            } else if (Objects.equals(this.f293g, CircleProgressBar.h("44"))) {
                new Thread(new b()).start();
            }
        } catch (Exception unused) {
        }
        return this.f293g;
    }

    private String b() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.isNetworkRoaming());
            }
            if ((f285i ^ 2390) != 0) {
                if ((f284h ^ 3659) != 0) {
                    while (true) {
                        int i11 = f284h;
                        int i12 = i11 + 39;
                        if (i12 == 8) {
                            f284h = (i11 ^ 3578) >> R.styleable.AppCompatTheme_windowActionBarOverlay;
                            break;
                        }
                        if (i12 != 45) {
                            if (i12 == 157) {
                                f284h = (f284h * 111) % 96;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        f284h = ((f284h * 65) % 96) ^ 5277;
                        f284h = (f284h * 111) % 96;
                    }
                }
                while (true) {
                    int i13 = f285i;
                    int i14 = i13 + 26;
                    if (i14 == 42) {
                        break;
                    }
                    if (i14 == 184) {
                        f285i = (i13 ^ 3485) % 24;
                        if ((f284h ^ 3659) != 0) {
                            while (true) {
                                int i15 = f284h;
                                int i16 = i15 + 52;
                                if (i16 == 96) {
                                    f284h = (i15 % 55) % R.styleable.AppCompatTheme_toolbarStyle;
                                } else {
                                    if (i16 == 180) {
                                        break;
                                    }
                                    if (i16 != 234) {
                                        if (i16 == 289) {
                                            f284h = (i15 >> 59) >> 94;
                                            break;
                                        }
                                    }
                                }
                                f284h = ((f284h >> 42) >> 22) + i15;
                            }
                            while (true) {
                                f284h = (f284h >> 19) * 94;
                            }
                        }
                    }
                }
                while (true) {
                    f285i = (f285i * 6) >> 109;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String b0() {
        try {
            return String.valueOf(Settings.System.getInt(this.f287a.getContentResolver(), CircleProgressBar.h("{ijjYFC_J~DvuGMUOKYUGQUOK"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String c() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.isVoiceCapable());
            }
            if ((f284h ^ 3659) != 0) {
                while (true) {
                    int i11 = f284h;
                    int i12 = i11 + 26;
                    if (i12 == 43) {
                        f284h = (i11 ^ 2717) + i11;
                        break;
                    }
                    if (i12 == 76) {
                        break;
                    }
                }
                while (true) {
                    f284h = ((f284h % 51) >> 26) * 31;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String c0() {
        try {
            return String.valueOf(Settings.Global.getInt(this.f287a.getContentResolver(), CircleProgressBar.h("ndv{rOCY}EE}sCEFX"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String d() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.isHearingAidCompatibilitySupported());
            }
            if (f285i <= 2389) {
                if ((f284h ^ 3659) != 0) {
                    while (true) {
                        int i11 = f284h;
                        int i12 = i11 + 39;
                        if (i12 == 96) {
                            f284h = ((i11 * R.styleable.AppCompatTheme_windowFixedHeightMajor) ^ 3675) % 15;
                        } else if (i12 == 276) {
                            f284h = ((i11 * 90) >> 39) + i11;
                        }
                    }
                } else {
                    while (true) {
                        int i13 = f285i;
                        if (i13 + 26 == 99) {
                            f285i = (i13 * 10) ^ 1803;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String e() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return (Build.VERSION.SDK_INT < 26 || Build.getSerial() == null) ? Build.SERIAL : Build.getSerial();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String f() {
        int i11;
        String networkOperator;
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getNetworkOperator() != null && (networkOperator = this.f288b.getNetworkOperator()) != null && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3) + "-" + networkOperator.substring(3);
            }
            if (f285i <= 2389) {
                while (true) {
                    i11 = f285i;
                    int i12 = i11 + 26;
                    if (i12 == 20) {
                        f285i = (i11 * 4) >> 12;
                        if ((f284h ^ 3659) != 0) {
                            while (f284h + 78 != 4) {
                            }
                            while (true) {
                                f284h = (f284h % 80) ^ 6809;
                            }
                        }
                    } else {
                        if (i12 == 212) {
                            f285i = (i11 ^ 2421) + i11;
                            break;
                        }
                        if (i12 == 325) {
                            break;
                        }
                    }
                }
                while (true) {
                    f285i = ((f285i ^ 2569) >> 75) + i11;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        r0 = ((a.p.f284h ^ 1074) * 78) ^ 3391;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String g() {
        /*
            r3 = this;
            android.content.Context r0 = r3.f287a     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M"
            java.lang.String r1 = com.cyberfend.cyfsecurity.CircleProgressBar.h(r1)     // Catch: java.lang.Exception -> L79
            int r0 = b7.a.a(r0, r1)     // Catch: java.lang.Exception -> L79
            if (r0 != 0) goto L43
            android.telephony.TelephonyManager r0 = r3.f288b     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r0.getSimOperator()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L43
            android.telephony.TelephonyManager r0 = r3.f288b     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r0.getSimOperator()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L43
            int r1 = r0.length()     // Catch: java.lang.Exception -> L79
            r2 = 3
            if (r1 < r2) goto L43
            r1 = 0
            java.lang.String r1 = r0.substring(r1, r2)     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r0.substring(r2)     // Catch: java.lang.Exception -> L79
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L79
            r2.<init>()     // Catch: java.lang.Exception -> L79
            r2.append(r1)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "-"
            r2.append(r1)     // Catch: java.lang.Exception -> L79
            r2.append(r0)     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L79
            return r0
        L43:
            int r0 = a.p.f284h
            r0 = r0 ^ 3659(0xe4b, float:5.127E-42)
            if (r0 == 0) goto L79
        L49:
            int r0 = a.p.f284h
            int r1 = r0 + 26
            r2 = 72
            if (r1 == r2) goto L75
            r2 = 242(0xf2, float:3.39E-43)
            if (r1 == r2) goto L6f
            r2 = 386(0x182, float:5.41E-43)
            if (r1 == r2) goto L5e
            r0 = 429(0x1ad, float:6.01E-43)
            if (r1 == r0) goto L64
            goto L49
        L5e:
            r0 = r0 ^ 6307(0x18a3, float:8.838E-42)
            int r0 = r0 % 98
            a.p.f284h = r0
        L64:
            int r0 = a.p.f284h
            r0 = r0 ^ 1074(0x432, float:1.505E-42)
            int r0 = r0 * 78
            r0 = r0 ^ 3391(0xd3f, float:4.752E-42)
        L6c:
            a.p.f284h = r0
            goto L79
        L6f:
            int r0 = r0 + r0
            r0 = r0 ^ 2839(0xb17, float:3.978E-42)
            int r0 = r0 % 112
            goto L6c
        L75:
            int r0 = r0 + r0
            r0 = r0 ^ 4280(0x10b8, float:5.998E-42)
            goto L6c
        L79:
            java.lang.String r0 = "44"
            java.lang.String r0 = com.cyberfend.cyfsecurity.CircleProgressBar.h(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.p.g():java.lang.String");
    }

    private String h() {
        try {
            return String.valueOf(Settings.Global.getInt(this.f287a.getContentResolver(), CircleProgressBar.h("xpk`r]EFG~ZphA"), 0) == 1);
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String i() {
        try {
            return CircleProgressBar.h("Xk{}B@H\u000b") + Build.VERSION.CODENAME + " " + Build.VERSION.RELEASE + CircleProgressBar.h("9DOF\r") + Build.VERSION.SDK_INT;
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String j() {
        try {
            List<ApplicationInfo> installedApplications = this.f287a.getPackageManager().getInstalledApplications(0);
            if (installedApplications.size() > 0) {
                String str = "";
                for (ApplicationInfo applicationInfo : installedApplications) {
                    if ((1 & applicationInfo.flags) == 0) {
                        str = str + "#" + applicationInfo.packageName;
                    }
                }
                return u.b(str.substring(1));
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String k() {
        try {
            return String.valueOf(Build.VERSION.PREVIEW_SDK_INT);
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    private String l() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getNetworkOperatorName() != null && !this.f288b.getNetworkOperatorName().isEmpty()) {
                return this.f288b.getNetworkOperatorName();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String m() {
        try {
            return String.valueOf(Settings.Global.getFloat(this.f287a.getContentResolver(), CircleProgressBar.h("mw~a^@XBMO\u007f~hMOB^PWYqN_Z^T"), 1.0f));
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    /* JADX INFO: Infinite loop detected, blocks: 7, insns: 0 */
    private String n() {
        String str;
        if (this.f288b == null || this.f287a.checkSelfPermission(CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) != 0) {
            if ((f285i ^ 2390) != 0) {
                while (true) {
                    int i11 = f285i;
                    int i12 = i11 + 156;
                    if (i12 == 16) {
                        f285i = ((i11 + i11) * 74) % R.styleable.AppCompatTheme_tooltipFrameBackground;
                        if ((f284h ^ 3659) != 0) {
                            while (true) {
                                int i13 = f284h;
                                if (i13 + 195 == 95) {
                                    f284h = (i13 ^ 4247) >> 10;
                                }
                            }
                        }
                    } else {
                        if (i12 == 180) {
                            break;
                        }
                        if (i12 == 320) {
                            f285i = ((i11 * 34) >> 22) + i11;
                        } else if (i12 != 393) {
                        }
                        f285i = (f285i >> 14) ^ 3106;
                    }
                }
                f285i ^= 343;
            }
            return CircleProgressBar.h("44");
        }
        int dataNetworkType = this.f288b.getDataNetworkType();
        if (dataNetworkType != 0) {
            if (dataNetworkType == 1) {
                str = "+B?'jy~x\u000b";
            } else if (dataNetworkType == 2) {
                str = "+B?'hmkn\u000b";
            } else if (dataNetworkType == 3) {
                str = "*B?'xdxx\u000b";
            } else if (dataNetworkType != 13) {
                switch (dataNetworkType) {
                    case 8:
                        str = "*B?'ezh{c\b";
                        break;
                    case 9:
                        str = "*B?'ezy{c\b";
                        break;
                    case 10:
                        str = "*B?'ez|j\u000b";
                        break;
                }
            } else {
                str = "-B?'a}i\u0002";
            }
            return CircleProgressBar.h(str);
        }
        return CircleProgressBar.h("LktaB^B");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(Boolean bool) {
        this.f291e = u.a(W()) + "," + u.a(H()) + "," + u.a(D()) + "," + u.a(C()) + "," + u.a(f()) + "," + u.a(l()) + "," + u.a(n()) + "," + u.a(I()) + "," + u.a(p()) + "," + u.a(T()) + "," + u.a(g()) + "," + u.a(s()) + "," + u.a(t()) + "," + u.a(r()) + "," + u.a(d()) + "," + u.a(b()) + "," + u.a(M()) + "," + u.a(X()) + "," + u.a(c()) + "," + u.a(q()) + "," + u.a(E()) + "," + u.a(B()) + "," + u.a(e()) + "," + u.a(P()) + "," + u.a(R()) + "," + u.a(u()) + "," + u.a(k()) + "," + u.a(J()) + "," + u.a(A()) + "," + u.a(K()) + "," + u.a(h()) + "," + u.a(m()) + "," + u.a(c0()) + "," + u.a(b0()) + "," + u.a(a()) + "," + u.a(Z()) + "," + u.a(Q()) + "," + u.a(j()) + "," + u.a(a0(bool));
        this.f289c = Boolean.TRUE;
    }

    private String p() {
        int i11;
        int i12;
        try {
            if (this.f288b != null && this.f287a.checkSelfPermission(CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                int phoneType = this.f288b.getPhoneType();
                return CircleProgressBar.h(phoneType != 0 ? phoneType != 1 ? phoneType != 2 ? phoneType != 3 ? "LktaB^B" : "OjV_\r\u0001\u007fbr\b" : "ZARN" : "^VR" : "Wj?_EFBN\u0002sA{oK");
            }
            if ((f284h ^ 3659) != 0) {
                do {
                    i11 = f284h;
                    i12 = i11 + 91;
                    if (i12 == 71) {
                        while (true) {
                            f284h = (f284h + i11) * 18;
                        }
                    }
                } while (i12 != 232);
                f284h = (i11 * 4) >> 13;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String q() {
        int i11;
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.isWorldPhone());
            }
            if (f285i <= 2389) {
                do {
                    i11 = f285i;
                } while (i11 + 26 != 83);
                while (true) {
                    f285i = ((f285i % 10) + i11) >> 39;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String r() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.f288b.hasIccCard());
            }
            if (f284h <= 3658) {
                while (true) {
                    int i11 = f284h;
                    int i12 = i11 + 26;
                    if (i12 != 66) {
                        if (i12 == 91) {
                            f284h = ((i11 % 20) + i11) % 98;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    f284h = (f284h % 71) % 75;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    private String s() {
        try {
            if (b7.a.a(this.f287a, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.f288b.getSimSerialNumber() != null && !this.f288b.getSimSerialNumber().isEmpty()) {
                return this.f288b.getSimSerialNumber();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.h("44");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        a.p.f284h *= 10164;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String t() {
        /*
            r3 = this;
            android.content.Context r0 = r3.f287a     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = "xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M"
            java.lang.String r1 = com.cyberfend.cyfsecurity.CircleProgressBar.h(r1)     // Catch: java.lang.Exception -> L51
            int r0 = b7.a.a(r0, r1)     // Catch: java.lang.Exception -> L51
            if (r0 != 0) goto L19
            android.telephony.TelephonyManager r0 = r3.f288b     // Catch: java.lang.Exception -> L51
            int r0 = r0.getSimState()     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L51
            return r0
        L19:
            int r0 = a.p.f284h
            r0 = r0 ^ 3659(0xe4b, float:5.127E-42)
            if (r0 == 0) goto L51
        L1f:
            int r0 = a.p.f284h
            int r1 = r0 + 26
            r2 = 60
            if (r1 == r2) goto L45
            r0 = 206(0xce, float:2.89E-43)
            if (r1 == r0) goto L34
            r0 = 285(0x11d, float:4.0E-43)
            if (r1 == r0) goto L4b
            r0 = 458(0x1ca, float:6.42E-43)
            if (r1 == r0) goto L3c
            goto L1f
        L34:
            int r0 = a.p.f284h
            r0 = r0 ^ 3210(0xc8a, float:4.498E-42)
            int r0 = r0 % 34
            a.p.f284h = r0
        L3c:
            int r0 = a.p.f284h
            int r0 = r0 % 97
            int r0 = r0 * 119
            a.p.f284h = r0
            goto L34
        L45:
            int r0 = r0 % 120
            r0 = r0 ^ 3814(0xee6, float:5.345E-42)
            a.p.f284h = r0
        L4b:
            int r0 = a.p.f284h
            int r0 = r0 * 10164
            a.p.f284h = r0
        L51:
            java.lang.String r0 = "44"
            java.lang.String r0 = com.cyberfend.cyfsecurity.CircleProgressBar.h(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.p.t():java.lang.String");
    }

    private String u() {
        try {
            return String.valueOf(Build.TIME);
        } catch (Exception unused) {
            return CircleProgressBar.h("44");
        }
    }

    public synchronized String F(Boolean bool) {
        try {
            if (!this.f289c.booleanValue() || this.f291e == null) {
                o(bool);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f291e;
    }

    public synchronized String G() {
        try {
            if (!this.f290d.booleanValue() || this.f292f == null) {
                z();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f292f;
    }

    public void z() {
        this.f292f = u.a(i()) + "," + u.a(L()) + "," + u.a(O()) + "," + u.a(N()) + "," + u.a(Y());
        this.f290d = Boolean.TRUE;
    }
}
