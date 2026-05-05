package a;

import JIB.EhM;
import JpG.GKG.EOl;
import a.b1;
import android.app.Application;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class w0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f424i = 2443;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f425j = 7531;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f426k = w0.class.toString();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KwE f428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EOl f429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f433g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f434h = CircleProgressBar.h("%$[@n}u{g\u0001HkkH\u001c\u001fBMU[\u0010\u0001^TVH\u000e\u0013EVFZj](nY\u0014.xv`tWG#:ukk8dQx!\u007f}rebs{`=YyMI]On@@KBFU\n\u0001WNLiW[\u001c\u0012\u0007\u0015Eh]\u001fAAW \fTKLxGQX$<(em`q`{qT'r~}q8vhaw}p~x^ny#^rM61\u001c\rTEWYWF\u0017\u0000\u0014\\R\\V\u0004\r\u001b[BXL\b");

    class a implements b1.a {
        a() {
        }

        @Override // a.b1.a
        public void a() {
            w0.this.p();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static String f436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static String f438d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static String f439e;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                w0.this.q();
            }
        }

        static {
            a(false);
        }

        b() {
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f436b = CircleProgressBar.h("n`}yDL[hCBHz(@@");
            f437c = CircleProgressBar.h("SV]}DMKN");
            f438d = CircleProgressBar.h("xgpzY\u0013NGCOK");
            f439e = CircleProgressBar.h("n`}yDL[\u0005FC");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w0.this.f427a != null) {
                w0.this.f427a.stopLoading();
                w0.this.f427a.removeJavascriptInterface(f437c);
                w0.this.f427a.loadUrl(f438d);
                WebView.setWebContentsDebuggingEnabled(false);
                w0.this.f427a.getSettings().setJavaScriptEnabled(false);
                w0.this.f428b.deleteDatabase(f439e);
                w0.this.f428b.deleteDatabase(f436b);
                w0.this.f427a.clearHistory();
                w0.this.f427a.clearCache(true);
                w0.this.f427a.setWebViewClient(null);
                w0.this.f427a.setWebChromeClient(null);
                w0.this.f427a.loadUrl(f438d);
                w0.this.f427a.clearFormData();
                w0.this.f427a.clearSslPreferences();
                w0.this.f427a.clearFocus();
                w0.this.f427a.clearView();
                w0.this.f427a.removeAllViewsInLayout();
                w0.this.f427a.removeAllViews();
                w0.this.f427a.clearAnimation();
                w0.this.f433g.postDelayed(new a(), 50L);
            }
        }
    }

    class c extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EhM f442a;

        c(w0 w0Var) {
            this.f442a = w0Var;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.f442a.o();
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.f442a.o();
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.f442a.o();
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    class d extends WebChromeClient {
        d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }
    }

    public w0(Application application, String str, String str2) {
        this.f428b = null;
        try {
            this.f428b = application;
            this.f430d = str;
            this.f431e = str2;
            this.f432f = null;
            a();
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    private void a() {
        try {
            this.f427a = new WebView(this.f428b);
            if (this.f429c == null) {
                this.f429c = new b1(this.f428b, new a());
            }
            if ((this.f428b.getApplicationInfo().flags & 2) != 0) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
            s();
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    private void m() {
        try {
            this.f433g.post(new b());
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    private void n() {
        String str = this.f431e;
        this.f432f = str;
        if (str != null) {
            d0.f().n(u.b(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        com.cyberfend.cyfsecurity.b bVarK;
        int i11;
        int i12;
        r0.l().k(Boolean.FALSE);
        n();
        m();
        this.f429c.a();
        if (w.b().booleanValue()) {
            if (com.cyberfend.cyfsecurity.c.k().s() == 2) {
                com.cyberfend.cyfsecurity.c.k().B(5);
                if ((f424i ^ 2443) == 0) {
                    return;
                }
            } else if (com.cyberfend.cyfsecurity.c.k().s() == 4) {
                bVarK = com.cyberfend.cyfsecurity.c.k();
                i11 = 7;
            } else {
                com.cyberfend.cyfsecurity.c.k().B(8);
                if (f424i > 2442) {
                    return;
                }
            }
            do {
                i12 = f424i;
            } while (i12 + 39 != 72);
            while (true) {
                f424i = ((f424i >> 8) + i12) * 105;
            }
        } else {
            bVarK = com.cyberfend.cyfsecurity.c.k();
            i11 = 6;
        }
        bVarK.B(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        a.w0.f425j = ((a.w0.f425j >> 71) ^ 3228) % 50;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p() {
        /*
            r5 = this;
            a.r0 r0 = a.r0.l()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.k(r1)
            r5.n()
            r5.m()
            com.cyberfend.cyfsecurity.b r0 = com.cyberfend.cyfsecurity.c.k()
            int r0 = r0.s()
            r1 = 3
            r2 = 7530(0x1d6a, float:1.0552E-41)
            r3 = 2442(0x98a, float:3.422E-42)
            if (r0 != r1) goto L44
            com.cyberfend.cyfsecurity.b r0 = com.cyberfend.cyfsecurity.c.k()
            r1 = 11
            r0.B(r1)
            int r0 = a.w0.f424i
            if (r0 > r3) goto L3b
        L2b:
            int r0 = a.w0.f424i
            int r0 = r0 + 91
            r1 = 42
            if (r0 == r1) goto L34
            goto L2b
        L34:
            int r0 = a.w0.f424i
            int r0 = r0 >> 29
            a.w0.f424i = r0
            goto L34
        L3b:
            int r1 = a.w0.f425j
            if (r1 > r2) goto Lba
            r0 = r0 ^ 2443(0x98b, float:3.423E-42)
            if (r0 == 0) goto L82
            goto Laa
        L44:
            com.cyberfend.cyfsecurity.b r0 = com.cyberfend.cyfsecurity.c.k()
            int r0 = r0.s()
            r1 = 2
            if (r0 != r1) goto L6c
            int r0 = a.w0.f424i
            if (r0 > r3) goto L62
        L53:
            int r0 = a.w0.f424i
            int r1 = r0 + 156
            r2 = 22
            if (r1 == r2) goto L5c
            goto L53
        L5c:
            int r1 = r0 % 31
            int r1 = r1 + r0
            a.w0.f424i = r1
            goto L53
        L62:
            com.cyberfend.cyfsecurity.b r0 = com.cyberfend.cyfsecurity.c.k()
            r1 = 10
        L68:
            r0.B(r1)
            return
        L6c:
            java.lang.String r0 = r5.f431e
            if (r0 != 0) goto Lbb
            com.cyberfend.cyfsecurity.b r0 = com.cyberfend.cyfsecurity.c.k()
            r1 = 9
            r0.B(r1)
            int r0 = a.w0.f425j
            if (r0 > r2) goto Lba
            int r0 = a.w0.f424i
            if (r0 > r3) goto L82
            goto Laa
        L82:
            int r0 = a.w0.f425j
            int r1 = r0 + 26
            r2 = 58
            r4 = 31
            if (r1 == r4) goto La1
            r4 = 50
            if (r1 == r4) goto L93
            if (r1 == r2) goto L99
            goto L82
        L93:
            int r0 = r0 % 71
            int r0 = r0 * 40
        L97:
            a.w0.f425j = r0
        L99:
            int r0 = a.w0.f425j
            int r0 = r0 >> 71
            r0 = r0 ^ 3228(0xc9c, float:4.523E-42)
            int r0 = r0 % r4
            goto L97
        La1:
            int r0 = r0 % 22
            int r0 = r0 * r2
            a.w0.f425j = r0
            int r0 = a.w0.f424i
            if (r0 > r3) goto L82
        Laa:
            int r0 = a.w0.f424i
            int r1 = r0 + 65
            r2 = 4
            if (r1 == r2) goto Lb2
            goto Laa
        Lb2:
            int r1 = r0 + r0
            int r1 = r1 + r0
            int r0 = r1 >> 65
            a.w0.f424i = r0
            goto Laa
        Lba:
            return
        Lbb:
            com.cyberfend.cyfsecurity.b r0 = com.cyberfend.cyfsecurity.c.k()
            r1 = 1
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: a.w0.p():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.f427a.destroy();
        this.f427a = null;
    }

    public void h(Application application, String str, String str2) {
        try {
            this.f428b = application;
            this.f430d = str;
            this.f431e = str2;
            a();
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    public String i() {
        EOl eOl = this.f429c;
        if (eOl == null || !eOl.b().booleanValue()) {
            return null;
        }
        return this.f429c.c();
    }

    public String[] j() {
        EOl eOl = this.f429c;
        if (eOl == null) {
            return null;
        }
        eOl.d();
        return null;
    }

    public Integer k() {
        return this.f429c.e();
    }

    public String l() {
        return this.f432f;
    }

    public Boolean r() {
        return Boolean.valueOf((this.f432f == null || i() == null) ? false : true);
    }

    public void s() {
        try {
            this.f427a.getSettings().setJavaScriptEnabled(true);
            this.f427a.getSettings().setCacheMode(2);
            this.f427a.addJavascriptInterface(this.f429c, CircleProgressBar.h("SV]}DMKN"));
            this.f427a.setWebChromeClient(new d());
            this.f427a.setWebViewClient(new c(this));
            Uri.Builder builderBuildUpon = Uri.parse(this.f430d).buildUpon();
            builderBuildUpon.appendPath(CircleProgressBar.h("Fvzl"));
            builderBuildUpon.appendPath(CircleProgressBar.h("jatPNAMGNDNxc\nHP"));
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("vv"), CircleProgressBar.h("xk{}B@H"));
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("jq~}Y]EFG"), this.f429c.startTime());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("j|l{HDzNPRIph"), this.f429c.systemVersion());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("tj{jA"), this.f429c.model());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("}`ifNLdJPEW~tAvZZ\\"), this.f429c.hardWareType());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("xuoFILB_KGIzt"), this.f429c.appIdentifier());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.h("}`ifNLeO"), this.f429c.androidId());
            if (this.f431e != null) {
                builderBuildUpon.appendQueryParameter(CircleProgressBar.h("j`myH[\u007fBFDsvaJCO"), this.f431e);
            }
            this.f427a.loadData(this.f434h.replace(CircleProgressBar.h("B^J]atq"), builderBuildUpon.toString()), CircleProgressBar.h("m`g{\u0002AXFN\u001a\u0000|nEPPOM\u0005bz{\u0011\u0003"), null);
            if (this.f431e != null) {
                com.cyberfend.cyfsecurity.c.k().B(14);
            }
        } catch (Exception e11) {
            e0.c(e11);
        }
    }
}
