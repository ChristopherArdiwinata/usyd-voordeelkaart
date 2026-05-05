package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.adyen.threeds2.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.m;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConfigAutoFetch.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<sw.c> f20065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f20066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f20067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f20068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final sw.c f20069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f20070f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f20073i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Random f20071g = new Random();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20074j = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f20072h = com.google.android.gms.common.util.h.d();

    /* JADX INFO: compiled from: ConfigAutoFetch.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f20076b;

        a(int i11, long j11) {
            this.f20075a = i11;
            this.f20076b = j11;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            b.this.d(this.f20075a, this.f20076b);
        }
    }

    public b(HttpURLConnection httpURLConnection, m mVar, f fVar, Set<sw.c> set, sw.c cVar, ScheduledExecutorService scheduledExecutorService, t tVar) {
        this.f20066b = httpURLConnection;
        this.f20067c = mVar;
        this.f20068d = fVar;
        this.f20065a = set;
        this.f20069e = cVar;
        this.f20070f = scheduledExecutorService;
        this.f20073i = tVar;
    }

    public static /* synthetic */ sr.j a(b bVar, sr.j jVar, sr.j jVar2, long j11, int i11, sr.j jVar3) {
        bVar.getClass();
        if (!jVar.p()) {
            return sr.m.e(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", jVar.k()));
        }
        if (!jVar2.p()) {
            return sr.m.e(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", jVar2.k()));
        }
        m.a aVar = (m.a) jVar.l();
        g gVarA = (g) jVar2.l();
        if (!e(aVar, j11).booleanValue()) {
            Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
            bVar.b(i11, j11);
            return sr.m.f(null);
        }
        if (aVar.d() == null) {
            Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
            return sr.m.f(null);
        }
        if (gVarA == null) {
            gVarA = g.l().a();
        }
        Set<String> setF = gVarA.f(aVar.d());
        if (setF.isEmpty()) {
            Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
            return sr.m.f(null);
        }
        bVar.c(sw.b.a(setF));
        return sr.m.f(null);
    }

    private void b(int i11, long j11) {
        if (i11 == 0) {
            j(new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.", FirebaseRemoteConfigException.a.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.f20070f.schedule(new a(i11, j11), this.f20071g.nextInt(4), TimeUnit.SECONDS);
        }
    }

    private synchronized void c(sw.b bVar) {
        Iterator<sw.c> it = this.f20065a.iterator();
        while (it.hasNext()) {
            it.next().b(bVar);
        }
    }

    private static Boolean e(m.a aVar, long j11) {
        if (aVar.d() != null) {
            return Boolean.valueOf(aVar.d().k() >= j11);
        }
        return Boolean.valueOf(aVar.f() == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r5 = new org.json.JSONObject(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (r5.has("featureDisabled") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r5.getBoolean("featureDisabled") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        r10.f20069e.a(new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.", com.google.firebase.remoteconfig.FirebaseRemoteConfigException.a.CONFIG_UPDATE_UNAVAILABLE));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (g() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r5.has("latestTemplateVersionNumber") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        r6 = r10.f20067c.r();
        r8 = r5.getLong("latestTemplateVersionNumber");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if (r8 <= r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        b(3, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r5.has("retryIntervalSeconds") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        l(r5.getInt("retryIntervalSeconds"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f(java.io.InputStream r11) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "retryIntervalSeconds"
            java.lang.String r1 = "latestTemplateVersionNumber"
            java.lang.String r2 = "featureDisabled"
            java.io.BufferedReader r3 = new java.io.BufferedReader
            java.io.InputStreamReader r4 = new java.io.InputStreamReader
            java.lang.String r5 = "utf-8"
            r4.<init>(r11, r5)
            r3.<init>(r4)
            java.lang.String r11 = ""
        L14:
            r4 = r11
        L15:
            java.lang.String r5 = r3.readLine()
            if (r5 == 0) goto La5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.String r6 = "}"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L15
            java.lang.String r4 = r10.i(r4)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3d
            goto L15
        L3d:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5d
            r5.<init>(r4)     // Catch: org.json.JSONException -> L5d
            boolean r4 = r5.has(r2)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L5f
            boolean r4 = r5.getBoolean(r2)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L5f
            sw.c r4 = r10.f20069e     // Catch: org.json.JSONException -> L5d
            com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException r5 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException     // Catch: org.json.JSONException -> L5d
            java.lang.String r6 = "The server is temporarily unavailable. Try again in a few minutes."
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a r7 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.a.CONFIG_UPDATE_UNAVAILABLE     // Catch: org.json.JSONException -> L5d
            r5.<init>(r6, r7)     // Catch: org.json.JSONException -> L5d
            r4.a(r5)     // Catch: org.json.JSONException -> L5d
            goto La5
        L5d:
            r4 = move-exception
            goto L8c
        L5f:
            boolean r4 = r10.g()     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L66
            goto La5
        L66:
            boolean r4 = r5.has(r1)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L7e
            com.google.firebase.remoteconfig.internal.m r4 = r10.f20067c     // Catch: org.json.JSONException -> L5d
            long r6 = r4.r()     // Catch: org.json.JSONException -> L5d
            long r8 = r5.getLong(r1)     // Catch: org.json.JSONException -> L5d
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 <= 0) goto L7e
            r4 = 3
            r10.b(r4, r8)     // Catch: org.json.JSONException -> L5d
        L7e:
            boolean r4 = r5.has(r0)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L14
            int r4 = r5.getInt(r0)     // Catch: org.json.JSONException -> L5d
            r10.l(r4)     // Catch: org.json.JSONException -> L5d
            goto L14
        L8c:
            com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException r5 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException
            java.lang.Throwable r6 = r4.getCause()
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a r7 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.a.CONFIG_UPDATE_MESSAGE_INVALID
            java.lang.String r8 = "Unable to parse config update message."
            r5.<init>(r8, r6, r7)
            r10.j(r5)
            java.lang.String r5 = "FirebaseRemoteConfig"
            java.lang.String r6 = "Unable to parse latest config update message."
            android.util.Log.e(r5, r6, r4)
            goto L14
        La5:
            r3.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.b.f(java.io.InputStream):void");
    }

    private synchronized boolean g() {
        return this.f20065a.isEmpty();
    }

    private String i(String str) {
        int iIndexOf = str.indexOf(R.styleable.AppCompatTheme_windowFixedWidthMinor);
        int iLastIndexOf = str.lastIndexOf(R.styleable.AppCompatTheme_windowMinWidthMinor);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    private synchronized void j(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<sw.c> it = this.f20065a.iterator();
        while (it.hasNext()) {
            it.next().a(firebaseRemoteConfigException);
        }
    }

    private synchronized void l(int i11) {
        this.f20073i.o(new Date(new Date(this.f20072h.a()).getTime() + (((long) i11) * 1000)));
    }

    public synchronized sr.j<Void> d(int i11, final long j11) throws Throwable {
        final int i12 = i11 - 1;
        try {
            try {
                final sr.j<m.a> jVarN = this.f20067c.n(m.b.REALTIME, 3 - i12);
                final sr.j<g> jVarE = this.f20068d.e();
                return sr.m.k(jVarN, jVarE).j(this.f20070f, new sr.c() { // from class: com.google.firebase.remoteconfig.internal.a
                    @Override // sr.c
                    public final Object a(sr.j jVar) {
                        return b.a(this.f20060a, jVarN, jVarE, j11, i12, jVar);
                    }
                });
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public void h() {
        HttpURLConnection httpURLConnection = this.f20066b;
        if (httpURLConnection == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    f(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e11) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e11);
                }
            } catch (IOException e12) {
                if (!this.f20074j) {
                    Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e12);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e13) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e13);
                }
            }
            throw th2;
        }
    }

    public void k(boolean z11) {
        this.f20074j = z11;
    }
}
