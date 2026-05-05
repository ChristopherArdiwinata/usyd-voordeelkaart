package av;

import android.text.TextUtils;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import su.x;

/* JADX INFO: compiled from: DefaultSettingsSpiCall.java */
/* JADX INFO: loaded from: classes4.dex */
class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xu.b f9266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pu.g f9267c;

    public c(String str, xu.b bVar) {
        this(str, bVar, pu.g.f());
    }

    private xu.a b(xu.a aVar, k kVar) {
        c(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", kVar.f9294a);
        c(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", x.l());
        c(aVar, AppHeadersInterceptor.ACCEPT_HEADER_KEY, AppHeadersInterceptor.ACCEPT_HEADER_VALUE);
        c(aVar, "X-CRASHLYTICS-DEVICE-MODEL", kVar.f9295b);
        c(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", kVar.f9296c);
        c(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", kVar.f9297d);
        c(aVar, "X-CRASHLYTICS-INSTALLATION-ID", kVar.f9298e.a().c());
        return aVar;
    }

    private void c(xu.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e11) {
            this.f9267c.l("Failed to parse settings JSON from " + this.f9265a, e11);
            this.f9267c.k("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> f(k kVar) {
        HashMap map = new HashMap();
        map.put("build_version", kVar.f9301h);
        map.put("display_version", kVar.f9300g);
        map.put("source", Integer.toString(kVar.f9302i));
        String str = kVar.f9299f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // av.l
    public JSONObject a(k kVar, boolean z11) {
        tu.i.d();
        if (!z11) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapF = f(kVar);
            xu.a aVarB = b(d(mapF), kVar);
            this.f9267c.b("Requesting settings from " + this.f9265a);
            this.f9267c.i("Settings query params were: " + mapF);
            return g(aVarB.c());
        } catch (IOException e11) {
            this.f9267c.e("Settings request failed.", e11);
            return null;
        }
    }

    protected xu.a d(Map<String, String> map) {
        return this.f9266b.a(this.f9265a, map).d("User-Agent", "Crashlytics Android SDK/" + x.l()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    JSONObject g(xu.c cVar) {
        int iB = cVar.b();
        this.f9267c.i("Settings response code was: " + iB);
        if (h(iB)) {
            return e(cVar.a());
        }
        this.f9267c.d("Settings request failed; (status: " + iB + ") from " + this.f9265a);
        return null;
    }

    boolean h(int i11) {
        return i11 == 200 || i11 == 201 || i11 == 202 || i11 == 203;
    }

    c(String str, xu.b bVar, pu.g gVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f9267c = gVar;
        this.f9266b = bVar;
        this.f9265a = str;
    }
}
