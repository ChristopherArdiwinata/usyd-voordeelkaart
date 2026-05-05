package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigRealtimeHttpClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int[] f20157t = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f20158u = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<sw.c> f20159a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20161c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HttpURLConnection f20164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.firebase.remoteconfig.internal.b f20165g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ScheduledExecutorService f20167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f20168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.firebase.f f20169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final zv.e f20170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f20171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f20172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f20173o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t f20176r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f20166h = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20160b = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Random f20174p = new Random();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f20175q = com.google.android.gms.common.util.h.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20162d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20163e = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f20177s = new Object();

    /* JADX INFO: compiled from: ConfigRealtimeHttpClient.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.e();
        }
    }

    public s(com.google.firebase.f fVar, zv.e eVar, m mVar, f fVar2, Context context, String str, Set<sw.c> set, t tVar, ScheduledExecutorService scheduledExecutorService) {
        this.f20159a = set;
        this.f20167i = scheduledExecutorService;
        this.f20161c = Math.max(8 - tVar.i().b(), 1);
        this.f20169k = fVar;
        this.f20168j = mVar;
        this.f20170l = eVar;
        this.f20171m = fVar2;
        this.f20172n = context;
        this.f20173o = str;
        this.f20176r = tVar;
    }

    private void D(Date date) {
        int iB = this.f20176r.i().b() + 1;
        this.f20176r.p(iB, new Date(date.getTime() + o(iB)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:9:0x0030, B:47:0x00bd, B:49:0x00c1, B:50:0x00c5), top: B:88:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:9:0x0030, B:47:0x00bd, B:49:0x00c1, B:50:0x00c5), top: B:88:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ sr.j a(com.google.firebase.remoteconfig.internal.s r10, sr.j r11, sr.j r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.s.a(com.google.firebase.remoteconfig.internal.s, sr.j, sr.j):sr.j");
    }

    public static /* synthetic */ sr.j b(s sVar, sr.j jVar, sr.j jVar2, sr.j jVar3) {
        sVar.getClass();
        if (!jVar.p()) {
            return sr.m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", jVar.k()));
        }
        if (!jVar2.p()) {
            return sr.m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", jVar2.k()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) sVar.q().openConnection();
            sVar.A(httpURLConnection, (String) jVar2.l(), ((com.google.firebase.installations.f) jVar.l()).b());
            return sr.m.f(httpURLConnection);
        } catch (IOException e11) {
            return sr.m.e(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean f() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Set<sw.c> r0 = r1.f20159a     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f20160b     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f20162d     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f20163e     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            r0 = 1
            goto L1a
        L17:
            r0 = move-exception
            goto L1c
        L19:
            r0 = 0
        L1a:
            monitor-exit(r1)
            return r0
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.s.f():boolean");
    }

    private synchronized boolean g() {
        boolean zF;
        zF = f();
        if (zF) {
            y(true);
        }
        return zF;
    }

    private void h(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e11);
            }
        }
    }

    private JSONObject k(String str) {
        HashMap map = new HashMap();
        map.put("project", m(this.f20169k.n().c()));
        map.put("namespace", this.f20173o);
        map.put("lastKnownVersionNumber", Long.toString(this.f20168j.r()));
        map.put("appId", this.f20169k.n().c());
        map.put("sdkVersion", "23.0.1");
        map.put("appInstanceId", str);
        return new JSONObject((Map<?, ?>) map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void l() {
        this.f20162d = true;
    }

    private static String m(String str) {
        Matcher matcher = f20158u.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    private String n() {
        try {
            Context context = this.f20172n;
            byte[] bArrA = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (bArrA != null) {
                return com.google.android.gms.common.util.j.b(bArrA, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f20172n.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + this.f20172n.getPackageName());
            return null;
        }
    }

    private long o(int i11) {
        int length = f20157t.length;
        if (i11 >= length) {
            i11 = length;
        }
        long millis = TimeUnit.MINUTES.toMillis(r0[i11 - 1]);
        return (millis / 2) + ((long) this.f20174p.nextInt((int) millis));
    }

    private String p(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", m(this.f20169k.n().c()), str);
    }

    private URL q() {
        try {
            return new URL(p(this.f20173o));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    private boolean r(int i11) {
        return i11 == 408 || i11 == 429 || i11 == 502 || i11 == 503 || i11 == 504;
    }

    private synchronized void s(long j11) {
        try {
            if (f()) {
                int i11 = this.f20161c;
                if (i11 > 0) {
                    this.f20161c = i11 - 1;
                    this.f20167i.schedule(new a(), j11, TimeUnit.MILLISECONDS);
                } else if (!this.f20163e) {
                    u(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.a.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private String t(InputStream inputStream) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<sw.c> it = this.f20159a.iterator();
        while (it.hasNext()) {
            it.next().a(firebaseRemoteConfigException);
        }
    }

    private synchronized void v() {
        this.f20161c = 8;
    }

    private void x(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f20169k.n().b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f20172n.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", n());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", AppHeadersInterceptor.ACCEPT_HEADER_VALUE);
        httpURLConnection.setRequestProperty(AppHeadersInterceptor.ACCEPT_HEADER_KEY, AppHeadersInterceptor.ACCEPT_HEADER_VALUE);
    }

    private synchronized void y(boolean z11) {
        this.f20160b = z11;
    }

    public void A(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        x(httpURLConnection, str2);
        byte[] bytes = k(str).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public synchronized com.google.firebase.remoteconfig.internal.b B(HttpURLConnection httpURLConnection) {
        return new com.google.firebase.remoteconfig.internal.b(httpURLConnection, this.f20168j, this.f20171m, this.f20159a, new b(), this.f20167i, this.f20176r);
    }

    public void C() {
        s(0L);
    }

    public void e() {
        if (g()) {
            if (new Date(this.f20175q.a()).before(this.f20176r.i().a())) {
                w();
            } else {
                final sr.j<HttpURLConnection> jVarJ = j();
                sr.m.k(jVarJ).i(this.f20167i, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.q
                    @Override // sr.c
                    public final Object a(sr.j jVar) {
                        return s.a(this.f20152a, jVarJ, jVar);
                    }
                });
            }
        }
    }

    public void i(InputStream inputStream, InputStream inputStream2) {
        HttpURLConnection httpURLConnection = this.f20164f;
        if (httpURLConnection != null && !this.f20163e) {
            httpURLConnection.disconnect();
        }
        h(inputStream);
        h(inputStream2);
    }

    public sr.j<HttpURLConnection> j() {
        final sr.j<com.google.firebase.installations.f> jVarA = this.f20170l.a(false);
        final sr.j<String> id2 = this.f20170l.getId();
        return sr.m.k(jVarA, id2).j(this.f20167i, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.r
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return s.b(this.f20154a, jVarA, id2, jVar);
            }
        });
    }

    public synchronized void w() {
        s(Math.max(0L, this.f20176r.i().a().getTime() - new Date(this.f20175q.a()).getTime()));
    }

    public void z(boolean z11) {
        HttpURLConnection httpURLConnection;
        synchronized (this.f20177s) {
            try {
                this.f20163e = z11;
                com.google.firebase.remoteconfig.internal.b bVar = this.f20165g;
                if (bVar != null) {
                    bVar.k(z11);
                }
                if (Build.VERSION.SDK_INT >= 26 && z11 && (httpURLConnection = this.f20164f) != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: ConfigRealtimeHttpClient.java */
    class b implements sw.c {
        b() {
        }

        @Override // sw.c
        public void a(@NonNull FirebaseRemoteConfigException firebaseRemoteConfigException) {
            s.this.l();
            s.this.u(firebaseRemoteConfigException);
        }

        @Override // sw.c
        public void b(@NonNull sw.b bVar) {
        }
    }
}
