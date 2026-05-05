package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.l;
import java.io.IOException;
import lw.g;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import pw.k;

/* JADX INFO: loaded from: classes4.dex */
public class FirebasePerfHttpClient {
    private FirebasePerfHttpClient() {
    }

    static <T> T a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpHost.toURI() + httpRequest.getRequestLine().getUri()).y(httpRequest.getRequestLine().getMethod());
            Long lA = nw.d.a(httpRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            return (T) httpClient.execute(httpHost, httpRequest, new nw.c(responseHandler, lVar, gVarF));
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static <T> T b(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpHost.toURI() + httpRequest.getRequestLine().getUri()).y(httpRequest.getRequestLine().getMethod());
            Long lA = nw.d.a(httpRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            return (T) httpClient.execute(httpHost, httpRequest, new nw.c(responseHandler, lVar, gVarF), httpContext);
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static <T> T c(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpUriRequest.getURI().toString()).y(httpUriRequest.getMethod());
            Long lA = nw.d.a(httpUriRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            return (T) httpClient.execute(httpUriRequest, new nw.c(responseHandler, lVar, gVarF));
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static <T> T d(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpUriRequest.getURI().toString()).y(httpUriRequest.getMethod());
            Long lA = nw.d.a(httpUriRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            return (T) httpClient.execute(httpUriRequest, new nw.c(responseHandler, lVar, gVarF), httpContext);
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static HttpResponse e(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpHost.toURI() + httpRequest.getRequestLine().getUri()).y(httpRequest.getRequestLine().getMethod());
            Long lA = nw.d.a(httpRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            gVarF.J(lVar.f());
            gVarF.z(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = nw.d.a(httpResponseExecute);
            if (lA2 != null) {
                gVarF.H(lA2.longValue());
            }
            String strB = nw.d.b(httpResponseExecute);
            if (strB != null) {
                gVarF.E(strB);
            }
            gVarF.e();
            return httpResponseExecute;
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return g(httpClient, httpUriRequest, new l(), k.k());
    }

    static HttpResponse f(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpHost.toURI() + httpRequest.getRequestLine().getUri()).y(httpRequest.getRequestLine().getMethod());
            Long lA = nw.d.a(httpRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            gVarF.J(lVar.f());
            gVarF.z(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = nw.d.a(httpResponseExecute);
            if (lA2 != null) {
                gVarF.H(lA2.longValue());
            }
            String strB = nw.d.b(httpResponseExecute);
            if (strB != null) {
                gVarF.E(strB);
            }
            gVarF.e();
            return httpResponseExecute;
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static HttpResponse g(HttpClient httpClient, HttpUriRequest httpUriRequest, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpUriRequest.getURI().toString()).y(httpUriRequest.getMethod());
            Long lA = nw.d.a(httpUriRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            gVarF.J(lVar.f());
            gVarF.z(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = nw.d.a(httpResponseExecute);
            if (lA2 != null) {
                gVarF.H(lA2.longValue());
            }
            String strB = nw.d.b(httpResponseExecute);
            if (strB != null) {
                gVarF.E(strB);
            }
            gVarF.e();
            return httpResponseExecute;
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    static HttpResponse h(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, l lVar, k kVar) throws IOException {
        g gVarF = g.f(kVar);
        try {
            gVarF.L(httpUriRequest.getURI().toString()).y(httpUriRequest.getMethod());
            Long lA = nw.d.a(httpUriRequest);
            if (lA != null) {
                gVarF.C(lA.longValue());
            }
            lVar.s();
            gVarF.D(lVar.i());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            gVarF.J(lVar.f());
            gVarF.z(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = nw.d.a(httpResponseExecute);
            if (lA2 != null) {
                gVarF.H(lA2.longValue());
            }
            String strB = nw.d.b(httpResponseExecute);
            if (strB != null) {
                gVarF.E(strB);
            }
            gVarF.e();
            return httpResponseExecute;
        } catch (IOException e11) {
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return h(httpClient, httpUriRequest, httpContext, new l(), k.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) c(httpClient, httpUriRequest, responseHandler, new l(), k.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) d(httpClient, httpUriRequest, responseHandler, httpContext, new l(), k.k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return e(httpClient, httpHost, httpRequest, new l(), k.k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return f(httpClient, httpHost, httpRequest, httpContext, new l(), k.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) a(httpClient, httpHost, httpRequest, responseHandler, new l(), k.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) b(httpClient, httpHost, httpRequest, responseHandler, httpContext, new l(), k.k());
    }
}
