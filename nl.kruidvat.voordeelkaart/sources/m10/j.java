package m10;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebView;
import com.adjust.sdk.Constants;

/* JADX INFO: compiled from: UriOverrider.java */
/* JADX INFO: loaded from: classes5.dex */
public class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f49000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f49001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f49002c;

    private boolean f(WebView webView, Uri uri, i iVar) {
        if (h(uri)) {
            iVar.a();
            return true;
        }
        if (j(uri)) {
            iVar.d();
            return true;
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        return true;
    }

    private boolean g(Uri uri) {
        return uri.getPath().startsWith("/what-is-this.html");
    }

    private boolean h(Uri uri) {
        if (i(uri)) {
            return uri.getHost().equals("close");
        }
        return false;
    }

    private boolean i(Uri uri) {
        return uri.getScheme().equals("queueit");
    }

    private boolean j(Uri uri) {
        if (i(uri)) {
            return uri.getHost().equals("restartSession");
        }
        return false;
    }

    private boolean k(Uri uri) {
        return uri.getHost().equalsIgnoreCase(this.f49001b.getHost()) && uri.getPath().equals(this.f49001b.getPath());
    }

    @Override // m10.a
    public boolean a(String str, WebView webView, i iVar) {
        Log.v("QueueITEngine", "URI loading: " + str);
        Uri uriA = Uri.parse(str);
        if (uriA.getScheme() == null || !(uriA.getScheme().equals("http") || uriA.getScheme().equals(Constants.SCHEME))) {
            return f(webView, uriA, iVar);
        }
        if (g(uriA)) {
            return true;
        }
        String host = uriA.getHost();
        String host2 = this.f49000a.getHost();
        boolean z11 = (host == null || host2 == null || !host2.equals(host)) ? false : true;
        if (z11) {
            boolean zB = f.b(uriA, this.f49002c);
            if (zB) {
                uriA = f.a(uriA, this.f49002c);
                Log.v("QueueITEngine", "URL intercepting: " + uriA);
            }
            iVar.c(uriA.toString());
            if (zB) {
                webView.loadUrl(uriA.toString());
                return true;
            }
        }
        if (k(uriA)) {
            iVar.b(uriA.getQueryParameter("queueittoken"));
            return true;
        }
        if (z11) {
            return false;
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uriA));
        return true;
    }

    @Override // m10.a
    public void b(String str) {
        this.f49002c = str;
    }

    @Override // m10.a
    public void c(Uri uri) {
        this.f49000a = uri;
    }

    @Override // m10.a
    public void d(Uri uri) {
        this.f49001b = uri;
    }

    @Override // m10.a
    public String e() {
        return this.f49002c;
    }
}
