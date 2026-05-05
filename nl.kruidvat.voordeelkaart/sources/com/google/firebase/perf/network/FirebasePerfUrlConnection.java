package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.l;
import com.google.firebase.perf.util.n;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import lw.g;
import pw.k;

/* JADX INFO: loaded from: classes4.dex */
public class FirebasePerfUrlConnection {
    private FirebasePerfUrlConnection() {
    }

    static Object a(n nVar, k kVar, l lVar) throws IOException {
        lVar.s();
        long jI = lVar.i();
        g gVarF = g.f(kVar);
        try {
            URLConnection uRLConnectionA = nVar.a();
            return uRLConnectionA instanceof HttpsURLConnection ? new b((HttpsURLConnection) uRLConnectionA, lVar, gVarF).getContent() : uRLConnectionA instanceof HttpURLConnection ? new a((HttpURLConnection) uRLConnectionA, lVar, gVarF).getContent() : uRLConnectionA.getContent();
        } catch (IOException e11) {
            gVarF.D(jI);
            gVarF.J(lVar.f());
            gVarF.L(nVar.toString());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static Object b(n nVar, Class[] clsArr, k kVar, l lVar) throws IOException {
        lVar.s();
        long jI = lVar.i();
        g gVarF = g.f(kVar);
        try {
            URLConnection uRLConnectionA = nVar.a();
            return uRLConnectionA instanceof HttpsURLConnection ? new b((HttpsURLConnection) uRLConnectionA, lVar, gVarF).getContent(clsArr) : uRLConnectionA instanceof HttpURLConnection ? new a((HttpURLConnection) uRLConnectionA, lVar, gVarF).getContent(clsArr) : uRLConnectionA.getContent(clsArr);
        } catch (IOException e11) {
            gVarF.D(jI);
            gVarF.J(lVar.f());
            gVarF.L(nVar.toString());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static InputStream c(n nVar, k kVar, l lVar) throws IOException {
        if (!k.k().u()) {
            return nVar.a().getInputStream();
        }
        lVar.s();
        long jI = lVar.i();
        g gVarF = g.f(kVar);
        try {
            URLConnection uRLConnectionA = nVar.a();
            return uRLConnectionA instanceof HttpsURLConnection ? new b((HttpsURLConnection) uRLConnectionA, lVar, gVarF).getInputStream() : uRLConnectionA instanceof HttpURLConnection ? new a((HttpURLConnection) uRLConnectionA, lVar, gVarF).getInputStream() : uRLConnectionA.getInputStream();
        } catch (IOException e11) {
            gVarF.D(jI);
            gVarF.J(lVar.f());
            gVarF.L(nVar.toString());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return a(new n(url), k.k(), new l());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        return obj instanceof HttpsURLConnection ? new b((HttpsURLConnection) obj, new l(), g.f(k.k())) : obj instanceof HttpURLConnection ? new a((HttpURLConnection) obj, new l(), g.f(k.k())) : obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return c(new n(url), k.k(), new l());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return b(new n(url), clsArr, k.k(), new l());
    }
}
