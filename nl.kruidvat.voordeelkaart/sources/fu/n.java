package fu;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;

/* JADX INFO: compiled from: NetworkClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f30695f = "fu.n";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final yv.b<wv.i> f30700e;

    public n(@NonNull com.google.firebase.f fVar) {
        this(fVar.k(), fVar.n(), ((i) eu.e.d(fVar)).m());
    }

    private String d() {
        try {
            Context context = this.f30696a;
            byte[] bArrA = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (bArrA != null) {
                return com.google.android.gms.common.util.j.b(bArrA, false);
            }
            Log.e(f30695f, "Could not get fingerprint hash for package: " + this.f30696a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e(f30695f, "No such package: " + this.f30696a.getPackageName(), e11);
            return null;
        }
    }

    private static String f(int i11) {
        if (i11 == 2) {
            return "https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:exchangeDebugToken?key=%s";
        }
        if (i11 == 3) {
            return "https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:exchangePlayIntegrityToken?key=%s";
        }
        if (i11 == 4) {
            return "https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:exchangeRecaptchaEnterpriseToken?key=%s";
        }
        throw new IllegalArgumentException("Unknown token type.");
    }

    private static boolean g(int i11) {
        return i11 >= 200 && i11 < 300;
    }

    private String h(@NonNull URL url, @NonNull byte[] bArr, @NonNull o oVar, boolean z11) throws FirebaseException, JSONException, IOException {
        HttpURLConnection httpURLConnectionA = a(url);
        try {
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionA.setRequestProperty("Content-Type", AppHeadersInterceptor.ACCEPT_HEADER_VALUE);
            String strE = e();
            if (strE != null) {
                httpURLConnectionA.setRequestProperty("X-Firebase-Client", strE);
            }
            httpURLConnectionA.setRequestProperty("X-Android-Package", this.f30696a.getPackageName());
            httpURLConnectionA.setRequestProperty("X-Android-Cert", d());
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionA.getOutputStream(), bArr.length);
            try {
                bufferedOutputStream.write(bArr, 0, bArr.length);
                bufferedOutputStream.close();
                int responseCode = httpURLConnectionA.getResponseCode();
                InputStream inputStream = g(responseCode) ? httpURLConnectionA.getInputStream() : httpURLConnectionA.getErrorStream();
                StringBuilder sb2 = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    } finally {
                    }
                }
                bufferedReader.close();
                String string = sb2.toString();
                if (g(responseCode)) {
                    if (z11) {
                        oVar.c();
                    }
                    httpURLConnectionA.disconnect();
                    return string;
                }
                oVar.d(responseCode);
                m mVarA = m.a(string);
                throw new FirebaseException("Error returned from API. code: " + mVarA.b() + " body: " + mVarA.c());
            } finally {
            }
        } catch (Throwable th2) {
            httpURLConnectionA.disconnect();
            throw th2;
        }
    }

    HttpURLConnection a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    @NonNull
    public a b(@NonNull byte[] bArr, int i11, @NonNull o oVar) throws FirebaseException, JSONException, IOException {
        if (oVar.a()) {
            return a.a(h(new URL(String.format(f(i11), this.f30699d, this.f30698c, this.f30697b)), bArr, oVar, true));
        }
        throw new FirebaseException("Too many attempts.");
    }

    @NonNull
    public String c(@NonNull byte[] bArr, @NonNull o oVar) throws FirebaseException, JSONException, IOException {
        if (oVar.a()) {
            return h(new URL(String.format("https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:generatePlayIntegrityChallenge?key=%s", this.f30699d, this.f30698c, this.f30697b)), bArr, oVar, false);
        }
        throw new FirebaseException("Too many attempts.");
    }

    String e() {
        wv.i iVar = this.f30700e.get();
        if (iVar != null) {
            try {
                return (String) sr.m.a(iVar.a());
            } catch (Exception unused) {
                Log.w(f30695f, "Unable to get heartbeats!");
            }
        }
        return null;
    }

    n(@NonNull Context context, @NonNull com.google.firebase.m mVar, @NonNull yv.b<wv.i> bVar) {
        kq.q.l(context);
        kq.q.l(mVar);
        kq.q.l(bVar);
        this.f30696a = context;
        this.f30697b = mVar.b();
        this.f30698c = mVar.c();
        String strE = mVar.e();
        this.f30699d = strE;
        if (strE != null) {
            this.f30700e = bVar;
            return;
        }
        throw new IllegalArgumentException("FirebaseOptions#getProjectId cannot be null.");
    }
}
