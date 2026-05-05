package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: compiled from: HttpUrlFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements d<InputStream> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f14076g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pn.h f14077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f14079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HttpURLConnection f14080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f14081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f14082f;

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        }
    }

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(pn.h hVar, int i11) {
        this(hVar, i11, f14076g);
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionA = this.f14079c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f14078b);
            httpURLConnectionA.setReadTimeout(this.f14078b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e11) {
            throw new HttpException("URL.openConnection threw", 0, e11);
        }
    }

    private static int d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e11) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e11);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f14081e = fo.c.f(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f14081e = httpURLConnection.getInputStream();
            }
            return this.f14081e;
        } catch (IOException e11) {
            throw new HttpException("Failed to obtain InputStream", d(httpURLConnection), e11);
        }
    }

    private static boolean h(int i11) {
        return i11 / 100 == 2;
    }

    private static boolean i(int i11) {
        return i11 / 100 == 3;
    }

    private InputStream j(URL url, int i11, URL url2, Map<String, String> map) throws HttpException {
        if (i11 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.f14080d = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.f14081e = this.f14080d.getInputStream();
            if (this.f14082f) {
                return null;
            }
            int iD = d(this.f14080d);
            if (h(iD)) {
                return g(this.f14080d);
            }
            if (!i(iD)) {
                if (iD == -1) {
                    throw new HttpException(iD);
                }
                try {
                    throw new HttpException(this.f14080d.getResponseMessage(), iD);
                } catch (IOException e11) {
                    throw new HttpException("Failed to get a response message", iD, e11);
                }
            }
            String headerField = this.f14080d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iD);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i11 + 1, url, map);
            } catch (MalformedURLException e12) {
                throw new HttpException("Bad redirect url: " + headerField, iD, e12);
            }
        } catch (IOException e13) {
            throw new HttpException("Failed to connect or obtain data", d(this.f14080d), e13);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f14081e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f14080d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f14080d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f14082f = true;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public jn.a e() {
        return jn.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super InputStream> aVar) {
        long jB = fo.g.b();
        try {
            try {
                aVar.d(j(this.f14077a.i(), 0, null, this.f14077a.e()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + fo.g.a(jB));
                }
            } catch (IOException e11) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e11);
                }
                aVar.c(e11);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + fo.g.a(jB));
                }
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + fo.g.a(jB));
            }
            throw th2;
        }
    }

    j(pn.h hVar, int i11, b bVar) {
        this.f14077a = hVar;
        this.f14078b = i11;
        this.f14079c = bVar;
    }
}
