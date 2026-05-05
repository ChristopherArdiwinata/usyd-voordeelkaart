package pn;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: classes3.dex */
public class h implements jn.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f61694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f61695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f61696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f61697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f61698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f61699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f61700h;

    public h(URL url) {
        this(url, i.f61702b);
    }

    private byte[] d() {
        if (this.f61699g == null) {
            this.f61699g = c().getBytes(jn.e.f42413a);
        }
        return this.f61699g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f61697e)) {
            String string = this.f61696d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) fo.k.e(this.f61695c)).toString();
            }
            this.f61697e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.f61697e;
    }

    private URL g() throws MalformedURLException {
        if (this.f61698f == null) {
            this.f61698f = new URL(f());
        }
        return this.f61698f;
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f61696d;
        return str != null ? str : ((URL) fo.k.e(this.f61695c)).toString();
    }

    public Map<String, String> e() {
        return this.f61694b.a();
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f61694b.equals(hVar.f61694b)) {
                return true;
            }
        }
        return false;
    }

    public String h() {
        return f();
    }

    @Override // jn.e
    public int hashCode() {
        if (this.f61700h == 0) {
            int iHashCode = c().hashCode();
            this.f61700h = iHashCode;
            this.f61700h = (iHashCode * 31) + this.f61694b.hashCode();
        }
        return this.f61700h;
    }

    public URL i() throws MalformedURLException {
        return g();
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f61702b);
    }

    public h(URL url, i iVar) {
        this.f61695c = (URL) fo.k.e(url);
        this.f61696d = null;
        this.f61694b = (i) fo.k.e(iVar);
    }

    public h(String str, i iVar) {
        this.f61695c = null;
        this.f61696d = fo.k.c(str);
        this.f61694b = (i) fo.k.e(iVar);
    }
}
