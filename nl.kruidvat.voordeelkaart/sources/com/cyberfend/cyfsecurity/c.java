package com.cyberfend.cyfsecurity;

import NGU.FaX;
import a.b0;
import a.c0;
import a.d0;
import a.r0;
import a.v0;
import a.w;
import a.x;
import a.z;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewGroup;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.cyberfend.cyfsecurity.b f14760a;

    /* JADX INFO: Incorrect field signature: Lint; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f14761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f14762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f14763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static FaX f14764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f14765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f14766g = 0;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Boolean f14767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Application f14768b;

        a(Boolean bool, Application application) {
            this.f14767a = bool;
            this.f14768b = application;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b(this.f14767a.booleanValue(), this.f14768b);
        }
    }

    class b implements v0.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f14769c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f14770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Application f14771b;

        static {
            d(false);
        }

        b(boolean z11, Application application) {
            this.f14770a = z11;
            this.f14771b = application;
        }

        public static /* synthetic */ void d(boolean z11) {
            if (z11) {
                d(false);
            }
            f14769c = CircleProgressBar.h("j`myH[_BFDSvaJCO");
        }

        @Override // a.v0.b
        public void a() {
            c.f14760a.B(3);
            boolean unused = c.f14765f = false;
            w.c();
            r0.l().d(false);
        }

        @Override // a.v0.b
        public void b(JSONObject jSONObject) {
            String string;
            w.e();
            c.f14760a.q();
            if (this.f14770a) {
                c0.i().q(this.f14771b, c.f14764e, jSONObject);
            }
            try {
                string = jSONObject.getString(f14769c);
            } catch (JSONException unused) {
                c.f14760a.B(4);
                string = null;
            }
            c.f14760a.w(this.f14771b, c.f14764e, string);
            boolean unused2 = c.f14765f = false;
            r0.l().d(true);
        }

        @Override // a.v0.b
        public void c(String str) {
            if (this.f14770a) {
                c0.i().q(this.f14771b, c.f14764e, null);
            }
            c.f14760a.q();
            c.f14760a.w(this.f14771b, c.f14764e, null);
            c.f14760a.B(2);
            boolean unused = c.f14765f = false;
            r0.l().d(false);
        }
    }

    static {
        Log.i(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Pkv{DH@BXHNx&eIBGXQ\u0017lpl\u001bau{\u000f`PF@sFf'\t\u0007<%6"));
        SensorDataBuilder.a().b();
        f14760a = new com.cyberfend.cyfsecurity.b();
        f14761b = false;
        f14762c = false;
        f14763d = false;
        f14764e = null;
        f14765f = false;
    }

    private static void a(Boolean bool, Application application) {
        new Thread(new a(bool, application)).start();
    }

    public static void b(boolean z11, Application application) {
        try {
            f14760a.n();
            FaX faX = f14764e;
            if (faX == null || faX.length() <= 0) {
                return;
            }
            f14765f = true;
            int i11 = z11 ? 3 : 2;
            f14760a.B(13);
            v0.b().c(application, f14764e, i11, new b(z11, application));
        } catch (Exception unused) {
            f14765f = false;
        }
    }

    public static boolean c() {
        return f14760a.y().booleanValue();
    }

    public static void d(Application application) {
        try {
            if (!f14760a.j().booleanValue() || f14765f) {
                return;
            }
            b(false, application);
        } catch (Exception unused) {
        }
    }

    public static void e(Activity activity) {
        try {
            x.f(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Jq~}Y\tODNME|rMLD\nJ]Y]RN\u001bVPDN"), new Throwable[0]);
            if (z.f451c == 0) {
                z.f451c = SystemClock.uptimeMillis();
            }
            if (z.f449a == 0) {
                z.f449a = System.currentTimeMillis();
            }
            f14760a.F();
            f14760a.G();
            if (com.cyberfend.cyfsecurity.b.k(activity.getWindow())) {
                return;
            }
            f14760a.E(activity.getWindow());
            f14760a.D((ViewGroup) activity.findViewById(R.id.content), activity.getApplication().getBaseContext());
            f14760a.C(activity);
        } catch (Exception unused) {
            r0.l().g(Boolean.FALSE);
        }
    }

    public static void f() {
        try {
            x.f(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Jqp\u007f\rJCGNDCkoJE\u0003Y\\VDAO\u001c_SEQ"), new Throwable[0]);
            f14760a.H();
            f14760a.I();
        } catch (Exception unused) {
        }
    }

    public static synchronized void j() {
        f14760a.p();
    }

    public static com.cyberfend.cyfsecurity.b k() {
        return f14760a;
    }

    public static synchronized String l() {
        return f14760a.t();
    }

    public static synchronized void m(Application application, String str) {
        n(application, str, Boolean.FALSE);
    }

    static void n(Application application, String str, Boolean bool) {
        Log.i(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Pkv{DH@BXHNx&eIBGXQ\u0017lpl\u001b\u007f^^FBZF"));
        if (!p(str)) {
            x.c(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Pkv{\roMBNDD?+\u0004kM\\XT^J\u001dii~"), new Throwable[0]);
            throw new RuntimeException(CircleProgressBar.h("Mmz/x{`\u000bDNRrgP\u0002JY\u0019OEAS[\u0015\u0012|_]S\u0015PVnHakN\td\u007fvqs\u0004\u000b.pfiq|xmn2zyp}n\u007f;w|W$FI]C]I\bGWX\fVQEKXiD\u0002NISASTL\u001cAW_2J`sj\u0005bbqc`z`vf)c\u007fkI\u007f\u007f6}ef:lcsurTs\u001aqy`"));
        }
        if (f14762c) {
            return;
        }
        if (SensorDataBuilder.f14729b) {
            x.f(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Uj~k\reEIP@Rf&bCJFLJR"), new Throwable[0]);
            return;
        }
        w.d(application);
        Log.i(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("XgpzY\tXD\u0002BAsj\u0004azlpVCKZNRFHsGSV_Vh"));
        r0.m(application).j(str, bool.booleanValue());
        f14760a.A(str);
        f14760a.B(0);
        long jUptimeMillis = SystemClock.uptimeMillis();
        x.f(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("K`xf^]IYKOG?gGVJ\\PLN\u000eQU]WRILZP\u0014P{Ede\\Jgx"), new Throwable[0]);
        d0.f().j(application);
        f14760a.x(application);
        f14760a.v(application);
        f14760a.u(application);
        f14760a.l(application);
        f14760a.m(application);
        b0.o().r();
        application.registerActivityLifecycleCallbacks(new a.d());
        f14762c = true;
        f14761b = true;
        f14764e = str;
        a(bool, application);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        x.f(CircleProgressBar.h("Z\\YBBGE_MS"), CircleProgressBar.h("Pkv{DH@BXD\rKoIG\u0019\n") + jUptimeMillis2 + CircleProgressBar.h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k), new Throwable[0]);
    }

    public static boolean o() {
        return f14763d;
    }

    static boolean p(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.isEmpty()) {
                return false;
            }
            new URL(str);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static void q(boolean z11) {
        f14763d = z11;
    }
}
