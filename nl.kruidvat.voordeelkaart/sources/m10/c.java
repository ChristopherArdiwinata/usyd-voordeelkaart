package m10;

import android.app.Activity;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.util.Log;
import android.webkit.CookieSyncManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: QueueActivityBase.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static WebView f48981j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f48982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f48983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f48984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebView f48985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f48986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m10.a f48987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m10.b f48988g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    WebViewClient f48990i = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f48989h = d.a();

    /* JADX INFO: compiled from: QueueActivityBase.java */
    class a extends WebViewClient {

        /* JADX INFO: renamed from: m10.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: QueueActivityBase.java */
        class C0719a extends i {
            C0719a() {
            }

            @Override // m10.i
            protected void a() {
                c.this.f48988g.c();
                c cVar = c.this;
                cVar.g(cVar.f48985d);
            }

            @Override // m10.i
            protected void b(String str) {
                c.this.f48988g.a(str);
                c cVar = c.this;
                cVar.g(cVar.f48985d);
            }

            @Override // m10.i
            protected void c(String str) {
                c.this.f48988g.b(str);
            }

            @Override // m10.i
            protected void d() {
                c.this.f48988g.e();
                c cVar = c.this;
                cVar.g(cVar.f48985d);
            }
        }

        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            CookieSyncManager.getInstance().sync();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Log.v("QueueActivity", String.format("%s: %s", "onReceivedError", String.format("%s %s: %s %s", webResourceRequest.getMethod(), webResourceRequest.getUrl(), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription())));
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            Log.v("QueueActivity", String.format("%s: %s", "onReceivedHttpError", String.format("%s %s: %s %s", webResourceRequest.getMethod(), webResourceRequest.getUrl(), Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase())));
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
            c.this.f48988g.f("SslError, code: " + sslError.getPrimaryError());
            c cVar = c.this;
            cVar.g(cVar.f48985d);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return c.this.f48987f.a(str, c.this.f48985d, new C0719a());
        }
    }

    /* JADX INFO: compiled from: QueueActivityBase.java */
    class b extends WebChromeClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProgressBar f48993a;

        b(ProgressBar progressBar) {
            this.f48993a = progressBar;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            Log.v("Progress", Integer.toString(i11));
            if (i11 < 100) {
                this.f48993a.setVisibility(0);
            } else {
                this.f48993a.setVisibility(8);
            }
            this.f48993a.setProgress(i11);
            super.onProgressChanged(webView, i11);
        }
    }

    public c(Activity activity) {
        this.f48982a = activity;
        this.f48988g = new l(activity);
    }

    private static void e() {
        WebView webView = f48981j;
        if (webView == null) {
            return;
        }
        webView.destroy();
        f48981j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(WebView webView) {
        webView.loadUrl("about:blank");
        this.f48982a.finish();
    }

    private void j(Bundle bundle) {
        if (bundle == null) {
            Bundle extras = this.f48982a.getIntent().getExtras();
            if (extras == null) {
                this.f48983b = null;
                this.f48984c = null;
                this.f48986e = null;
            } else {
                this.f48983b = extras.getString("queueUrl");
                this.f48984c = extras.getString("targetUrl");
                this.f48986e = extras.getString("webViewUserAgent");
                this.f48987f.b(extras.getString("userId"));
                this.f48989h = (d) extras.getParcelable("options");
            }
        } else {
            this.f48983b = (String) bundle.getSerializable("queueUrl");
            this.f48984c = (String) bundle.getSerializable("targetUrl");
            this.f48986e = (String) bundle.getSerializable("webViewUserAgent");
            this.f48987f.b((String) bundle.getSerializable("userId"));
        }
        this.f48987f.d(Uri.parse(this.f48984c));
        this.f48987f.c(Uri.parse(this.f48983b));
    }

    private void l(String str) {
        if (str == null) {
            str = k.a();
        }
        System.setProperty("http.agent", str);
        this.f48985d.getSettings().setUserAgentString(str);
    }

    public void f() {
        if (this.f48982a.isFinishing()) {
            this.f48988g.d();
        }
    }

    public d h() {
        return this.f48989h;
    }

    public void i(Bundle bundle) {
        this.f48987f = new j();
        this.f48982a.setContentView(h.f48999a);
        j(bundle);
        e();
        ProgressBar progressBar = (ProgressBar) this.f48982a.findViewById(g.f48997a);
        FrameLayout frameLayout = (FrameLayout) this.f48982a.findViewById(g.f48998b);
        WebView webView = new WebView(this.f48982a);
        this.f48985d = webView;
        frameLayout.addView(webView);
        WebView webView2 = this.f48985d;
        f48981j = webView2;
        webView2.getSettings().setJavaScriptEnabled(true);
        this.f48985d.setWebChromeClient(new b(progressBar));
        this.f48985d.setWebViewClient(this.f48990i);
        Log.v("QueueITEngine", "Loading initial URL: " + this.f48983b);
        l(this.f48986e);
        this.f48985d.loadUrl(this.f48983b);
    }

    public void k(Bundle bundle) {
        bundle.putString("queueUrl", this.f48983b);
        bundle.putString("targetUrl", this.f48984c);
        bundle.putString("webViewUserAgent", this.f48986e);
        bundle.putString("userId", this.f48987f.e());
    }
}
