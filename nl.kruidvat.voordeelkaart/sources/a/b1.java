package a;

import Gbt.POh.PgW.GlO;
import android.app.Application;
import android.os.Build;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class b1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f48g = b1.class.toString();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Application f50b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GlO f52d;

    /* JADX INFO: Incorrect field signature: LIYW; */
    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f49a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51c = null;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f53e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f54f = Boolean.TRUE;

    public interface a {
        void a();
    }

    public b1(Application application, a aVar) {
        this.f50b = application;
        this.f52d = aVar;
    }

    private String f(String str) {
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb2.toString();
                }
                sb2.append(line + "\n");
            }
        } catch (Exception e11) {
            e0.c(e11);
            return null;
        }
    }

    public void a() {
        this.f51c = null;
        this.f49a = null;
    }

    @JavascriptInterface
    public String adbStatus() {
        try {
            return String.valueOf(c1.e(this.f50b));
        } catch (Exception e11) {
            e0.c(e11);
            return CircleProgressBar.h("44");
        }
    }

    @JavascriptInterface
    public String androidId() {
        return c1.g(this.f50b);
    }

    @JavascriptInterface
    public String appIdentifier() {
        return this.f50b.getPackageName();
    }

    public Boolean b() {
        return this.f54f;
    }

    @JavascriptInterface
    public String buildId() {
        return Build.ID;
    }

    public String c() {
        return this.f51c;
    }

    @JavascriptInterface
    public String carrierName() {
        return CircleProgressBar.h("44");
    }

    @JavascriptInterface
    public String cpuABI() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return strArr.length > 0 ? strArr[0] : CircleProgressBar.h("]`ynXEXtcci");
    }

    public String[] d() {
        return this.f49a;
    }

    @JavascriptInterface
    public String defaultBuildFingerPrintProperties() {
        String strF = f(CircleProgressBar.h("~`k\u007f_F\\\u000bPN\u000e}sMNG\u0004_QYIXNK@X^["));
        return strF == null ? CircleProgressBar.h("}`ynXEX\u0006@TIsb\tDJD^]E^OUUF") : strF;
    }

    @JavascriptInterface
    public String deviceProperties() {
        String strF = f(CircleProgressBar.h("~`k\u007f_F\\"));
        return strF == null ? CircleProgressBar.h("}`ynXEX\u0006@TIsb\tDJD^]E^OUUF") : strF;
    }

    @JavascriptInterface
    public void done() {
        this.f52d.a();
    }

    public Integer e() {
        return this.f53e;
    }

    @JavascriptInterface
    public String getServerSignals() {
        return z.f449a + CircleProgressBar.h("5%") + sdkVersion() + CircleProgressBar.h("5%") + androidId() + CircleProgressBar.h("5%") + buildId() + CircleProgressBar.h("5%") + systemVersion() + CircleProgressBar.h("5%") + model() + CircleProgressBar.h("5%") + host();
    }

    @JavascriptInterface
    public String hardWareType() {
        CircleProgressBar.h("44");
        return u.a(Build.HARDWARE);
    }

    @JavascriptInterface
    public String host() {
        return Build.HOST;
    }

    @JavascriptInterface
    public String isDebugEnabled() {
        try {
            return CircleProgressBar.h(Settings.Secure.getInt(this.f50b.getContentResolver(), CircleProgressBar.h("xa}PHGMINDD"), 0) == 1 ? "mwjj" : "\u007fds|H");
        } catch (Exception e11) {
            e0.c(e11);
            return CircleProgressBar.h("}`}zJ");
        }
    }

    @JavascriptInterface
    public String model() {
        return Build.MODEL;
    }

    @JavascriptInterface
    public String mountFileProperties() {
        String strF = f(CircleProgressBar.h("zdk/\u0002Y^DA\u000eMpsJVP"));
        return strF == null ? CircleProgressBar.h("}`ynXEX\u0006@TIsb\tDJD^]E^OUUF") : strF;
    }

    @JavascriptInterface
    public String qemuProperties() {
        String strF = f(CircleProgressBar.h("~`k\u007f_F\\\u000bPN\u000etcVLFF\u0017IRCH"));
        return strF == null ? CircleProgressBar.h("}`ynXEX\u0006SDMj") : strF;
    }

    @JavascriptInterface
    public String screenHeight() {
        return String.valueOf(this.f50b.getResources().getDisplayMetrics().heightPixels);
    }

    @JavascriptInterface
    public String screenWidth() {
        return String.valueOf(this.f50b.getResources().getDisplayMetrics().widthPixels);
    }

    @JavascriptInterface
    public String sdkVersion() {
        return CircleProgressBar.h("-+/!\u0019");
    }

    @JavascriptInterface
    public void setDCIDisabled(Boolean bool) {
        this.f54f = Boolean.valueOf(!bool.booleanValue());
    }

    @JavascriptInterface
    public void setOrder(String str) {
        if (str != null) {
            try {
                if (str.contains(",")) {
                    this.f49a = str.split(",");
                }
            } catch (Exception e11) {
                this.f49a = null;
                e0.c(e11);
            }
        }
    }

    @JavascriptInterface
    public void setRefreshInterval(String str) {
        try {
            this.f53e = Integer.getInteger(str);
        } catch (Exception unused) {
            this.f53e = 0;
        }
    }

    @JavascriptInterface
    public void setSignal(String str) {
        this.f51c = str;
        done();
    }

    @JavascriptInterface
    public String startTime() {
        return Long.toString(z.f449a);
    }

    @JavascriptInterface
    public String systemVersion() {
        return Build.VERSION.RELEASE;
    }
}
